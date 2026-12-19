package org.akropia.gui.screen.game.components;

import static org.akropia.gui.preferences.ContextualHelpMode.*;
import static org.akropia.gui.screen.game.components.MapAdvice.Kind.*;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.Optional;
import java.util.function.Predicate;

import org.akropia.gui.screen.colonizopedia.ColonizopediaTopic;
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
    void sailingChangesToLandingOnlyWhenLandIsKnown() {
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
        assertEquals(Optional.of(LAND), pick(start(position), topic -> true));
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
        account.setOwls(
                game.getModel().getPlayerByName("Dutch").getCongressTarget());
        var ready = start(position);
        assertTrue(pick(ready, topic -> false).isEmpty());
        assertEquals(Optional.of(DISCOVERY), pick(ready, knowledge));
        var player = ready.getModel().getPlayerByName("Dutch");
        player.acquireKnowledge(player.getFounderOffers().getFirst());
        assertTrue(pick(ready, knowledge).isEmpty());
    }
}
