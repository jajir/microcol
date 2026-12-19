package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.testfx.util.WaitForAsyncUtils;

import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;

/** The prologue and the captain's conversations are two different surfaces. */
public final class GuidePage extends AbstractScreen {
    public GuidePage(TestContext context) {
        super(context);
    }

    public void next() {
        clickOnButtonWithId("prologueNext");
    }

    public void back() {
        clickOnButtonWithId("prologueBack");
    }

    public void skip() {
        clickOnButtonWithId("prologueSkip");
    }

    public void accept() {
        clickOnButtonWithId("guideAccept");
    }

    public void help() {
        clickOnButtonWithId("guideHelp");
    }

    public void escape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyPage(int number, String player, String title,
            String story, String next) {
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().interact(() -> {
            assertEquals(number + " / 3",
                    getLabeledById("prologueProgress").getText());
            assertTrue(
                    getLabeledById("prologueHeir").getText().contains(player));
            assertEquals(title, getLabeledById("prologueTitle").getText());
            assertTrue(
                    getLabeledById("prologueStory").getText().contains(story));
            assertEquals(next, getButtonById("prologueNext").getText());
            assertEquals(number == 1,
                    getButtonById("prologueBack").isDisabled());
            assertTrue(
                    getNodeFinder().lookup("#rightPanel").queryAll().isEmpty());
            verifyIllustration("prologueArt", 500);
            verifyInWindow("prologueStory", "prologueSkip", "prologueBack",
                    "prologueNext");
        });
    }

    public void verifyConversation(String speaker, String title,
            String instruction) throws TimeoutException {
        WaitForAsyncUtils.waitFor(10, TimeUnit.SECONDS, () -> !getNodeFinder()
                .lookup("#guideDialog").queryAll().isEmpty());
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().interact(() -> {
            assertEquals(speaker, getLabeledById("guideName").getText());
            assertEquals(title, getLabeledById("guideTitle").getText());
            assertFalse(getLabeledById("guideQuote").getText().isBlank());
            String action = getLabeledById("guideAction").getText();
            assertTrue(action.contains(instruction), action);
            assertTrue(
                    getNodeFinder().lookup("#prologue").queryAll().isEmpty());
            verifyIllustration("guidePortrait", 190);
            verifyInWindow("guideQuote", "guideAction", "guideHelp",
                    "guideAccept");
        });
    }

    private void verifyIllustration(String id, int minWidth) {
        ImageView art = getNodeFinder().lookup("#" + id)
                .queryAs(ImageView.class);
        assertNotNull(art.getImage());
        assertFalse(art.getImage().isError());
        assertTrue(art.isPreserveRatio());
        assertTrue(art.getBoundsInLocal().getWidth() >= minWidth,
                art.getBoundsInLocal().toString());
        verifyInWindow(id);
    }

    private void verifyInWindow(String... ids) {
        for (String id : ids) {
            Node node = getNodeFinder().lookup("#" + id).query();
            var box = node.localToScene(node.getLayoutBounds());
            assertTrue(
                    node.isVisible() && box.getMinX() >= -1
                            && box.getMinY() >= -1
                            && box.getMaxX() <= node.getScene().getWidth() + 1
                            && box.getMaxY() <= node.getScene().getHeight() + 1,
                    id + " " + box);
        }
    }

    public void verifyMapUnobstructed() {
        WaitForAsyncUtils.waitForFxEvents();
        assertFalse(getNodeFinder().lookup("#rightPanel").queryAll().isEmpty());
        assertTrue(getNodeFinder().lookup("#prologue").queryAll().isEmpty());
        assertTrue(getNodeFinder().lookup("#guideDialog").queryAll().isEmpty());
    }
}
