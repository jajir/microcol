package org.akropia.test;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.gui.FileSelectingService;
import org.akropia.gui.screen.game.gamepanel.CursorService;
import org.akropia.mock.CursorServiceNoOpp;
import org.akropia.model.Direction;
import org.akropia.model.Location;
import org.akropia.model.Model;
import org.akropia.model.Player;
import org.akropia.model.TerrainType;
import org.akropia.model.Unit;
import org.akropia.model.UnitType;
import org.akropia.model.game.GameModel;
import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.store.PlaceMapPo;
import org.akropia.model.store.UnitPo;
import org.mockito.Mockito;
import org.akropia.page.ColonizopediaPage;
import org.akropia.page.ColonyScreen;
import org.akropia.page.CongressPage;
import org.akropia.page.FreePlayAuditPage;
import org.akropia.page.FreePlaySetupPage;
import org.akropia.page.GamePage;
import org.akropia.page.RivalColonyPage;
import org.akropia.page.MapAdvicePage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

/** The expedition is selected through the ordinary new-game setup. */
@ExtendWith(ApplicationExtension.class)
public class TC_34_F26_rival_first_colony_test extends AbstractAkropiaTest {
    private static final File FIXTURE = new File(
            "src/test/scenarios/F26-first-colony-boundaries.akropia");

    private static final Location SITE = Location.of(21, 2);

    /** The saved game the Load command opens; one scenario swaps it. */
    private volatile File loadTarget = FIXTURE;

    @Start
    private void start(final Stage stage) throws Exception {
        Files.deleteIfExists(Path.of(System.getProperty("user.home"),
                ".akropia", "autosave.akropia"));
        initialize(stage, getClass(), binder -> {
            binder.bind(CursorService.class)
                    .toInstance(new CursorServiceNoOpp());
            final FileSelectingService selecting = Mockito
                    .mock(FileSelectingService.class);
            Mockito.when(selecting.loadFile(Mockito.any(File.class)))
                    .thenAnswer(invocation -> loadTarget);
            binder.bind(FileSelectingService.class).toInstance(selecting);
        });
    }

    /**
     * Scoped reference: the expedition's own founder founds the colony through
     * the model at the usual site, two ordinary colonists stand beside it and
     * the surrounding land is grassland. No stock is added.
     */
    private static File spareWorkerFixture() throws Exception {
        final GameModelPoDao dao = new GameModelPoDao();
        final GameModelPo data = dao
                .loadFromClassPath("/maps/free-play-rival-expedition.akropia");
        final UnitPo founder = data.getModel().getUnits().stream()
                .filter(unit -> unit.getId() == 4).findFirst().orElseThrow();
        founder.setAvailableMoves(1);
        final List<UnitPo> units = new ArrayList<>(data.getModel().getUnits());
        for (int id = 6; id <= 7; id++) {
            final UnitPo spare = new UnitPo();
            spare.setId(id);
            spare.setType(UnitType.COLONIST);
            spare.setName(org.akropia.model.UnitNames
                    .initialName(spare.getType(), spare.getId()));
            spare.setOwnerId("France");
            spare.setAction(founder.getAction());
            spare.setWorkUpdates(0);
            spare.setMissionary(false);
            final PlaceMapPo place = new PlaceMapPo();
            place.setLocation(SITE);
            place.setOrientation(Direction.west);
            spare.setPlaceMap(place);
            spare.setAvailableMoves(1);
            units.add(spare);
        }
        data.getModel().setUnits(units);
        final Map<Location, TerrainType> terrain = data.getModel().getMap()
                .getTerrainMap();
        final List<Location> land = SITE.getNeighbors().stream().filter(
                at -> terrain.containsKey(at) && terrain.get(at).isLand())
                .collect(Collectors.toList());
        land.forEach(at -> terrain.put(at, TerrainType.GRASSLAND));
        data.getModel().getMap().setTerrainType(terrain);
        // Lumber exists only in forest: the first square stays bare grassland
        // for food and every other one is forested grassland.
        data.getModel().getMap()
                .setTrees(land.stream().skip(1).collect(Collectors.toSet()));

        // France founds with the ordinary model operation, then yields.
        final Model model = Model.make(data.getModel(),
                GameModel.gameOverEvaluators());
        try {
            model.startGame();
            final Player france = model.getPlayerByName("France");
            if (model.getCurrentPlayer() != france) {
                model.getCurrentPlayer().endTurn();
            }
            final Unit settler = model.getUnitById(4);
            settler.placeToLocation(SITE);
            model.buildColony(france, settler,
                    model.suggestColonyName(Set.of()));
            france.endTurn();
            data.setModel(model.save());
        } finally {
            model.stop();
        }
        final Path file = Files.createDirectories(Path.of("target", "fixtures"))
                .resolve("F26-spare-workers.akropia");
        dao.saveToFile(file.toString(), data);
        return file.toFile();
    }

