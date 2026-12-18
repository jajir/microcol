package org.akropia.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.akropia.model.game.GameModel;
import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.store.CongressPo;
import org.akropia.model.store.ModelPo;
import org.akropia.model.store.PlaceMapPo;
import org.akropia.model.store.PlayerPo;
import org.akropia.model.store.UnitPo;
import org.akropia.model.turnevent.TurnEventFounderArrived;
import org.akropia.model.event.RoundStartedEvent;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/** National Congress accounting and knowledge-tree boundaries. */
class CongressTest {

    private CongressPo active(final int owls, final Founder selected) {
        final CongressPo po = Congress.initial();
        po.setActivated(true);
        po.setOwls(owls);
        if (selected == Founder.JOHN_PAUL_JONES)
            po.setMembers(List.of(Founder.HERNANDO_DE_SOTO,
                    Founder.FERDINAND_MAGELLAN));
        po.setSelected(selected);
        po.setGeneration(1);
        return po;
    }

    private GameModelPo fixture(final int owls, final Founder selected) {
        final GameModelPo data = new GameModelPoDao()
                .loadFromClassPath("/maps/fixture-developed-world.akropia");
        for (final PlayerPo player : data.getModel().getGameManager()
                .getPlayers()) {
            if (player.getWhosKingThisPlayerIs() == null) {
                player.setCongress(player.getName().equals("Dutch")
                        ? active(owls, selected)
                        : Congress.initial());
            }
        }
        return data;
    }

    private Model model(final int owls, final Founder selected) {
        return Model.make(fixture(owls, selected).getModel(),
                GameModel.gameOverEvaluators());
    }

    private int oneUpdateOwlProduction() {
        final Model preview = model(0, null);
        final Player owner = preview.getCurrentPlayer();
        return owner.getColonies().stream()
                .mapToInt(colony -> Math.max(0, colony.getGoodsStats()
                        .getStatsByType(GoodsType.OWLS).getRowProduction()))
                .sum();
    }

    private JsonObject savedWithUnitsOrderedById(final Model model) {
        final JsonObject saved = new Gson().toJsonTree(model.save())
                .getAsJsonObject();
        final List<JsonElement> units = new ArrayList<>();
        saved.getAsJsonArray("units").forEach(units::add);
        units.sort(Comparator.comparingInt(
                unit -> unit.getAsJsonObject().get("id").getAsInt()));
        final JsonArray ordered = new JsonArray();
        units.forEach(ordered::add);
        saved.add("units", ordered);
        return saved;
    }

    private Map<Location, TerrainType> isolateSavedVoyageOrigin(
            final GameModelPo data) {
        final Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        final Map<Location, TerrainType> original = new java.util.HashMap<>(
                terrain);
        final Location origin = data.getModel().getUnits().stream()
                .filter(unit -> unit.getPlaceHighSeas() != null).findFirst()
                .orElseThrow().getDepartureLocation();
        terrain.replaceAll((location, type) -> type == TerrainType.HIGH_SEA
                ? TerrainType.OCEAN
                : type);
        terrain.put(origin, TerrainType.HIGH_SEA);
        origin.getNeighbors().stream()
                .filter(at -> at.getX() >= 1
                        && at.getX() <= data.getModel().getMap().getMaxX()
                        && at.getY() >= 1
                        && at.getY() <= data.getModel().getMap().getMaxY())
                .forEach(at -> terrain.put(at, TerrainType.GRASSLAND));
        data.getModel().getMap().setTerrainType(terrain);
        return original;
    }

