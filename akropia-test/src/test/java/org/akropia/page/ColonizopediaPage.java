package org.akropia.page;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.akropia.gui.screen.colonizopedia.ScreenColonizopedia;
import org.akropia.gui.LocalizationHelper;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.colony.ConstructionTypeName;
import org.akropia.model.ConstructionType;
import org.akropia.gui.screen.game.gamepanel.MapManager;
import javafx.scene.image.Image;
import org.akropia.model.TerrainType;
import org.akropia.model.ResourceOverlay;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import org.akropia.gui.screen.colonizopedia.ColonizopediaTopic;
import org.akropia.gui.screen.game.components.ButtonsGamePanel;
import org.akropia.gui.util.ButtonBarOk;
import org.akropia.i18n.I18n;
import org.akropia.model.CargoSlot;
import org.akropia.model.Colony;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.model.Unit;
import org.akropia.model.UnitType;
import javafx.scene.image.ImageView;
import org.akropia.model.unit.UnitWithCargo;
import org.testfx.util.WaitForAsyncUtils;

import javafx.geometry.Bounds;
import javafx.geometry.VerticalDirection;
import javafx.scene.Node;
import javafx.scene.control.Labeled;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollBar;
import javafx.scene.layout.Region;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

/**
 * Player gestures and observations for the Colonizopedia: opening from the map
 * help button or H, topic selection, search, scrolling and closing. Closing
 * must leave the game unchanged.
 */
public final class ColonizopediaPage extends AbstractScreen {

    private static final int MAX_LIST_SCROLL_STEPS = 20;

    public static ColonizopediaPage of(final TestContext context) {
        return new ColonizopediaPage(context);
    }

    private ColonizopediaPage(final TestContext context) {
        super(context);
    }

    /** Press the map help button; the topic list is expected to open. */
    public void openFromButton() throws Exception {
        getRobot().clickOn("#" + ButtonsGamePanel.BUTTON_HELP_ID);
        waitUntilDialogOpen();
    }

    /** Press H on the game screen, the same shortcut as the help button. */
    public void openWithHKey() throws Exception {
        getRobot().push(KeyCode.H);
        waitUntilDialogOpen();
    }

    private void waitUntilDialogOpen() throws Exception {
        WaitForAsyncUtils.waitFor(10, TimeUnit.SECONDS,
                () -> isCssIdVisible(ScreenColonizopedia.TOPICS_ID));
    }