    @Test
    @Tag("local")
    void TC_01_select_expedition_and_continue_before_first_turn()
            throws Exception {
        // Choose the new world through the keyboard-operated map selector.
        final FreePlaySetupPage setup = WelcomePage.of(getContext())
                .openFreePlaySetup();
        setup.selectMap(2);
        setup.verifySetup(2);
        setup.verifySelectedMap(2, "Rival expedition");
        setup.enterName("Anna");
        setup.captureDialog("freePlaySetup", "rival-expedition-setup.png");
        final GamePage game = setup.startWithEnter();
        final RivalColonyPage rival = new RivalColonyPage(getContext());
        rival.waitForHumanRound(0);
        rival.verifyStartingExpeditions("Anna", Location.of(29, 15),
                Location.of(29, 4), 4, 5, false);

        // Continue preserves the actual new fleet, not either settled world.
        game.exitToMenu().verifyMainScreen();
        new FreePlayAuditPage(getContext()).continueGame();
        rival.waitForHumanRound(0);
        rival.verifyStartingExpeditions("Anna", Location.of(29, 15),
                Location.of(29, 4), 4, 5, false);
    }

    @Test
    @Tag("local")
    void TC_02_expedition_selection_survives_czech_language_refresh()
            throws Exception {
        // Select the expedition, cancel setup and change the UI language.
        final FreePlaySetupPage setup = WelcomePage.of(getContext())
                .openFreePlaySetup();
        setup.selectMap(2);
        setup.back().verifyMainScreen();
        final org.akropia.page.SettingPage settings = WelcomePage
                .of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack();

        // Reopening keeps the third choice and starts its real world.
        WelcomePage.of(getContext()).openFreePlaySetup();
        setup.verifySelectedMap(2, "Soupeřova výprava");
        setup.verifySetupLanguage("Začít hru");
        setup.enterName("Jiří");
        setup.captureDialog("freePlaySetup", "rival-expedition-czech.png");
        setup.startWithEnter();
        final RivalColonyPage rival = new RivalColonyPage(getContext());
        rival.waitForHumanRound(0);
        rival.verifyStartingExpeditions("Jiří", Location.of(29, 15),
                Location.of(29, 4), 4, 5, false);
    }

