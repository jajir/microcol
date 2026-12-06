package org.akropia.test;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.gui.FileSelectingService;
import org.akropia.gui.screen.game.gamepanel.SelectedUnitManager;
import org.akropia.model.Location;
import org.akropia.model.Unit;
import org.akropia.page.ColonyNameDialog;
import org.akropia.page.ColonyScreen;
import org.akropia.page.GamePage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

/**
 * Founding and renaming preserve identity and only commit confirmed valid
 * names.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_20_F02_colony_names_test extends AbstractAkropiaTest {

    private static final File testFileName = new File(
            "src/test/scenarios/F02-founding-colony.akropia");
    private static final Location FOUNDING_LOCATION = Location.of(19, 11);
    private static final Location DELFT_LOCATION = Location.of(22, 12);

    @Start
    private void start(final Stage primaryStage) throws Exception {
        initialize(primaryStage, getClass(), testFileName);
    }

    @Test
    @Tag("local")
    void TC_01_cancel_and_escape_leave_founder_and_map_unchanged()
            throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final Unit founder = getContext()
                .getClassFromGuice(SelectedUnitManager.class).getSelectedUnit()
                .orElseThrow();

        // Suggestions and draft edits do not create a colony or consume an ID.
        final ColonyNameDialog dialog = game.foundColony();
        dialog.verifyDraft("Massalia");
        dialog.generate();
        dialog.verifyDraft("Emporion");
        dialog.generate();
        dialog.verifyDraft("Alalia");
        dialog.enterName("Unbuilt town");
        dialog.verifyFoundingUnchanged(founder, FOUNDING_LOCATION, 1, 3, 3);
        dialog.cancel();
        dialog.verifyFoundingUnchanged(founder, FOUNDING_LOCATION, 1, 3, 3);

        // Escape has the same cancellation contract, and suggestions restart.
        final ColonyNameDialog reopened = game.foundColony();
        reopened.verifyDraft("Massalia");
        reopened.escape();
        reopened.verifyFoundingUnchanged(founder, FOUNDING_LOCATION, 1, 3, 3);
    }

    @Test
    @Tag("local")
    void TC_02_found_unicode_name_and_reload_same_identity() throws Exception {
        final File savedFile = getContext()
                .getClassFromGuice(org.akropia.model.game.po.SavedGames.class)
                .target("colony-name.akropia");
        final FileSelectingService files = getContext()
                .getClassFromGuice(FileSelectingService.class);
        when(files.loadFile(any(File.class))).thenReturn(testFileName,
                savedFile);
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final Unit founder = getContext()
                .getClassFromGuice(SelectedUnitManager.class).getSelectedUnit()
                .orElseThrow();

        // The entered Unicode name is trimmed only when confirmed.
        final ColonyNameDialog dialog = game.foundColony();
        dialog.enterName("  Nová Praha 🌊  ");
        dialog.verifyDraft("  Nová Praha 🌊  ");
        dialog.confirmWithEnter();
        dialog.verifyFounded(founder, 3, "Nová Praha 🌊", FOUNDING_LOCATION, 4);
        final ColonyScreen colony = ColonyScreen.of(getContext(),
                "Nová Praha 🌊");
        colony.verifyNumberOfUnitsOnFields(1);

        // Save and reload preserve the name, ID, owner and assigned founder.
        colony.captureDialog("closeButtonId", "save-colony-before-close.png");
        final GamePage afterFounding = colony.close();
        afterFounding.saveGame(savedFile);
        afterFounding.verifySavedGame(savedFile);
        final ColonyScreen restored = afterFounding.exitToMenu().loadGame()
                .openColonyAt(FOUNDING_LOCATION, "Nová Praha 🌊");
        new ColonyNameDialog(getContext()).verifyFounded(
                getContext().getModel().getUnitById(founder.getId()), 3,
                "Nová Praha 🌊", FOUNDING_LOCATION, 4);
        restored.verifyNumberOfUnitsOnFields(1);
    }

    @Test
    @Tag("local")
    void TC_03_duplicate_name_is_red_and_rename_is_explicit() throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final ColonyScreen colony = game.openColonyAt(DELFT_LOCATION, "Delft");

        // Only hovering the editable colony name underlines its text.
        colony.hoverColonyName(false);
        colony.verifyColonyNameUnderline(false);
        colony.hoverColonyName(true);
        colony.verifyColonyNameUnderline(true);
        colony.hoverColonyName(false);
        colony.verifyColonyNameUnderline(false);

        // A duplicate is visibly rejected without changing the stored name.
        final ColonyNameDialog dialog = colony.rename();
        dialog.enterName(" new AMSTERDAM ");
        dialog.verifyValidation(
                "A colony with this name already exists. Choose another name.",
                true);
        dialog.verifyStoredName(1, "Delft");
        dialog.captureDialog("colonyNameError", "duplicate-name.png");
        dialog.generate();
        dialog.verifyDraft("Massalia");
        dialog.verifyValidation("", false);
        dialog.cancel();
        colony.verifyColonyName("Delft");

        // A valid edited name is saved on the same colony, without extra
        // confirmation.
        final ColonyNameDialog rename = colony.rename();
        rename.enterName("  Přístav svobody  ");
        rename.save();
        rename.verifyStoredName(1, "Přístav svobody");
        colony.verifyColonyName("Přístav svobody");
    }

    @Test
    @Tag("local")
    void TC_04_blank_and_overlong_names_cannot_be_saved() throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final ColonyNameDialog dialog = game.foundColony();

        // Empty and overlong input remain editable but cannot be committed.
        dialog.enterName("   ");
        dialog.verifyValidation("Enter a colony name.", true);
        dialog.enterName("A".repeat(65));
        dialog.verifyValidation("Use at most 64 characters.", true);
        dialog.enterName("A".repeat(64));
        dialog.verifyValidation("", false);
        dialog.save();
        ColonyScreen.of(getContext(), "A".repeat(64)).close();

        // Founding on the occupied tile remains unavailable.
        game.verifyThatBuildColonyButtonIsHidden();
        getContext().getRobot().push(javafx.scene.input.KeyCode.B);
        org.testfx.util.WaitForAsyncUtils.waitForFxEvents();
        game.verifyThatStatusBarContains(
                "Select a colonist with movement remaining");
    }

    @Test
    @Tag("local")
    void TC_05_changed_founder_rejects_stale_confirmation() throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final Unit founder = getContext()
                .getClassFromGuice(SelectedUnitManager.class).getSelectedUnit()
                .orElseThrow();
        final ColonyNameDialog dialog = game.foundColony();

        // Simulate a concurrent move while the naming decision is open.
        getContext().getRobot()
                .interact(() -> founder.placeToLocation(Location.of(18, 11)));
        dialog.save();
        dialog.verifyValidation(
                "The colony or founding unit changed. Nothing was changed. Cancel and try again.",
                false);
        dialog.verifyFoundingUnchanged(founder, Location.of(18, 11), 1, 3, 3);
        dialog.cancel();
    }

    @Test
    @Tag("local")
    void TC_06_unit_names_remain_visible_after_save_and_load()
            throws Exception {
        final File saved = getContext()
                .getClassFromGuice(org.akropia.model.game.po.SavedGames.class)
                .target("unit-names.akropia");
        final FileSelectingService files = getContext()
                .getClassFromGuice(FileSelectingService.class);
        when(files.loadFile(any(File.class))).thenReturn(testFileName, saved);
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final String workerName = getContext().getModel().getUnitById(0)
                .getName().orElseThrow();
        final String shipName = getContext().getModel().getUnitById(3).getName()
                .orElseThrow();

        // Select a worker and a ship: identity and type are both visible.
        game.selectMapUnit(0);
        game.verifyUnitIdentity(0, workerName, "Free Colonist");
        game.selectMapUnit(3);
        game.verifyUnitIdentity(3, shipName, "Galleon");

        // Saving and loading preserves each name rather than drawing a new one.
        game.saveGame(saved);
        game.verifySavedGame(saved);
        final GamePage restored = game.exitToMenu().loadGame();
        restored.selectMapUnit(0);
        restored.verifyUnitIdentity(0, workerName, "Free Colonist");
        restored.selectMapUnit(3);
        restored.verifyUnitIdentity(3, shipName, "Galleon");
    }
}
