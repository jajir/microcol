package org.akropia.test;

import java.io.File;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.ConstructionType;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.model.Location;
import org.akropia.page.ColonyScreen;
import org.akropia.page.ConstructionPage;
import org.akropia.page.FreePlayAuditPage;
import org.akropia.page.GamePage;
import org.akropia.page.ColonyLayoutPage;
import org.akropia.page.InGameLayoutPage;
import org.akropia.page.ScreenTurnReport;
import org.akropia.page.SettingPage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.stage.Stage;

/** Construction admission, explicit confirmation and actual completion. */
@ExtendWith(ApplicationExtension.class)
public class TC_32_F24_construction_eligibility_test
        extends AbstractAkropiaTest {
    private static final File FIXTURE = new File(
            "src/test/scenarios/F24-construction-eligibility.akropia");
    private static final Location COLONY = Location.of(24, 16);
    private static final int COLONY_ID = 0;
    private static final String WAITING_NOTICE = "Colony New Amsterdam: "
            + "Blacksmith shop has enough hammers but is waiting for tools "
            + "(1 missing).";
    private static final String CZECH_WAITING_NOTICE = "Kolonie New Amsterdam: "
            + "Kovářství má dost kladiv, ale čeká na nástroje (chybí 1).";

    @Test
    @Tag("local")
    void TC_14_summary_shows_only_next_construction_without_scrolling()
            throws Exception {
        // An empty queue and a sole current project have no next construction.
        WelcomePage.of(getContext()).loadGame().openColonyWithKeyboard(0,
                "New Amsterdam");
        final ConstructionPage construction = new ConstructionPage(
                getContext());
        construction.verifyNextConstruction("No further construction planned.");
        construction.assignCarpenter(4);
        construction.open();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirm();
        construction.cancel();
        construction.verifyNextConstruction("No further construction planned.");

        // The summary names only the first waiting project; Plan keeps all
        // three.
        construction.open();
        construction.select("LUMBER_MILL");
        construction.confirm();
        construction.select("WAREHOUSE");
        construction.confirm();
        construction.verifyQueue(
                List.of("BLACKSMITHS_SHOP", "LUMBER_MILL", "WAREHOUSE"),
                List.of(0, 1, 2), 58);
        construction.cancel();
        construction.verifyNextConstruction("Next construction: Lumber Mill");
        new InGameLayoutPage(getContext())
                .saveEvidence("construction-next-only.png");

        // Removing the next project refreshes the summary, then removing all
        // clears it.
        construction.open();
        construction.doubleClickQueue("LUMBER_MILL");
        construction.cancel();
        construction.verifyNextConstruction("Next construction: Warehouse");
        construction.open();
        construction.doubleClickQueue("BLACKSMITHS_SHOP");
        construction.doubleClickQueue("WAREHOUSE");
        construction.cancel();
        construction.verifyNextConstruction("No further construction planned.");
    }

    @Test
    @Tag("local")
    void TC_12_open_project_tracks_worker_arrival_and_departure()
            throws Exception {
        // Keep the selected project open while its population boundary changes.
        WelcomePage.of(getContext()).loadGame().openColonyWithKeyboard(0,
                "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.open();
        construction.select("LUMBER_MILL");
        construction.verifyOffer(true, "Available.", 52, 0);
        construction.cancel();
        construction.moveCarpenterOutside(0);
        construction.open();
        construction.verifyStocksAndPopulation(58, 19, 2);
        construction.verifyProjectOffered("LUMBER_MILL", false);

        // Returning the worker restores the offer when planning is reopened.
        construction.cancel();
        construction.assignCarpenter(200);
        construction.open();
        construction.verifyProjectOffered("LUMBER_MILL", true);
        construction.select("LUMBER_MILL");
        construction.verifyOffer(true, "Available.", 52, 0);

        // A second departure hides it again; returning permits confirmation.
        construction.cancel();
        construction.moveCarpenterOutside(1);
        construction.open();
        construction.verifyProjectOffered("LUMBER_MILL", false);
        construction.verifyQueue(List.of(), List.of(), 58);
        construction.cancel();
        construction.assignCarpenter(200);
        construction.open();
        construction.verifyProjectOffered("LUMBER_MILL", true);
        construction.select("LUMBER_MILL");
        construction.verifyOffer(true, "Available.", 52, 0);
        construction.confirm();
        construction.verifyQueue(List.of("LUMBER_MILL"), List.of(0), 58);
        construction.verifyStocksAndPopulation(58, 19, 3);
    }

    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(), FIXTURE);
    }

    @Test
    @Tag("local")
    void TC_01_population_predecessor_cancel_and_confirm_once()
            throws Exception {
        // Three residents cannot start a four-resident smithy upgrade.
        ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.openWithKeyboard();
        construction.verifyProjectOffered("BLACKSMITHS_SHOP", false);
        construction.verifyProjectOffered("IRON_WORKS", false);
        construction.focusList("constructionProjects");
        construction.verifyPaperListFocus("constructionProjects");
        construction.focusList("constructionQueue");
        construction.verifyPaperListFocus("constructionQueue");
        construction.verifyProjectOffered("LARGE_STABLES", false);
        // Missing predecessors and built lower tiers never appear as projects.
        construction.verifyProjectOffered("NEWSPAPER", false);
        construction.verifyProjectOffered("PRINTING_PRESS", true);
        construction.verifyProjectOffered("BLACKSMITHS_HOUSE", false);
        construction.verifyProjectOffered("CARPENTERS_STAND", false);
        construction.captureDialog("constructionProjects",
                "construction-unavailable.png");
        construction.cancel();
        construction.verifyPickerClosed();

        construction.verifyQueue(List.of(), List.of(), 58);
        construction.verifyStocksAndPopulation(58, 19, 3);

        // Assign the fourth resident through the colony's carpenter workplace.
        construction.assignCarpenter(4);
        colony.verifyThatProductionIs(GoodsType.HAMMERS, 6);
        construction.openWithKeyboard();
        construction.select("BLACKSMITHS_SHOP");
        construction.verifyOffer(true, "Available.", 64, 20);
        construction.cancel();
        construction.verifyPickerClosed();
        construction.verifyQueue(List.of(), List.of(), 58);
        construction.verifyStocksAndPopulation(58, 19, 4);

        // Explicit confirmation queues exactly once, without spending
        // resources.
        construction.openWithKeyboard();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirmTwice();
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP"), List.of(0), 58);
        construction.verifyProjectOffered("BLACKSMITHS_SHOP", false);
        construction.cancel();
        construction.verifyPickerClosed();
        construction.verifyStocksAndPopulation(58, 19, 4);
    }

    @Test
    @Tag("local")
    void TC_02_production_waits_for_last_tool_then_completes_once_and_continues()
            throws Exception {
        // Admit a real project, then let the two carpenters produce six
        // hammers.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.assignCarpenter(4);
        construction.openWithKeyboard();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirm();
        construction.select("WAREHOUSE");
        construction.confirm();
        construction.cancel();
        construction.verifyPickerClosed();
        game = colony.closeWithEscape();
        Optional<ScreenTurnReport> report = game.nextTurn();

        // The turn report names the colony, project and missing tool, and
        // opens the colony with the keyboard without spending anything.
        game.verifyTurnReportPresent(report);
        ScreenTurnReport turnReport = report.get();
        turnReport.verifyEventMessageCount(WAITING_NOTICE, 1);
        turnReport.verifyOpenColonyAction(COLONY_ID, "Open colony");
        colony = turnReport.openColonyWithKeyboard(COLONY_ID, "New Amsterdam");
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP", "WAREHOUSE"),
                List.of(0, 1), 64);
        construction.verifyStocksAndPopulation(64, 19, 4);
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_HOUSE, 1);
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 0);
        construction.open();
        construction.verifyStatus("Waiting for tools: 1.");
        construction.captureDialog("colony-section-construction",
                "construction-waiting.png");

        // Reopening and cancelling cannot discard completed hammer work.
        construction.openWithKeyboard();
        construction.select("LUMBER_MILL");
        construction.cancel();
        construction.verifyPickerClosed();
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP", "WAREHOUSE"),
                List.of(0, 1), 64);
        game = colony.closeWithEscape();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP", "WAREHOUSE"),
                List.of(0, 1), 64);
        construction.open();
        construction.verifyStatus("Waiting for tools: 1.");

        // Continue, opening and rebuilding the report add no reminder.
        game = colony.closeWithEscape();
        ScreenTurnReport restoredReport = game.openTurnReport();
        restoredReport.verifyEventMessageCount(WAITING_NOTICE, 1);
        restoredReport.close();
        game = GamePage.of(getContext());
        restoredReport = game.openTurnReport();
        restoredReport.verifyEventMessageCount(WAITING_NOTICE, 1);
        restoredReport.close();
        game = GamePage.of(getContext());

        // The next waiting turn reminds again with the current shortage.
        Optional<ScreenTurnReport> repeated = game.nextTurn();
        game.verifyTurnReportPresent(repeated);
        ScreenTurnReport repeatedReport = repeated.get();
        repeatedReport.verifyEventMessageCount(WAITING_NOTICE, 1);
        repeatedReport.verifyOpenColonyAction(COLONY_ID, "Open colony");
        repeatedReport.close();
        game = GamePage.of(getContext());
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP", "WAREHOUSE"),
                List.of(0, 1), 70);
        construction.verifyStocksAndPopulation(70, 19, 4);
        construction.open();
        construction.verifyStatus("Waiting for tools: 1.");

        construction.cancel();
        // Bring the final tool; the turn completes only the first project
        // and preserves the queued warehouse.
        colony.selectUnitFromPort(0);
        colony.dragGoodsFromShipCargoSlotToWarehouse(0, 14);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.TOOLS, 20));
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 0);
        game = colony.closeWithEscape();
        game.nextTurnAndCloseDialogs();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyQueue(List.of("WAREHOUSE"), List.of(1), 12);
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_HOUSE, 0);
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 1);
        construction.openWithKeyboard();
        // Adam Smith is still required even with the predecessor completed.
        construction.verifyProjectOffered("IRON_WORKS", false);
        construction.cancel();
        colony.verifyWarehouseGoods(Goods.of(GoodsType.TOOLS, 0));
        construction.open();
        construction.verifyStatus("Construction in progress.");
        game = colony.closeWithEscape();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 1);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.TOOLS, 0));
        construction.verifyQueue(List.of("WAREHOUSE"), List.of(1), 12);
    }

    @Test
    @Tag("local")
    void TC_03_mixed_queue_order_removal_and_continue() throws Exception {
        // Finish the mill through construction before its wagon offer becomes
        // available.
        ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.openWithKeyboard();
        construction.select("LUMBER_MILL");
        construction.confirm();
        construction.cancel();
        construction.verifyPickerClosed();
        GamePage game = colony.closeWithEscape();
        game.nextTurnAndCloseDialogs();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyBuilding(ConstructionType.LUMBER_MILL, 1);
        construction.openWithKeyboard();
        construction.verifyProjectOffered("LUMBER_MILL", false);
        construction.verifyProjectOffered("CARPENTERS_STAND", false);
        construction.select("WAGON");
        construction.confirm();
        construction.select("WAREHOUSE");
        construction.confirm();
        construction.verifyQueue(List.of("WAGON", "WAREHOUSE"), List.of(0, 1),
                9);
        construction.selectQueue(1);
        construction.moveUp();
        construction.verifyQueue(List.of("WAREHOUSE", "WAGON"), List.of(1, 0),
                9);
        construction.moveDown();
        construction.verifyQueue(List.of("WAGON", "WAREHOUSE"), List.of(0, 1),
                9);
        construction.cancel();
        construction.verifyPickerClosed();
        game = colony.closeWithEscape();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyQueue(List.of("WAGON", "WAREHOUSE"), List.of(0, 1),
                9);
        construction.openWithKeyboard();
        construction.selectQueue(0);
        construction.remove();
        construction.verifyQueue(List.of("WAREHOUSE"), List.of(1), 9);
        construction.cancel();
        construction.verifyPickerClosed();
        construction.verifyStocksAndPopulation(9, 19, 3);
    }

    @Test
    @Tag("local")
    void TC_04_stale_population_requires_a_new_selection() throws Exception {
        // Simulate an external workforce change after the player reviews the
        // offer.
        WelcomePage.of(getContext()).loadGame().openColonyWithKeyboard(0,
                "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.openWithKeyboard();
        construction.select("LUMBER_MILL");
        construction.verifyOffer(true, "Available.", 52, 0);
        getContext().getRobot().interact(
                () -> getModel().getUnitById(200).placeToLocation(COLONY));
        construction.confirm();
        construction.verifyChangedOffer();
        construction.verifyQueue(List.of(), List.of(), 58);
        construction.verifyProjectOffered("LUMBER_MILL", false);
        construction.cancel();
        construction.verifyPickerClosed();
        construction.verifyStocksAndPopulation(58, 19, 2);
    }

    @Test
    @Tag("local")
    void TC_05_czech_picker_and_keyboard_confirmation() throws Exception {
        // Set the language through settings and reach construction with
        // Tab/Space.
        SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame().openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.openWithKeyboard();
        construction.select("LUMBER_MILL");
        construction.verifyCzechOffer();
        construction.captureDialog("constructionProjects",
                "construction-czech.png");
        construction.confirmWithKeyboard();
        construction.verifyQueue(List.of("LUMBER_MILL"), List.of(0), 58);
        construction.cancel();
        construction.verifyPickerClosed();
        construction.open();
        construction.verifyResourceProgress("constructionTools", "Není potřeba",
                "", "", 0, false);
        construction.open();
        construction.verifyForecast("Odhad tahů: 1 (při současné produkci).");
        new ColonyLayoutPage(getContext()).verifyColonyHeadings(false);
        new InGameLayoutPage(getContext())
                .saveEvidence("construction-czech-panel.png");
        construction.cancel();
        construction.verifyNextConstruction("Další stavba není naplánována.");
        construction.open();
        construction.select("WAREHOUSE");
        construction.confirm();
        construction.cancel();
        construction.verifyNextConstruction("Další stavba: Sklady");
        new InGameLayoutPage(getContext())
                .saveEvidence("construction-next-czech.png");
    }

    @Test
    @Tag("local")
    void TC_06_replaced_game_cannot_accept_the_old_selection()
            throws Exception {
        // Loading another model while the picker is open invalidates its
        // selection.
        WelcomePage.of(getContext()).loadGame().openColonyWithKeyboard(0,
                "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.openWithKeyboard();
        construction.select("LUMBER_MILL");
        org.akropia.model.Model previous = getModel();
        final File save = org.akropia.page.PlayerSaveFixture
                .toPlayerSave(FIXTURE);
        getContext().getRobot()
                .interact(() -> getContext().getClassFromGuice(
                        org.akropia.gui.event.model.GameController.class)
                        .loadModelFromFile(save));
        construction.confirm();
        construction.verifyChangedOffer();
        construction.verifyReplacedModelUnchanged(previous);
        construction.cancel();
        construction.verifyPickerClosed();
    }

    @Test
    @Tag("local")
    void TC_07_restored_project_waits_for_its_missing_predecessor()
            throws Exception {
        // A valid saved queue can retain an admitted project after prerequisite
        // loss.
        com.google.gson.JsonObject saved = new com.google.gson.Gson().fromJson(
                java.nio.file.Files.readString(FIXTURE.toPath()),
                com.google.gson.JsonObject.class);
        com.google.gson.JsonObject colonyData = saved.getAsJsonObject("model")
                .getAsJsonArray("colonies").get(0).getAsJsonObject();
        com.google.gson.JsonObject entry = new com.google.gson.JsonObject();
        entry.addProperty("type", "CONSTRUCTION");
        entry.addProperty("id", 9);
        entry.addProperty("constructionType", "IRON_WORKS");
        colonyData.getAsJsonArray("buildingQueue").add(entry);
        colonyData.getAsJsonObject("colonyWarehouse").addProperty("HAMMERS",
                240);
        colonyData.getAsJsonObject("colonyWarehouse").addProperty("TOOLS", 100);
        File paused = new File(System.getProperty("user.home"),
                "construction-paused.akropia");
        java.nio.file.Files.writeString(paused.toPath(), saved.toString());
        org.mockito.Mockito
                .when(getContext()
                        .getClassFromGuice(
                                org.akropia.gui.FileSelectingService.class)
                        .loadFile(org.mockito.ArgumentMatchers.any(File.class)))
                .thenReturn(paused);
        ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.open();
        construction.verifyStatus("Requires: Blacksmith shop.");
        construction.verifyQueue(List.of("IRON_WORKS"), List.of(9), 240);
        construction.verifyStocksAndPopulation(240, 100, 3);
        // A real turn must preserve progress and tools while reporting the
        // missing shop.
        GamePage game = colony.closeWithEscape();
        game.nextTurnAndCloseDialogs();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.open();
        construction.verifyStatus("Requires: Blacksmith shop.");
        construction.verifyQueue(List.of("IRON_WORKS"), List.of(9), 243);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.TOOLS, 100));
        construction.verifyBuilding(ConstructionType.IRON_WORKS, 0);
    }

    @Test
    @Tag("local")
    void TC_08_czech_missing_tools_report_opens_colony_with_mouse()
            throws Exception {
        // Switch to Czech, then let the shop reach its hammers one tool short.
        SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        GamePage game = settings.goBack().loadGame();
        ColonyScreen colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.assignCarpenter(4);
        construction.openWithKeyboard();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirm();
        construction.cancel();
        construction.verifyPickerClosed();
        game = colony.closeWithEscape();
        Optional<ScreenTurnReport> report = game.nextTurn();

        // The Czech report names colony, project and shortage, and the mouse
        // opens the colony with unchanged progress and resources.
        game.verifyTurnReportPresent(report);
        ScreenTurnReport turnReport = report.get();
        turnReport
                .verifyThatAtLeastOneEventMessageContains(CZECH_WAITING_NOTICE);
        turnReport.verifyOpenColonyAction(COLONY_ID, "Otevřít kolonii");
        turnReport.captureDialog("turnEventOpenColony-" + COLONY_ID,
                "turn-report-waiting-tools-czech.png");
        colony = turnReport.openColonyWithMouse(COLONY_ID, "New Amsterdam");
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP"), List.of(0), 64);
        construction.verifyStocksAndPopulation(64, 19, 4);
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 0);
        construction.open();
        construction.verifyStatus("Čeká na 1 nástrojů.");
    }

    @Test
    @Tag("local")
    void TC_09_report_action_rejects_a_colony_lost_after_the_report()
            throws Exception {
        // Produce the missing-tools report for a waiting shop.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.assignCarpenter(4);
        construction.openWithKeyboard();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirm();
        construction.cancel();
        construction.verifyPickerClosed();
        game = colony.closeWithEscape();
        Optional<ScreenTurnReport> report = game.nextTurn();
        game.verifyTurnReportPresent(report);
        ScreenTurnReport turnReport = report.get();
        turnReport.verifyThatAtLeastOneEventMessageContains(WAITING_NOTICE);
        turnReport.retainOpenColonyAction(COLONY_ID);

        // Losing this colony must not end the whole game before the stale
        // click.
        new org.akropia.page.RoyalBattlePage(getContext())
                .foundReserveColony(100, Location.of(22, 12));
        // The galleon sails out and the king captures the colony while the
        // report is still open; no escape animation is needed.
        getContext().getRobot().interact(() -> getModel().getUnitById(3)
                .placeToLocation(Location.of(25, 16)));
        new org.akropia.page.RoyalBattlePage(getContext()).captureColony(COLONY,
                200);

        // Clicking the retained action refuses navigation and spends nothing.
        turnReport.clickRetainedOpenColonyAction();
        turnReport.verifyColonyScreenNotShown();
        turnReport.verifyShown();
        turnReport.verifyOpenColonyActionAbsent(COLONY_ID);
        turnReport.verifyThatAtLeastOneEventMessageContains(WAITING_NOTICE);
        turnReport.verifyThatAtLeastOneEventMessageContains(
                "Colony New Amsterdam was lost.");
        construction.verifyOwnerAndStocks(getModel(), "Dutch's King", 64, 19);
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP"), List.of(0), 64);
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 0);
    }

    @Test
    @Tag("local")
    void TC_10_report_action_from_a_replaced_game_returns_to_the_map()
            throws Exception {
        // Produce the missing-tools report for a waiting shop.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.assignCarpenter(4);
        construction.openWithKeyboard();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirm();
        construction.cancel();
        construction.verifyPickerClosed();
        game = colony.closeWithEscape();
        Optional<ScreenTurnReport> report = game.nextTurn();
        game.verifyTurnReportPresent(report);
        ScreenTurnReport turnReport = report.get();
        turnReport.retainOpenColonyAction(COLONY_ID);

        // Loading another game makes the retained action stale.
        org.akropia.model.Model previous = getModel();
        final File save = org.akropia.page.PlayerSaveFixture
                .toPlayerSave(FIXTURE);
        getContext().getRobot()
                .interact(() -> getContext().getClassFromGuice(
                        org.akropia.gui.event.model.GameController.class)
                        .loadModelFromFile(save));

        // The stale action opens neither colony and leaves a usable map.
        turnReport.fireRetainedOpenColonyAction();
        turnReport.verifyColonyScreenNotShown();
        game = GamePage.of(getContext());
        construction.verifyOwnerAndStocks(previous, "Dutch", 64, 19);
        construction.verifyOwnerAndStocks(getModel(), "Dutch", 58, 19);
        construction.verifyQueue(List.of(), List.of(), 58);
    }

    @Test
    @Tag("local")
    void TC_11_double_click_adds_and_removes_available_projects()
            throws Exception {
        // Unavailable population still blocks an otherwise visible project.
        ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.openWithKeyboard();
        construction.verifyCompactEditor();
        construction.verifyProjectOffered("BLACKSMITHS_SHOP", false);
        construction.verifyQueue(List.of(), List.of(), 58);
        // Each double click adds exactly one item without spending shared work.
        construction.doubleClickProject("LUMBER_MILL");
        construction.verifyQueue(List.of("LUMBER_MILL"), List.of(0), 58);
        // Remove the building by double click, then build its prerequisite
        // before offering the wagon.
        construction.doubleClickQueue("LUMBER_MILL");
        construction.verifyQueue(List.of(), List.of(), 58);
        construction.doubleClickProject("LUMBER_MILL");
        construction.cancel();
        GamePage game = colony.closeWithEscape();
        game.nextTurnAndCloseDialogs();
        game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyBuilding(ConstructionType.LUMBER_MILL, 1);
        construction.openWithKeyboard();
        construction.verifyProjectOffered("LUMBER_MILL", false);
        construction.verifyProjectOffered("CARPENTERS_STAND", false);
        construction.doubleClickProject("WAGON");
        construction.doubleClickProject("WAREHOUSE");
        construction.verifyQueue(List.of("WAGON", "WAREHOUSE"), List.of(0, 1),
                9);
        // Removing the unit preserves the other queued project and shared work.
        construction.doubleClickQueue("WAGON");
        construction.verifyQueue(List.of("WAREHOUSE"), List.of(1), 9);
        construction.doubleClickQueue("WAREHOUSE");
        construction.verifyQueue(List.of(), List.of(), 9);
        construction.cancel();
        construction.verifyPickerClosed();
    }

    @Test
    @Tag("local")
    void TC_13_population_pauses_head_and_rush_but_keeps_shared_work()
            throws Exception {
        // Admit a shop with four residents and place a cheaper project behind
        // it.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        ConstructionPage construction = new ConstructionPage(getContext());
        org.akropia.page.ConstructionRushPage rush = new org.akropia.page.ConstructionRushPage(
                getContext());
        construction.assignCarpenter(4);
        rush.addTools(1);
        construction.open();
        construction.select("BLACKSMITHS_SHOP");
        construction.confirm();
        construction.select("LUMBER_MILL");
        construction.confirm();
        construction.cancel();
        construction.verifyNextConstruction("Next construction: Lumber Mill");
        // One carpenter leaves; the head remains blocked at three residents.
        construction.moveCarpenterOutside(0);
        construction.verifyStatus("Requires 4 residents; currently 3.");
        construction.open();
        rush.open();
        rush.verifyUnavailable("Requires 4 residents; currently 3.");
        rush.cancel();
        construction.cancel();
        game = colony.closeWithEscape();
        game.nextTurnAndCloseDialogs();
        colony = game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyQueue(List.of("BLACKSMITHS_SHOP", "LUMBER_MILL"),
                List.of(0, 1), 61);
        construction.verifyStocksAndPopulation(61, 20, 3);
        construction.verifyBuilding(ConstructionType.LUMBER_MILL, 0);
        construction.verifyStatus("Requires 4 residents; currently 3.");
        // Returning the worker resumes the original head automatically.
        construction.assignCarpenter(200);
        game = colony.closeWithEscape();
        game.nextTurnAndCloseDialogs();
        game.openColonyWithKeyboard(0, "New Amsterdam");
        construction.verifyBuilding(ConstructionType.BLACKSMITHS_SHOP, 1);
        construction.verifyQueue(List.of("LUMBER_MILL"), List.of(1), 3);
        construction.verifyStocksAndPopulation(3, 0, 4);
    }

}