    @Test
    void knowledgePurchaseIsImmediateAndPreservesExcessOwls() {
        final GameModelPo data = fixture(325, null);
        RealFounderJoin.congressOf(data, "Dutch").setMembers(
                List.of(Founder.HERNANDO_DE_SOTO, Founder.FERDINAND_MAGELLAN));
        final Model world = Model.make(data.getModel(),
                GameModel.gameOverEvaluators());
        final Player owner = world.getCurrentPlayer();
        final FounderOffer offer = owner.getFounderOffers().stream()
                .filter(item -> item.getFounder() == Founder.JOHN_PAUL_JONES)
                .findFirst().orElseThrow();
        final long ships = world.getAllUnits().stream()
                .filter(unit -> unit.getOwner() == owner
                        && unit.getType() == UnitType.FRIGATE)
                .count();
        owner.acquireKnowledge(offer);
        assertEquals(25, owner.getCongressOwls());
        assertEquals(400, owner.getCongressTarget());
        assertTrue(
                owner.getCongressMembers().contains(Founder.JOHN_PAUL_JONES));
        assertTrue(owner.getSelectedFounder().isEmpty());
        assertEquals(ships + 1,
                world.getAllUnits().stream()
                        .filter(unit -> unit.getOwner() == owner
                                && unit.getType() == UnitType.FRIGATE)
                        .count());
        final String after = new Gson().toJson(world.save());
        assertFalse(owner.canAcquireKnowledge(offer));
        assertThrows(IllegalStateException.class,
                () -> owner.acquireKnowledge(offer));
        assertEquals(after, new Gson().toJson(world.save()));
        final Model restored = Model.make(world.save(),
                GameModel.gameOverEvaluators());
        assertEquals(owner.getCongressMembers(),
                restored.getCurrentPlayer().getCongressMembers());
        assertEquals(25, restored.getCurrentPlayer().getCongressOwls());
    }

    @Test
    void unaffordableAndForeignKnowledgeOffersDoNotMutateAnything() {
        final Model world = model(99, null);
        final Player owner = world.getCurrentPlayer();
        final FounderOffer own = owner.getFounderOffers().get(0);
        final FounderOffer foreign = model(200, null).getCurrentPlayer()
                .getFounderOffers().get(0);
        final String before = new Gson().toJson(world.save());
        for (final FounderOffer offer : List.of(own, foreign)) {
            assertFalse(owner.canAcquireKnowledge(offer));
            assertThrows(IllegalStateException.class,
                    () -> owner.acquireKnowledge(offer));
            assertEquals(before, new Gson().toJson(world.save()));
        }
        assertFalse(owner.canAcquireKnowledge(null));
        assertThrows(IllegalStateException.class,
                () -> owner.acquireKnowledge(null));
        assertEquals(before, new Gson().toJson(world.save()));
    }

    @Test
    void catalogueHasFiveDistinctMembersPerCategory() {
        assertEquals(25, Founder.values().length);
        for (final Founder.Category category : Founder.Category.values()) {
            assertEquals(5,
                    Arrays.stream(Founder.values()).filter(
                            founder -> founder.getCategory() == category)
                            .count());
        }
    }

    @Test
    void firstColonyUnlocksSixStableBranches() {
        final Congress congress = new Congress(Congress.initial(),
                Difficulty.CONQUISTADOR);
        assertTrue(congress.offers(null).isEmpty());
        congress.activate();
        final List<Founder> first = congress.offers(null).stream()
                .map(FounderOffer::getFounder)
                .collect(java.util.stream.Collectors.toList());
        assertEquals(
                List.of(Founder.HERNANDO_DE_SOTO, Founder.PAUL_REVERE,
                        Founder.HENRY_HUDSON, Founder.PETER_STUYVESANT,
                        Founder.BENJAMIN_FRANKLIN, Founder.WILLIAM_PENN),
                first);
        assertEquals(first,
                congress.offers(null).stream().map(FounderOffer::getFounder)
                        .collect(java.util.stream.Collectors.toList()));
        congress.activate();
        assertEquals(first,
                new Congress(congress.save(), Difficulty.CONQUISTADOR)
                        .offers(null).stream().map(FounderOffer::getFounder)
                        .toList());
    }

