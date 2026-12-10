package org.akropia.model;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.akropia.model.game.GameModel;
import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.event.UnitMoveStartedEvent;
import org.akropia.model.event.UnitMovedStepStartedEvent;
import org.akropia.model.store.PlaceCargoSlotPo;
import org.akropia.model.store.PlaceMapPo;
import org.akropia.model.store.ConstructionPo;
import org.akropia.model.store.UnitPo;
import org.akropia.model.unit.Ship;
import org.akropia.model.unit.UnitActionNoAction;
import org.akropia.model.unit.UnitActionType;
import org.akropia.model.unit.UnitFreeColonist;
import org.akropia.model.unit.UnitWithCargo;

import com.google.gson.Gson;

class PassengerTransferTest {
    private static final Location WATER = Location.of(49, 15);
    private static final Location SHORE = Location.of(48, 15);
    private static final Location PORT = Location.of(25, 14);
    private static final Location LANDING = Location.of(26, 13);
    @TempDir
    Path directory;
    private final GameModelPoDao dao = new GameModelPoDao();
    private GameModelPo data;
    private Model model;
    private String afterCallback;

    private void prepare(Location shipAt, int moves) {
        data = dao.loadFromClassPath("/maps/fixture-developed-world.akropia");
        UnitPo ship = data.getModel().getUnits().stream()
                .filter(u -> u.getId() == 3).findFirst().orElseThrow();
        ship.setPlaceHighSeas(null);
        ship.setDepartureLocation(null);
        ship.setDepartureDirection(null);
        ship.setPlaceMap(at(shipAt));
        UnitPo passenger = data.getModel().getUnits().stream()
                .filter(u -> u.getId() == 16).findFirst().orElseThrow();
        // A plain colonist has one point; boundary cases with more points need
        // the five-point mounted colonist so the saved allowance is legal.
        passenger.setMounted(moves > UnitType.COLONIST.getSpeed());
        passenger.setAvailableMoves(moves);
        passenger.setTools(80);
        ship.getCargo().getSlots().get(4).setGoodsType(GoodsType.ORE);
        ship.getCargo().getSlots().get(4).setAmount(7);
        Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        terrain.put(WATER, TerrainType.OCEAN);
        terrain.put(SHORE, TerrainType.GRASSLAND);
        terrain.put(Location.of(25, 13), TerrainType.OCEAN);
        data.getModel().getMap().setTerrainType(terrain);
        data.getModel().getLandOwnership()
                .removeIf(title -> data.getModel().getMap().getTerrainMap()
                        .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                        .isSea());
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
    }

    private PlaceMapPo at(Location location) {
        PlaceMapPo at = new PlaceMapPo();
        at.setLocation(location);
        at.setOrientation(Direction.west);
        return at;
    }

    private Ship ship() {
        return (Ship) model.getUnitById(3);
    }

    private Unit passenger() {
        return model.getUnitById(16);
    }

    private CargoSlot slot() {
        return ship().getCargo().getSlotByIndex(0);
    }

    private String snapshot() {
        return new Gson().toJson(model.save());
    }

    private void unchangedOnRejection(Runnable action) {
        String before = snapshot();
        assertThrows(IllegalStateException.class, action::run);
        assertEquals(before, snapshot());
    }

    private void otherCargoUnchanged() {
        assertEquals(80, ((UnitFreeColonist) passenger()).getTools());
        assertEquals(15, ship().getCargo().getSlotByIndex(1).getUnit()
                .orElseThrow().getId());
        assertEquals(14, ship().getCargo().getSlotByIndex(2).getUnit()
                .orElseThrow().getId());
        assertEquals(13, ship().getCargo().getSlotByIndex(3).getUnit()
                .orElseThrow().getId());
        assertEquals(Goods.of(GoodsType.ORE, 7),
                ship().getCargo().getSlotByIndex(4).getGoods().orElseThrow());
    }

    private ColonyField prepareWorkField(final int moves) {
        prepare(PORT, moves);
        final Location target = PORT.add(Direction.east.getVector());
        final Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        terrain.put(target, TerrainType.GRASSLAND);
        data.getModel().getMap().setTerrainType(terrain);
        data.getModel().getMap().setTrees(java.util.Collections.emptySet());
        data.getModel().getColonies().get(0).getColonyWarehouse().put("TOOLS",
                0);
        data.getModel().getColonies().get(0).getColonyWarehouse().put("HORSE",
                0);
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        return model.getColonyAt(PORT).orElseThrow()
                .getColonyFieldInDirection(Direction.east);
    }

