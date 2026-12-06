package org.akropia.page;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.Node;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.VBox;

import org.akropia.gui.screen.menu.ButtonsPanelView;
import org.testfx.util.WaitForAsyncUtils;

public class WelcomePage extends AbstractMenuScreen {

    /** Main-menu buttons from top to bottom. */
    private static final List<String> MENU_IDS = List.of("buttonContinue",
            "buttonLoad", "buttonStartFreeGame", "buttonSetting", "buttonExit");

    public static WelcomePage of(final TestContext context) {
        return new WelcomePage(context);
    }

    WelcomePage(final TestContext context) {
        super(context);
        WaitForAsyncUtils.waitForFxEvents();
        verifyMainScreen();
    }

    public void resizeWindow(final double width, final double height) {
        getRobot().interact(() -> {
            getContext().getPrimaryStage().setWidth(width);
            getContext().getPrimaryStage().setHeight(height);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** The fixed bands and flexible sea use uninterrupted flat pigments. */
    public void verifyMenuPalette() {
        getRobot().interact(() -> {
            final WritableImage frame = snapshotScene(
                    getContext().getPrimaryStage().getScene());
            final int[] rows = { 6, (int) frame.getHeight() - 104,
                    (int) frame.getHeight() - 6 };
            final int[] colors = { 0xFFF9EC, 0x649B97, 0xC5C18A };
            for (int i = 0; i < rows.length; i++) {
                for (int x : new int[] { 10, 300, 389, 393,
                        (int) frame.getWidth() - 10 }) {
                    assertEquals(colors[i],
                            frame.getPixelReader().getArgb(x, rows[i])
                                    & 0xFFFFFF,
                            "Continuous menu pigment at " + x + "," + rows[i]);
                }
            }
        });
    }

    /** Check visible ink, not the title label's padded layout rectangle. */
    public void verifyCompactScenery(final int edgeHeight, final int sunBottom,
            final int reflectionBottom) {
        getRobot().interact(() -> {
            final WritableImage frame = snapshotScene(
                    getContext().getPrimaryStage().getScene());
            final int height = (int) frame.getHeight();
            final int width = (int) frame.getWidth();
            final int right = (width + Math.min(1440, width)) / 2 - 16;
            final Label title = getNodeFinder()
                    .lookup(".welcome-screen .main-title").queryAs(Label.class);
            assertNull(title.getGraphic(), "The title has no decorative waves");
            final Node letters = title.lookup(".text");
            final Bounds text = letters
                    .localToScene(letters.getBoundsInLocal());
            assertEquals(sunBottom,
                    lastInkRow(frame, (int) text.getMinX(),
                            (int) Math.ceil(text.getMaxX()), 0, edgeHeight - 4),
                    1, "The letters end at the sun's bottom contour");
            assertEquals(sunBottom,
                    lastInkRow(frame, right - 90, right + 1, 0, edgeHeight - 4),
                    1, "The sun stays at its fixed height");
            // The wider sun column can also contain the Map editor button.
            assertEquals(reflectionBottom,
                    lastInkRow(frame, right - 60, right - 24, edgeHeight + 4,
                            height - edgeHeight - 4),
                    1, "The short reflection does not stretch with the water");
            final int[] rows = { edgeHeight - 4, edgeHeight + 4,
                    height - edgeHeight - 4, height - edgeHeight + 4 };
            final int[] colors = { 0xFFF9EC, 0x649B97, 0x649B97, 0xC5C18A };
            for (int i = 0; i < rows.length; i++) {
                assertEquals(colors[i],
                        frame.getPixelReader().getArgb(10, rows[i]) & 0xFFFFFF,
                        "Equal fixed sky and ground bands");
            }
            final Node preview = getNodeFinder().lookup("#menu-demo-frame")
                    .query();
            final Bounds bounds = preview
                    .localToScene(preview.getBoundsInLocal());
            assertTrue(bounds.getMinY() >= edgeHeight);
            assertTrue(bounds.getMaxY() <= height - edgeHeight);
        });
    }

    static int lastInkRow(final WritableImage frame, final int left,
            final int right, final int top, final int bottom) {
        for (int y = bottom - 1; y >= top; y--) {
            for (int x = left; x < right; x++) {
                final int rgb = frame.getPixelReader().getArgb(x, y);
                if (((rgb >> 16) & 255) < 90 && ((rgb >> 8) & 255) < 90
                        && (rgb & 255) < 90) {
                    return y;
                }
            }
        }
        return -1;
    }

    public void setMenuColumnWidth(final double width) {
        getRobot().interact(() -> {
            final VBox column = getNodeFinder().lookup(".game-menu-inner")
                    .queryAs(VBox.class);
            column.setPrefWidth(width);
            column.setMaxWidth(width);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyOpeningControls(final boolean czech,
            final boolean iconsOnly) {
        getRobot().interact(() -> {
            final List<String> ids = MENU_IDS.stream()
                    .filter(id -> getButtonById(id).isVisible())
                    .collect(java.util.stream.Collectors.toList());
            // Load names the platform shortcut: Command on macOS, Ctrl
            // elsewhere.
            final String load = isMacPlatform() ? " (⌘O)" : " (Ctrl+O)";
            final List<String> labels = czech
                    ? List.of("Pokračovat", "Otevřít hru" + load, "Nová hra",
                            "Nastavení", "Ukončit hru")
                    : List.of("Continue", "Open Game" + load, "New Game",
                            "Setting", "Quit Akropia");
            // Each button keeps its artwork; column 1 is the retired
            // Recovery points entry (R-0376).
            final List<Integer> columns = List.of(0, 2, 4, 6, 7);
            final VBox column = getNodeFinder().lookup(".game-menu-inner")
                    .queryAs(VBox.class);
            assertEquals(ids.size(), menuEntries(column).size());
            final Node preview = getNodeFinder().lookup("#menu-demo-frame")
                    .query();
            final double menuLeft = preview
                    .localToScene(preview.getBoundsInLocal()).getMaxX() + 24;
            Bounds previous = null;
            for (int i = 0; i < ids.size(); i++) {
                // The developer-only Map editor (R-0435) stands outside the
                // column layout and has its own verification.
                final Button button = menuButton(column, i);
                assertEquals(ids.get(i), button.getId());
                final int originalIndex = MENU_IDS.indexOf(ids.get(i));
                assertEquals(labels.get(originalIndex), button.getText());
                assertEquals(labels.get(originalIndex),
                        button.getAccessibleText());
                assertNull(button.getTooltip());
                assertEquals("Playpen Sans Regular",
                        button.getFont().getName());
                assertEquals(14, button.getFont().getSize(), 0.01);
                assertEquals(new Insets(6, 3, 7, 3), button.getPadding());
                assertEquals(57, button.getHeight(), 0.01);
                assertTrue(button.getBorder().getImages().get(0).getImage()
                        .getUrl().endsWith("game-toolbar-frame.png"));
                final ImageView icon = (ImageView) button.getGraphic();
                assertEquals(32, icon.getFitWidth(), 0.01);
                assertEquals(32, icon.getFitHeight(), 0.01);
                assertEquals(columns.get(originalIndex) * 96,
                        icon.getViewport().getMinX(), 0.01);
                assertEquals(
                        iconsOnly ? ContentDisplay.GRAPHIC_ONLY
                                : ContentDisplay.LEFT,
                        button.getContentDisplay());
                final Bounds bounds = button
                        .localToScene(button.getBoundsInLocal());
                assertEquals(menuLeft, bounds.getMinX(), 0.01);
                assertTrue(bounds.getMaxX() <= button.getScene().getWidth());
                assertTrue(bounds.getMinY() >= 0);
                assertTrue(bounds.getMaxY() <= button.getScene().getHeight());
                if (previous != null) {
                    assertEquals(previous.getMinX(), bounds.getMinX(), 0.01);
                    assertEquals(8, bounds.getMinY() - previous.getMaxY(),
                            0.01);
                }
                if (!iconsOnly) {
                    final javafx.scene.text.Text text = (javafx.scene.text.Text) button
                            .lookup(".text");
                    assertEquals(button.getText(), text.getText());
                    assertEquals(Math.ceil(text.getLayoutBounds().getWidth()
                            + icon.getFitWidth() + button.getGraphicTextGap()
                            + button.getInsets().getLeft()
                            + button.getInsets().getRight()), button.getWidth(),
                            0.01, "Button fits its full label and icon");
                } else {
                    assertEquals(column.getWidth(), button.getWidth(), 0.01,
                            "Compact controls fit the available column");
                }
                previous = bounds;
            }
            final Label title = getNodeFinder()
                    .lookup(".welcome-screen .main-title").queryAs(Label.class);
            assertEquals("Akropia", title.getText());
            final Bounds titleBounds = title
                    .localToScene(title.getBoundsInLocal());
            final Button first = menuButton(column, 0);
            assertTrue(
                    titleBounds.getMaxY() < first
                            .localToScene(first.getBoundsInLocal()).getMinY(),
                    "Title precedes the buttons");
            assertNull(title.getGraphic());
        });
    }

    /**
     * The menu shows exactly these labels in order, without a separate Recovery
     * points entry. Load also names the platform shortcut: Command on macOS,
     * Ctrl elsewhere.
     *
     * @param labels expected labels, Load without its shortcut
     */
    public void verifyMenuEntries(final List<String> labels) {
        final String load = isMacPlatform() ? " (⌘O)" : " (Ctrl+O)";
        getRobot().interact(() -> {
            final VBox column = getNodeFinder().lookup(".game-menu-inner")
                    .queryAs(VBox.class);
            assertEquals(labels.size(), menuEntries(column).size());
            for (int i = 0; i < labels.size(); i++) {
                final Button button = menuButton(column, i);

                assertEquals(
                        labels.get(i) + (ButtonsPanelView.BUTTON_LOAD_ID
                                .equals(button.getId()) ? load : ""),
                        button.getText());
            }
            assertTrue(getNodeFinder().lookup("#buttonRecovery").queryAll()
                    .isEmpty(), "No separate Recovery points entry");
        });
    }

    /**
     * @return the entries the column lays out, without the developer-only Map
     *         editor placed beside Settings
     */
    private static java.util.List<Button> menuEntries(final VBox column) {
        return column.getChildren().stream().filter(Node::isManaged)
                .map(Button.class::cast)
                .collect(java.util.stream.Collectors.toList());
    }

    private static Button menuButton(final VBox column, final int index) {
        return menuEntries(column).get(index);
    }

    /** Move keyboard focus with Tab until the given menu button has it. */
    public void tabToMenuButton(final String id) {
        for (int i = 0; i <= 2 * MENU_IDS.size() && !isFocused(id); i++) {
            getRobot().push(KeyCode.TAB);
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    public void verifyMenuButtonFocused(final String id) {
        assertTrue(isFocused(id), id + " has keyboard focus");
    }

    private boolean isFocused(final String id) {
        final javafx.scene.Node owner = getContext().getPrimaryStage()
                .getScene().getFocusOwner();
        return owner != null && id.equals(owner.getId());
    }

    public void verifyContinueAvailable(final boolean expected) {
        verifyMenuGameButton("buttonContinue", expected);
    }

    public void deleteContinueFile() throws java.io.IOException {
        java.nio.file.Files.delete(getContext()
                .getClassFromGuice(
                        org.akropia.gui.dialog.PersistingService.class)
                .continueFile().toPath());
    }

    public void verifyLoadAvailable(final boolean expected) {
        verifyMenuGameButton("buttonLoad", expected);
    }

    private void verifyMenuGameButton(final String id, final boolean expected) {
        final Button button = getButtonById(id);
        assertEquals(expected, !button.isDisabled());
        assertEquals(expected, button.isVisible());
        assertEquals(expected, button.isManaged());
    }

    public void pressKeys(final KeyCode... keys) {
        getRobot().push(keys);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public SettingPage openSetting() {
        verifyMainScreen();
        clickOnButtonWithId(ButtonsPanelView.BUTTON_SETTING_ID);
        return SettingPage.of(getContext());
    }

    public void verifyDemoVisible() {
        getRobot().interact(() -> {
            javafx.scene.Parent demo = getRobot().lookup("#menu-demo").query();
            assertTrue(demo.isVisible());
            assertTrue(
                    getRobot().lookup("#menu-demo-pause").queryAll().isEmpty());
            assertTrue(
                    getRobot().lookup("#buttonCampaign").queryAll().isEmpty());
            assertTrue(getRobot().lookup("#buttonHallOfFame").queryAll()
                    .isEmpty());
            assertTrue(demo.isMouseTransparent());
            assertTrue(demo.getChildrenUnmodifiable()
                    .get(0) instanceof javafx.scene.canvas.Canvas);
            assertTrue(demo.getBoundsInLocal().getWidth() >= 260);
            Bounds bounds = demo.localToScene(demo.getBoundsInLocal());
            VBox frame = getRobot().lookup("#menu-demo-frame")
                    .queryAs(VBox.class);
            Bounds frameBounds = frame.localToScene(frame.getBoundsInLocal());
            Label caption = getRobot().lookup("#menu-demo-caption")
                    .queryAs(Label.class);
            Bounds captionBounds = caption
                    .localToScene(caption.getBoundsInLocal());
            assertEquals(javafx.scene.paint.Color.web("#FFF9EC"),
                    frame.getBackground().getFills().get(0).getFill());
            assertEquals(1, frame.getBorder().getImages().size());
            assertEquals(6,
                    frame.getBorder().getImages().get(0).getWidths().getTop(),
                    0.01);
            assertEquals(frameBounds.getMinX() + 12, bounds.getMinX(), 0.5);
            assertEquals(frameBounds.getMinY() + 12, bounds.getMinY(), 0.5);
            assertEquals(frameBounds.getMaxX() - 12, bounds.getMaxX(), 0.5);
            assertTrue(captionBounds.getMinY() >= bounds.getMaxY() + 8 - 0.5);
            assertTrue(captionBounds.getMinX() >= frameBounds.getMinX() + 12
                    - 0.5);
            assertTrue(captionBounds.getMaxX() <= frameBounds.getMaxX() - 12
                    + 0.5);
            assertTrue(captionBounds.getMaxY() <= frameBounds.getMaxY() - 12
                    + 0.5);
            Button first = menuButton(getNodeFinder().lookup(".game-menu-inner")
                    .queryAs(VBox.class), 0);
            Bounds firstBounds = first.localToScene(first.getBoundsInLocal());
            Label title = getRobot().lookup(".welcome-screen .main-title")
                    .queryAs(Label.class);
            Bounds titleBounds = title.localToScene(title.getBoundsInLocal());
            double left = Math.max(0, (demo.getScene().getWidth() - 1440) / 2)
                    + 16;
            assertEquals(left, frameBounds.getMinX(), 0.5);
            assertEquals(frameBounds.getMaxX() + 24, firstBounds.getMinX(),
                    0.5);
            assertEquals(left, titleBounds.getMinX(), 0.5);
            assertEquals(javafx.geometry.Pos.CENTER_LEFT, title.getAlignment());
            assertEquals(firstBounds.getMinY(), frameBounds.getMinY(), 0.5,
                    "Preview frame starts at the first visible button");
            Button editor = getRobot().lookup("#buttonMapEditor").queryButton();
            if (editor.isVisible()) {
                Bounds editorBounds = editor
                        .localToScene(editor.getBoundsInLocal());
                assertTrue(editorBounds.getMinX() >= firstBounds.getMinX(),
                        "Map editor stays in the right-hand menu");
                assertTrue(editorBounds.getMaxX() <= Math.min(left + 1408,
                        demo.getScene().getWidth()));
            }
            assertTrue(frameBounds.getMaxX() <= left + 1408);
            assertTrue(frameBounds.getMinX() >= 0);
            assertTrue(frameBounds.getMaxX() <= demo.getScene().getWidth());
            assertTrue(frameBounds.getMaxY() <= demo.getScene().getHeight());
            Button load = getRobot().lookup("#buttonLoad").queryButton();
            if (load.isVisible()) {
                assertTrue(load.getWidth() >= load.prefWidth(-1) - 1,
                        "Load button width " + load.getWidth() + " / "
                                + load.prefWidth(-1));
                assertEquals(ContentDisplay.LEFT, load.getContentDisplay());
            }
        });
    }

    public void restartDemo() {
        getRobot().interact(() -> {
            org.akropia.gui.screen.menu.demo.DemoView demo = getRobot()
                    .lookup("#menu-demo").query();
            demo.start();
        });
    }

    public void observeDemo(final long milliseconds) {
        getRobot().sleep(milliseconds);
    }

    public WelcomePage verifyMainScreen() {
        verifyMainTitle(realTitle -> {
            assertEquals("Akropia", realTitle);
        });
        return this;
    }

    public GamePage loadGame() {
        // Fixture setup uses the importer even when a fresh menu has no Load
        // entry. Player catalogue navigation is covered by SavedGamesPage.
        getRobot().interact(() -> getContext()
                .getClassFromGuice(
                        org.akropia.gui.dialog.PersistingService.class)
                .browse(false));
        javafx.application.Platform
                .runLater(() -> org.akropia.gui.dialog.SavedGameFixtureLoader
                        .load(getContext().getClassFromGuice(
                                org.akropia.gui.dialog.PersistingService.class)));
        WaitForAsyncUtils.waitForFxEvents();
        if (!getNodeFinder().lookup("#saveDiscard").queryAll().isEmpty()) {
            clickOnButtonWithId("saveDiscard");
        }
        return GamePage.of(getContext());
    }

    public GamePage startFreeGame() {
        final FreePlaySetupPage setup = openFreePlaySetup();
        setup.enterName("Player");
        return setup.start();
    }

    public FreePlaySetupPage openFreePlaySetup() {
        final FreePlaySetupPage setup = openGeneratedWorldSetup();
        if (setup.selectedMapIndex() == 4) {
            setup.selectMap(0);
        } else {
            setup.nextStep();
        }
        setup.enterName("Player");
        return setup;
    }

    /** Open the default wizard without choosing an authored test scenario. */
    public FreePlaySetupPage openGeneratedWorldSetup() {
        clickOnButtonWithId(ButtonsPanelView.BUTTON_START_FREE_GAME_ID);
        return new FreePlaySetupPage(getContext());
    }

}