    @ParameterizedTest
    @CsvSource({ "DISCOVERER,75", "EXPLORER,90", "CONQUISTADOR,100",
            "GOVERNOR,115", "VICEROY,130" })
    void firstObjectiveUsesDifficultyFactor(final Difficulty difficulty,
            final int expected) {
        final Congress congress = new Congress(active(0, null), difficulty);
        assertEquals(expected, congress.target(difficulty));
    }

    @Test
    void selectionIsFrozenBoundAndReadOnly() {
        final Model model = model(20, null);
        final Player dutch = model.getCurrentPlayer();
        final String before = new Gson().toJson(model.save());
        final List<FounderOffer> offers = dutch.getFounderOffers();
        assertEquals(6, offers.size());
        assertEquals(new HashSet<>(Arrays.asList(Founder.Category.values())),
                offers.stream().map(offer -> offer.getFounder().getCategory())
                        .collect(java.util.stream.Collectors.toSet()));
        assertEquals(before, new Gson().toJson(model.save()));
        final FounderOffer choice = offers.stream()
                .filter(offer -> offer.getFounder() == Founder.HENRY_HUDSON)
                .findFirst().orElseThrow();
        assertTrue(dutch.canChooseFounder(choice));
        dutch.chooseFounder(choice);
        assertEquals(Founder.HENRY_HUDSON,
                dutch.getSelectedFounder().orElseThrow());
        assertTrue(dutch.getFounderOffers().isEmpty());
        final String selected = new Gson().toJson(model.save());
        assertThrows(IllegalStateException.class,
                () -> dutch.chooseFounder(choice));
        assertEquals(selected, new Gson().toJson(model.save()));
        final Model other = model(20, null);
        assertFalse(other.getCurrentPlayer().canChooseFounder(choice));
        assertThrows(IllegalStateException.class,
                () -> other.getCurrentPlayer().chooseFounder(choice));
    }

    @Test
    void turnPreparationRejectsChoosingWithoutChangingOffer() {
        final Model model = model(20, null);
        final Player owner = model.getCurrentPlayer();
        final FounderOffer offer = owner.getFounderOffers().get(0);
        final String before = new Gson().toJson(model.save());
        final boolean[] checked = { false };
        model.addListener(new ModelListenerAdapter() {
            @Override
            public void onRoundStarted(final RoundStartedEvent event) {
                assertFalse(owner.canChooseFounder(offer));
                assertThrows(TurnPreparationException.class,
                        () -> owner.chooseFounder(offer));
                checked[0] = true;
            }
        });
        model.startGame();
        assertTrue(checked[0]);
        assertEquals(before, new Gson().toJson(model.save()));
    }

    @Test
    void ordinaryOwlProductionJoinsJonesOnceAndPreservesLocalOwls() {
        final int produced = oneUpdateOwlProduction();
        final Model model = model(300 - produced, Founder.JOHN_PAUL_JONES);
        final Player owner = model.getCurrentPlayer();
        final Colony colony = model.getColonyByName("Delft").orElseThrow();
        final int localBefore = colony.getWarehouse().getGoods(GoodsType.OWLS)
                .getAmount();
        final long shipsBefore = model.getAllUnits().stream()
                .filter(unit -> unit.getOwner() == owner
                        && unit.getType() == UnitType.FRIGATE)
                .count();
        owner.startTurn();
        assertEquals(0, owner.getCongressOwls());
        assertEquals(List.of(Founder.HERNANDO_DE_SOTO,
                Founder.FERDINAND_MAGELLAN, Founder.JOHN_PAUL_JONES),
                owner.getCongressMembers());
        assertEquals(400, owner.getCongressTarget());
        assertEquals(localBefore + 1,
                colony.getWarehouse().getGoods(GoodsType.OWLS).getAmount());
        assertEquals(shipsBefore + 1,
                model.getAllUnits().stream()
                        .filter(unit -> unit.getOwner() == owner
                                && unit.getType() == UnitType.FRIGATE
                                && unit.isAtEuropePort())
                        .count());
        assertFalse(owner.isJonesDeliveryPending());
        assertEquals(1,
                model.getTurnEventStore().getForPlayer(owner).stream().filter(
                        event -> event instanceof TurnEventFounderArrived)
                        .count());
        final JsonObject completed = savedWithUnitsOrderedById(model);
        final Model restored = Model.make(model.save(),
                GameModel.gameOverEvaluators());
        restored.startGame();
        assertEquals(completed, savedWithUnitsOrderedById(restored));
    }

