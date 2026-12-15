package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;

import org.testfx.util.WaitForAsyncUtils;

import javafx.scene.Node;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.skin.RadioButtonSkin;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Border;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.Window;

/** Observations of the menu actually opened by a player gesture. */
public final class ContextMenuPage extends AbstractScreen {
    public ContextMenuPage(final TestContext context) {
        super(context);
    }

    private ContextMenu menu() {
        return (ContextMenu) Window.getWindows().stream().filter(
                window -> window instanceof ContextMenu && window.isShowing())
                .findFirst().orElseThrow();
    }

    public void verifyPaperMenuWithoutShortcuts(final String firstAction) {
        WaitForAsyncUtils.waitForAsyncFx(5000, () -> {
            final Region panel = (Region) menu().getSkin().getNode();
            assertEquals(Color.web("#fff9ec"),
                    panel.getBackground().getFills().get(0).getFill());
            assertNotNull(panel.getShape());
            assertEquals(firstAction, menu().getItems().get(1).getText());
            assertTrue(panel.lookupAll(".accelerator-text").isEmpty());
            for (final javafx.scene.Node node : panel.lookupAll(".label")) {
                final Label label = (Label) node;
                assertEquals("Playpen Sans", label.getFont().getFamily());
                assertEquals(14, label.getFont().getSize());
                assertFalse(label.getFont().getStyle().contains("Bold"));
                assertTrue(label.getWidth() >= label.prefWidth(-1) - 1);
            }
            return null;
        });
    }