    @Test
    void passengerTakesFieldAtomicallyAndReturnsEquipment() {
        final ColonyField field = prepareWorkField(1);
        final Colony colony = field.getColony();
        final int tools = colony.getWarehouse().getGoods(GoodsType.TOOLS)
                .getAmount();
        final int shipMovement = ship().getMovementThirds();
        assertTrue(field.canAccept(passenger(), GoodsType.GRAIN));
        passenger().placeToColonyField(field, GoodsType.GRAIN);
        assertSame(passenger(), field.getUnit().orElseThrow());
        assertTrue(slot().isEmpty());
        assertEquals(0, passenger().getMovementThirds());
        assertEquals(0, ((UnitFreeColonist) passenger()).getTools());
        assertEquals(tools + 80,
                colony.getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertEquals(shipMovement, ship().getMovementThirds());
        assertEquals(Goods.of(GoodsType.ORE, 7),
                ship().getCargo().getSlotByIndex(4).getGoods().orElseThrow());
        reload();
        assertEquals(field.getLocation(), passenger().getLocation());
        assertTrue(passenger().hasAssignedWork());
        assertTrue(slot().isEmpty());
    }

    @Test
    void exhaustedPassengerCannotTakeField() {
        final ColonyField field = prepareWorkField(0);
        assertFalse(field.canAccept(passenger(), GoodsType.GRAIN));
        assertTrue(field.isWaitingForMovement(passenger(), GoodsType.GRAIN));
        assertEquals(ColonyWorkProblem.INSUFFICIENT_MOVEMENT,
                field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                        .orElseThrow());
        unchangedOnRejection(
                () -> passenger().placeToColonyField(field, GoodsType.GRAIN));
        otherCargoUnchanged();
    }

    @Test
    void fullEquipmentWarehouseKeepsPassengerAboard() {
        final ColonyField field = prepareWorkField(1);
        final ColonyWarehouse warehouse = field.getColony().getWarehouse();
        warehouse.setGoods(Goods.of(GoodsType.TOOLS,
                warehouse.getStorageCapacity(GoodsType.TOOLS).getAmount()));
        assertFalse(field.canAccept(passenger(), GoodsType.GRAIN));
        unchangedOnRejection(
                () -> passenger().placeToColonyField(field, GoodsType.GRAIN));
        otherCargoUnchanged();
    }

    @Test
    void occupiedFieldKeepsPassengerAndEquipmentAboard() {
        final ColonyField field = prepareWorkField(1).getColony()
                .getColonyFieldInDirection(Direction.west);
        assertFalse(field.canAccept(passenger(), GoodsType.GRAIN));
        unchangedOnRejection(
                () -> passenger().placeToColonyField(field, GoodsType.GRAIN));
        otherCargoUnchanged();
    }

    @Test
    void shipOutsidePortCannotAssignPassengerToColonyWork() {
        final ColonyField field = prepareWorkField(1);
        ship().placeToLocation(WATER);
        assertEquals(ColonyWorkProblem.NOT_IN_PORT,
                field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                        .orElseThrow());
        assertFalse(field.canAccept(passenger(), GoodsType.GRAIN));
        unchangedOnRejection(
                () -> passenger().placeToColonyField(field, GoodsType.GRAIN));
        otherCargoUnchanged();
    }

    @Test
    void mountedPassengerPaysTerrainCostBeforeReturningEquipment() {
        final ColonyField field = prepareWorkField(5);
        final int cost = passenger().getEntryCostThirds(PORT,
                field.getLocation());
        final int horses = field.getColony().getWarehouse()
                .getGoods(GoodsType.HORSE).getAmount();
        passenger().placeToColonyField(field, GoodsType.GRAIN);
        assertEquals(Math.min(15 - cost, 3), passenger().getMovementThirds());
        assertFalse(((UnitFreeColonist) passenger()).isMounted());
        assertEquals(horses + 50, field.getColony().getWarehouse()
                .getGoods(GoodsType.HORSE).getAmount());
        assertTrue(slot().isEmpty());
    }

    @Test
    void exhaustedPassengerCanTakeAnIndoorJobWithoutMovement() {
        final Colony colony = prepareWorkField(0).getColony();
        final ConstructionSlot job = colony
                .getConstructionByType(ConstructionType.TOWN_HALL)
                .getConstructionSlots().stream()
                .filter(ConstructionSlot::isEmpty).findFirst().orElseThrow();
        final int tools = colony.getWarehouse().getGoods(GoodsType.TOOLS)
                .getAmount();
        assertTrue(job.canAccept(passenger()));
        passenger().placeToColonyStructureSlot(job);
        assertSame(passenger(), job.getUnit());
        assertEquals(0, passenger().getMovementThirds());
        assertEquals(tools + 80,
                colony.getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertTrue(slot().isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = { "LUMBER_MILL", "BLACKSMITHS_HOUSE", "SMALL_WINERY",
            "WEAVERS_HOUSE", "SMALL_OIL_PRESS", "SMALL_POTTERY", "TOWN_HALL",
            "CHAPEL" })
    void passengerCanTakeEveryIndoorProductionFamily(final String building) {
        final Colony colony = prepareWorkField(0).getColony();
        final ConstructionSlot job = colony
                .getConstructionByType(ConstructionType.valueOf(building))
                .getFirstEmptySlot().orElseThrow();
        final int shipMovement = ship().getMovementThirds();
        assertTrue(job.getAssignmentProblem(passenger()).isEmpty());
        passenger().placeToColonyStructureSlot(job);
        assertSame(passenger(), job.getUnit());
        assertTrue(slot().isEmpty());
        assertEquals(80,
                colony.getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertEquals(0, passenger().getMovementThirds());
        assertEquals(shipMovement, ship().getMovementThirds());
        reload();
        assertTrue(passenger().isAtPlaceConstructionSlot());
        assertEquals(ConstructionType.valueOf(building),
                passenger().getPlaceConstruction().getConstructionSlot()
                        .getConstructionType());
        assertTrue(slot().isEmpty());
    }

    @Test
    void passengerJobReportsEquipmentAndOccupiedSlotWithoutMutation() {
        final Colony colony = prepareWorkField(1).getColony();
        final ConstructionSlot job = colony
                .getConstructionByType(ConstructionType.LUMBER_MILL)
                .getFirstEmptySlot().orElseThrow();
        colony.getWarehouse().setGoods(Goods.of(GoodsType.TOOLS, 100));
        assertEquals(ColonyWorkProblem.EQUIPMENT_STORAGE,
                job.getAssignmentProblem(passenger()).orElseThrow());
        unchangedOnRejection(() -> passenger().placeToColonyStructureSlot(job));
        colony.getWarehouse().setGoods(Goods.of(GoodsType.TOOLS, 0));
        final Unit resident = model.addUnitOutSideColony(colony);
        resident.placeToColonyStructureSlot(job);
        assertEquals(ColonyWorkProblem.OCCUPIED,
                job.getAssignmentProblem(passenger()).orElseThrow());
        unchangedOnRejection(() -> passenger().placeToColonyStructureSlot(job));
        otherCargoUnchanged();
    }

    @Test
    void convertPassengerCannotManufactureButCanWorkAField() {
        final ColonyField field = prepareWorkField(1);
        ((UnitFreeColonist) passenger())
                .becomeNativeConvert(NativeNation.ARAWAK);
        final ConstructionSlot job = field.getColony()
                .getConstructionByType(ConstructionType.LUMBER_MILL)
                .getFirstEmptySlot().orElseThrow();
        assertEquals(ColonyWorkProblem.WORK_FORBIDDEN,
                job.getAssignmentProblem(passenger()).orElseThrow());
        unchangedOnRejection(() -> passenger().placeToColonyStructureSlot(job));
        assertTrue(field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                .isEmpty());
        passenger().placeToColonyField(field, GoodsType.GRAIN);
        assertSame(passenger(), field.getUnit().orElseThrow());
    }

    @Test
    void passengerCanTeachOnlyAnEligibleSkill() {
        prepareWorkField(0);
        final ConstructionPo school = new ConstructionPo();
        school.setType(ConstructionType.SCHOOLHOUSE);
        data.getModel().getColonies().get(0).getConstructions().add(school);
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        ConstructionSlot job = model.getColonyAt(PORT).orElseThrow()
                .getConstructionByType(ConstructionType.SCHOOLHOUSE)
                .getSlotAt(0);
        assertEquals(ColonyWorkProblem.TEACHER_UNQUALIFIED,
                job.getAssignmentProblem(passenger()).orElseThrow());
        final ConstructionSlot rejectedJob = job;
        unchangedOnRejection(
                () -> passenger().placeToColonyStructureSlot(rejectedJob));
        data.getModel().getUnits().stream().filter(unit -> unit.getId() == 16)
                .findFirst().orElseThrow().setType(UnitType.EXPERT_FARMER);
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        job = model.getColonyAt(PORT).orElseThrow()
                .getConstructionByType(ConstructionType.SCHOOLHOUSE)
                .getSlotAt(0);
        assertTrue(job.getAssignmentProblem(passenger()).isEmpty());
        passenger().placeToColonyStructureSlot(job);
        assertSame(passenger(), job.getUnit());
    }

    @Test
    void passengerFishingRequiresDockAndMovement() {
        prepareWorkField(1);
        final Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        final Location fishingAt = PORT.add(Direction.east.getVector());
        terrain.put(fishingAt, TerrainType.OCEAN);
        data.getModel().getMap().setTerrainType(terrain);
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        ColonyField field = model.getColonyAt(PORT).orElseThrow()
                .getColonyFieldInDirection(Direction.east);
        assertEquals(ColonyWorkProblem.MISSING_DOCK,
                field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                        .orElseThrow());
        final ColonyField rejectedField = field;
        final String before = snapshot();
        assertThrows(IllegalArgumentException.class, () -> passenger()
                .placeToColonyField(rejectedField, GoodsType.GRAIN));
        assertEquals(before, snapshot());
        final ConstructionPo dock = new ConstructionPo();
        dock.setType(ConstructionType.DOCK);
        dock.setSlots(List.of());
        data.getModel().getColonies().get(0).getConstructions().add(dock);
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        field = model.getColonyAt(PORT).orElseThrow()
                .getColonyFieldInDirection(Direction.east);
        ((AbstractUnit) passenger()).setActionPoints(0);
        assertEquals(ColonyWorkProblem.INSUFFICIENT_MOVEMENT,
                field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                        .orElseThrow());
        ((AbstractUnit) passenger()).setActionPoints(1);
        assertTrue(field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                .isEmpty());
        passenger().placeToColonyField(field, GoodsType.GRAIN);
        assertTrue(passenger().isFishing());
        assertTrue(slot().isEmpty());
        assertEquals(0, passenger().getActionPoints());
    }

    @Test
    void partiallySpentPassengerMustAffordTheWholeTerrainCost() {
        final ColonyField field = prepareWorkField(5);
        ((AbstractUnit) passenger()).setMovementThirds(1);
        assertTrue(field.isWaitingForMovement(passenger(), GoodsType.GRAIN));
        assertEquals(ColonyWorkProblem.INSUFFICIENT_MOVEMENT,
                field.getAssignmentProblem(passenger(), GoodsType.GRAIN)
                        .orElseThrow());
        unchangedOnRejection(
                () -> passenger().placeToColonyField(field, GoodsType.GRAIN));
        otherCargoUnchanged();
    }

    private void reload() {
        data.setModel(model.save());
        Path file = directory.resolve("passenger.akropia");
        dao.saveToFile(file.toString(), data);
        data = dao.loadFromFile(file.toFile());
        data.getModel().getLandOwnership()
                .removeIf(title -> data.getModel().getMap().getTerrainMap()
                        .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                        .isSea());
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        model.startGame();
    }

    private Unit addUnit(UnitType type, String owner, Location location) {
        return addUnit(100, type, owner, location);
    }

    private Unit addUnit(int id, UnitType type, String owner,
            Location location) {
        UnitPo unit = new UnitPo();
        unit.setId(id);
        unit.setType(type);
        unit.setName(org.akropia.model.UnitNames.initialName(unit.getType(),
                unit.getId()));
        if (type == UnitType.COLONIST || type == UnitType.INDENTURED_SERVANT
                || type == UnitType.PETTY_CRIMINAL
                || UnitType.EUROPEAN_SPECIALISTS.contains(type)
                || UnitType.SCHOOL_ONLY_SPECIALISTS.contains(type)) {
            unit.setWorkUpdates(0);
            unit.setMissionary(false);
        }
        unit.setOwnerId(owner);
        // A full allowance of the unit's own type is always a legal saved
        // value.
        unit.setAvailableMoves(type.getSpeed());
        unit.setAction(new UnitActionNoAction().save());
        unit.setPlaceMap(at(location));
        return model.createUnit(model.save(), unit);
    }

    @Test
    void selectedPassengerPaysOnePointWhileShipAndOtherCargoStay() {
        prepare(WATER, 3);
        reload();
        int shipMoves = ship().getActionPoints();
        passenger().disembarkToLocation(SHORE);
        assertEquals(SHORE, passenger().getLocation());
        assertTrue(slot().isEmpty());
        assertEquals(2, passenger().getActionPoints());
        otherCargoUnchanged();
        reload();
        passenger().embarkFromLocation(slot());
        assertSame(passenger(), slot().getUnit().orElseThrow());
        assertSame(slot(), passenger().getPlaceCargoSlot().getCargoSlot());
        assertEquals(1, passenger().getActionPoints());
        otherCargoUnchanged();
        reload();
        passenger().disembarkToLocation(SHORE);
        assertEquals(0, passenger().getActionPoints());
        unchangedOnRejection(() -> passenger().embarkFromLocation(slot()));
        assertEquals(shipMoves, ship().getActionPoints());
        otherCargoUnchanged();
    }

    @ParameterizedTest
    @ValueSource(ints = { 0, 3 })
    void localPortAndPierTransfersPreservePointsAndIdentity(int moves) {
        prepare(PORT, moves);
        passenger().disembarkToLocation(PORT);
        assertTrue(passenger().isAtPlaceLocation());
        assertEquals(PORT, passenger().getLocation());
        assertEquals(moves, passenger().getActionPoints());
        slot().store(passenger());
        assertSame(passenger(), slot().getUnit().orElseThrow());
        assertEquals(moves, passenger().getActionPoints());
        reload();
        ship().placeToEuropePort(model.getEurope().getPort());
        passenger().placeToEuropePortPier();
        assertTrue(passenger().isAtEuropePier());
        assertTrue(slot().isEmpty());
        assertEquals(moves, passenger().getActionPoints());
        reload();
        slot().store(passenger());
        assertSame(slot(), passenger().getPlaceCargoSlot().getCargoSlot());
        assertSame(passenger(), slot().getUnit().orElseThrow());
        assertEquals(moves, passenger().getActionPoints());
        otherCargoUnchanged();
    }

    @Test
    void rejectsFullSlotWrongTurnAndInvalidPierWithoutMutation() {
        prepare(WATER, 1);
        unchangedOnRejection(() -> passenger().placeToEuropePortPier());
        unchangedOnRejection(
                () -> ship().getCargo().getSlotByIndex(1).store(passenger()));
        model.endTurn();
        unchangedOnRejection(() -> passenger().disembarkToLocation(SHORE));
        model.endTurn();
        data.setModel(model.save());
        data.getModel().getGameManager().setGameStarted(false);
        data.getModel().getLandOwnership()
                .removeIf(title -> data.getModel().getMap().getTerrainMap()
                        .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                        .isSea());
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        String passengerBefore = new Gson().toJson(passenger().save());
        String shipBefore = new Gson().toJson(ship().save());
        assertThrows(IllegalStateException.class,
                () -> passenger().disembarkToLocation(SHORE));
        assertEquals(passengerBefore, new Gson().toJson(passenger().save()));
        assertEquals(shipBefore, new Gson().toJson(ship().save()));
        assertFalse(model.isGameRunning());
        otherCargoUnchanged();
    }

    @Test
    void rejectsInvalidDistantWaterAndOccupiedShoreWithoutMutation() {
        prepare(WATER, 1);
        for (Location target : new Location[] { Location.of(0, 15),
                Location.of(51, 15), Location.of(25, 14), WATER }) {
            assertFalse(passenger().canUnitDisembarkAt(target));
            unchangedOnRejection(() -> passenger().disembarkToLocation(target));
        }
        addUnit(UnitType.COLONIST, "Dutch's King", SHORE);
        unchangedOnRejection(() -> passenger().disembarkToLocation(SHORE));
        otherCargoUnchanged();
    }

    @Test
    void rejectsForeignCarrierAndCargoSlotFromAnotherGame() {
        prepare(WATER, 2);
        passenger().disembarkToLocation(SHORE);
        Ship foreign = (Ship) addUnit(UnitType.GALLEON, "Dutch's King",
                Location.of(49, 16));
        assertFalse(
                passenger().canEmbark(foreign.getCargo().getSlotByIndex(0)));
        unchangedOnRejection(() -> passenger()
                .embarkFromLocation(foreign.getCargo().getSlotByIndex(0)));
        CargoSlot oldSlot = slot();
        reload();
        assertFalse(passenger().canEmbark(oldSlot));
        unchangedOnRejection(() -> passenger().embarkFromLocation(oldSlot));
    }

    @Test
    void zeroPointsBlockShoreButNotTheCarrierWithNoMoves() {
        prepare(WATER, 0);
        unchangedOnRejection(() -> passenger().disembarkToLocation(SHORE));
        prepare(WATER, 1);
        data.setModel(model.save());
        data.getModel().getUnits().stream().filter(unit -> unit.getId() == 3)
                .findFirst().orElseThrow().setAvailableMoves(0);
        data.getModel().getLandOwnership()
                .removeIf(title -> data.getModel().getMap().getTerrainMap()
                        .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                        .isSea());
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        assertEquals(0, ship().getActionPoints());
        assertTrue(ship().getAvailableLocations().contains(SHORE));
        passenger().disembarkToLocation(SHORE);
        assertEquals(0, ship().getActionPoints());
        assertEquals(0, passenger().getActionPoints());
    }

    @Test
    void cancelledMovementLeavesPassengerPlacePointsAndCargo() {
        prepare(WATER, 2);
        model.addListener(new ModelListenerAdapter() {
            @Override
            public void onUnitMoveStarted(UnitMoveStartedEvent event) {
                event.stopEventExecution();
            }
        });
        String before = snapshot();
        passenger().disembarkToLocation(SHORE);
        assertEquals(before, snapshot());
        passenger().placeToLocation(SHORE);
        before = snapshot();
        passenger().embarkFromLocation(slot());
        assertEquals(before, snapshot());
    }

    @Test
    void inlandColonyIsNotAPortEvenForAStoredShip() {
        prepare(PORT, 0);
        data.setModel(model.save());
        Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        PORT.getNeighbors().forEach(
                location -> terrain.put(location, TerrainType.GRASSLAND));
        data.getModel().getMap().setTerrainType(terrain);
        data.getModel().getLandOwnership()
                .removeIf(title -> data.getModel().getMap().getTerrainMap()
                        .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                        .isSea());
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        assertFalse(model.isOwnedCoastalPort(ship().getOwner(), PORT));
        unchangedOnRejection(() -> passenger().disembarkToLocation(PORT));
        assertFalse(ship().isPossibleToMoveAt(PORT));
    }

    @Test
    void everyAdjacentWaterDirectionMakesAnOwnedCoastalPort() {
        for (Location water : PORT.getNeighbors()) {
            prepare(PORT, 0);
            data.setModel(model.save());
            data.getModel().getColonies().forEach(colony -> {
                final ConstructionPo dock = new ConstructionPo();
                dock.setType(ConstructionType.DOCK);
                colony.getConstructions().add(dock);
            });
            Map<Location, TerrainType> terrain = data.getModel().getMap()
                    .getTerrainMap();
            PORT.getNeighbors().forEach(
                    location -> terrain.put(location, TerrainType.GRASSLAND));
            terrain.put(water, TerrainType.OCEAN);
            java.util.Set<Location> fields = data.getModel().getMap()
                    .getFieldSet();
            fields.remove(water);
            data.getModel().getMap().setFields(fields);
            java.util.Set<Location> trees = data.getModel().getMap()
                    .getTreeSet();
            trees.remove(water);
            data.getModel().getMap().setTrees(trees);
            data.getModel().getColonies().stream()
                    .filter(colony -> colony.getLocation().equals(PORT))
                    .flatMap(colony -> colony.getColonyFields().stream())
                    .filter(field -> field.getWorkerId() != null)
                    .forEach(field -> field
                            .setProducedGoodsType(GoodsType.GRAIN));
            data.getModel().getMap().setTerrainType(terrain);
            data.getModel().getLandOwnership().removeIf(title -> data.getModel()
                    .getMap().getTerrainMap()
                    .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                    .isSea());
            model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
            assertTrue(model.isOwnedCoastalPort(ship().getOwner(), PORT),
                    water.toString());
            assertFalse(model.isOwnedCoastalPort(
                    model.getPlayerByName("Dutch's King"), PORT));
            assertFalse(model.isOwnedCoastalPort(ship().getOwner(), water));
            assertTrue(ship().isPossibleToMoveAt(PORT));
            passenger().disembarkToLocation(PORT);
            assertTrue(passenger().isAtPlaceLocation());
            assertEquals(0, passenger().getActionPoints());
            passenger().embarkFromLocation(slot());
            assertEquals(0, passenger().getActionPoints());
            assertSame(passenger(), slot().getUnit().orElseThrow());
            otherCargoUnchanged();
        }
    }

    @Test
    void falsePassengerIdentityCannotReplaceEitherCargoLink() {
        prepare(PORT, 1);
        Unit otherPassenger = model.getUnitById(15);
        passenger().disembarkToLocation(PORT);
        unchangedOnRejection(() -> passenger()
                .placeToCargoSlot(new PlaceCargoSlot(otherPassenger, slot())));
        assertTrue(slot().isEmpty());
        assertEquals(PORT, passenger().getLocation());
        otherCargoUnchanged();
    }

    @Test
    void removedPassengerAndRemovedCarrierCannotBeUsedByStaleReferences() {
        prepare(WATER, 2);
        Unit removed = passenger();
        removed.disembarkToLocation(SHORE);
        model.destroyUnit(removed);
        assertFalse(removed.canEmbark(slot()));
        unchangedOnRejection(() -> removed.embarkFromLocation(slot()));
        assertEquals(SHORE, removed.getLocation());
        assertEquals(1, removed.getActionPoints());
        assertTrue(slot().isEmpty());

        prepare(WATER, 2);
        passenger().disembarkToLocation(SHORE);
        CargoSlot removedSlot = slot();
        model.destroyUnit(ship());
        assertFalse(passenger().canEmbark(removedSlot));
        unchangedOnRejection(() -> passenger().embarkFromLocation(removedSlot));
        assertEquals(SHORE, passenger().getLocation());
        assertEquals(1, passenger().getActionPoints());
        assertTrue(removedSlot.isEmpty());
    }

    @Test
    void placeCargoSlotMustDescribeTheTargetSlot() {
        prepare(WATER, 3);
        passenger().disembarkToLocation(SHORE);
        CargoSlot other = ship().getCargo().getSlotByIndex(1);
        String before = snapshot();
        assertThrows(IllegalArgumentException.class,
                () -> slot().store(new PlaceCargoSlot(passenger(), other)));
        assertEquals(before, snapshot());
        assertTrue(slot().isEmpty());
        otherCargoUnchanged();
    }

    static Stream<UnitType> nestedCarrierTypes() {
        return Stream.of(UnitType.CARAVEL, UnitType.WAGON);
    }

    @ParameterizedTest
    @MethodSource("nestedCarrierTypes")
    void nestedCarrierCannotBoardShipThroughAnyPathWithoutMutation(
            UnitType carrierType) {
        prepare(WATER, 3);
        passenger().disembarkToLocation(SHORE);
        Unit nested = addUnit(carrierType, ship().getOwner().getName(), SHORE);
        CargoSlot target = slot();
        String before = snapshot();
        int nestedMoves = nested.getActionPoints();
        int shipMoves = ship().getActionPoints();
        assertFalse(nested.canEmbark(target));
        assertThrows(IllegalStateException.class, () -> target.store(nested));
        IllegalStateException rejected = assertThrows(
                IllegalStateException.class,
                () -> target.store(new PlaceCargoSlot(nested, target)));
        assertTrue(rejected.getMessage().contains("cannot be passenger"));
        assertThrows(IllegalStateException.class,
                () -> nested.embarkFromLocation(target));
        assertEquals(before, snapshot());
        assertEquals(SHORE, nested.getLocation());
        assertEquals(nestedMoves, nested.getActionPoints());
        assertEquals(shipMoves, ship().getActionPoints());
        assertTrue(target.isEmpty());
        otherCargoUnchanged();
    }

    @ParameterizedTest
    @MethodSource("nestedCarrierTypes")
    void nestedCarrierCannotBoardWagonThroughAnyPathWithoutMutation(
            UnitType carrierType) {
        prepare(WATER, 3);
        passenger().disembarkToLocation(SHORE);
        addUnit(101, UnitType.WAGON, ship().getOwner().getName(), SHORE);
        Unit nested = addUnit(carrierType, ship().getOwner().getName(), SHORE);
        CargoSlot target = ((UnitWithCargo) model.getUnitById(101)).getCargo()
                .getSlotByIndex(0);
        String before = snapshot();
        int nestedMoves = nested.getActionPoints();
        assertFalse(nested.canEmbark(target));
        assertThrows(IllegalStateException.class, () -> target.store(nested));
        IllegalStateException rejected = assertThrows(
                IllegalStateException.class,
                () -> target.store(new PlaceCargoSlot(nested, target)));
        assertTrue(rejected.getMessage().contains("cannot be passenger"));
        assertThrows(IllegalStateException.class,
                () -> nested.embarkFromLocation(target));
        assertEquals(before, snapshot());
        assertEquals(SHORE, nested.getLocation());
        assertEquals(nestedMoves, nested.getActionPoints());
        assertTrue(target.isEmpty());
        otherCargoUnchanged();
    }

    @Test
    void savedPassengerInShipHoldRestoresIdentityAndPoints() {
        prepare(WATER, 3);
        passenger().disembarkToLocation(SHORE);
        passenger().embarkFromLocation(slot());
        reload();
        assertSame(passenger(), slot().getUnit().orElseThrow());
        assertSame(slot(), passenger().getPlaceCargoSlot().getCargoSlot());
        assertEquals(1, passenger().getActionPoints());
        otherCargoUnchanged();
    }

    @Test
    void savedColonistInWagonHoldIsRejectedOnRestore() {
        prepare(WATER, 3);
        passenger().disembarkToLocation(SHORE);
        addUnit(101, UnitType.WAGON, ship().getOwner().getName(), SHORE);
        data.setModel(model.save());
        UnitPo passengerPo = data.getModel().getUnits().stream()
                .filter(u -> u.getId() == 16).findFirst().orElseThrow();
        passengerPo.setPlaceMap(null);
        passengerPo.setPlaceCargoSlot(new PlaceCargoSlotPo());
        data.getModel().getUnits().stream().filter(u -> u.getId() == 101)
                .findFirst().orElseThrow().getCargo().getSlots().get(0)
                .setUnitId(16);
        assertThrows(IllegalStateException.class, () -> Model
                .make(data.getModel(), GameModel.gameOverEvaluators()));
    }

    @ParameterizedTest
    @MethodSource("nestedCarrierTypes")
    void savedNestedCarrierInShipHoldIsRejectedOnRestore(UnitType carrierType) {
        prepare(WATER, 3);
        addUnit(carrierType, ship().getOwner().getName(), SHORE);
        data.setModel(model.save());
        UnitPo passengerPo = data.getModel().getUnits().stream()
                .filter(u -> u.getId() == 16).findFirst().orElseThrow();
        passengerPo.setPlaceCargoSlot(null);
        passengerPo.setPlaceMap(at(SHORE));
        UnitPo nestedPo = data.getModel().getUnits().stream()
                .filter(u -> u.getId() == 100).findFirst().orElseThrow();
        nestedPo.setPlaceMap(null);
        nestedPo.setPlaceCargoSlot(new PlaceCargoSlotPo());
        data.getModel().getUnits().stream().filter(u -> u.getId() == 3)
                .findFirst().orElseThrow().getCargo().getSlots().get(0)
                .setUnitId(100);
        assertThrows(IllegalStateException.class, () -> Model
                .make(data.getModel(), GameModel.gameOverEvaluators()));
    }

    @Test
    void arrivalKeepsPassengersIdentityGoodsAndPointsAboard() {
        prepare(Location.of(25, 13), 1);
        for (int id = 13; id <= 16; id++) {
            ((AbstractUnit) model.getUnitById(id)).setActionPoints(1);
        }
        ((AbstractUnit) ship()).setActionPoints(2);
        final String cargo = new Gson().toJson(ship().save().getCargo());
        model.moveUnit(ship(), org.akropia.model.Path.of(List.of(PORT)));
        assertEquals(PORT, ship().getLocation());
        assertEquals(1, ship().getActionPoints());
        verifyArrivalPassengersAboard(cargo);
        reload();
        assertEquals(PORT, ship().getLocation());
        verifyArrivalPassengersAboard(cargo);
        passenger().disembarkToLocation(PORT);
        assertTrue(passenger().isAtPlaceLocation());
        assertEquals(PORT, passenger().getLocation());
        assertEquals(1, passenger().getActionPoints());
        assertEquals(80, ((UnitFreeColonist) passenger()).getTools());
        for (int id = 13; id <= 15; id++) {
            assertTrue(model.getUnitById(id).isAtCargoSlot());
        }
    }

    private void verifyArrivalPassengersAboard(final String cargo) {
        assertEquals(cargo, new Gson().toJson(ship().save().getCargo()));
        for (int id = 13; id <= 16; id++) {
            Unit carried = model.getUnitById(id);
            assertEquals(id, carried.getId());
            assertTrue(carried.isAtCargoSlot());
            assertSame(ship(), carried.getPlaceCargoSlot().getOwnerUnit());
            assertEquals(1, carried.getActionPoints());
        }
        assertEquals(80, ((UnitFreeColonist) passenger()).getTools());
        assertEquals(Goods.of(GoodsType.ORE, 7),
                ship().getCargo().getSlotByIndex(4).getGoods().orElseThrow());
    }

    @Test
    void notCurrentOwnersArrivalIsRejectedAndPassengersStayAboard() {
        prepare(Location.of(25, 13), 3);
        model.endTurn();
        String before = snapshot();
        assertThrows(IllegalStateException.class, () -> model.moveUnit(ship(),
                org.akropia.model.Path.of(List.of(PORT))));
        assertEquals(before, snapshot());
        otherCargoUnchanged();
    }

    private void onceAfterShipStep(final Runnable callback) {
        final AtomicBoolean fired = new AtomicBoolean();
        model.addListener(new ModelListenerAdapter() {
            @Override
            public void onUnitMovedStepStarted(
                    final UnitMovedStepStartedEvent event) {
                if (event.getUnit() == ship()
                        && fired.compareAndSet(false, true)) {
                    callback.run();
                }
            }
        });
    }

    @Test
    void staleOwnPortDestinationIsRejectedAfterCallbackBeforeAnyMutation() {
        prepare(Location.of(25, 13), 1);
        ((AbstractUnit) ship()).setActionPoints(2);
        onceAfterShipStep(() -> {
            addUnit(UnitType.COLONIST, "Dutch's King", PORT);
            afterCallback = snapshot();
        });
        assertThrows(IllegalArgumentException.class, () -> model
                .moveUnit(ship(), org.akropia.model.Path.of(List.of(PORT))));
        assertEquals(afterCallback, snapshot());
        assertEquals(Location.of(25, 13), ship().getLocation());
        assertEquals(2, ship().getActionPoints());
        otherCargoUnchanged();
    }

    @Test
    void callbackChangingShipActionCancelsArrivalWithoutMutation() {
        prepare(Location.of(25, 13), 1);
        ((AbstractUnit) ship()).setActionPoints(2);
        onceAfterShipStep(() -> {
            ((AbstractUnit) ship()).setWaitingOrder(UnitActionType.sentry);
            afterCallback = snapshot();
        });
        assertThrows(IllegalStateException.class, () -> model.moveUnit(ship(),
                org.akropia.model.Path.of(List.of(PORT))));
        assertEquals(afterCallback, snapshot());
        assertEquals(Location.of(25, 13), ship().getLocation());
        assertEquals(2, ship().getActionPoints());
        otherCargoUnchanged();
    }

    @Test
    void passengerUnableToDisembarkDoesNotPreventArrival() {
        prepare(Location.of(25, 13), 1);
        ((AbstractUnit) ship()).setActionPoints(2);
        ((AbstractUnit) model.getUnitById(13))
                .setWaitingOrder(UnitActionType.sentry);
        final String cargo = new Gson().toJson(ship().save().getCargo());
        model.moveUnit(ship(), org.akropia.model.Path.of(List.of(PORT)));
        assertEquals(PORT, ship().getLocation());
        assertEquals(1, ship().getActionPoints());
        assertEquals(cargo, new Gson().toJson(ship().save().getCargo()));
        for (int id = 13; id <= 16; id++) {
            assertTrue(model.getUnitById(id).isAtCargoSlot());
        }
        assertEquals(UnitActionType.sentry,
                model.getUnitById(13).getAction().getType());
    }

    /**
     * Ship waits at sea next to the port with three passengers aboard.
     * Passenger 13 stands on the shore beside the ship as a sentry that may
     * board on the way into the port.
     */
    private void prepareSentryOnShore() {
        prepare(Location.of(25, 13), 1);
        data.setModel(model.save());
        Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        terrain.put(LANDING, TerrainType.GRASSLAND);
        data.getModel().getMap().setTerrainType(terrain);
        data.getModel().getLandOwnership()
                .removeIf(title -> data.getModel().getMap().getTerrainMap()
                        .getOrDefault(title.getLocation(), TerrainType.OCEAN)
                        .isSea());
        model = Model.make(data.getModel(), GameModel.gameOverEvaluators());
        for (int id = 13; id <= 16; id++) {
            ((AbstractUnit) model.getUnitById(id)).setActionPoints(1);
        }
        ((AbstractUnit) ship()).setActionPoints(2);
        Unit sentry = model.getUnitById(13);
        sentry.disembarkToLocation(LANDING);
        ((AbstractUnit) sentry).setActionPoints(1);
        ((AbstractUnit) sentry).setWaitingOrder(UnitActionType.sentry);
        assertTrue(sentry.isAtPlaceLocation());
        assertEquals(LANDING, sentry.getLocation());
    }

    @Test
    void adjacentDepartureSentryBoardsAndStaysOnTheArrivingShip() {
        prepareSentryOnShore();
        Unit sentry = model.getUnitById(13);
        int tools = ((UnitFreeColonist) sentry).getTools();
        model.moveUnit(ship(), org.akropia.model.Path.of(List.of(PORT)));
        assertEquals(PORT, ship().getLocation());
        assertEquals(1, ship().getActionPoints());
        assertEquals(13, sentry.getId());
        assertTrue(sentry.isAtCargoSlot());
        assertSame(ship(), sentry.getPlaceCargoSlot().getOwnerUnit());
        assertEquals(UnitActionType.noAction, sentry.getAction().getType());
        assertEquals(0, sentry.getActionPoints());
        assertEquals(tools, ((UnitFreeColonist) sentry).getTools());
        for (int id = 14; id <= 16; id++) {
            Unit landed = model.getUnitById(id);
            assertTrue(landed.isAtCargoSlot());
            assertSame(ship(), landed.getPlaceCargoSlot().getOwnerUnit());
            assertEquals(1, landed.getActionPoints());
        }
        for (int index = 0; index < 4; index++) {
            assertTrue(ship().getCargo().getSlotByIndex(index).getUnit()
                    .isPresent());
        }
        assertEquals(Goods.of(GoodsType.ORE, 7),
                ship().getCargo().getSlotByIndex(4).getGoods().orElseThrow());
    }

    @Test
    void passengerUnableToDisembarkDoesNotPreventDepartureBoarding() {
        prepareSentryOnShore();
        ((AbstractUnit) model.getUnitById(14))
                .setWaitingOrder(UnitActionType.sentry);
        Unit sentry = model.getUnitById(13);
        model.moveUnit(ship(), org.akropia.model.Path.of(List.of(PORT)));
        assertEquals(PORT, ship().getLocation());
        assertEquals(1, ship().getActionPoints());
        assertTrue(sentry.isAtCargoSlot());
        assertSame(ship(), sentry.getPlaceCargoSlot().getOwnerUnit());
        assertEquals(UnitActionType.noAction, sentry.getAction().getType());
        assertEquals(0, sentry.getActionPoints());
        assertSame(sentry,
                ship().getCargo().getSlotByIndex(3).getUnit().orElseThrow());
        assertTrue(model.getUnitById(14).isAtCargoSlot());
        assertEquals(UnitActionType.sentry,
                model.getUnitById(14).getAction().getType());
    }

}
