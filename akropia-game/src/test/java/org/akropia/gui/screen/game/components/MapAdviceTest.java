package org.akropia.gui.screen.game.components;

import static org.akropia.gui.preferences.ContextualHelpMode.*;
import static org.akropia.gui.screen.game.components.MapAdvice.Kind.*;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.Optional;
import java.util.function.Predicate;

import org.akropia.gui.screen.colonizopedia.ColonizopediaTopic;
import org.akropia.model.AbstractUnit;
import org.akropia.model.Location;
import org.akropia.model.TerrainType;
import org.akropia.model.game.GameModel;
import org.akropia.model.game.GameModelDao;
import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.game.po.GameModelPoDao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.google.common.eventbus.EventBus;
import com.google.inject.Guice;

class MapAdviceTest {
    private static final String ORIGINAL = "/maps/original-world.akropia";
    private static final String DEVELOPED = "/maps/fixture-developed-world.akropia";
    private final GameModelPoDao files = new GameModelPoDao();
    private final GameModelDao games = Guice.createInjector()
            .getInstance(GameModelDao.class);
    @TempDir
    Path temp;

    private GameModel start(GameModelPo position) {
        var file = temp.resolve("advice.akropia").toFile();
        files.saveScenarioToFile(file.getPath(), position);
        var game = games.loadScenarioFromFile(file, new EventBus());
        game.startGame();
        return game;
    }

    private Optional<MapAdvice.Kind> pick(GameModel game,
            Predicate<ColonizopediaTopic> visible) {
        return MapAdvice.select(game, game.getModel().getPlayerByName("Dutch"),
                visible, ALL).map(MapAdvice::kind);
    }

    @Test
    void sightingLandDoesNotMeanPassengersCanAlreadyLand() {
        var position = files.loadFromClassPath(ORIGINAL);
        var game = start(position);
        var player = game.getModel().getPlayerByName("Dutch");
        assertEquals(Optional.of(SAIL), pick(game, topic -> true));
        assertTrue(MapAdvice.select(game, player, topic -> true, PROBLEMS_ONLY)
                .isEmpty());
        assertTrue(
                MapAdvice.select(game, player, topic -> true, OFF).isEmpty());
        SAIL.dismiss(game);
        assertTrue(pick(game, topic -> true).isEmpty());
        var map = position.getModel().getMap();
        position.getModel().getGameManager().getPlayers().getFirst()
                .getVisible().setVisibility(map.getTerrainMap().keySet(),
                        map.getMaxX(), map.getMaxY());
        assertEquals(Optional.of(COAST), pick(start(position), topic -> true));
    }

    @Test
    void introductoryAdviceExpiresAndCompletedBuildingDoesNotRepeat() {
        var game = start(files.loadFromClassPath(DEVELOPED));
        Predicate<ColonizopediaTopic> topics = topic -> topic == ColonizopediaTopic.COLONIES
                || topic == ColonizopediaTopic.PRODUCTION
                || topic == ColonizopediaTopic.BUILDINGS;
        FOOD.dismiss(game);
        assertTrue(pick(game, topics).isEmpty());
        MapAdvice.founded(game);
        assertEquals(Optional.of(COLONY), pick(game, topics));
        MapAdvice.nextTurn(game);
        assertEquals(Optional.of(WORK), pick(game, topics));
        MapAdvice.nextTurn(game);
        assertTrue(pick(game, topics).isEmpty());
        MapAdvice.built(game);
        assertEquals(Optional.of(BUILDING), pick(game, topics));
        MapAdvice.turnEnded(game);
        MapAdvice.built(game);
        assertTrue(pick(game, topics).isEmpty());
        assertEquals(Optional.of(ROUTES),
                pick(game, topic -> topic == ColonizopediaTopic.TRADE));
    }

    @Test
    void onlyAnAffordableOfferLeadsToKnowledgeAndHiddenTopicsStayHidden() {
        var position = files.loadFromClassPath(DEVELOPED);
        var account = position.getModel().getGameManager().getPlayers()
                .getFirst().getCongress();
        account.setOwls(1);
        var game = start(position);
        Predicate<ColonizopediaTopic> knowledge = topic -> topic == ColonizopediaTopic.KNOWLEDGE;
        assertEquals(Optional.of(OWLS), pick(game, knowledge));
        assertEquals(Optional.of(OWLS), conversation(game, knowledge));
        account.setOwls(
                game.getModel().getPlayerByName("Dutch").getCongressTarget());
        var ready = start(position);
        assertTrue(pick(ready, topic -> false).isEmpty());
        assertEquals(Optional.of(DISCOVERY), pick(ready, knowledge));
        assertEquals(Optional.of(DISCOVERY), conversation(ready, knowledge));
        GuideMilestone.heard(ready, DISCOVERY);
        assertTrue(conversation(ready, knowledge).isEmpty());
        assertFalse(GuideMilestone.isNew(ready, OWLS));
        var player = ready.getModel().getPlayerByName("Dutch");
        player.acquireKnowledge(player.getFounderOffers().getFirst());
        assertTrue(pick(ready, knowledge).isEmpty());
    }