    /** Move the topic selection with the Down arrow from the focused list. */
    public void pressDownArrow(final int times) {
        for (int i = 0; i < times; i++) {
            getRobot().push(KeyCode.DOWN);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    /**
     * Click the topic row whose localized title is given. The list builds rows
     * only for its visible part, so the mouse wheel moves the list until the
     * row is shown inside the list window; the wheel is tried downwards first
     * and then upwards, and the search is bounded.
     */
    public void selectTopicWithMouse(final String title) throws Exception {
        Optional<Node> row = findTopicRow(title);
        for (int step = 0; row.isEmpty()
                && step < MAX_LIST_SCROLL_STEPS; step++) {
            scrollTopicList(VerticalDirection.DOWN);
            row = findTopicRow(title);
        }
        for (int step = 0; row.isEmpty()
                && step < 2 * MAX_LIST_SCROLL_STEPS; step++) {
            scrollTopicList(VerticalDirection.UP);
            row = findTopicRow(title);
        }
        final Node shownRow = row.orElseThrow(() -> new IllegalStateException(
                "Topic is not reachable in the list: " + title));
        getRobot().clickOn(shownRow, MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Replace the search text; an empty text shows every topic again. */
    public void typeSearch(final String text) throws Exception {
        final TextField field = getSearchField();
        getRobot().clickOn(field, MouseButton.PRIMARY);
        getRobot().push(KeyCode.END);
        final int length = WaitForAsyncUtils
                .asyncFx(() -> field.getText().length())
                .get(5, TimeUnit.SECONDS);
        for (int i = 0; i < length; i++) {
            getRobot().push(KeyCode.BACK_SPACE);
        }
        if (!text.isEmpty()) {
            getRobot().write(text);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Scroll the body text down with the mouse wheel over its window. */
    public void scrollBodyDown() {
        getRobot().moveTo("#" + ScreenColonizopedia.BODY_SCROLL_ID);
        getRobot().scroll(10, VerticalDirection.DOWN);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void closeWithOk() {
        getRobot().clickOn("#" + ButtonBarOk.BUTTON_OK_ID, MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void closeWithEscape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /**
     * Close a Colonizopedia that a failed step left open. The dialog is modal,
     * so it would otherwise block the next scenario.
     */
    public void closeIfOpen() {
        if (isCssIdVisible(ScreenColonizopedia.TOPICS_ID)) {
            closeWithEscape();
        }
    }

    /**
     * Describe the turn, the Dutch treasury, every unit's place, exact movement
     * thirds, action and cargo (goods and passengers), and each colony's
     * warehouse, so a later verification compares the same facts. Only getters
     * are read. Units at sea or in Europe have no map location, so the place is
     * described by its type there.
     */
    public String snapshotGameState() {
        final StringBuilder state = new StringBuilder();
        state.append("turn=")
                .append(getModel().getCalendar().getNumberOfPlayedTurns());
        state.append(";gold=")
                .append(getModel().getPlayerByName("Dutch").getGold());
        for (final Unit unit : getModel().getAllUnits()) {
            state.append(";unit=").append(unit.getId()).append(' ')
                    .append(unit.getType()).append(' ')
                    .append(describePlacement(unit)).append(" thirds=")
                    .append(unit.getMovementThirds()).append(" action=")
                    .append(unit.getAction().getType());
            if (unit instanceof UnitWithCargo) {
                for (final CargoSlot slot : ((UnitWithCargo) unit).getCargo()
                        .getSlots()) {
                    state.append(" slot=").append(describeSlot(slot));
                }
            }
        }
        for (final Colony colony : getModel().getColonies()) {
            state.append(";colony=").append(colony.getName());
            for (final GoodsType type : GoodsType.GOOD_TYPES) {
                state.append(' ').append(type).append('=').append(
                        colony.getWarehouse().getGoods(type).getAmount());
            }
        }
        return state.toString();
    }

    private String describePlacement(final Unit unit) {
        return unit.isAtPlaceLocation() ? "map " + unit.getLocation()
                : unit.getPlace().getClass().getSimpleName();
    }

    private String describeSlot(final CargoSlot slot) {
        if (slot.isLoadedUnit()) {
            return "unit" + slot.getUnit().orElseThrow().getId();
        }
        if (slot.isLoadedGood()) {
            final Goods goods = slot.getGoods().orElseThrow();
            return goods.getType() + "x" + goods.getAmount();
        }
        return "empty";
    }

    /**
     * Find the built row with the given title whose centre lies inside the list
     * window, so a click on it hits the list and not the dialog around it.
     */
    private Optional<Node> findTopicRow(final String title) throws Exception {
        return WaitForAsyncUtils.asyncFx(() -> {
            final Node list = getNodeFinder()
                    .lookup("#" + ScreenColonizopedia.TOPICS_ID).query();
            final Node viewport = list.lookup(".clipped-container");
            final Bounds listBounds = viewport
                    .localToScreen(viewport.getLayoutBounds());
            final Set<Node> cells = getNodeFinder()
                    .lookup((Node node) -> node instanceof ListCell
                            && node.isVisible()
                            && title.equals(((ListCell<?>) node).getText()))
                    .queryAll();
            return cells.stream().filter(cell -> {
                final Bounds bounds = cell
                        .localToScreen(cell.getBoundsInLocal());
                return bounds != null
                        && bounds.getMinY() >= listBounds.getMinY()
                        && bounds.getMaxY() <= listBounds.getMaxY()
                        && listBounds.contains(bounds.getCenterX(),
                                bounds.getCenterY());
            }).findFirst();
        }).get(5, TimeUnit.SECONDS);
    }

    private void scrollTopicList(final VerticalDirection direction) {
        getRobot().moveTo("#" + ScreenColonizopedia.TOPICS_ID);
        getRobot().scroll(1, direction);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void scrollReferenceToEnd() {
        dragBodyThumbToEnd();
    }

    public void verifyReferenceRows(final int expectedRows) throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final GridPane table = getNodeFinder()
                    .lookup("#colonizopediaReference").queryAs(GridPane.class);
            assertEquals(expectedRows,
                    table.getChildren().stream()
                            .mapToInt(node -> GridPane.getRowIndex(node) == null
                                    ? 0
                                    : GridPane.getRowIndex(node))
                            .max().orElse(0));
            for (int row = 1; row <= expectedRows; row++) {
                final int index = row;
                assertEquals(2, table.getChildren().stream()
                        .filter(node -> Integer.valueOf(index)
                                .equals(GridPane.getRowIndex(node)))
                        .count(),
                        "Every reference row has an illustration and details");
            }
            for (final Node node : table.getChildren()) {
                if (node instanceof Region) {
                    assertTrue(
                            ((Region) node).getBorder() == null
                                    || ((Region) node).getBorder().getStrokes()
                                            .isEmpty(),
                            "Reference cells have no separators");
                }
            }
            table.lookupAll(".label").forEach(node -> {
                final Labeled label = (Labeled) node;
                assertEquals("Playpen Sans Regular", label.getFont().getName(),
                        "Reference uses the shared font");
                assertTrue(label.isWrapText(),
                        "Reference text must wrap within its column");
            });
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyBuildingReference(final String costPattern,
            final String populationPattern, final String startingText)
            throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final ImageProvider images = getContext()
                    .getClassFromGuice(ImageProvider.class);
            for (final ConstructionType type : ConstructionType.ALL) {
                final String name = getI18n()
                        .get(ConstructionTypeName.getNameForType(type));
                final VBox identity = getNodeFinder()
                        .lookup("#colonizopediaBuilding_" + type.name())
                        .queryAs(VBox.class);
                assertEquals(name,
                        ((Labeled) identity.lookup(".label")).getText());
                final ImageView picture = (ImageView) identity
                        .lookup("ImageView");
                assertEquals(images.getConstructionImage(type).orElseThrow(),
                        picture.getImage(), type.name());
                assertFalse(picture.getImage().isError(), type.name());
                assertEquals(name, picture.getAccessibleText());
                assertTrue(picture.isPreserveRatio(), type.name());
                assertTrue(picture.getBoundsInParent().getMaxX() <= identity
                        .getWidth(), type.name());
                final VBox properties = getNodeFinder().lookup(
                        "#colonizopediaBuildingProperties_" + type.name())
                        .queryAs(VBox.class);
                final Labeled label = (Labeled) properties.lookup(".label");
                final String text = label.getText();
                assertTrue(text.contains(String.format(costPattern,
                        type.getRequiredHammers(), type.getRequiredTools())),
                        type.name());
                assertTrue(
                        text.contains(type.isBuildFromFounding() ? startingText
                                : String.format(populationPattern,
                                        type.getRequiredColonyPopulation())),
                        type.name());
                assertFalse(text.contains("%s"), type.name());
                assertFalse(text.contains("building_"), type.name());
                assertTrue(label.getBoundsInParent().getMaxX() <= properties
                        .getWidth(), type.name());
                if (type.getUpgradeFrom().isPresent()) {
                    final ConstructionType predecessor = type.getUpgradeFrom()
                            .get();
                    final Node previous = getNodeFinder().lookup(
                            "#colonizopediaBuilding_" + predecessor.name())
                            .query();
                    assertEquals(GridPane.getRowIndex(previous) + 1,
                            GridPane.getRowIndex(identity).intValue(),
                            type.name());
                    assertTrue(
                            text.contains(getI18n().get(ConstructionTypeName
                                    .getNameForType(predecessor))),
                            type.name());
                }
            }
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyUnitName(final String type, final String expected)
            throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final VBox cell = getNodeFinder()
                    .lookup("#colonizopediaUnit_" + type).queryAs(VBox.class);
            assertEquals(expected, ((Labeled) cell.lookup(".label")).getText());
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyUnitIllustrations() throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final LocalizationHelper names = new LocalizationHelper(getI18n());
            final ImageProvider images = getContext()
                    .getClassFromGuice(ImageProvider.class);
            for (final UnitType type : UnitType.UNIT_TYPES) {
                final VBox cell = getNodeFinder()
                        .lookup("#colonizopediaUnit_" + type.name())
                        .queryAs(VBox.class);
                assertEquals(names.getUnitName(type),
                        ((Labeled) cell.lookup(".label")).getText());
                final ImageView picture = (ImageView) cell.lookup("ImageView");
                assertEquals(images.getUnitImage(type), picture.getImage(),
                        type.name());
                assertFalse(picture.getImage().isError(), type.name());
                assertEquals(names.getUnitName(type),
                        picture.getAccessibleText());
                assertTrue(picture.isPreserveRatio(), type.name());
            }
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyTerrainIllustrations() throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final LocalizationHelper names = new LocalizationHelper(getI18n());
            for (final TerrainType terrain : TerrainType.TERRAINS) {
                final VBox cell = getNodeFinder()
                        .lookup("#colonizopediaTerrain_" + terrain.name())
                        .queryAs(VBox.class);
                assertEquals(names.getTerrainName(terrain),
                        ((Labeled) cell.lookup(".label")).getText());
                final Set<Node> canvases = new java.util.HashSet<>(
                        cell.lookupAll("Canvas"));
                if (terrain.isCanHaveTree()) {
                    final VBox forest = getNodeFinder().lookup(
                            "#colonizopediaTerrainForest_" + terrain.name())
                            .queryAs(VBox.class);
                    assertEquals(GridPane.getRowIndex(cell) + 1,
                            GridPane.getRowIndex(forest));
                    assertEquals(1, forest.lookupAll("Canvas").size());
                    canvases.addAll(forest.lookupAll("Canvas"));
                }
                assertEquals(terrain.isCanHaveTree() ? 2 : 1, canvases.size(),
                        "Open and supported forest pictures: "
                                + terrain.name());
                for (final Node node : canvases) {
                    final WritableImage image = node.snapshot(null, null);
                    final Set<Integer> colors = new java.util.HashSet<>();
                    for (int y = 0; y < image.getHeight(); y++) {
                        for (int x = 0; x < image.getWidth(); x++) {
                            colors.add(image.getPixelReader().getArgb(x, y));
                        }
                    }
                    assertTrue(
                            colors.stream().anyMatch(
                                    color -> color != 0 && color != -1),
                            "Terrain image contains painted pixels: "
                                    + terrain.name());
                    assertFalse(node.getAccessibleText().isBlank(),
                            "Terrain picture has a readable name");
                }
            }
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifySelectedTerrainArtwork() throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final ImageProvider images = getContext()
                    .getClassFromGuice(ImageProvider.class);
            final MapManager map = getContext()
                    .getClassFromGuice(MapManager.class);
            final LocalizationHelper names = new LocalizationHelper(getI18n());
            for (final TerrainType terrain : TerrainType.TERRAINS) {
                final Image selected = images.getTerrainImage(terrain);
                assertEquals(selected, map.getTerrainImage(terrain),
                        "Map and reference share the selected terrain: "
                                + terrain.name());
                final VBox cell = getNodeFinder()
                        .lookup("#colonizopediaTerrain_" + terrain.name())
                        .queryAs(VBox.class);
                final Canvas open = cell.lookupAll("Canvas").stream()
                        .map(node -> (Canvas) node)
                        .filter(node -> names.getTerrainName(terrain)
                                .equals(node.getAccessibleText()))
                        .findFirst().orElseThrow();
                final Image painted = open.snapshot(null, null);
                for (int y = 0; y < 45; y++) {
                    for (int x = 0; x < 45; x++) {
                        assertEquals(selected.getPixelReader().getArgb(x, y),
                                painted.getPixelReader().getArgb(x, y),
                                "Selected terrain picture: " + terrain.name());
                    }
                }
            }
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyResourceIllustrations() throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final LocalizationHelper names = new LocalizationHelper(getI18n());
            for (final ResourceOverlay resource : ResourceOverlay.values()) {
                if (resource == ResourceOverlay.NONE) {
                    continue;
                }
                final VBox cell = getNodeFinder()
                        .lookup("#colonizopediaResource_" + resource.name())
                        .queryAs(VBox.class);
                assertEquals(names.getResourceOverlayName(resource),
                        ((Labeled) cell.lookup(".label")).getText());
                final Canvas canvas = (Canvas) cell.lookup("Canvas");
                final Image icon = getContext()
                        .getClassFromGuice(ImageProvider.class)
                        .getResourceImage(resource);
                final Image painted = canvas.snapshot(null, null);
                int checked = 0;
                for (int y = 0; y < 45; y++) {
                    for (int x = 0; x < 45; x++) {
                        if (icon.getPixelReader().getColor(x, y)
                                .getOpacity() == 1) {
                            assertEquals(icon.getPixelReader().getArgb(x, y),
                                    painted.getPixelReader().getArgb(x, y),
                                    "Selected resource picture: "
                                            + resource.name());
                            checked++;
                        }
                    }
                }
                assertTrue(checked > 50,
                        "Reference includes a readable resource silhouette");
            }
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyReferenceProperties(final String id,
            final String... expectedParts) throws Exception {
        final String text = WaitForAsyncUtils.asyncFx(() -> {
            final VBox cell = getNodeFinder().lookup("#" + id)
                    .queryAs(VBox.class);
            return ((Labeled) cell.lookup(".label")).getText();
        }).get(5, TimeUnit.SECONDS);
        for (final String expected : expectedParts) {
            assertTrue(text.contains(expected),
                    () -> "Reference should contain '" + expected
                            + "' but was: " + text);
        }
    }

    public void verifyFillsGameWindow(final String expectedTitle) {
        getRobot().interact(() -> {
            final Node page = getNodeFinder().lookup("#colonizopediaPage")
                    .query();
            final javafx.scene.Scene scene = getContext().getPrimaryStage()
                    .getScene();
            assertEquals(scene, page.getScene(),
                    "Help belongs to the main game window");
            assertEquals(1,
                    javafx.stage.Window.getWindows().stream()
                            .filter(javafx.stage.Window::isShowing).count(),
                    "Help opens no additional window");
            final Bounds bounds = page.localToScene(page.getLayoutBounds());
            assertEquals(0, bounds.getMinX(), 1);
            assertEquals(0, bounds.getMinY(), 1);
            assertEquals(scene.getWidth(), bounds.getWidth(), 1);
            assertEquals(scene.getHeight(), bounds.getHeight(), 1);
            final Node list = page.lookup("#" + ScreenColonizopedia.TOPICS_ID);
            final Node body = page
                    .lookup("#" + ScreenColonizopedia.BODY_SCROLL_ID);
            final Node status = page.lookup("#statusBar");
            final Bounds listBounds = list.localToScene(list.getLayoutBounds());
            final Bounds bodyBounds = body.localToScene(body.getLayoutBounds());
            final Bounds statusBounds = status
                    .localToScene(status.getLayoutBounds());
            final TextField search = getSearchField();
            final Bounds searchBounds = search
                    .localToScene(search.getLayoutBounds());
            final Labeled title = (Labeled) page
                    .lookup("#" + ScreenColonizopedia.TITLE_ID);
            final Bounds titleBounds = title
                    .localToScene(title.getLayoutBounds());
            assertEquals(expectedTitle, title.getText());
            assertEquals(title,
                    page.lookup(".screen-toolbar")
                            .lookup("#" + ScreenColonizopedia.TITLE_ID),
                    "Page title belongs to the top toolbar");
            assertTrue(titleBounds.getMaxY() < searchBounds.getMinY());
            assertTrue(page.lookupAll(".report-content").isEmpty(),
                    "Help has no outer report frame");
            assertEquals(listBounds.getMinX(), searchBounds.getMinX(), 1);
            assertEquals(listBounds.getWidth(), searchBounds.getWidth(), 1);
            assertEquals(searchBounds.getMinY(), bodyBounds.getMinY(), 1);
            assertTrue(listBounds.getMinY() >= searchBounds.getMaxY() + 9);
            assertEquals(listBounds.getMaxY(), bodyBounds.getMaxY(), 1);
            assertTrue(bodyBounds.getHeight() > listBounds.getHeight(),
                    "Article uses the height beside the search field");
            assertTrue(search.getShape() != null,
                    "Search keeps its hand-drawn contour");
            assertEquals(14, search.getFont().getSize(), 0.01);
            assertEquals(28, title.getFont().getSize(), 0.01);
            assertTrue(bodyBounds.getMaxX() >= scene.getWidth() - 60,
                    "Article fills available width");
            assertTrue(bodyBounds.getMaxY() >= statusBounds.getMinY() - 60,
                    "Article fills available height");
            assertTrue(bodyBounds.getMaxY() <= statusBounds.getMinY(),
                    "Article does not cover status");
        });
    }

    public void verifyCompactIdentityRows() {
        getRobot().interact(() -> {
            final GridPane table = getNodeFinder()
                    .lookup("#colonizopediaReference").queryAs(GridPane.class);
            final Node first = table.lookup("#identityFlag-0");
            final Node second = table.lookup("#identityFlag-1");
            assertEquals(120, second.getBoundsInParent().getMinY()
                    - first.getBoundsInParent().getMinY(), 1);
            final Node description = table.getChildren().stream()
                    .filter(node -> Integer.valueOf(1)
                            .equals(GridPane.getColumnIndex(node))
                            && Integer.valueOf(1)
                                    .equals(GridPane.getRowIndex(node)))
                    .findFirst().orElseThrow();
            final Node label = description.lookup(".label");
            assertEquals(16,
                    label.localToScene(label.getBoundsInLocal()).getMinX()
                            - first.localToScene(first.getBoundsInLocal())
                                    .getMaxX(),
                    1);
        });
    }

    public void verifyHandDrawnFramesWithoutStripes() {
        getRobot().interact(() -> {
            final Region topicTitle = getNodeFinder()
                    .lookup(".help-topic-title").queryAs(Region.class);
            assertTrue(
                    topicTitle.getBorder() == null
                            || topicTitle.getBorder().getStrokes().isEmpty(),
                    "Topic heading has no separator");
            final ListView<ColonizopediaTopic> list = getTopicList();
            final ScrollPane article = getNodeFinder()
                    .lookup("#" + ScreenColonizopedia.BODY_SCROLL_ID)
                    .queryAs(ScrollPane.class);
            for (final Region panel : List.of(article)) {
                assertEquals(javafx.scene.paint.Color.web("#FFF9EC"),
                        panel.getBackground().getFills().get(0).getFill());
                assertTrue(
                        panel.getShape() instanceof javafx.scene.shape.SVGPath,
                        "Help panels use hand-drawn contours");
                assertTrue(
                        ((javafx.scene.shape.SVGPath) panel.getShape())
                                .getContent().contains("C"),
                        "Panel edges contain curves");
                assertEquals(javafx.scene.paint.Color.BLACK,
                        panel.getBorder().getStrokes().get(0).getTopStroke());
                assertEquals(2, panel.getBorder().getStrokes().get(0)
                        .getWidths().getTop(), 0.01);
                assertTrue(panel.getPadding().getLeft() >= 4,
                        "Content leaves space for the pen contour");
            }
            // Node.lookup does not match pseudo-class state such as
            // :horizontal.
            final ScrollBar horizontal = list.lookupAll(".scroll-bar").stream()
                    .map(ScrollBar.class::cast)
                    .filter(bar -> bar
                            .getOrientation() == javafx.geometry.Orientation.HORIZONTAL)
                    .findFirst().orElseThrow();
            assertFalse(horizontal.isVisible(),
                    "All topic names fit without a horizontal scrollbar");
            int ordinaryRows = 0;
            int selectedRows = 0;
            for (final Node node : list.lookupAll(".list-cell")) {
                final ListCell<?> cell = (ListCell<?>) node;
                if (cell.isEmpty() || !cell.isVisible()) {
                    continue;
                }
                assertTrue(
                        cell.getShape() instanceof javafx.scene.shape.SVGPath,
                        "Each topic has its own hand-drawn card");
                assertEquals(2, cell.getBorder().getStrokes().get(0).getWidths()
                        .getTop(), 0.01);
                assertEquals(javafx.scene.paint.Color.BLACK,
                        cell.getBorder().getStrokes().get(0).getTopStroke());
                assertTrue(cell.getBorder().getInsets().getBottom() >= 8,
                        "Separate cards leave a visible gap");
                assertTrue(cell.isWrapText(), "Long topic titles wrap");
                final ImageView icon = (ImageView) cell.getGraphic();
                assertEquals(32, icon.getFitWidth(), 0.01);
                assertEquals(32, icon.getFitHeight(), 0.01);
                assertFalse(icon.getImage().isError());
                assertTrue(icon.getImage().getUrl()
                        .endsWith("help-topic-icons.png"));
                assertEquals(
                        cell.getItem() instanceof ColonizopediaTopic
                                ? ((ColonizopediaTopic) cell.getItem())
                                        .ordinal() * 96
                                : -1,
                        icon.getViewport().getMinX(), 0.01,
                        "Every topic uses its own semantic illustration");
                if (cell.isSelected()) {
                    selectedRows++;
                    assertEquals(javafx.scene.paint.Color.web("#DCC49A"),
                            cell.getBackground().getFills().get(0).getFill());
                    assertFalse(cell.isUnderline(),
                            "Selected topics have no underline");
                } else {
                    ordinaryRows++;
                    assertEquals(javafx.scene.paint.Color.web("#FFF9EC"),
                            cell.getBackground().getFills().get(0).getFill(),
                            "Every ordinary topic has the same paper background");
                }
            }
            assertTrue(ordinaryRows >= 2, "Check multiple ordinary topic rows");
            assertEquals(1, selectedRows,
                    "Exactly one visible topic is selected");
        });
    }

    public void verifyHandDrawnBodyScrollbar() {
        getRobot().interact(() -> {
            final ScrollBar bar = getNodeFinder()
                    .lookup("#" + ScreenColonizopedia.BODY_SCROLL_ID
                            + " .scroll-bar:vertical")
                    .queryAs(ScrollBar.class);
            assertTrue(bar.isVisible(), "Long article exposes its scrollbar");
            assertTrue(((Region) bar.lookup(".track")).getShape() != null,
                    "Scrollbar rail has a hand-drawn contour");
            assertTrue(((Region) bar.lookup(".thumb")).getShape() != null,
                    "Scrollbar thumb has a hand-drawn contour");
        });
    }

    public void dragBodyThumbToEnd() {
        final Node bar = getNodeFinder().lookup("#"
                + ScreenColonizopedia.BODY_SCROLL_ID + " .scroll-bar:vertical")
                .query();
        final Node track = bar.lookup(".track");
        final Bounds bounds = track.localToScreen(track.getLayoutBounds());
        getRobot().drag(bar.lookup(".thumb"), MouseButton.PRIMARY).dropTo(
                (bounds.getMinX() + bounds.getMaxX()) / 2,
                bounds.getMaxY() - 2);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyDialogOpen() {
        assertTrue(isCssIdVisible(ScreenColonizopedia.SEARCH_ID),
                "Colonizopedia search field is not shown");
        assertTrue(isCssIdVisible(ScreenColonizopedia.TOPICS_ID),
                "Colonizopedia topic list is not shown");
        assertTrue(isCssIdVisible(ScreenColonizopedia.BODY_ID),
                "Colonizopedia text is not shown");
    }

    /** Keyboard users reach the topic list as soon as the screen opens. */
    public void verifyTopicListHasFocus() throws Exception {
        // Scene attachment and native focus settle on separate JavaFX pulses.
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> WaitForAsyncUtils
                        .asyncFx(() -> getTopicList().isFocused())
                        .get(5, TimeUnit.SECONDS));
        assertTrue(
                WaitForAsyncUtils.asyncFx(() -> getTopicList().isFocused())
                        .get(5, TimeUnit.SECONDS),
                "The topic list must have keyboard focus when opened");
    }

    /** The visible topics in list order, by their localized titles. */
    public void verifyTopicTitles(final String... expectedTitles)
            throws Exception {
        final List<String> actual = WaitForAsyncUtils
                .asyncFx(() -> getTopicList().getItems().stream()
                        .map(topic -> topic.getTitle(getI18n()))
                        .collect(Collectors.toList()))
                .get(5, TimeUnit.SECONDS);
        assertEquals(List.of(expectedTitles), actual,
                "Unexpected topic titles");
    }

    public void verifyKnowledgeTopicVisible(final boolean visible) {
        getRobot().interact(() -> {
            final var list = getTopicList();
            assertEquals(visible,
                    list.getItems().contains(ColonizopediaTopic.KNOWLEDGE));
            if (!visible) {
                assertFalse(list.getSelectionModel()
                        .getSelectedItem() == ColonizopediaTopic.KNOWLEDGE);
                assertTrue(getNodeFinder().lookup("#knowledgeIntroduction")
                        .queryAll().isEmpty());
            }
        });
    }

    public void verifySelectedTopic(final String expectedTitle,
            final String expectedBodyPart) throws Exception {
        final String selectedTitle = WaitForAsyncUtils.asyncFx(() -> {
            final ColonizopediaTopic selected = getTopicList()
                    .getSelectionModel().getSelectedItem();
            return selected == null ? null : selected.getTitle(getI18n());
        }).get(5, TimeUnit.SECONDS);
        assertEquals(expectedTitle, selectedTitle, "Unexpected selected topic");
        verifyBodyContains(expectedBodyPart);
    }

    public void verifyBodyContains(final String expectedPart) {
        final String text = getLabeledById(ScreenColonizopedia.BODY_ID)
                .getText();
        assertTrue(text.contains(expectedPart), () -> "Body should contain '"
                + expectedPart + "' but was: " + text);
    }

    /**
     * The final sentence is visible whether the prose fits or needs scrolling.
     */
    public void verifyBodyEndVisible() throws Exception {
        WaitForAsyncUtils.asyncFx(() -> {
            final ScrollPane scroll = getNodeFinder()
                    .lookup("#" + ScreenColonizopedia.BODY_SCROLL_ID)
                    .queryAs(ScrollPane.class);
            final Node body = getNodeFinder()
                    .lookup("#" + ScreenColonizopedia.BODY_ID).query();
            final Node viewport = scroll.lookup(".viewport");
            final Bounds textBounds = body
                    .localToScreen(body.getBoundsInLocal());
            final Bounds viewportBounds = viewport
                    .localToScreen(viewport.getBoundsInLocal());
            assertTrue(textBounds.getMaxY() <= viewportBounds.getMaxY() + 1,
                    "The end of the scoring text must be visible");
            assertTrue(textBounds.getMaxY() > viewportBounds.getMinY(),
                    "The text end must not be scrolled past the window");
            return null;
        }).get(5, TimeUnit.SECONDS);
    }

    public void verifyBodyScrolledToEnd() throws Exception {
        final ScrollPane scroll = getNodeFinder()
                .lookup("#" + ScreenColonizopedia.BODY_SCROLL_ID)
                .queryAs(ScrollPane.class);
        final boolean overflows = WaitForAsyncUtils
                .asyncFx(() -> scroll.getContent().getBoundsInLocal()
                        .getHeight() > scroll.getViewportBounds().getHeight())
                .get(5, TimeUnit.SECONDS);
        assertTrue(overflows,
                "The selected text must be taller than its window to scroll");
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> WaitForAsyncUtils.asyncFx(() -> scroll.getVvalue()).get(5,
                        TimeUnit.SECONDS) >= 0.99);
    }

    public void verifyNoResults(final String expectedMessage) {
        assertTrue(getTopicList().getItems().isEmpty(),
                "No topic should match the search");
        final Labeled message = getLabeledById(
                ScreenColonizopedia.NO_RESULTS_ID);
        assertTrue(message.isVisible(),
                "The no-results message should be visible");
        assertEquals(expectedMessage, message.getText(),
                "Unexpected no-results message");
    }

    public void verifyNoResultsHidden() {
        assertFalse(
                getLabeledById(ScreenColonizopedia.NO_RESULTS_ID).isVisible(),
                "The no-results message should be hidden");
    }

    public void verifyDialogClosed() throws Exception {
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> !isCssIdVisible(ScreenColonizopedia.TOPICS_ID));
        assertFalse(isCssIdVisible(ScreenColonizopedia.TOPICS_ID),
                "Colonizopedia should be closed");
    }

    public void verifyGameStateUnchanged(final String expectedState) {
        assertEquals(expectedState, snapshotGameState(),
                "Colonizopedia must not change turn, gold, units or cargo");
    }

    public void verifyTurnAndGold(final int expectedTurn,
            final int expectedGold) {
        assertEquals(expectedTurn,
                getModel().getCalendar().getNumberOfPlayedTurns(),
                "Unexpected number of played turns");
        assertEquals(expectedGold,
                getModel().getPlayerByName("Dutch").getGold(),
                "Unexpected Dutch gold");
    }

    public void verifyNextTurnEnabled() {
        assertFalse(
                getButtonById(ButtonsGamePanel.BUTTON_NEXT_TURN_ID)
                        .isDisabled(),
                "Next turn must be available after closing the Colonizopedia");
    }

    @SuppressWarnings("unchecked")
    private ListView<ColonizopediaTopic> getTopicList() {
        return getNodeFinder().lookup("#" + ScreenColonizopedia.TOPICS_ID)
                .queryAs(ListView.class);
    }

    private TextField getSearchField() {
        return getNodeFinder().lookup("#" + ScreenColonizopedia.SEARCH_ID)
                .queryAs(TextField.class);
    }

    private I18n getI18n() {
        return getContext().getClassFromGuice(I18n.class);
    }

    public void verifyKnowledgeIntroduction(final String stepsTitle,
            final String rulesTitle, final String priceExample) {
        getRobot().interact(() -> {
            final VBox introduction = getNodeFinder()
                    .lookup("#knowledgeIntroduction").queryAs(VBox.class);
            final String text = introduction.getChildren().stream()
                    .filter(Labeled.class::isInstance).map(Labeled.class::cast)
                    .map(Labeled::getText).collect(Collectors.joining("\n"));
            assertTrue(text.contains(stepsTitle));
            assertTrue(text.contains(rulesTitle));
            assertTrue(text.contains(priceExample));
            assertEquals(1, introduction.getChildren().stream()
                    .filter(Labeled.class::isInstance).map(Labeled.class::cast)
                    .filter(label -> label.getText().contains("100 ×"))
                    .count());
            assertTrue(introduction.lookupAll(".knowledge-section-title")
                    .size() >= 3);
        });
    }

    public void verifyKnowledgeReferences() {
        getRobot().interact(() -> {
            for (final org.akropia.model.Founder founder : org.akropia.model.Founder
                    .values()) {
                final ImageView image = getNodeFinder()
                        .lookup("#knowledgeImage-" + founder.name())
                        .queryAs(ImageView.class);
                assertFalse(image.getImage().isError());
                assertEquals(160, image.getFitWidth());
                assertEquals(320, image.getImage().getWidth());
                assertTrue(
                        image.getImage().getUrl().contains("knowledge-small/"));
                final javafx.scene.layout.VBox detail = getNodeFinder()
                        .lookup("#knowledgeDetails-" + founder.name())
                        .queryAs(javafx.scene.layout.VBox.class);
                final String text = detail.getChildren().stream()
                        .filter(Labeled.class::isInstance)
                        .map(Labeled.class::cast).map(Labeled::getText)
                        .collect(Collectors.joining("\n"));
                assertTrue(text
                        .contains(org.akropia.gui.screen.congress.CongressText
                                .effect(getI18n(), founder)));
                assertFalse(text.contains("100 ×"),
                        "Shared price is not repeated in each row");
                assertNotNull(detail.lookup(".knowledge-caption"));
                assertNotNull(detail.lookup(".knowledge-history-title"));
                assertTrue(
                        ((Labeled) detail.lookup(".knowledge-name")).getFont()
                                .getSize() > ((Labeled) detail
                                        .lookup(".knowledge-effect")).getFont()
                                        .getSize());
                final String caption = ((VBox) image.getParent()).getChildren()
                        .stream().filter(Labeled.class::isInstance)
                        .map(Labeled.class::cast).map(Labeled::getText)
                        .collect(Collectors.joining());
                assertEquals(org.akropia.gui.screen.congress.KnowledgeReference
                        .of(founder).getArtifact(getI18n()), caption);
                final javafx.scene.control.Hyperlink source = getNodeFinder()
                        .lookup("#knowledgeSource-" + founder.name())
                        .queryAs(javafx.scene.control.Hyperlink.class);
                assertEquals(org.akropia.gui.screen.congress.KnowledgeReference
                        .of(founder).getSource(), source.getUserData());
                assertNotNull(source.getOnAction());
                final javafx.scene.control.Hyperlink link = getNodeFinder()
                        .lookup("#knowledgeWiki-" + founder.name())
                        .queryAs(javafx.scene.control.Hyperlink.class);
                assertEquals(
                        org.akropia.gui.screen.congress.KnowledgeReference
                                .of(founder).getWikipedia(),
                        link.getUserData());
                assertNotNull(link.getOnAction());
                assertTrue(
                        image.localToScene(image.getBoundsInLocal())
                                .getMaxX() <= detail
                                        .localToScene(detail.getBoundsInLocal())
                                        .getMinX(),
                        "Artwork is left of the description");
            }
        });
    }

}