    @Test
    void surplusIsCarriedToNextObjectiveAndOnlyOneJoins() {
        final int produced = oneUpdateOwlProduction();
        final Model model = model(320 - produced, Founder.JOHN_PAUL_JONES);
        final Player owner = model.getCurrentPlayer();
        owner.startTurn();
        assertEquals(20, owner.getCongressOwls());
        assertEquals(400, owner.getCongressTarget());
        assertEquals(3, owner.getCongressMembers().size());
    }

    @Test
    void exactNinetyNinePlusOneAndOneHundredTwentyCarry() {
        final Congress first = new Congress(
                active(299, Founder.JOHN_PAUL_JONES), Difficulty.CONQUISTADOR);
        first.credit(1);
        assertTrue(first.canJoin(Difficulty.CONQUISTADOR));
        assertEquals(Founder.JOHN_PAUL_JONES,
                first.join(Difficulty.CONQUISTADOR));
        assertEquals(0, first.owls());

        final Congress surplus = new Congress(
                active(320, Founder.JOHN_PAUL_JONES), Difficulty.CONQUISTADOR);
        assertEquals(Founder.JOHN_PAUL_JONES,
                surplus.join(Difficulty.CONQUISTADOR));
        assertEquals(20, surplus.owls());
        assertEquals(400, surplus.target(Difficulty.CONQUISTADOR));
    }

    @Test
    void malformedStateAndFinalDiscovery() {
        final CongressPo malformed = active(0, null);
        malformed.setMembers(List.of(Founder.JOHN_PAUL_JONES));
        assertThrows(IllegalArgumentException.class,
                () -> new Congress(malformed, Difficulty.CONQUISTADOR));
        malformed.setMembers(List.of());
        malformed.setSelected(Founder.FERDINAND_MAGELLAN);
        assertThrows(IllegalArgumentException.class,
                () -> new Congress(malformed, Difficulty.CONQUISTADOR));

        final CongressPo last = active(2500, Founder.FRANCISCO_DE_CORONADO);
        final List<Founder> members = new ArrayList<>(
                Arrays.asList(Founder.values()));
        members.remove(Founder.FRANCISCO_DE_CORONADO);
        last.setMembers(members);
        last.setGeneration(25);
        final Congress congress = new Congress(last, Difficulty.CONQUISTADOR);
        assertEquals(2500, congress.target(Difficulty.CONQUISTADOR));
        assertEquals(Founder.FRANCISCO_DE_CORONADO,
                congress.join(Difficulty.CONQUISTADOR));
        assertEquals(25, congress.members().size());
        assertEquals(0, congress.target(Difficulty.CONQUISTADOR));
        assertTrue(congress.offers(null).isEmpty());
    }

    @Test
    void independentJonesWithoutReachablePortKeepsOnePendingDelivery() {
        final GameModelPo data = fixture(300, Founder.JOHN_PAUL_JONES);
        final PlayerPo dutch = data.getModel().getGameManager().getPlayers()
                .stream().filter(player -> player.getName().equals("Dutch"))
                .findFirst().orElseThrow();
        RebellionFixtures.declare(data.getModel(), dutch);
        isolateSavedVoyageOrigin(data);
        final Model model = Model.make(data.getModel(),
                GameModel.gameOverEvaluators());
        final Player owner = model.getPlayerStore().getPlayerByName("Dutch");
        assertFalse(owner.getColonies().isEmpty());
        owner.startTurn();
        assertEquals(List.of(Founder.HERNANDO_DE_SOTO,
                Founder.FERDINAND_MAGELLAN, Founder.JOHN_PAUL_JONES),
                owner.getCongressMembers());
        assertTrue(owner.isJonesDeliveryPending());
        assertEquals(0,
                model.getAllUnits().stream()
                        .filter(unit -> unit.getOwner() == owner
                                && unit.getType() == UnitType.FRIGATE)
                        .count());
        final String saved = new Gson().toJson(model.save());
        final Model restored = Model.make(model.save(),
                GameModel.gameOverEvaluators());
        restored.startGame();
        assertEquals(saved, new Gson().toJson(restored.save()));
        assertTrue(restored.getPlayerStore().getPlayerByName("Dutch")
                .isJonesDeliveryPending());
    }