    private Optional<MapAdvice.Kind> conversation(GameModel game,
            Predicate<ColonizopediaTopic> visible) {
        return MapAdvice
                .guide(game, game.getModel().getPlayerByName("Dutch"), visible)
                .map(MapAdvice::kind);
    }

    @Test
    void conversationsRespectPassengerMovementFoundingAndTheVisibleChapter() {
        var position = files.loadFromClassPath(ORIGINAL);
        var map = position.getModel().getMap();
        // The unstarted reference map gives France the first turn.
        var manager = position.getModel().getGameManager();
        manager.setGameStarted(true);
        manager.setCurrentPlayer("Dutch");
        var coast = Location.of(44, 15);
        var terrain = map.getTerrainMap();
        terrain.put(coast, TerrainType.GRASSLAND);
        map.setTerrainType(terrain);
        position.getModel().getGameManager().getPlayers().getFirst()
                .getVisible()
                .setVisibility(terrain.keySet(), map.getMaxX(), map.getMaxY());
        var game = start(position);
        var player = game.getModel().getPlayerByName("Dutch");
        player.getAllUnits().stream().filter(unit -> unit.isAtCargoSlot())
                .forEach(unit -> ((AbstractUnit) unit).setActionPoints(0));
        assertEquals(Optional.of(COAST), conversation(game, topic -> true));
        assertSame(player, game.getModel().getCurrentPlayer());
        var passenger = (AbstractUnit) game.getModel().getUnitById(0);
        passenger.setActionPoints(1);
        assertTrue(passenger.canUnitDisembarkAt(coast));
        var ship = (AbstractUnit) passenger.getPlaceCargoSlot().getOwnerUnit();
        ship.setActionPoints(0);
        assertEquals(Optional.of(COAST), conversation(game, topic -> true));
        ship.setActionPoints(1);
        assertTrue(
                conversation(game, topic -> topic != ColonizopediaTopic.CARGO)
                        .isEmpty());
        assertEquals(Optional.of(LAND), conversation(game, topic -> true));
        GuideMilestone.heard(game, LAND);
        assertTrue(conversation(game, topic -> true).isEmpty());
        assertEquals(Optional.of(LAND), pick(game, topic -> true));
        passenger.setActionPoints(0);
        assertTrue(conversation(game, topic -> true).isEmpty());
        passenger.setActionPoints(1);
        passenger.disembarkToLocation(coast);
        assertFalse(game.getModel().canUnitBuildColony(passenger));
        assertEquals(Optional.of(SITE), conversation(game, topic -> true));
        passenger.setActionPoints(1);
        assertTrue(game.getModel().canUnitBuildColony(passenger));
        assertEquals(Optional.of(FOUND), conversation(game, topic -> true));
        GuideMilestone.heard(game, FOUND);
        assertTrue(conversation(game, topic -> true).isEmpty());
    }

    @Test
    void dialogueDoesNotDismissTheCardOrQueueOrdinaryTips() {
        var game = start(files.loadFromClassPath(DEVELOPED));
        Predicate<ColonizopediaTopic> topics = topic -> topic == ColonizopediaTopic.COLONIES
                || topic == ColonizopediaTopic.PRODUCTION
                || topic == ColonizopediaTopic.BUILDINGS;
        FOOD.dismiss(game);
        MapAdvice.founded(game);
        assertEquals(Optional.of(COLONY), conversation(game, topics));
        GuideMilestone.heard(game, COLONY);
        assertTrue(conversation(game, topics).isEmpty());
        assertEquals(Optional.of(COLONY), pick(game, topics));
        MapAdvice.nextTurn(game);
        assertEquals(Optional.of(WORK), pick(game, topics));
        assertTrue(conversation(game, topics).isEmpty());
        MapAdvice.built(game);
        assertEquals(Optional.of(BUILDING), conversation(game, topics));
        GuideMilestone.heard(game, BUILDING);
        MapAdvice.built(game);
        assertTrue(conversation(game, topics).isEmpty());
        assertEquals(Optional.of(ROUTES),
                conversation(game, topic -> topic == ColonizopediaTopic.TRADE));
        GuideMilestone.heard(game, ROUTES);
        assertTrue(
                conversation(game, topic -> topic == ColonizopediaTopic.TRADE)
                        .isEmpty());
    }
}