    @Test
    @Tag("local")
    void TC_03_found_at_map_edge_and_continue_with_the_same_resident()
            throws Exception {
        // An ordinary colonist may settle legal land at the map edge.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        game.selectTile(Location.of(1, 15));
        game.getRightPanelUnit(0).selectUnit();
        final org.akropia.page.ColonyNameDialog name = game.foundColony();
        name.enterName("Edge harbour");
        name.confirmWithEnter();
        org.akropia.page.ColonyScreen colony = org.akropia.page.ColonyScreen
                .of(getContext(), "Edge harbour");
        final RivalColonyPage page = new RivalColonyPage(getContext());
        page.verifyFoundedResident(0, 0, "Edge harbour", Location.of(1, 15),
                true);
        colony.captureDialog("colonyName", "founding-map-edge.png");

        // Off-map work is refused; a valid field still accepts the same drag.
        colony.verifyFieldWorker(0, Location.of(1, 14), 4);
        colony.dragFieldWorkerTo(0, org.akropia.model.Direction.west);
        colony.verifyRejectedWorkerDrop("Cannot move worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyFieldWorker(0, Location.of(1, 14), 4);
        // Founding spent the movement: even a valid target must wait for the
        // next turn.
        colony.dragFieldWorkerTo(0, org.akropia.model.Direction.east);
        colony.verifyRejectedWorkerDrop("Cannot move worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyFieldWorker(0, Location.of(1, 14), 4);
        colony.close();
        game.nextTurnAndCloseDialogs();
        colony = game.openColonyAt(Location.of(1, 15), "Edge harbour");
        colony.dragFieldWorkerTo(0, org.akropia.model.Direction.east);
        colony.verifyFieldWorker(0, Location.of(2, 15), 4);

        // Saving and Continue preserve the colony and its original founder.
        colony.close().exitToMenu();
        new FreePlayAuditPage(getContext()).continueGame();
        page.verifyFoundedResident(0, 0, "Edge harbour", Location.of(1, 15),
                true);
    }

    @Test
    @Tag("local")
    void TC_04_mountain_is_unavailable_and_keyboard_explains_rejection()
            throws Exception {
        // The shared rule hides founding on a mountain before any dialog.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        game.selectTile(Location.of(4, 15));
        game.getRightPanelUnit(0).selectUnit();
        game.verifyThatBuildColonyButtonIsHidden();

        // The keyboard command also rejects with a terrain explanation.
        new FreePlayAuditPage(getContext()).press(javafx.scene.input.KeyCode.B);
        game.verifyThatStatusBarContains("outside mountains");
        new RivalColonyPage(getContext()).verifyFoundingRejected(1,
                Location.of(4, 15), 0, 0);
    }

    @Test
    @Tag("local")
    void TC_05_unproductive_land_uses_an_indoor_workplace() throws Exception {
        // Food quality guides the rival, but does not ban a human settlement.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        game.panToTile(Location.of(8, 15));
        game.selectTile(Location.of(8, 15));
        game.getRightPanelUnit(0).selectUnit();
        final org.akropia.page.ColonyNameDialog name = game.foundColony();
        name.enterName("Arctic station");
        name.confirmWithEnter();
        final org.akropia.page.ColonyScreen colony = org.akropia.page.ColonyScreen
                .of(getContext(), "Arctic station");
        new RivalColonyPage(getContext()).verifyFoundedResident(0, 2,
                "Arctic station", Location.of(8, 15), false);
        colony.captureDialog("colonyName", "founding-unproductive-land.png");
    }

    @Test
    @Tag("local")
    void TC_06_rival_explores_lands_and_founds_after_continue_during_travel()
            throws Exception {
        // Start the ordinary expedition world, keeping the human fleet
        // untouched.
        final FreePlaySetupPage setup = WelcomePage.of(getContext())
                .openFreePlaySetup();
        setup.selectMap(2);
        setup.enterName("Anna");
        GamePage game = setup.startWithEnter();
        final RivalColonyPage rival = new RivalColonyPage(getContext());
        rival.waitForHumanRound(0);
        final String humanFleet = rival.captureHumanExpedition();

        // France acts before the first Dutch turn; Continue preserves that
        // journey.
        rival.verifyRivalTravel(0, Location.of(29, 4), true, null);
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        rival.verifyRivalTravel(0, Location.of(29, 4), true, null);
        rival.verifyHumanExpeditionUnchanged(humanFleet, 2108);

        // The rival sails toward a northern shore beyond Dutch sight.
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(1);
        rival.verifyRivalTravel(1, Location.of(23, 4), true, null);

        // Landing spends the founder's point; founding follows next turn.
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(2);
        rival.verifyRivalTravel(2, Location.of(21, 3), false,
                Location.of(21, 2));
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(3);
        rival.verifyRivalColonyViable(3, 0, "Massalia", Location.of(21, 2));
        rival.verifyRivalColonyUndiscovered(Location.of(21, 2));
        game.panToTile(Location.of(21, 2));
        game.captureDialog("nextTurn",
                "rival-first-colony-before-selection.png");
        game.selectTile(Location.of(21, 2));
        game.verifyThatStatusBarContains("This area is still hidden");
        game.captureDialog("nextTurn", "rival-first-colony-map.png");

        // Food sustains that resident; the first-colony objective does not
        // expand again.
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(4);
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(5);
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(6);
        rival.verifyRivalColonyViable(6, 0, "Massalia", Location.of(21, 2));
        rival.verifyRivalColonyUndiscovered(Location.of(21, 2));
        rival.verifyHumanExpeditionUnchanged(humanFleet, 2108);
    }

    @Test
    @Tag("local")
    void TC_08_rival_colony_keeps_producing_food_for_ten_turns_after_founding()
            throws Exception {
        // Start the ordinary expedition and let France found its colony.
        final FreePlaySetupPage setup = WelcomePage.of(getContext())
                .openFreePlaySetup();
        setup.selectMap(2);
        setup.enterName("Anna");
        GamePage game = setup.startWithEnter();
        final RivalColonyPage rival = new RivalColonyPage(getContext());
        rival.waitForHumanRound(0);
        for (int round = 1; round <= 3; round++) {
            game.nextTurnAndCloseDialogs();
            rival.waitForHumanRound(round);
        }
        rival.verifyRivalColonyViable(3, 0, "Massalia", Location.of(21, 2));
        final String humanFleet = rival.captureHumanExpedition();
        final int foodAtFounding = rival.readRivalFood(0);

        // Five turns later the settlement is still fed by its one resident.
        for (int round = 4; round <= 8; round++) {
            game.nextTurnAndCloseDialogs();
            rival.waitForHumanRound(round);
        }
        rival.verifyRivalColonyKeepsProducing(8, 0, Location.of(21, 2),
                foodAtFounding);
        final int foodMidway = rival.readRivalFood(0);

        // Continue while the settlement is active keeps its stock and workers.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        rival.verifyRivalColonyKeepsProducing(8, 0, Location.of(21, 2),
                foodMidway);

        // Five more turns return control each time and keep producing.
        for (int round = 9; round <= 13; round++) {
            game.nextTurnAndCloseDialogs();
            rival.waitForHumanRound(round);
        }
        rival.verifyRivalColonyKeepsProducing(13, 0, Location.of(21, 2),
                foodMidway);
        rival.verifyHumanExpeditionUnchanged(humanFleet, 2108);
    }

    @Test
    @Tag("local")
    void TC_09_spare_workers_make_food_and_lumber_for_ten_turns_after_founding()
            throws Exception {
        // Open the scoped save: France's colony has its founder and two idle
        // colonists.
        loadTarget = spareWorkerFixture();
        final GamePage game0 = WelcomePage.of(getContext()).loadGame();
        final RivalColonyPage rival = new RivalColonyPage(getContext());
        final int start = rival.readRound();
        rival.verifyScopedColonyWithIdleWorkers(0, SITE, 4, 6, 2);
        final String humanFleet = rival.captureHumanExpedition();

        // Each real France turn returns control; its workers feed and cut.
        GamePage game = game0;
        for (int turn = 1; turn <= 5; turn++) {
            game.nextTurnAndCloseDialogs();
            rival.waitForHumanRound(start + turn);
        }
        rival.verifyRivalWorkforceProducing(start + 5, 0, 4, 3, 1, 1);
        final int foodMidway = rival.readRivalFood(0);
        final int lumberMidway = rival.readRivalLumber(0);

        // Continue while the settlement is active keeps workers and stocks.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        rival.verifyRivalWorkforceProducing(start + 5, 0, 4, 3, foodMidway,
                lumberMidway);

        // Five more turns keep growing both stocks, and the human is untouched.
        for (int turn = 6; turn <= 10; turn++) {
            game.nextTurnAndCloseDialogs();
            rival.waitForHumanRound(start + turn);
        }
        rival.verifyRivalWorkforceProducing(start + 10, 0, 4, 3, foodMidway,
                lumberMidway + 1);
        rival.verifyHumanExpeditionUnchanged(humanFleet, 2108);
    }

