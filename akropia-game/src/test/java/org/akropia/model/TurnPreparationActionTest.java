package org.akropia.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.event.NewUnitWasBornEvent;
import org.akropia.model.store.ConstructionPo;
import org.akropia.model.store.PlaceMapPo;
import org.akropia.model.store.UnitActionNoActionPo;
import org.akropia.model.store.UnitPo;
import org.akropia.model.unit.UnitActionType;
import org.akropia.model.unit.UnitFreeColonist;
import org.akropia.model.unit.UnitWithCargo;

import com.google.gson.Gson;
import com.google.gson.JsonElement;

class TurnPreparationActionTest {

    private static final int PLOWER_ID = 901;

    private static Stream<String> commands() {
        return Stream.of("buy", "sell", "rename", "independence",
                "queue-building", "queue-unit", "queue-remove", "queue-before",
                "queue-end", "cargo-buy", "cargo-sell", "cargo-transfer",
                "warehouse-load", "warehouse-unload", "field", "indoor",
                "outside", "crop", "job-choice", "action", "move",
                "move-as-far", "ordain");
    }

    private Model fixture(final boolean beforePreparation) {
        final GameModelPo data = new GameModelPoDao()
                .loadFromClassPath("/maps/fixture-developed-world.akropia");
        data.getModel().getCalendar().setStartYear(1);
        data.getModel().getCalendar().setNumberOfPlayedTurns(10);
        data.getModel().getColonies().get(1).getColonyWarehouse().put("GRAIN",
                200);
        data.getModel().getColonies().get(0).getColonyWarehouse().put("TOOLS",
                0);
        final java.util.Set<Location> trees = data.getModel().getMap()
                .getTreeSet();
        trees.remove(Location.of(24, 14));
        data.getModel().getMap().setTrees(trees);
        final java.util.Set<Location> fields = data.getModel().getMap()
                .getFieldSet();
        fields.remove(Location.of(24, 14));
        data.getModel().getMap().setFields(fields);
        // Independence needs a coastal colony and full national support: one
        // idle field beside the first colony becomes water.
        final Location water = Location.of(26, 13);
        final java.util.Map<Location, TerrainType> terrain = data.getModel()
                .getMap().getTerrainMap();
        terrain.put(water, TerrainType.OCEAN);
        data.getModel().getMap().setTerrainType(terrain);
        trees.remove(water);
        data.getModel().getMap().setTrees(trees);
        fields.remove(water);
        data.getModel().getMap().setFields(fields);
        data.getModel().getColonies()
                .forEach(colony -> colony.setLiberty(200L * (colony
                        .getColonyFields().stream()
                        .filter(field -> field.getWorkerId() != null).count()
                        + colony.getConstructions().stream().flatMap(
                                building -> building.getSlots().stream())
                                .filter(slot -> slot.getWorkerId() != null)
                                .count())));
        // A pioneer ready to plow clear land outside the colony.
        final PlaceMapPo place = new PlaceMapPo();
        place.setLocation(Location.of(24, 14));
        place.setOrientation(Direction.east);
        final UnitPo plower = new UnitPo();
        plower.setId(PLOWER_ID);
        plower.setType(UnitType.COLONIST);
        plower.setName(org.akropia.model.UnitNames.initialName(plower.getType(),
                plower.getId()));
        plower.setOwnerId("Dutch");
        plower.setPlaceMap(place);
        plower.setAction(new UnitActionNoActionPo());
        plower.setAvailableMoves(1);
        plower.setTools(100);
        plower.setWorkUpdates(0);
        plower.setMissionary(false);
        data.getModel().getUnits().add(plower);
        // A church lets the pioneer standing in the colony be ordained.
        final var religion = data.getModel().getColonies().get(0)
                .getConstructions();
        religion.removeIf(
                building -> building.getType() == ConstructionType.CHAPEL);
        final ConstructionPo church = new ConstructionPo();
        church.setType(ConstructionType.CHURCH);
        religion.add(church);
        final Model model = make(data);
        final Colony colony = model.getColonyById(0).orElseThrow();
        final UnitFreeColonist pioneer = (UnitFreeColonist) model
                .getUnitById(16);
        pioneer.placeToLocation(colony.getLocation());
        pioneer.setTools(10);
        pioneer.setActionPoints(pioneer.getSpeed());
        model.getUnitById(3).placeToLocation(colony.getLocation());
        ((UnitWithCargo) model.getUnitById(3)).getCargo().getSlotByIndex(4)
                .addGoods(Goods.of(GoodsType.ORE, 7));
        colony.getColonyBuildingQueue().addAtEnd(ConstructionType.STOCKADE);
        colony.getColonyBuildingQueue().addAtEnd(ConstructionType.WAREHOUSE);
        if (!beforePreparation)
            return model;
        data.setModel(model.save());
        data.getModel().getGameManager().setCurrentPlayer("Dutch's King");
        return make(data);
    }

    private Model make(final GameModelPo data) {
        return Model.make(data.getModel(),
                List.of(GameOverEvaluator.GAMEOVER_CONDITION_CALENDAR));
    }

