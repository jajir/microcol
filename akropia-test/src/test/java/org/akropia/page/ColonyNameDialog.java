package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import org.akropia.gui.screen.colony.PanelColonyName;
import org.akropia.model.Colony;
import org.akropia.model.Location;
import org.akropia.model.Unit;
import org.testfx.util.WaitForAsyncUtils;

import javafx.css.PseudoClass;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

public final class ColonyNameDialog extends AbstractScreen {

    public ColonyNameDialog(final TestContext context) {
        super(context);
    }

    private TextField input() {
        return getNodeFinder().lookup("#colonyNameInput")
                .queryAs(TextField.class);
    }

    public void enterName(final String value) {
        getRobot().clickOn(input()).push(KeyCode.END)
                .eraseText(input().getText().length()).write(value);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void generate() throws TimeoutException {
        final String previous = input().getText();
        clickOnButtonWithId("colonyNameGenerate");
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> WaitForAsyncUtils
                .asyncFx(() -> !previous.equals(input().getText())).get());
    }

    public void save() {
        clickOnButtonWithId("colonyNameSave");
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void cancel() {
        clickOnButtonWithId("colonyNameCancel");
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void escape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void confirmWithEnter() throws TimeoutException {
        final TextField name = input();
        final javafx.stage.Window dialog = name.getScene().getWindow();
        getRobot().clickOn(name).push(KeyCode.ENTER);
        // A visible colony and a closed naming dialog are the navigation
        // boundary. Openbox may still consume the first click to activate
        // the owner, so use the passive status bar before a command or drag.
        WaitForAsyncUtils.waitFor(10, TimeUnit.SECONDS, () -> WaitForAsyncUtils
                .asyncFx(() -> !dialog.isShowing()
                        && getPrimaryStage().getScene().lookup(
                                "#" + PanelColonyName.COLONY_NAME_ID) != null)
                .get());
        WaitForAsyncUtils.waitForFxEvents();
        if (!getPrimaryStage().isFocused()) {
            getRobot().clickOn("#statusBar");
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    public void verifyDraft(final String expected) {
        assertEquals(expected, input().getText());
    }

    public void verifyValidation(final String expectedMessage,
            final boolean expectedInvalid) {
        assertEquals(expectedMessage,
                getLabeledById("colonyNameError").getText());
        assertEquals(expectedInvalid,
                getButtonById("colonyNameSave").isDisabled());
        assertEquals(expectedInvalid, input().getPseudoClassStates()
                .contains(PseudoClass.getPseudoClass("invalid")));
    }

    public void verifyFoundingUnchanged(final Unit founder,
            final Location expectedLocation, final int expectedMoves,
            final int expectedCount, final int expectedNextId) {
        assertTrue(founder.isAtPlaceLocation());
        assertEquals(expectedLocation, founder.getLocation());
        assertEquals(expectedMoves, founder.getActionPoints());
        assertEquals(expectedCount, getModel().getColonies().size());
        assertEquals(expectedNextId, getModel().save().getNextColonyId());
        assertTrue(getModel().getColonyAt(expectedLocation).isEmpty());
    }

    public void verifyFounded(final Unit founder, final int expectedId,
            final String expectedName, final Location expectedLocation,
            final int expectedCount) {
        final Colony colony = getModel().getColonyById(expectedId)
                .orElseThrow();
        assertEquals(expectedName, colony.getName());
        assertEquals(expectedLocation, colony.getLocation());
        assertSame(founder.getOwner(), colony.getOwner());
        assertTrue(colony.getColonyFields().stream()
                .anyMatch(field -> field.getUnit().orElse(null) == founder));
        assertEquals(expectedCount, getModel().getColonies().size());
        assertEquals(expectedName, getLabeledById("colonyName").getText());
    }

    public void verifyStoredName(final int expectedId,
            final String expectedName) {
        assertEquals(expectedName,
                getModel().getColonyById(expectedId).orElseThrow().getName());
    }
}