    @Test
    @Tag("local")
    void TC_07_enclosed_rival_returns_control_without_a_colony()
            throws Exception {
        // The boundary fixture encloses the rival ship with impassable
        // mountains.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final RivalColonyPage rival = new RivalColonyPage(getContext());
        final String humanFleet = rival.captureHumanExpedition();
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(1);
        rival.verifyRivalTravel(1, Location.of(35, 10), true, null);
        rival.verifyHumanExpeditionUnchanged(humanFleet, 2108);

        // A later retry is also bounded and the ordinary next-turn control
        // remains usable.
        game.nextTurnAndCloseDialogs();
        rival.waitForHumanRound(2);
        rival.verifyRivalTravel(2, Location.of(35, 10), true, null);
        rival.verifyHumanExpeditionUnchanged(humanFleet, 2108);
    }

    @Test
    @Tag("local")
    void TC_10_knowledge_and_its_help_follow_the_first_own_colony()
            throws Exception {
        // The expedition has not settled yet. K must leave the map open.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final CongressPage knowledge = new CongressPage(getContext());
        knowledge.verifyKnowledgeOnMap(false);
        knowledge.openWithShortcut();
        knowledge.verifyKnowledgeOnMap(false);

        // Only reports the expedition can use are keyboard destinations.
        final var reports = new org.akropia.page.InGameLayoutPage(getContext());
        reports.open("statistics");
        reports.verifyTabVisible("coloniesTab", false);
        reports.verifyTabVisible("religionTab", false);
        reports.verifyTabVisible("relationsTab", false);
        reports.verifyTabVisible("militaryTab", false);
        reports.open("goldTab");
        reports.selectNextReportWithKeyboard();
        reports.verifySelectedTab("wealthTab");
        reports.closeWithEscape();

        // Neither the index nor a search for a unique artifact exposes it.
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        help.openWithHKey();
        help.verifyTopicTitles("City states and local peoples", "Movement",
                "Cargo and passengers", "Colonies and work",
                "Trade, taxes and boycotts", "Statistics and score", "Terrain",
                "Terrain bonuses", "Units");
        help.verifyKnowledgeTopicVisible(false);
        help.typeSearch("trade routes");
        help.verifyTopicTitles();
        help.typeSearch("antikythera");
        help.verifyTopicTitles();
        help.verifyKnowledgeTopicVisible(false);
        help.closeWithEscape();

        final var advice = new MapAdvicePage(getContext());
        advice.verifyCard("Where can we settle?", false);

        // Canceling the name leaves the feature hidden.
        game.selectTile(Location.of(1, 15));
        game.getRightPanelUnit(0).selectUnit();
        game.foundColony().cancel();
        knowledge.verifyKnowledgeOnMap(false);
        advice.verifyCard("Where can we settle?", false);

        // Found the first colony and use the newly available shortcut and link.
        final var name = game.foundColony();
        name.enterName("Edge harbour");
        name.confirmWithEnter();
        ColonyScreen.of(getContext(), "Edge harbour").close();
        knowledge.verifyKnowledgeOnMap(true);
        advice.verifyCard("What comes first?", false);
        advice.toggle();
        advice.verifyText("Philon, your father’s friend", "Edge harbour",
                "harvest");
        advice.toggle();
        reports.open("statistics");
        reports.verifyTabVisible("religionTab", true);
        reports.verifyTabVisible("coloniesTab", false);
        reports.closeWithEscape();
        knowledge.openWithShortcut();
        knowledge.verifyFillsGameWindow("Back to game");
        knowledge.openKnowledgeHelp();
        help.verifySelectedTopic("Knowledge and historical references", "owls");
        help.typeSearch("antikythera");
        help.verifyTopicTitles("Knowledge and historical references");
        help.typeSearch("");
        help.verifyTopicTitles("City states and local peoples", "Movement",
                "Cargo and passengers", "Colonies and work",
                "Production and construction", "Trade, taxes and boycotts",
                "Statistics and score", "Terrain", "Terrain bonuses", "Units",
                "Buildings", "Knowledge and historical references");
        help.verifyKnowledgeTopicVisible(true);
        help.closeWithEscape();

        // Continue restores access. A fresh expedition must drop the old
        // article.
        game.exitToMenu().verifyMainScreen();
        new FreePlayAuditPage(getContext()).continueGame();
        knowledge.verifyKnowledgeOnMap(true);
        game.exitToMenu().startFreeGame();
        knowledge.verifyKnowledgeOnMap(false);
        help.openFromButton();
        help.verifyKnowledgeTopicVisible(false);
        help.closeWithEscape();
    }