    public void hoverItem(final String selector) {
        getRobot().moveTo(menu().getSkin().getNode().lookup(selector));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void clickUnitHeading() {
        getRobot().clickOn("#unitContextTitle");
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyUnitMenu(final int unitId) {
        getRobot().interact(() -> verifyUnitMenu(expectedUnitLabel(unitId)));
    }

    private void verifyUnitMenu(final String expectedTitle) {
        final ContextMenu popup = menu();
        assertTrue(popup.getItems().get(0) instanceof SeparatorMenuItem);
        assertEquals(1, popup.getItems().stream()
                .filter(SeparatorMenuItem.class::isInstance).count());
        final Region panel = (Region) popup.getSkin().getNode();
        final Region heading = (Region) panel.lookup("#unitContextTitle");
        assertSame(heading,
                ((SeparatorMenuItem) popup.getItems().get(0)).getContent());
        assertEquals(expectedTitle,
                ((Label) heading.lookup(".label")).getText());
        assertTrue(heading.isMouseTransparent());
        assertFalse(heading.isFocusTraversable());
        assertEquals(1, heading.lookupAll(".separator").size());
        assertEquals(Color.TRANSPARENT,
                heading.getBackground().getFills().get(0).getFill(),
                "The heading must not acquire a selection fill");
        assertEquals(Color.BLACK,
                ((Label) heading.lookup(".label")).getTextFill());
        assertEquals(Color.BLACK,
                panel.getBorder().getStrokes().get(0).getTopStroke());
        for (final Node row : panel.lookupAll(".menu-item")) {
            verifyNoFrame((Region) row);
        }
        for (final Node button : panel
                .lookupAll(".unit-command-item .button")) {
            verifyNoFrame((Region) button);
        }
    }

    private void verifyNoFrame(final Region row) {
        final Border border = row.getBorder();
        if (border != null) {
            assertTrue(border.getImages().isEmpty(),
                    "Unexpected frame image on " + row.getId());
            border.getStrokes().forEach(stroke -> {
                assertEquals(Color.TRANSPARENT, stroke.getTopStroke());
                assertEquals(Color.TRANSPARENT, stroke.getBottomStroke());
                assertEquals(Color.TRANSPARENT, stroke.getLeftStroke());
                assertEquals(Color.TRANSPARENT, stroke.getRightStroke());
            });
        }
    }

    public void verifyUnitChoices() {
        getRobot().interact(() -> {
            final java.util.Set<Node> choices = getNodeFinder()
                    .lookup(".unit-choice").queryAll();
            assertTrue(choices.size() > 1);
            for (final Node choice : choices) {
                verifyNoFrame((Region) choice);
            }
        });
    }

    public void verifyUnframedProduction() {
        getRobot().interact(() -> {
            final java.util.Set<RadioButton> choices = getNodeFinder()
                    .lookup(".production-menu-item .field-output-choice")
                    .queryAllAs(RadioButton.class);
            assertFalse(choices.isEmpty());
            for (final RadioButton choice : choices) {
                verifyNoFrame(choice);
                assertEquals(RadioButtonSkin.class,
                        choice.getSkin().getClass());
            }
            assertTrue(choices.stream().anyMatch(RadioButton::isSelected));
        });
    }

    public void verifyCompactUnitMenu(final int unitId,
            final String expectedTitle, final double expectedActionGap)
            throws Exception {
        WaitForAsyncUtils.waitForAsyncFx(5000, () -> {
            verifyUnitMenu(expectedUnitLabel(unitId, expectedTitle));
            final Node panel = menu().getSkin().getNode();
            final javafx.scene.Node move = panel.lookup("#move");
            final javafx.scene.Node goTo = panel.lookup("#goToUnit");
            final javafx.geometry.Bounds first = move
                    .localToScreen(move.getBoundsInLocal());
            final javafx.geometry.Bounds next = goTo
                    .localToScreen(goTo.getBoundsInLocal());
            assertTrue(next.getMinY() >= first.getMaxY(),
                    "Command rows must not overlap");
            assertEquals(expectedActionGap, next.getMinY() - first.getMaxY(),
                    0.01, "Gap includes both menu-item borders and padding");
            return null;
        });
    }

    public void verifyOpenMenuCount(final int expected) throws Exception {
        WaitForAsyncUtils.waitForAsyncFx(5000, () -> {
            assertEquals(expected,
                    Window.getWindows().stream()
                            .filter(window -> window instanceof ContextMenu
                                    && window.isShowing())
                            .count());
            return null;
        });
    }

    public void verifyDrawnSelection(final String selector) throws Exception {
        WaitForAsyncUtils.waitForAsyncFx(5000, () -> {
            final ContextMenu popup = menu();
            final Region selected = (Region) popup.getSkin().getNode()
                    .lookup(selector);
            Region row = selected;
            if (selected instanceof javafx.scene.control.Button) {
                verifyNoFrame(selected);
                row = (Region) selected.getParent().getParent();
                assertTrue(row.getStyleClass().contains("unit-command-item"));
            }
            assertEquals(Color.web("#dfbd91"),
                    row.getBackground().getFills().get(0).getFill());
            if (popup.getStyleClass().contains("unit-actions-menu")) {
                verifyNoFrame(row);
            } else {
                assertEquals(Color.BLACK,
                        row.getBorder().getStrokes().get(0).getTopStroke());
            }
            for (final javafx.scene.Node node : row.lookupAll(".label")) {
                assertEquals(Color.BLACK, ((Label) node).getTextFill(),
                        "Focused action stays readable in black ink");
            }
            assertTrue(row.getShape() instanceof javafx.scene.shape.SVGPath);
            assertTrue(
                    ((javafx.scene.shape.SVGPath) row.getShape()).getContent()
                            .contains("Q"),
                    "Selection has curved freehand edges");
            assertTrue(row.getBorder().getStrokes().get(0).getTopStyle()
                    .getDashArray().isEmpty());
            return null;
        });
    }

    public void verifyShortcut(final String selector, final String expectedKey)
            throws Exception {
        WaitForAsyncUtils.waitForAsyncFx(5000, () -> {
            final javafx.scene.control.Button button = (javafx.scene.control.Button) menu()
                    .getSkin().getNode().lookup(selector);
            final Label key = (Label) button.lookup(".unit-action-shortcut");
            assertEquals(expectedKey, key.getText());
            assertTrue(key.isVisible());
            assertNotNull(key.getShape());
            assertEquals(Color.BLACK,
                    key.getBorder().getStrokes().get(0).getTopStroke());
            final Label caption = (Label) button.lookup(".unit-action-caption");
            assertFalse(caption.getText().contains("("));
            assertTrue(caption.localToScreen(caption.getBoundsInLocal())
                    .getMaxX() < key.localToScreen(key.getBoundsInLocal())
                            .getMinX());
            assertTrue(caption
                    .getHeight() >= caption.prefHeight(caption.getWidth()) - 1);
            assertTrue(key.getWidth() >= key.prefWidth(-1) - 1);
            assertTrue(
                    button.getHeight() <= button.prefHeight(button.getWidth())
                            + 1,
                    "Command height is measured at the available menu width");
            return null;
        });
    }

    public void captureMenu(final String fileName) throws Exception {
        capture(menu().getSkin().getNode(), fileName);
    }

    public void captureProduction(final String fileName) throws Exception {
        capture(getNodeFinder().lookup(".production-menu-item").query()
                .getScene().getRoot(), fileName);
    }

    private void capture(final Node panel, final String fileName)
            throws Exception {
        final Path output = Path.of("target", "warehouse-qa", fileName);
        Files.createDirectories(output.getParent());
        getRobot().robotContext().getCaptureSupport()
                .saveImage(getRobot().capture(panel).getImage(), output);
    }

    public void escape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyClosed() {
        assertFalse(Window.getWindows().stream().anyMatch(
                window -> window instanceof ContextMenu && window.isShowing()));
    }
}