    private Runnable command(final String name, final Model model) {
        final Player player = model.getPlayerByName("Dutch");
        final Colony colony = model.getColonyById(0).orElseThrow();
        final ColonyBuildingQueue queue = colony.getColonyBuildingQueue();
        final Unit unit = model.getUnitById(16);
        final Cargo cargo = ((UnitWithCargo) model.getUnitById(3)).getCargo();
        final CargoSlot target = cargo.getSlotByIndex(0);
        final CargoSlot source = cargo.getSlotByIndex(4);
        final Goods grain = Goods.of(GoodsType.GRAIN, 1);
        final Goods ore = Goods.of(GoodsType.ORE, 1);
        switch (name) {
        case "buy":
            return () -> player.buyGoods(grain);
        case "sell":
            return () -> player.sellGoods(grain);
        case "rename":
            return () -> model.renameColony(player, colony, "Prepared colony");
        case "independence":
            return player::declareIndependence;
        case "queue-building":
            return () -> queue.addAtEnd(ConstructionType.STABLES);
        case "queue-unit":
            return () -> queue.addAtEnd(UnitType.WAGON);
        case "queue-remove":
            return () -> queue.removeItem(queue.getBuildingQueue().get(0));
        case "queue-before":
            return () -> queue.moveItemBefore(queue.getBuildingQueue().get(1),
                    queue.getBuildingQueue().get(0));
        case "queue-end":
            return () -> queue
                    .moveItemAtTheEnd(queue.getBuildingQueue().get(0));
        case "cargo-buy":
            return () -> target.buyAndStoreFromEuropePort(grain);
        case "cargo-sell":
            return () -> model.sellGoods(source, ore);
        case "cargo-transfer":
            return () -> target.storeFromCargoSlot(ore, source);
        case "warehouse-load":
            return () -> target.storeFromColonyWarehouse(grain, colony);
        case "warehouse-unload":
            return () -> colony.getWarehouse().moveToWarehouse(ore, source);
        case "field":
            return () -> unit.placeToColonyField(
                    colony.getColonyFieldInDirection(Direction.north),
                    GoodsType.GRAIN);
        case "indoor":
            return () -> unit.placeToColonyStructureSlot(
                    colony.getConstructionByType(ConstructionType.TOWN_HALL)
                            .getFirstEmptySlot().orElseThrow());
        case "job-choice":
            return colony.getJobChoices(unit).stream().filter(
                    choice -> choice.getKind() == ColonyJobChoice.Kind.INDOOR
                            && choice.getGoodsType() == GoodsType.TOOLS)
                    .findFirst().orElseThrow()::execute;
        case "outside":
            return () -> model.getUnitById(0).placeToMap(colony.getLocation());
        case "crop":
            return () -> colony.getColonyFieldInDirection(Direction.west)
                    .setProducedGoodsType(GoodsType.GRAIN);
        case "action":
            return () -> model.getUnitById(PLOWER_ID)
                    .setActionType(UnitActionType.plowField);
        case "move":
            return () -> model.moveUnit(unit,
                    Path.of(List.of(Location.of(24, 14))));
        case "move-as-far":
            return () -> model.moveUnitAsFarAsPossible(unit,
                    Path.of(List.of(Location.of(24, 14))));
        case "ordain":
            return () -> model.ordainMissionary(unit);
        default:
            throw new IllegalArgumentException(name);
        }
    }

    /**
     * Inspect callback state without asking the model to create a playable
     * save.
     */
    private JsonElement inspect(final Model model) {
        return new Gson()
                .toJsonTree(
                        Map.of("players", model.getPlayers().stream()
                                .map(Player::save).collect(Collectors.toList()),
                                "units",
                                model.getAllUnits().stream().map(Unit::save)
                                        .collect(Collectors.toList()),
                                "colonies",
                                model.getColonies().stream().map(Colony::save)
                                        .collect(Collectors.toList()),
                                "calendar", model.getCalendar().save()));
    }

    @ParameterizedTest
    @MethodSource("commands")
    void otherwiseLegalCommandsRejectThroughoutPreparationWithoutMutation(
            final String name) {
        final Model ready = fixture(false);
        assertDoesNotThrow(command(name, ready)::run,
                "The action must be legal at a completed boundary");
        final Model model = fixture(true);
        final AtomicInteger observed = new AtomicInteger();
        model.addListener(new ModelListenerAdapter() {
            @Override
            public void onNewUnitWasBorn(final NewUnitWasBornEvent event) {
                observed.incrementAndGet();
                final JsonElement before = inspect(model);
                assertThrows(IllegalStateException.class,
                        command(name, model)::run);
                assertEquals(before, inspect(model));
                throw new IllegalStateException(
                        "Injected failure after command rejection");
            }
        });
        assertEquals("Injected failure after command rejection",
                assertThrows(IllegalStateException.class, model::endTurn)
                        .getMessage());
        assertEquals(1, observed.get());
        assertFalse(model.isGameRunning());
        final JsonElement failed = inspect(model);
        assertThrows(IllegalStateException.class, command(name, model)::run);
        assertEquals(failed, inspect(model));
    }
}
