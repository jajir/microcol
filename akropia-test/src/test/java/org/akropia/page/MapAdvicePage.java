package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import org.testfx.util.WaitForAsyncUtils;

import javafx.scene.input.KeyCode;
import javafx.scene.layout.Region;

/** Player actions and observations on the inline map advice. */
public final class MapAdvicePage extends AbstractScreen {
    public MapAdvicePage(TestContext context) {
        super(context);
    }

    public void toggle() {
        clickOnButtonWithId("adviceToggle");
    }

    public void toggleByKeyboard() {
        var button = getButtonById("adviceToggle");
        revealGameContent(button);
        getRobot().interact(button::requestFocus);
        getRobot().push(KeyCode.SPACE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void follow() {
        clickOnButtonWithId("adviceMore");
    }

    public void dismiss() {
        clickOnButtonWithId("adviceDismiss");
    }

    public void verifyHidden() {
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().interact(() -> {
            var card = getNodeFinder().lookup("#mapAdvice")
                    .queryAs(Region.class);
            assertFalse(card.isVisible());
            assertFalse(card.isManaged());
        });
    }

    public void verifyCard(String title, boolean expanded) {
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().interact(() -> {
            var card = getNodeFinder().lookup("#mapAdvice")
                    .queryAs(Region.class);
            assertTrue(card.isVisible() && card.isManaged(), title);
            assertEquals(title, getButtonById("adviceToggle").getText());
            var details = getLabeledById("adviceBody").getParent();
            assertEquals(expanded, details.isVisible());
            assertEquals(expanded, details.isManaged());
            var panel = getNodeFinder().lookup("#floatingMapPanel").query();
            assertTrue(
                    card.localToScene(card.getLayoutBounds()).getMaxX() <= panel
                            .localToScene(panel.getLayoutBounds()).getMaxX(),
                    "Advice must fit the map panel");
        });
    }

    public void verifyText(String speaker, String... fragments) {
        getRobot().interact(() -> {
            assertEquals(speaker, getLabeledById("adviceFriend").getText());
            String message = getLabeledById("adviceBody").getText();
            for (String fragment : fragments) {
                assertTrue(message.contains(fragment), message);
            }
        });
    }
}