    @Test
    void foundingFirstColonyOpensSixBranchesImmediately() {
        final GameModelPo data = new GameModelPoDao()
                .loadFromClassPath("/maps/free-play-rival-expedition.akropia");
        data.getModel().getGameManager().setGameStarted(true);
        data.getModel().getGameManager().setCurrentPlayer("France");
        data.getModel().getGameManager().getPlayers().stream()
                .filter(player -> player.getWhosKingThisPlayerIs() == null)
                .forEach(player -> player.setCongress(Congress.initial()));
        final Location site = Location.of(26, 15);
        final Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        site.getNeighbors().stream()
                .filter(at -> at.getX() >= 1 && at.getX() <= 50
                        && at.getY() >= 1 && at.getY() <= 30)
                .forEach(at -> terrain.put(at, TerrainType.GRASSLAND));
        terrain.put(site, TerrainType.GRASSLAND);
        data.getModel().getMap().setTerrainType(terrain);
        data.getModel().getMap().setTrees(java.util.Collections.emptySet());
        final UnitPo founderPo = data.getModel().getUnits().stream()
                .filter(unit -> unit.getId() == 4).findFirst().orElseThrow();
        founderPo.setPlaceCargoSlot(null);
        final PlaceMapPo place = new PlaceMapPo();
        place.setLocation(site);
        place.setOrientation(Direction.west);
        founderPo.setPlaceMap(place);
        founderPo.setAvailableMoves(1);
        data.getModel().getUnits().stream().filter(unit -> unit.getId() == 5)
                .findFirst().orElseThrow().getCargo().getSlots().get(0)
                .setUnitId(null);
        final Model model = Model.make(data.getModel(),
                GameModel.gameOverEvaluators());
        final Player france = model.getPlayerStore().getPlayerByName("France");
        assertTrue(france.getFounderOffers().isEmpty());
        model.buildColony(france, model.getUnitById(4), "Quebec");
        assertEquals(6, france.getFounderOffers().size());
        final List<Founder> offers = france.getFounderOffers().stream()
                .map(FounderOffer::getFounder)
                .collect(java.util.stream.Collectors.toList());
        assertEquals(offers,
                france.getFounderOffers().stream().map(FounderOffer::getFounder)
                        .collect(java.util.stream.Collectors.toList()));
        final Model restored = Model.make(model.save(),
                GameModel.gameOverEvaluators());
        assertEquals(offers, restored.getPlayerStore().getPlayerByName("France")
                .getFounderOffers().stream().map(FounderOffer::getFounder)
                .collect(java.util.stream.Collectors.toList()));
    }

