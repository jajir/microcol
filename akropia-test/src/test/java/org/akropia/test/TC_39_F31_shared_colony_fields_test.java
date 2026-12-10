package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Direction;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.model.Location;
import org.akropia.page.ColonyScreen;
import org.akropia.page.GamePage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class TC_39_F31_shared_colony_fields_test extends AbstractAkropiaTest {
    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(), new File(
                "src/test/scenarios/F31-shared-colony-fields.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_shared_square_must_be_released_before_reassignment()
            throws Exception {
        // The neighboring colony already works the requested world square.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        colony.dragFieldWorkerTo(0, Direction.east);
        colony.verifyRejectedWorkerDrop("Cannot move worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyFieldWorker(0, Location.of(23, 16), 4);
        colony.verifyThatStatusBarContains("Another colony works this square");
        colony.captureDialog("statusBarLabel", "shared-field-rejection.png");
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));
        game = colony.close();

        // Moving the neighbor's last resident frees the square without
        // destroying it.
        colony = game.openColonyAt(Location.of(26, 16), "Delft");
        colony.dragFieldWorkerTo(1, Direction.east);
        colony.verifyFieldWorker(1, Location.of(27, 16), 4);
        colony.verifyColonyPresent("Delft", true);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));
        game = colony.close();

        // The original worker can now take the free square, once, without
        // changing stocks.
        colony = game.openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.dragFieldWorkerTo(0, Direction.east);
        colony.verifyFieldWorker(0, Location.of(25, 16), 4);
        new org.akropia.page.ColonyLayoutPage(getContext()).selectTile(2, 1);
        colony.verifyFieldPreview(Direction.east, false);
        colony.verifyColonyPresent("New Amsterdam", true);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));
    }

    @Test
    @Tag("local")
    void TC_02_invalid_load_preserves_the_menu_and_file() throws Exception {
        // Start and leave a real game so Continue is available.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        new org.akropia.page.SavedGamesPage(getContext()).quickSave();
        game.exitToMenu();
        final org.akropia.page.FreePlayAuditPage audit = new org.akropia.page.FreePlayAuditPage(
                getContext());
        audit.verifyContinueButtonEnabled(true);

        // Two saved colonies claim the same world square; reject before
        // exposing either.
        audit.prepareInvalidSavedGame(false);
        audit.attemptInvalidSavedGame(false);
        audit.verifyInvalidSavedGameMessage(
                "The saved game contains invalid data and could not be loaded. The current game and save file were not changed.");
        audit.captureDialog("buttonOk", "invalid-save-" + false + ".png");
        org.akropia.page.DialogMessagePage.of(getContext()).close();

        // Both buttons stay on the menu, keep the previous game reference, and
        // leave bytes intact; Load stays open until Back.
        audit.verifyRejectedLoadPreservedGameAndFile();
        audit.verifyLoadPageOpen();
        audit.closeLoadPage();
        WelcomePage.of(getContext()).verifyMainScreen();
    }

    @Test
    @Tag("local")
    void TC_03_invalid_continue_preserves_the_menu_and_file() throws Exception {
        // Start and leave a real game so Continue is available.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        game.exitToMenu();
        final org.akropia.page.FreePlayAuditPage audit = new org.akropia.page.FreePlayAuditPage(
                getContext());
        audit.verifyContinueButtonEnabled(true);

        // Two saved colonies claim the same world square; reject before
        // exposing either.
        audit.prepareInvalidSavedGame(true);
        audit.attemptInvalidSavedGame(true);
        audit.verifyInvalidSavedGameMessage(
                "The saved game contains invalid data and could not be loaded. The current game and save file were not changed.");
        audit.captureDialog("buttonOk", "invalid-save-" + true + ".png");
        org.akropia.page.DialogMessagePage.of(getContext()).close();

        // Both buttons stay on the menu, keep the previous game reference, and
        // leave bytes intact.
        audit.verifyRejectedLoadPreservedGameAndFile();
        WelcomePage.of(getContext()).verifyMainScreen();
    }

    @Test
    @Tag("local")
    void TC_04_rejected_save_keeps_the_active_game() throws Exception {
        // A loaded game remains playable if another save fails validation.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        final org.akropia.page.FreePlayAuditPage audit = new org.akropia.page.FreePlayAuditPage(
                getContext());
        audit.prepareInvalidSavedGame(false);
        audit.attemptInvalidSavedGameWhilePlaying();
        audit.verifyInvalidSavedGameMessage(
                "The saved game contains invalid data and could not be loaded. The current game and save file were not changed.");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        audit.verifyRejectedLoadPreservedGameAndFile();
        game.openColonyAt(Location.of(24, 16), "New Amsterdam")
                .verifyFieldWorker(0, Location.of(23, 16), 4);
    }

    @Test
    @Tag("local")
    void TC_05_cancel_and_stale_drop_preserve_the_world() throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(26, 16), "Delft");
        colony.dragFieldWorkerTo(1, Direction.east);
        colony.verifyFieldWorker(1, Location.of(27, 16), 4);
        game = colony.close();
        colony = game.openColonyAt(Location.of(24, 16), "New Amsterdam");

        // Cancel a native drag over the newly freed square.
        colony.rememberWorld();
        colony.cancelFieldWorkerDrag(0, Direction.east);
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(23, 16), 4);

        // Simulate another valid assignment after drag admission, just before
        // the native drop.
        colony.dragFieldWorkerAfterNeighborTakesSquare(0, Direction.east);
        colony.verifyRejectedWorkerDrop("Cannot move worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(23, 16), 4);
        colony.verifyThatStatusBarContains("Another colony works this square");
    }

    @Test
    @Tag("local")
    void TC_06_crop_change_round_trip_and_single_turn_output()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");

        // Merely opening the crop choice changes no job, equipment or stock.
        colony.rememberWorld();
        colony.openCropMenu(0);
        colony.verifyWorldUnchanged();
        colony.cancelCropMenu();
        colony.verifyCropMenuShowing(false);
        colony.verifyWorldUnchanged();
        colony.openCropMenu(0);
        colony.chooseCrop(GoodsType.GRAPES, 3);
        colony.verifyFieldProduction(0, Location.of(23, 16), GoodsType.GRAPES,
                3);
        game = colony.close();

        // Save and Continue restore the same worker and crop.
        game.exitToMenu();
        game = new org.akropia.page.FreePlayAuditPage(getContext())
                .continueGame();
        colony = game.openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.verifyFieldProduction(0, Location.of(23, 16), GoodsType.GRAPES,
                3);
        game = colony.close();

        // One completed round adds one crop yield and consumes food for the one
        // resident plus two new horses in each colony.
        game.nextTurnAndCloseDialogs();
        colony = game.openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 96));
        colony.verifyWarehouseGoods(Goods.of(GoodsType.HORSE, 52));
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAPES, 3));
        game = colony.close();
        colony = game.openColonyAt(Location.of(26, 16), "Delft");
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));
        colony.verifyWarehouseGoods(Goods.of(GoodsType.HORSE, 52));
        colony.verifyFieldWorker(1, Location.of(25, 16), 4);
    }

    @Test
    @Tag("local")
    void TC_07_stale_crop_selection_cannot_change_a_moved_worker()
            throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        colony.openCropMenu(0);

        // Change the job after menu opening, immediately before its action
        // handler.
        colony.moveWorkerWhenCropIsConfirmed(0);
        colony.chooseCrop(GoodsType.GRAPES, 3);
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(24, 15), 4);
        colony.verifyThatStatusBarContains(
                "Work is no longer available. Refresh the selection.");
    }

    @Test
    @Tag("local")
    void TC_08_equipment_return_must_fit_before_an_outdoor_assignment()
            throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");

        // The map colonist carries 80 tools; another 50 already occupy this
        // warehouse.
        colony.verifyNumberOfUnitsAtPier(1);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.TOOLS, 50));
        colony.rememberWorld();
        colony.moveUnitFromPietToEmptyField(0);
        colony.verifyRejectedWorkerDrop("Cannot move worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();

        // The rejected drag neither unequips nor moves the colonist or changes
        // either colony.
        colony.verifyWorldUnchanged();
        colony.verifyNumberOfUnitsAtPier(1);
        colony.verifyFieldWorker(0, Location.of(23, 16), 4);
        colony.verifyThatStatusBarContains(
                "equipment will not fit in the warehouse");
    }

    @Test
    @Tag("local")
    void TC_09_arctic_drop_explains_rejection_and_preserves_worker()
            throws Exception {
        // Drag onto a field which cannot support the initial food job.
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.rememberWorld();
        colony.dragFieldWorkerTo(0, Direction.southWest);
        colony.verifyRejectedWorkerDrop("this terrain cannot produce food");
        colony.captureDialog(org.akropia.gui.util.ButtonBarOk.BUTTON_OK_ID,
                "arctic-worker-drop-rejection.png");
        colony.verifyThatStatusBarContains("You cannot move this worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(23, 16), 4);
    }

    @Test
    @Tag("local")
    void TC_10_exhausted_worker_drop_explains_movement_and_supports_ok_and_escape()
            throws Exception {
        // Three road reassignments spend the worker's three movement thirds.
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.dragFieldWorkerTo(0, Direction.north);
        colony.verifyWorkerMovementThirds(0, 2);
        colony.dragFieldWorkerTo(0, Direction.west);
        colony.verifyWorkerMovementThirds(0, 1);
        colony.dragFieldWorkerTo(0, Direction.north);
        colony.verifyWorkerMovementThirds(0, 0);
        colony.verifyFieldWorker(0, Location.of(24, 15), 4);
        colony.rememberWorld();

        // Explain the rejected target before release, then show a modal dialog.
        colony.verifyMovementHintWhileDragging(0, Direction.west, false,
                "The worker does not have enough movement points for this move.");
        colony.verifyRejectedWorkerDrop(
                "The worker does not have enough movement points for this move.");
        colony.captureDialog(org.akropia.gui.util.ButtonBarOk.BUTTON_OK_ID,
                "worker-insufficient-movement.png");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyWorkerDropDialogVisible(false);
        colony.verifyStatusBarDoesNotContain("movement points");
        colony.verifyWorldUnchanged();

        // Escape closes the same rejection without changing work or movement.
        colony.dragFieldWorkerTo(0, Direction.west);
        colony.verifyRejectedWorkerDrop(
                "The worker does not have enough movement points for this move.");
        org.akropia.page.DialogMessagePage.of(getContext()).closeWithEscape();
        colony.verifyWorkerDropDialogVisible(false);
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(24, 15), 4);

        // Canceling the drag clears the hint and never opens a dialog.
        colony.verifyMovementHintWhileDragging(0, Direction.west, true,
                "The worker does not have enough movement points for this move.");
        colony.verifyWorkerDropDialogVisible(false);
        colony.verifyStatusBarDoesNotContain("movement points");
        colony.verifyWorldUnchanged();
    }

    @Test
    @Tag("local")
    void TC_11_exhausted_worker_keeps_work_after_building_and_town_drop()
            throws Exception {
        // Spend the worker's movement through legal road reassignments.
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.dragFieldWorkerTo(0, Direction.north);
        colony.dragFieldWorkerTo(0, Direction.west);
        colony.dragFieldWorkerTo(0, Direction.north);
        colony.verifyWorkerMovementThirds(0, 0);
        colony.rememberWorld();

        // A building drop explains missing movement and preserves the old job.
        colony.moveFieldWorkerToBuilding(0, "id_town_hall");
        colony.verifyRejectedWorkerDrop(
                "The worker does not have enough movement points for this move.");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(24, 15), 4);

        // The outside area still rejects a return without movement.
        colony.moveFieldWorkerOutside(0);
        colony.verifyRejectedWorkerDrop(
                "The worker does not have enough movement points for this move.");
        org.akropia.page.DialogMessagePage.of(getContext()).closeWithEscape();
        colony.verifyWorkerDropDialogVisible(false);
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(24, 15), 4);
        // The map's town center explains the same rejection without mutation.
        colony.moveFieldWorkerToTownCenter(0, false);
        colony.verifyRejectedWorkerDrop(
                "The worker does not have enough movement points for this move.");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(24, 15), 4);
        colony.verifyWorkerMovementThirds(0, 0);
    }

    @Test
    @Tag("local")
    void TC_12_field_worker_moves_directly_into_building_without_cancelling_work()
            throws Exception {
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.verifyWorkerMovementThirds(0, 3);

        // One drag changes the job and pays the road entry cost once.
        colony.moveFieldWorkerToBuilding(0, "id_town_hall");
        new org.akropia.page.ColonyJobPage(getContext()).verifyIndoorJob(0,
                org.akropia.model.ConstructionType.TOWN_HALL, 0);
        colony.verifyWorkerMovementThirds(0, 2);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));
        colony.verifyColonyPresent("New Amsterdam", true);
    }

    @Test
    @Tag("local")
    void TC_13_town_center_returns_worker_and_cancel_preserves_work()
            throws Exception {
        // Open the colony with its sole resident working the western field.
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.verifyWorkerMovementThirds(0, 3);
        colony.verifyNumberOfUnitsAtPier(1);
        colony.rememberWorld();

        // Cancel over the town: no movement, work or stock changes.
        colony.moveFieldWorkerToTownCenter(0, true);
        colony.verifyWorkerDropDialogVisible(false);
        colony.verifyWorldUnchanged();
        colony.verifyFieldWorker(0, Location.of(23, 16), 4);

        // Release over the town: return as a free unit and pay the road cost.
        colony.moveFieldWorkerToTownCenter(0, false);
        colony.verifyFieldWorkerReturnedToTown(0, Direction.west);
        colony.verifyWorkerMovementThirds(0, 2);
        colony.verifyNumberOfUnitsAtPier(2);
        colony.verifyColonyPresent("New Amsterdam", true);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));
    }
}
