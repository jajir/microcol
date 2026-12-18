package org.akropia.test;

import java.io.File;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.ConstructionType;
import org.akropia.model.GoodsType;
import org.akropia.model.Location;
import org.akropia.gui.Tile;
import org.akropia.page.*;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class TC_195_F227_colony_layout_test extends AbstractAkropiaTest {
    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F227-colony-layout.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_sections_and_explicit_tile_production() throws Exception {
        // Read the model-backed summary and all sixteen stable building
        // positions.
        final ColonyScreen town = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        new GameBarWidthPage(getContext()).resizeContent(1440, 1000);
        town.showSurroundingArea();
        layout.verifyAreaHeading();
        layout.verifyMapTileSize(Tile.TILE_WIDTH_IN_PX);
        layout.verifyFieldColumns(224);
        layout.verifyLayout("New Amsterdam", 7);
        layout.verifyCompactBuildings(46, 22, 32, 12);
        layout.verifyBuildingLevel("id_warehouse",
                ConstructionType.WAREHOUSE_BASIC);
        layout.verifyCenter(0);
        new InGameLayoutPage(getContext())
                .saveEvidence("r0371-colony-english.png");

        // The worker menu shares the map's paper background and has no job
        // picker.
        town.openCropMenu(0);
        town.verifyWorkerContextMenu();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-worker-menu.png");
        town.cancelCropMenu();

        // Selecting a worked tile by keyboard is read-only.
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();
        layout.selectTile(1, 1);
        layout.verifyMapFocused();
        layout.verifySelectedTileColor(1, 1,
                javafx.scene.paint.Color.web("#c99638"));
        layout.moveSelection(KeyCode.LEFT);
        layout.verifySelectedTileColor(0, 1,
                javafx.scene.paint.Color.web("#c99638"));
        layout.verifyOutput(GoodsType.LUMBER, 2);
        layout.revealProductionChoices();
        layout.verifyProductionChoices(0, GoodsType.WOOL, GoodsType.LUMBER,
                "Farming: provides 2 food per turn.");
        for (final GoodsType product : layout.getProductionChoices()) {
            layout.showProductionChoice(product);
            layout.verifyProductionOptionVisible(product);
        }
        layout.verifyPreviewMatchesMap(0, 1);
        layout.hoverProductionChoices();
        layout.verifyTileFacts(0, "Select a product to change work.");
        new InGameLayoutPage(getContext())
                .saveEvidence("r0362-production-en.png");
        jobs.verifyWorldUnchanged();

        // An explicit crop choice updates this worker, the inspector and
        // forecast; the worker stays here although grain yields more nearby.
        layout.moveSelection(KeyCode.ENTER);
        layout.verifyOutputFocused(GoodsType.LUMBER);
        layout.chooseOutput(GoodsType.GRAIN);
        layout.verifyOutput(GoodsType.GRAIN, 2);
        jobs.verifyFieldJob(0, Location.of(23, 16),
                org.akropia.model.Goods.of(GoodsType.GRAIN, 2));
        layout.revealProductionChoices();
        layout.verifyProductionChoices(0, GoodsType.WOOL, GoodsType.GRAIN,
                "Farming: provides 2 food per turn.");
        for (final GoodsType product : layout.getProductionChoices()) {
            layout.showProductionChoice(product);
            layout.verifyProductionOptionVisible(product);
        }
        layout.verifyLayout("New Amsterdam", 7);
        layout.verifyCompactBuildings(46, 22, 32, 12);
        layout.selectTile(2, 0);
        layout.verifyEmptyField();
        layout.verifyPreviewMatchesMap(2, 0);
        layout.selectTile(1, 1);
        layout.verifyCenter(0);

        // The warehouse remains reachable at the original window width.
        new GameBarWidthPage(getContext()).resizeContent(1000, 925);
        layout.verifyCompactBuildings(46, 22, 32, 12);
        town.showSurroundingArea();
        layout.verifyMapTileSize(Tile.TILE_WIDTH_IN_PX);
        layout.selectTile(0, 1);
        layout.verifyTileClickKeepsScroll();
        layout.verifyFieldColumns(224);
        // Every terrain detail remains readable through local scrolling.
        for (final String detail : java.util.List.of("colony-field-preview",
                "colony-field-name", "colony-field-info",
                "colony-field-yield")) {
            layout.showFieldDetail(detail);
            layout.verifyFieldDetailVisible(detail);
        }
        new InGameLayoutPage(getContext())
                .saveEvidence("r0362-production-small.png");
        layout.revealProductionChoices();
        layout.verifyProductionChoices(0, GoodsType.WOOL, GoodsType.GRAIN,
                "Farming: provides 2 food per turn.");
        for (final GoodsType product : layout.getProductionChoices()) {
            layout.showProductionChoice(product);
            layout.verifyProductionOptionVisible(product);
        }
        layout.verifyPreviewMatchesMap(0, 1);
        layout.hoverProductionChoices();
        layout.verifyTileFacts(0,
                "Farming: provides 2 food per turn. Select a product to change work.");
        layout.selectTile(1, 1);
        layout.showStock();
        town.verifyWarehouseGoodsLayout(19, 45);

        // Each stock shares one row with its nonzero change; torches and owls
        // show only their change.
        town.verifyGoodsForecast(GoodsType.GRAIN, 100, -2);
        town.verifyGoodsForecast(GoodsType.HORSE, 50, 2);
        town.verifyGoodsForecast(GoodsType.TOOLS, 0, 1);
        town.verifyGoodsForecast(GoodsType.LUMBER, 0, 0);
        town.verifyGoodsForecast(GoodsType.WEAPONS, 50, 0);
        town.verifyLocalProduction(GoodsType.HAMMERS, "Hammers", "0", "");
        town.verifyLocalProduction(GoodsType.TORCHES, "Torches", "", "+1");
        town.verifyLocalProduction(GoodsType.OWLS, "Owls", "", "+4");
        new InGameLayoutPage(getContext())
                .saveEvidence("r0371-colony-small.png");
        town.close();
    }

    @Test
    @Tag("local")
    void TC_02_czech_upgraded_town() throws Exception {
        // Use the normal language settings and open a town with every family
        // upgraded.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        final ColonyScreen town = settings.goBack().loadGame()
                .openColonyAt(Location.of(26, 16), "Delft");
        new GameBarWidthPage(getContext()).resizeContent(1440, 1000);
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        // The translated summary shares the title baseline above the rule.
        layout.verifyColonyHeadings(true);
        town.showSurroundingArea();
        layout.verifyAreaHeading();
        layout.verifyMapTileSize(Tile.TILE_WIDTH_IN_PX);
        layout.verifyFieldColumns(224);
        layout.verifyLayout("Delft", 0);
        layout.verifyConditionalActions(true, false);
        layout.verifyActionNames(true, "Zpět do hry");
        layout.verifyCompactBuildings(46, 22, 32, 12);
        layout.verifyBuildingLevel("id_fort", ConstructionType.FORTRESS);
        layout.verifyBuildingLevel("id_warehouse",
                ConstructionType.WAREHOUSE_EXPANSION);
        layout.verifyBuildingLevel("id_dock", ConstructionType.SHIPYARD);
        layout.verifyCenter(1);
        layout.selectTile(0, 1);
        layout.verifyTileClickKeepsScroll();
        layout.revealProductionChoices();
        layout.verifyProductionChoices(1, GoodsType.LUMBER, GoodsType.GRAIN,
                "Zemědělství: jídlo za tah — 3.");
        for (final GoodsType product : layout.getProductionChoices()) {
            layout.showProductionChoice(product);
            layout.verifyProductionOptionVisible(product);
        }
        layout.verifyPreviewMatchesMap(0, 1);
        layout.hoverProductionChoices();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-hover-czech.png");
        layout.verifyTileFacts(1, "Vyberte surovinu pro změnu práce.");
        layout.verifySelectedFieldUnit(1, "Na tomto poli pracuje");
        new InGameLayoutPage(getContext())
                .saveEvidence("r0362-production-cs.png");
        layout.selectTile(1, 1);
        layout.verifyFieldUnits();
        layout.verifyCenter(1);
        layout.showStock();
        layout.verifyStockExportAction("Vývoz");
        town.verifyWarehouseGoodsLayout(19, 45);
        new InGameLayoutPage(getContext())
                .saveEvidence("r0371-colony-czech-upgrades.png");
        new GameBarWidthPage(getContext()).resizeContent(1000, 925);
        layout.verifyCompactBuildings(46, 22, 32, 12);
        // The translated terrain facts stay reachable beside the map.
        layout.selectTile(0, 1);
        layout.verifyMapFocused();
        layout.verifyFieldColumns(224);
        for (final String detail : java.util.List.of("colony-field-preview",
                "colony-field-name", "colony-field-info",
                "colony-field-yield")) {
            layout.showFieldDetail(detail);
            layout.verifyFieldDetailVisible(detail);
        }
        new InGameLayoutPage(getContext())
                .saveEvidence("r0371-colony-czech-small.png");

        // The narrow Czech stock row keeps one value line per product.
        layout.showStock();
        town.verifyWarehouseGoodsLayout(19, 45);
        town.verifyGoodsForecast(GoodsType.GRAIN, 100, -2);
        town.verifyGoodsForecast(GoodsType.LUMBER, 0, 6);
        town.verifyGoodsForecast(GoodsType.TOOLS, 50, 0);
        town.verifyLocalProduction(GoodsType.HAMMERS, "Kladiva", "0", "");
        town.verifyLocalProduction(GoodsType.TORCHES, "Pochodně", "", "+3");
        town.verifyLocalProduction(GoodsType.OWLS, "Sovy", "", "+2");
        final ColonyScreen other = town.close()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        layout.verifyConditionalActions(false, false);
        // A civilian at the town center is not one of its field workers.
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();
        layout.verifyCenter(0);
        layout.selectFieldUnit(4);
        layout.verifySelectedFieldUnit(4, "Na tomto poli nepracuje");
        layout.verifyNoProductionChoices();
        jobs.verifyWorldUnchanged();
        other.close();
    }

    @Test
    @Tag("local")
    void TC_03_english_action_names_and_hover_help() throws Exception {
        // Wide town names must fit before and after switching to compact icons.
        final ColonyScreen town = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        final GameBarWidthPage bars = new GameBarWidthPage(getContext());
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();
        bars.resizeContent(1600, 1000);
        layout.verifyActionNames(true, "Back to game");
        layout.verifyConditionalActions(false, false);
        new InGameLayoutPage(getContext()).saveEvidence("r0360-actions-en.png");
        bars.resizeContent(1000, 925);
        layout.verifyActionNames(true, "Back to game");
        layout.verifyConditionalActions(false, false);

        // Every icon explains its action; disabled exports explain the
        // prerequisite.
        layout.hoverAction("closeButtonId");
        layout.verifyActionExplanation(
                "Close the colony and return to the world map.");
        layout.hoverActionGap();
        layout.verifyNoActionExplanation();
        layout.hoverAction("closeButtonId");
        layout.leaveActions();
        layout.verifyNoActionExplanation();
        jobs.verifyWorldUnchanged();

        // Expanding restores the complete labels and the original return
        // action.
        bars.resizeContent(1600, 1000);
        layout.verifyActionNames(true, "Back to game");
        layout.verifyConditionalActions(false, false);
        town.close();
    }

    @Test
    @Tag("local")
    void TC_04_czech_action_names_and_hover_help() throws Exception {
        // Switching language refreshes both compact names and their
        // explanations.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        final ColonyScreen town = settings.goBack().loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        final GameBarWidthPage bars = new GameBarWidthPage(getContext());
        bars.resizeContent(1600, 1000);
        layout.verifyActionNames(true, "Zpět do hry");
        layout.verifyConditionalActions(false, false);
        new InGameLayoutPage(getContext()).saveEvidence("r0360-actions-cs.png");
        bars.resizeContent(1000, 925);
        layout.verifyActionNames(true, "Zpět do hry");
        layout.verifyConditionalActions(false, false);
        layout.hoverActionGap();
        layout.verifyNoActionExplanation();
        layout.hoverAction("closeButtonId");
        layout.leaveActions();
        layout.verifyNoActionExplanation();
        bars.resizeContent(1600, 1000);
        layout.verifyActionNames(true, "Zpět do hry");
        layout.verifyConditionalActions(false, false);
        town.close();
    }

    @Test
    @Tag("local")
    void TC_05_keyboard_choice_and_stale_offer_rejection() throws Exception {
        // Reach the current product from the map and change it using the
        // keyboard.
        final ColonyScreen town = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        layout.selectTile(0, 1);
        layout.verifyTileClickKeepsScroll();
        layout.moveSelection(KeyCode.SPACE);
        layout.verifyOutputFocused(GoodsType.LUMBER);
        layout.chooseOutputWithKeyboard(GoodsType.GRAIN);
        layout.verifyOutput(GoodsType.GRAIN, 2);
        jobs.verifyFieldJob(0, Location.of(23, 16),
                org.akropia.model.Goods.of(GoodsType.GRAIN, 2));
        layout.revealProductionChoices();
        layout.verifyProductionChoices(0, GoodsType.WOOL, GoodsType.GRAIN,
                "Farming: provides 2 food per turn.");
        for (final GoodsType product : layout.getProductionChoices()) {
            layout.showProductionChoice(product);
            layout.verifyProductionOptionVisible(product);
        }

        // A source job changed after rendering invalidates the captured offer.
        layout.changeSourceCropWithoutRefresh(GoodsType.LUMBER);
        jobs.rememberWorld();
        layout.chooseOutput(GoodsType.LUMBER);
        jobs.verifyWorldUnchanged();
        layout.verifyOutput(GoodsType.LUMBER, 2);
        layout.verifyActionExplanation(
                getContext().getClassFromGuice(org.akropia.i18n.I18n.class).get(
                        org.akropia.gui.screen.colony.ColonyMsg.fieldChanged));
        town.close();
    }

    @Test
    @Tag("local")
    void TC_06_fixed_summaries_and_planning_dialogs() throws Exception {
        // Simplified presentation cards preserve the colony and its jobs.
        final ColonyScreen town = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        new GameBarWidthPage(getContext()).resizeContent(1440, 1000);
        layout.verifyOverviewSectionsVisible();
        jobs.rememberWorld();
        layout.verifySimplifiedCards();
        layout.verifySectionOrder("colony-card-area", "colony-management");
        layout.verifyOverviewRows();
        jobs.verifyWorldUnchanged();

        // School, depot and construction keep one row in a narrow window;
        // the page scrolls horizontally to reveal each control.
        layout.verifySummaryPanels();
        layout.verifyEmptyConstructionMeters();
        new GameBarWidthPage(getContext()).resizeContent(900, 750);
        layout.verifyOverviewRows();
        layout.verifyPageHorizontalScrolling(true);
        layout.revealSummaries();
        layout.verifySummaryPanels();
        layout.revealOverviewControl("colony-title-area");
        layout.verifyOverviewControlVisible("colony-title-area");
        layout.revealOverviewControl("colony-section-school");
        layout.verifyOverviewControlVisible("colony-section-school");
        layout.revealOverviewControl("colony-section-construction");
        layout.verifyOverviewControlVisible("colony-section-construction");
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-fixed-summaries-narrow.png");
        new GameBarWidthPage(getContext()).resizeContent(1440, 1000);
        layout.verifyOverviewRows();
        final ConstructionPage construction = new ConstructionPage(
                getContext());
        construction.open();
        layout.verifyConstructionLists();
        construction.cancel();
        construction.verifyPickerClosed();
        layout.verifySummaryPanels();
        layout.verifyOverviewSectionsVisible();

        // Education is opened from its summary; closing returns to both panels.
        final EducationPage education = new EducationPage(getContext());
        education.openFromPanel();
        education.verifyAssignmentUnavailable();
        education.close();
        layout.verifySummaryPanels();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-eight-column-summaries.png");

        // Escape closes the planning dialog before it closes the colony.
        construction.open();
        construction.closeWithEscape();
        construction.verifyPickerClosed();
        layout.verifySummaryPanels();
        final GamePage game = town.closeWithEscape();
        town.verifyClosed();
        game.openColonyWithKeyboard(0, "New Amsterdam");
        town.showSurroundingArea();
        layout.verifyDetail("colony-field-name");
        layout.verifyOverviewSectionsVisible();
        jobs.verifyWorldUnchanged();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-five-overviews.png");
        town.close();
    }

    @Test
    @Tag("local")
    void TC_07_depot_shows_selected_carrier_and_outside_units_together()
            throws Exception {
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        layout.prepareDepotScenario();
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        // Prepare a carrier at the colony before opening its overview.
        layout.clearDepot(0);
        final ColonyScreen emptyTown = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        layout.verifyEmptyDepot();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-empty-depot.png");
        emptyTown.close();
        layout.placeCarrierAtColony(3, 0);
        // The sole carrier stays selected after repeated clicks.
        final ColonyScreen singleTown = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        singleTown.selectShipInPort(3);
        layout.verifyCarrierSelected(3);
        layout.verifyAvailableContainers(6);
        singleTown.selectShipInPort(3);
        layout.verifyCarrierSelected(3);
        layout.verifyAvailableContainers(6);
        singleTown.close();
        final int smallCarrier = layout.addSmallCarrier(0);
        final int wagon = 139;
        layout.placeCarrierAtColony(wagon, 0);
        final ColonyScreen town = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        layout.verifyDepot("Cargo Depot - "
                + getContext().getModel().getUnitById(3).getName().orElseThrow()
                + " · Galleon #3");
        layout.tryDraggingCarrier(3);
        layout.verifyCarrierCannotDrag(3);
        layout.tryDraggingCarrier(wagon);
        layout.verifyCarrierCannotDrag(wagon);
        town.selectShipInPort(3);
        layout.verifyAvailableContainers(6);
        layout.verifyDepotSpacing();
        layout.hoverDepot();
        town.verifyThatStatusBarContains("Passengers stay aboard on arrival.");
        town.verifyThatStatusBarContains(
                "Drag a passenger from the ship to the area below");
        layout.hoverContainer();
        town.verifyThatStatusBarContains("Transport people, goods or animals");
        layout.hoverDepot();
        town.verifyThatStatusBarContains("Passengers stay aboard on arrival.");
        town.verifyThatStatusBarContains(
                "Drag a passenger from the ship to the area below");

        // Selecting or pressing a differently sized carrier keeps both icons
        // still.
        layout.rememberCarrierGeometry();
        layout.pressCarrier(smallCarrier);
        layout.verifyCarrierGeometryUnchanged();
        layout.releaseCarrier();
        layout.verifyCarrierGeometryUnchanged();
        layout.verifyAvailableContainers(2);
        town.selectShipInPort(smallCarrier);
        layout.verifyCarrierSelected(smallCarrier);
        layout.verifyAvailableContainers(2);
        town.selectShipInPort(wagon);
        layout.verifyCarrierSelected(wagon);
        layout.hoverCarrier(wagon);
        town.verifyThatStatusBarContains(
                "This carrier cannot transport people.");
        layout.hoverContainer();
        town.verifyThatStatusBarContains(
                "This carrier cannot transport people.");
        // Keyboard focus never adds a border to an unselected carrier.
        layout.focusCarrier(3);
        layout.verifyCarrierFocusWithoutBorder(3, wagon);
        new InGameLayoutPage(getContext())
                .saveEvidence("depot-carrier-focus.png");
        layout.moveSelection(KeyCode.SPACE);
        layout.verifyCarrierSelected(3);
        layout.verifyCarrierFocusWithoutBorder(3, 3);
        town.selectShipInPort(3);
        layout.verifyCarrierFocusWithoutBorder(3, 3);
        layout.hoverContainer();
        town.verifyThatStatusBarContains("Transport people, goods or animals");
        layout.verifyCarrierGeometryUnchanged();
        layout.verifyAvailableContainers(6);
        layout.verifyDepot("Cargo Depot - "
                + getContext().getModel().getUnitById(3).getName().orElseThrow()
                + " · Galleon #3");
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-combined-depot.png");
        town.close();
    }

    @Test
    @Tag("local")
    void TC_08_lumber_mill_worker_can_leave_through_empty_outside_area()
            throws Exception {
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        layout.prepareDepotScenario();
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        layout.clearDepot(0);
        final ColonyScreen town = game.openColonyWithKeyboard(0,
                "New Amsterdam");
        new GameBarWidthPage(getContext()).resizeContent(1440, 1000);
        layout.verifyEmptyDepot();
        town.verifyNumberOfUnitsAtPier(0);
        layout.verifyOutsideHighlight(false);

        // The empty heading is a live drop target and previews acceptance.
        layout.dragLumberWorkerToOutside();
        layout.verifyWorkerDragView(6);
        layout.verifyOutsideHighlight(true);
        new InGameLayoutPage(getContext())
                .saveEvidence("depot-outside-drop-highlight.png");
        layout.dropWorkerOutside();
        layout.verifyWorkerOutside(6, 0);
        // The same worker keeps its image when dragged from outside; Escape
        // cancels.
        layout.dragOutsideWorker(6);
        layout.verifyWorkerDragView(6);
        layout.cancelWorkerDrag();
        layout.verifyWorkerOutside(6, 0);
        town.verifyNumberOfUnitsAtPier(1);
        layout.verifyOutsideHighlight(false);
        new InGameLayoutPage(getContext())
                .saveEvidence("depot-worker-outside.png");
        town.close();
    }

    /** Selecting units on a field never silently assigns or cancels work. */
    @Test
    @Tag("local")
    void TC_09_field_unit_selection_keeps_jobs_and_fixed_layout()
            throws Exception {
        // Keep the shared fixture intact and add units only for this scenario.
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        layout.prepareFieldUnitSelectionScenario();
        final ColonyScreen town = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        new GameBarWidthPage(getContext()).resizeContent(1440, 1000);
        layout.verifyCenter(0);
        layout.verifyFieldUnits(4);
        layout.verifyFieldColumns(224);
        jobs.rememberWorld();

        // The worker is selected among all units, including those below the
        // fold.
        layout.selectTile(0, 1);
        layout.verifyFieldUnits(0, 200, 201, 202, 203, 204, 205, 206, 207);
        layout.verifySelectedFieldUnit(0, "Working here");
        layout.verifyFieldUnitLabel(0, "Free Colonist", "Working here");
        layout.verifyOutput(GoodsType.LUMBER, 2);
        layout.verifyFieldYield(
                org.akropia.model.Goods.of(GoodsType.LUMBER, 2));
        layout.verifyFieldUnitsScrollable();
        layout.verifyFieldColumns(224);
        layout.captureDialog("colony-fields-panel", "colony-fields-worker.png");

        // A different colonist has no production controls and keeps every job.
        layout.selectFieldUnit(207);
        layout.verifySelectedFieldUnit(207, "Not working on this square");
        layout.verifyFieldUnitLabel(207, "Free Colonist", "");
        layout.verifyNoProductionChoices();
        layout.verifyFieldYield(
                org.akropia.model.Goods.of(GoodsType.LUMBER, 2));
        layout.verifyFieldColumns(224);
        layout.captureDialog("colony-fields-panel",
                "colony-fields-nonworker.png");
        jobs.verifyWorldUnchanged();
        layout.repaintColony();
        layout.verifySelectedFieldUnit(207, "Not working on this square");
        layout.verifyNoProductionChoices();
        jobs.verifyWorldUnchanged();

        // Keyboard selection changes the inspector without changing either job.
        layout.moveSelection(KeyCode.HOME);
        layout.verifySelectedFieldUnit(0, "Working here");
        layout.verifyOutput(GoodsType.LUMBER, 2);
        layout.moveSelection(KeyCode.END);
        layout.verifySelectedFieldUnit(207, "Not working on this square");
        layout.verifyNoProductionChoices();
        jobs.verifyWorldUnchanged();

        // The map still opens the actual worker's context menu.
        town.openCropMenu(0);
        town.verifyWorkerContextMenu();
        town.cancelCropMenu();
        jobs.verifyWorldUnchanged();

        // Presence alone cannot turn an empty field into an assignment.
        layout.selectTile(2, 0);
        layout.verifyFieldUnits(208);
        layout.verifyNoFieldUnitSelected("Select a unit");
        layout.verifyNoProductionChoices();
        layout.verifyFieldYield();
        layout.selectFieldUnit(208);
        layout.verifySelectedFieldUnit(208, "Not working on this square");
        layout.verifyNoProductionChoices();
        layout.verifyFieldYield();
        jobs.verifyWorldUnchanged();
        layout.selectTile(1, 0);
        layout.verifyFieldUnits();
        layout.verifyEmptyField();
        layout.selectTile(1, 1);
        layout.verifyFieldUnits(4);
        layout.verifyCenter(0);
        jobs.verifyWorldUnchanged();

        // Returning to the field restores its worker; only a radio edits its
        // job.
        layout.selectTile(0, 1);
        layout.verifySelectedFieldUnit(0, "Working here");
        layout.chooseOutput(GoodsType.GRAIN);
        layout.verifyOutput(GoodsType.GRAIN, 2);
        layout.verifyFieldYield(org.akropia.model.Goods.of(GoodsType.GRAIN, 2));
        jobs.verifyFieldJob(0, Location.of(23, 16),
                org.akropia.model.Goods.of(GoodsType.GRAIN, 2));
        new GameBarWidthPage(getContext()).resizeContent(1000, 925);
        layout.verifyFieldColumns(224);
        layout.verifyFieldUnitsScrollable();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-field-unit-selection.png");

        // The paired selection and activity columns stay beside the map in a
        // narrow
        // width.
        new GameBarWidthPage(getContext()).resizeContent(900, 750);
        layout.verifyFieldColumns(224);
        layout.selectFieldUnit(207);
        layout.verifyFieldUnitLabel(207, "Free Colonist", "");
        layout.verifySelectedFieldUnit(207, "Not working on this square");
        layout.verifyNoProductionChoices();
        layout.verifyFieldUnitsScrollable();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-field-columns-narrow.png");
        town.close();
    }

    @Test
    @Tag("local")
    void TC_10_fixed_rows_resize_and_share_horizontal_scroll()
            throws Exception {
        final ColonyScreen town = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        final ColonyLayoutPage layout = new ColonyLayoutPage(getContext());
        final GameBarWidthPage window = new GameBarWidthPage(getContext());
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();

        // Only the Buildings heading has no rule above it.
        window.resizeContent(1379, 1000);
        layout.verifyColonyHeadings(true);
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-shared-headings.png");
        // Adjacent widths exercise all three pixel-rounding remainders.
        layout.verifyOverviewRows();
        layout.verifyFieldColumns(224);
        town.verifyWarehouseGoodsLayout(19, 45);
        window.resizeContent(1380, 1000);
        layout.verifyOverviewRows();
        layout.verifyFieldColumns(224);
        town.verifyWarehouseGoodsLayout(19, 45);
        window.resizeContent(1381, 1000);
        layout.verifyOverviewRows();
        layout.verifyFieldColumns(224);
        town.verifyWarehouseGoodsLayout(19, 45);
        layout.verifyPageHorizontalScrolling(false);

        // The narrow page retains every row and exposes one horizontal bar.
        window.resizeContent(900, 750);
        layout.verifyColonyHeadings(false);
        layout.verifyOverviewRows();
        layout.verifyFieldColumns(224);
        town.verifyWarehouseGoodsLayout(19, 45);
        layout.verifyPageHorizontalScrolling(true);
        layout.revealSummaries();
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-fixed-rows-left.png");
        layout.scrollWorkspaceRight();
        layout.verifyWorkspaceAtRightEdge();
        layout.verifyColonyHeadings(false);
        layout.verifyOverviewControlVisible("colony-section-construction");
        layout.verifyOverviewRows();
        town.verifyWarehouseGoodsLayout(19, 45);
        new InGameLayoutPage(getContext())
                .saveEvidence("colony-fixed-rows-right.png");

        // Widening removes overflow without changing the colony or its jobs.
        window.resizeContent(1381, 1000);
        layout.verifyPageHorizontalScrolling(false);
        layout.verifyOverviewRows();
        jobs.verifyWorldUnchanged();
        town.close();
    }

}