    @Test
    void pendingJonesDeliversOnceWhenSeaRouteReturns() {
        final GameModelPo data = fixture(300, Founder.JOHN_PAUL_JONES);
        final PlayerPo dutch = data.getModel().getGameManager().getPlayers()
                .stream().filter(player -> player.getName().equals("Dutch"))
                .findFirst().orElseThrow();
        RebellionFixtures.declare(data.getModel(), dutch);
        final Map<Location, TerrainType> original = isolateSavedVoyageOrigin(
                data);
        final Model blocked = Model.make(data.getModel(),
                GameModel.gameOverEvaluators());
        final Player owner = blocked.getCurrentPlayer();
        owner.startTurn();
        assertTrue(owner.isJonesDeliveryPending());
        assertEquals(3, owner.getCongressMembers().size());
        final ModelPo repairedPo = blocked.save();
        repairedPo.getMap().setTerrainType(original);
        final Model repaired = Model.make(repairedPo,
                GameModel.gameOverEvaluators());
        final Player repairedOwner = repaired.getCurrentPlayer();
        repairedOwner.startTurn();
        assertFalse(repairedOwner.isJonesDeliveryPending());
        final List<Unit> frigates = repaired.getAllUnits().stream()
                .filter(unit -> unit.getOwner() == repairedOwner
                        && unit.getType() == UnitType.FRIGATE)
                .collect(java.util.stream.Collectors.toList());
        assertEquals(1, frigates.size());
        assertEquals(
                repairedOwner.getColonies().stream()
                        .filter(colony -> repaired.isOwnedCoastalPort(
                                repairedOwner, colony.getLocation()))
                        .mapToInt(Colony::getId).min().orElseThrow(),
                repaired.getColonyAt(frigates.get(0).getLocation())
                        .orElseThrow().getId());
        repairedOwner.startTurn();
        assertEquals(1,
                repaired.getAllUnits().stream()
                        .filter(unit -> unit.getOwner() == repairedOwner
                                && unit.getType() == UnitType.FRIGATE)
                        .count());
    }

    @Test
    void everyBranchCanBeCompletedWithoutRerollOrSkippedPrerequisites() {
        Model world = model(32500, null);
        Player owner = world.getCurrentPlayer();
        for (Founder f : Founder.values()) {
            final FounderOffer offer = owner.getFounderOffers().stream()
                    .filter(o -> o.getFounder() == f).findFirst().orElseThrow();
            int cost = owner.getCongressTarget();
            int balance = owner.getCongressOwls();
            owner.acquireKnowledge(offer);
            assertEquals(balance - cost, owner.getCongressOwls());
            assertTrue(owner.getCongressMembers().contains(f));
            assertFalse(owner.canAcquireKnowledge(offer));
        }
        assertEquals(0, owner.getCongressOwls());
        assertEquals(0, owner.getCongressTarget());
        assertTrue(owner.getFounderOffers().isEmpty());
        assertEquals(List.of(Founder.values()),
                Model.make(world.save(), GameModel.gameOverEvaluators())
                        .getCurrentPlayer().getCongressMembers());
    }

    @Test
    void lockedAndOutdatedOffersCannotBePlannedOrPurchased() {
        Model world = model(1000, null);
        Player owner = world.getCurrentPlayer();
        FounderOffer forged = new FounderOffer(owner, Founder.JOHN_PAUL_JONES,
                1);
        String before = new Gson().toJson(world.save());
        assertFalse(owner.canAcquireKnowledge(forged));
        assertThrows(IllegalStateException.class,
                () -> owner.acquireKnowledge(forged));
        assertThrows(IllegalStateException.class,
                () -> owner.chooseFounder(forged));
        assertEquals(before, new Gson().toJson(world.save()));
        FounderOffer stale = owner.getFounderOffers().get(1);
        owner.acquireKnowledge(owner.getFounderOffers().get(0));
        assertFalse(owner.canAcquireKnowledge(stale));
        assertThrows(IllegalStateException.class,
                () -> owner.acquireKnowledge(stale));
        List<Founder> next = owner.getFounderOffers().stream()
                .map(FounderOffer::getFounder).toList();
        assertTrue(next.containsAll(List.of(Founder.FERDINAND_MAGELLAN,
                Founder.FRANCISCO_DE_CORONADO, stale.getFounder())));
        assertFalse(next.contains(Founder.JOHN_PAUL_JONES));
        assertEquals(next,
                Model.make(world.save(), GameModel.gameOverEvaluators())
                        .getCurrentPlayer().getFounderOffers().stream()
                        .map(FounderOffer::getFounder).toList());
    }
}