    @Test
    @Tag("local")
    void TC_11_advice_opens_first_affordable_discovery_without_spending()
            throws Exception {
        // Use the ordinary one-colony position with enough owls for a first
        // purchase.
        prepareFirstDiscovery();
        WelcomePage.of(getContext()).loadGame();
        final var advice = new MapAdvicePage(getContext());
        final var knowledge = new CongressPage(getContext());
        knowledge.rememberWorld();
        knowledge.rememberWindow();
        advice.verifyCard("What can we learn?", false);

        // Only the explicit purchase control could spend the owls.
        advice.toggle();
        advice.follow();
        knowledge.verifyFillsGameWindow("Back to game");
        knowledge.verifyWorldUnchanged();
        knowledge.closeWithEscape();
        advice.verifyCard("What can we learn?", true);
        knowledge.verifyWorldUnchanged();
    }

    @Test
    @Tag("local")
    void TC_12_guide_links_to_knowledge_without_buying_or_repeating()
            throws Exception {
        // Load an expedition with enough owls for a first discovery.
        prepareFirstDiscovery();
        final var settings = WelcomePage.of(getContext()).openSetting();
        new org.akropia.page.FramedSettingsPage(getContext())
                .click("settingHelpGuide");
        settings.goBack().loadGame();
        final var guide = new org.akropia.page.GuidePage(getContext());
        final var knowledge = new CongressPage(getContext());
        knowledge.rememberWorld();
        guide.verifyConversation("Philon of Paros, son of Damon",
                "What can we learn?", "Open Knowledge");
        guide.captureDialog("guideDialog", "guide-discovery-en.png");

        // The conversation links to the article. The ordinary card still
        // leads to the choice and neither visit buys a discovery.
        guide.help();
        final var help = ColonizopediaPage.of(getContext());
        help.verifySelectedTopic("Knowledge and historical references", "owls");
        help.closeWithEscape();
        final var advice = new MapAdvicePage(getContext());
        advice.verifyCard("What can we learn?", false);
        advice.toggle();
        advice.follow();
        knowledge.verifyWorldUnchanged();
        knowledge.closeWithEscape();
        guide.verifyMapUnobstructed();
        knowledge.verifyWorldUnchanged();
    }

    private void prepareFirstDiscovery() throws Exception {
        final var files = new GameModelPoDao();
        final var position = files.loadScenarioFromFile(
                new File("src/test/scenarios/F19-europe-equipment.akropia"));
        position.getModel().getGameManager().getPlayers().getFirst()
                .getCongress().setOwls(150);
        loadTarget = new File(System.getProperty("user.home"),
                "first-discovery.akropia");
        files.saveScenarioToFile(loadTarget.getPath(), position);
    }
}
