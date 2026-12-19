package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Comparator;
import java.util.List;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.AccessibleAttribute;
import javafx.scene.control.Labeled;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.MenuButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.FlowPane;
import org.akropia.model.Calendar.Season;
import org.testfx.util.WaitForAsyncUtils;

/** Interactions and observations of the real 07B game toolbar. */
public final class GameToolbarPage extends AbstractScreen {
    private static final List<String> IDS = List.of("coloniesMenu", "congress",
            "center", "statistics", "turnReport", "goals", "help", "europe",
            "nextTurn", "retire", "exit");

    public GameToolbarPage(final TestContext context) {
        super(context);
    }

    public void verifyNoHoverPopup() {
        getRobot().interact(() -> {
            final javafx.scene.Parent root = getLabeledById("retire").getScene()
                    .getRoot();
            for (final javafx.scene.Node node : root.lookupAll("*")) {
                if (node instanceof javafx.scene.control.Control) {
                    assertNull(
                            ((javafx.scene.control.Control) node).getTooltip(),
                            node.getClass().getSimpleName() + " #"
                                    + node.getId());
                }
            }
            assertTrue(javafx.stage.Window.getWindows().stream().noneMatch(
                    window -> window instanceof javafx.scene.control.Tooltip
                            && window.isShowing()));
        });
    }

    public void hoverRetire() {
        hover("retire");
        getRobot().sleep(1500);
    }

    public void hover(final String id) {
        getRobot().moveTo("#" + id);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void focusCenterWithTab() {
        getRobot().push(KeyCode.I);
        getRobot().push(KeyCode.ESCAPE);
        getRobot().push(KeyCode.TAB);
        getRobot().push(KeyCode.TAB);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void focusMapHeadingWithKeyboard() {
        getRobot().moveTo("#canvas");
        getRobot().push(KeyCode.I, KeyCode.ESCAPE);
        getRobot().press(KeyCode.SHIFT).push(KeyCode.TAB)
                .release(KeyCode.SHIFT);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void leaveMapHeading() {
        getRobot().interact(
                () -> getNodeFinder().lookup("#canvas").query().requestFocus());
        moveOutsideMapHeading();
    }

    public void moveOutsideMapHeading() {
        final Bounds title = getLabeledById("mapHeading")
                .localToScreen(getLabeledById("mapHeading").getLayoutBounds());
        getRobot().moveTo(title.getMaxX() + 8, title.getCenterY());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyMapHeading(final String expected, final boolean focused) {
        getRobot().interact(() -> {
            final Labeled heading = getLabeledById("mapHeading");
            assertEquals(expected, heading.getText());
            assertEquals(focused, heading.isFocused());
            verifyHeading(getNodeFinder().lookup(".screen-toolbar")
                    .queryAs(javafx.scene.layout.Region.class));
        });
    }

    public void verifyHeading(final javafx.scene.layout.Region toolbar) {
        final javafx.scene.control.Label heading = (javafx.scene.control.Label) toolbar
                .lookup(".screen-title");
        if (heading.getText().isEmpty()) {
            assertFalse(heading.isVisible());
            assertFalse(heading.isManaged());
            return;
        }
        assertTrue(heading.isVisible());
        assertTrue(heading.isManaged());
        assertTrue(
                heading.getWidth() + 1 >= Math.min(heading.prefWidth(-1),
                        heading.maxWidth(-1)),
                "The heading retains space for its text");
        assertEquals("Playpen Sans", heading.getFont().getFamily());
        assertEquals("Regular", heading.getFont().getStyle());
        assertEquals(28, heading.getFont().getSize());
        final Bounds frame = toolbar.localToScene(toolbar.getLayoutBounds());
        final Bounds title = heading.localToScene(heading.getLayoutBounds());
        final Node actions = toolbar.lookup(".screen-actions");
        final Bounds actionBounds = actions
                .localToScene(actions.getLayoutBounds());
        final Node content = toolbar.lookup(".game-bar-content");
        final Bounds inner = content.localToScene(content.getLayoutBounds());
        assertTrue(frame.contains(inner),
                "The header input surface must stay inside the visible toolbar");
        assertTrue(frame.contains(actionBounds),
                "Toolbar actions must not cover the map below the header");
        assertEquals(inner.getMinX(), title.getMinX(), 1);
        assertTrue(title.getMaxX() <= actionBounds.getMinX());
        assertTrue(title.getMinY() >= frame.getMinY());
        assertTrue(title.getMaxY() <= frame.getMaxY());
        final Node rightmost = toolbar.lookupAll(".button").stream()
                .filter(node -> node.isVisible() && node.isManaged())
                .max(Comparator.comparingDouble(node -> node
                        .localToScene(node.getLayoutBounds()).getMaxX()))
                .orElse(null);
        final Bounds right = rightmost == null ? actionBounds
                : rightmost.localToScene(rightmost.getLayoutBounds());
        assertEquals(inner.getMaxX(), right.getMaxX(), 1);
        if (rightmost != null) {
            verifyHeadingBottom(heading, rightmost);
        }
    }

    static void verifyHeadingBottom(final Labeled heading, final Node button) {
        // A node snapshot can resize the game to its preferred dimensions.
        // Compare both marks in one frame at the actual window size.
        final PixelReader pixels = snapshotScene(heading.getScene())
                .getPixelReader();
        final Bounds frame = button.localToScene(button.getLayoutBounds());
        final Node text = heading.lookup(".text");
        final Bounds letters = text.localToScene(text.getLayoutBounds());
        final int bottom = (int) frame.getMaxY();
        assertEquals(inkBottom(pixels, frame, bottom),
                inkBottom(pixels, letters, bottom), 1.5,
                "The visible title must end level with the button frame: "
                        + heading.getText());
    }

    private static double inkBottom(final PixelReader pixels,
            final Bounds bounds, final int bottom) {
        for (int y = bottom; y >= bounds.getCenterY(); y--) {
            for (int x = (int) bounds.getMinX(); x < bounds.getMaxX(); x++) {
                if (pixels.getColor(x, y).getBrightness() < 0.5) {
                    return y;
                }
            }
        }
        throw new IllegalStateException("No ink in " + bounds);
    }

    public void activateFocusedButton() {
        getRobot().push(KeyCode.SPACE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyUnitUnchanged(final int id, final int movement,
            final int turn) {
        assertEquals(id, getContext().getClassFromGuice(
                org.akropia.gui.screen.game.gamepanel.SelectedUnitManager.class)
                .getSelectedUnit().orElseThrow().getId());
        assertEquals(movement, getModel().getUnitById(id).getActionPoints());
        assertEquals(turn, getModel().getCalendar().getNumberOfPlayedTurns());
    }

    public void toggleRoutePlannerWithKeyboard() {
        getRobot().push(KeyCode.SHIFT, KeyCode.T);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void openColoniesWithKeyboard() {
        getRobot().moveTo("#labelEra");
        getRobot().push(KeyCode.I);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void dismissColonies(final boolean outside) {
        if (outside) {
            getRobot().clickOn("#labelEra");
        } else {
            getRobot().push(KeyCode.ESCAPE);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void chooseFirstColony() {
        getRobot().push(KeyCode.DOWN);
        WaitForAsyncUtils.waitForFxEvents();
        // Release before waiting for the colony to render, avoiding native
        // key repeat activating the newly focused colony-name control.
        getRobot().interact(() -> {
            final javafx.scene.robot.Robot keyboard = new javafx.scene.robot.Robot();
            keyboard.keyPress(KeyCode.ENTER);
            keyboard.keyRelease(KeyCode.ENTER);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyContentWidthLimit(final double maximumWidth) {
        final Node content = getNodeFinder()
                .lookup(".screen-toolbar > .game-bar-content").query();
        assertTrue(content.getLayoutBounds().getWidth() <= maximumWidth,
                "Toolbar content must preserve the shared width limit");
    }

    public void verifyControls(final boolean czech, final boolean iconsOnly) {
        getRobot().interact(() -> {
            final String[] labels = czech ? new String[] { "Kolonie", "Poznání",
                    "Vycentrovat", "Statistiky", "Hlášení", "Cíle", "Nápověda",
                    "Domovský přístav", "Další tah", "Ukončit", "Nabídka" }
                    : new String[] { "Colonies", "Knowledge", "Center",
                            "Statistics", "Report", "Objectives", "Help",
                            "Home port", "Next turn", "Retire", "Menu" };
            final FlowPane bar = getNodeFinder().lookup(".buttonPanel")
                    .queryAs(FlowPane.class);
            for (int i = 0; i < IDS.size(); i++) {
                final Labeled control = getLabeledById(IDS.get(i));
                assertEquals(labels[i], control.getText(), control.getId());
                assertEquals("Playpen Sans Regular",
                        control.getFont().getName());
                assertEquals(14, control.getFont().getSize(), 0.01);
                assertTrue(control.getGraphic() instanceof ImageView);
                assertTrue(control.getStyleClass()
                        .contains("game-toolbar-control"));
            }
            final double rowY = getLabeledById("center").getBoundsInParent()
                    .getCenterY();
            for (final Node node : bar.getChildren()) {
                if (!node.isManaged()) {
                    continue;
                }
                final Labeled control = (Labeled) node;
                assertEquals(
                        iconsOnly ? ContentDisplay.GRAPHIC_ONLY
                                : ContentDisplay.LEFT,
                        control.getContentDisplay(),
                        control.getId() + " within " + bar.getWidth()
                                + " px of toolbar content");
                assertEquals(control.getText(),
                        control.queryAccessibleAttribute(
                                AccessibleAttribute.TEXT),
                        control.getId() + " keeps its accessible name");
                final Node text = control.lookup(".text");
                if (iconsOnly) {
                    assertTrue(text == null || !text.isVisible(),
                            control.getId() + " hides its name");
                } else {
                    final Bounds iconBounds = control.getGraphic().localToScene(
                            control.getGraphic().getBoundsInLocal());
                    final Bounds textBounds = text
                            .localToScene(text.getBoundsInLocal());
                    assertTrue(iconBounds.getMaxX() < textBounds.getMinX(),
                            control.getId() + " name must follow its icon");
                    assertEquals(iconBounds.getCenterY(),
                            textBounds.getCenterY(), 2, control.getId()
                                    + " icon and name must share one row");
                }
                assertEquals(rowY, control.getBoundsInParent().getCenterY(), 1,
                        control.getId() + " remains in the only row");
                assertTrue(control.getHeight() <= 64, control.getId());
                assertTrue(control.getWidth() + 1 >= control.prefWidth(-1),
                        control.getId());
                final Bounds bounds = control
                        .localToScene(control.getBoundsInLocal());
                assertTrue(bounds.getMinX() >= 0
                        && bounds.getMaxX() <= bar.getScene().getWidth(),
                        control.getId());
                assertTrue(bounds.getMaxY() <= bar
                        .localToScene(bar.getLayoutBounds()).getMaxY() + 1);
            }
            final Node map = getNodeFinder().lookup("#canvas").query();
            assertTrue(
                    map.localToScene(map.getBoundsInLocal()).getMinY() >= bar
                            .localToScene(bar.getLayoutBounds()).getMaxY(),
                    "Toolbar controls stay above the map; only ink may overlap");
        });
    }

    public void verifySeason(final Season expected, final int accent) {
        getRobot().interact(() -> {
            assertEquals(expected,
                    getModel().getCalendar().getCurrentSeason().orElse(null));
            for (final String id : IDS) {
                final Image icon = ((ImageView) getLabeledById(id).getGraphic())
                        .getImage();
                assertEquals(96, icon.getWidth());
                assertEquals(96, icon.getHeight());
                int inkPixels = 0;
                int accentPixels = 0;
                for (int y = 0; y < 96; y++) {
                    for (int x = 0; x < 96; x++) {
                        final int pixel = icon.getPixelReader().getArgb(x, y);
                        inkPixels += pixel == (id.equals("exit")
                                || id.equals("congress") ? 0xff000000
                                        : 0xff302d27) ? 1 : 0;
                        accentPixels += pixel == accent ? 1 : 0;
                    }
                }
                assertTrue(inkPixels > 0, id + " retains ink");
                if (id.equals("exit")) {
                    assertEquals(0, accentPixels,
                            "Menu keeps black pen in both seasons");
                } else {
                    assertTrue(accentPixels > 0,
                            id + " has the current accent");
                }
                assertEquals(0, icon.getPixelReader().getArgb(0, 0));
            }
        });
    }

    public void verifyExplanation(final String expected,
            final String focusedId) {
        assertEquals(expected, getLabeledById("statusBarLabel").getText());
        if (focusedId != null) {
            assertEquals(focusedId,
                    getPrimaryStage().getScene().getFocusOwner().getId());
            final Labeled focused = getLabeledById(focusedId);
            assertFalse(focused.getBorder().getImages().isEmpty(),
                    "Keyboard focus must preserve the freehand frame");
            assertFalse(focused.isUnderline(),
                    "Focused buttons have no underline");
        }
    }

    public void verifyBeforeFirstColony() {
        getRobot().interact(() -> {
            for (final String id : List.of("coloniesMenu", "congress",
                    "tradeRoutePlanningToggle")) {
                final Node control = getNodeFinder().lookup("#" + id).query();
                assertFalse(control.isVisible(), id);
                assertFalse(control.isManaged(), id);
            }
            assertFalse(
                    ((MenuButton) getLabeledById("coloniesMenu")).isShowing());
            assertTrue(getLabeledById("help").isVisible());
            assertTrue(getLabeledById("europe").isVisible());
        });
    }

    public void verifyColonies(final boolean showing, final boolean empty,
            final String firstLabel) {
        final MenuButton menu = (MenuButton) getLabeledById("coloniesMenu");
        assertEquals(showing, menu.isShowing());
        assertEquals(firstLabel, menu.getItems().get(0).getText());
        assertEquals(empty, menu.getItems().get(0).isDisable());
        if (empty) {
            assertEquals(1, menu.getItems().size());
        }
    }
}
