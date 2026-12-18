package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;
import org.akropia.gui.screen.colony.ColonyMsg;
import org.akropia.i18n.I18n;
import org.akropia.model.Colony;
import org.akropia.model.GoodsType;
import org.akropia.model.ConstructionType;
import org.testfx.util.WaitForAsyncUtils;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.VBox;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Region;
import org.akropia.model.ColonyJobChoice;
import org.akropia.model.Direction;
import org.akropia.model.Goods;
import org.akropia.model.Unit;
import java.util.List;
import java.util.stream.Collectors;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Tooltip;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.text.Text;
import javafx.stage.Window;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.layout.GridPane;

/** Geometry and player actions for the colony workspace. */
public final class ColonyLayoutPage extends AbstractScreen {
    public ColonyLayoutPage(final TestContext context) {
        super(context);
    }

    public void verifyColonyHeadings(final boolean coastVisible) {
        getRobot().interact(() -> {
            final Region toolbar = getNodeFinder().lookup(".screen-toolbar")
                    .queryAs(Region.class);
            assertEquals(72, toolbar.getHeight(), 0.1);
            final Label name = (Label) toolbar.lookup("#colonyName");
            final Label politics = (Label) toolbar.lookup("#colony-politics");
            assertEquals(28, name.getFont().getSize(), 0.1);
            assertTrue(politics.isVisible());
            assertEquals(politics.getText(),
                    ((Text) politics.lookup(".text")).getText());
            assertTrue(name.localToScene(name.getLayoutBounds())
                    .getMaxX() < politics
                            .localToScene(politics.getLayoutBounds())
                            .getMinX());
            final Node back = toolbar.lookup("#closeButtonId");
            // The frame stroke is centered 3 px inside the hit area and is 2 px
            // wide.
            final double frameBottom = back.localToScene(back.getLayoutBounds())
                    .getMaxY() - 2;
            GameToolbarPage.verifyHeadingBottom(name, back);
            assertEquals(name.localToScene(0, name.getBaselineOffset()).getY(),
                    politics.localToScene(0, politics.getBaselineOffset())
                            .getY(),
                    1.5, politics.getId());
            final Node coast = toolbar.lookup("#colony-coast");
            assertEquals(coastVisible, coast.isVisible());
            if (coastVisible) {
                // The artwork has a one-pixel transparent bottom margin.
                assertEquals(frameBottom,
                        coast.localToScene(coast.getLayoutBounds()).getMaxY()
                                - 1,
                        1.5, "Shoreline");
            }
            for (String section : List.of("buildings", "goods", "area",
                    "school", "depot", "construction")) {
                final Label title = (Label) getLabeledById(
                        "colony-title-" + section);
                assertEquals(24, title.getFont().getSize(), 0.1);
                assertEquals(title.getText(),
                        ((Text) title.lookup(".text")).getText());
                verifyHeadingRule((Region) title.getParent(), section);
            }
            final Label stock = (Label) getLabeledById("colony-title-goods");
            final Label legend = (Label) getLabeledById("colony-stock-legend");
            assertSame(stock.getParent(), legend.getParent());
            assertEquals(stock.getBoundsInParent().getMaxX() + 12,
                    legend.getLayoutX(), 1);
            assertEquals(legend.getText(),
                    ((Text) legend.lookup(".text")).getText());
        });
    }

    private void verifyHeadingRule(final Region header, final String section) {
        if ("buildings".equals(section)) {
            assertNull(header.lookup(".colony-rule"));
            assertTrue(header.getBackground() == null
                    || header.getBackground().getImages().isEmpty());
            return;
        }
        assertEquals(header.getParent().getLayoutBounds().getWidth(),
                header.getWidth(), 1, section);
        assertNotNull(header.getBackground(), section);
        assertEquals(1, header.getBackground().getImages().size(), section);
        final BackgroundImage rule = header.getBackground().getImages().get(0);
        assertFalse(rule.getImage().isError(), section);
        assertTrue(rule.getImage().getUrl().endsWith("/colony-rule.png"),
                section);
        assertEquals(new BackgroundSize(1, 8, true, false, false, false),
                rule.getSize(), section);
        assertEquals(javafx.geometry.Side.TOP,
                rule.getPosition().getVerticalSide(), section);
        assertEquals(0, rule.getPosition().getVerticalPosition(), 0.01,
                section);
        for (Node child : header.getChildrenUnmodifiable()) {
            if (child.isManaged()) {
                assertTrue(child.getLayoutY() >= rule.getSize().getHeight(),
                        section);
            }
        }
    }

    public void verifyNoSectionSeparators() {
        getRobot().interact(() -> {
            for (String selector : List.of(".colony-stock", "#colony-detail")) {
                final javafx.scene.layout.Region panel = getNodeFinder()
                        .lookup(selector)
                        .queryAs(javafx.scene.layout.Region.class);
                assertTrue(
                        panel.getBorder() == null
                                || panel.getBorder().isEmpty(),
                        "No separator above " + selector);
            }
        });
    }

    public void verifyCompactBuildings(final double expectedPictureRow,
            final double expectedNameMinimum, final double expectedWorkerSize,
            final double expectedOutputGap) {
        getRobot().interact(() -> {
            final GridPane grid = getNodeFinder().lookup(".colony-structures")
                    .queryAs(GridPane.class);
            for (final Node building : grid.getChildren()) {
                final Node top = building.lookup(".building-top");
                final var image = (javafx.scene.image.ImageView) building
                        .lookup(".building-art");
                final Label name = (Label) building.lookup(".building-name");
                final Bounds cell = building
                        .localToScene(building.getLayoutBounds());
                final Bounds art = image.localToScene(image.getBoundsInLocal());
                final Bounds title = name.localToScene(name.getLayoutBounds());
                assertEquals(expectedPictureRow,
                        top.getLayoutBounds().getHeight(), 0.1);
                assertEquals(cell.getMinX(), art.getMinX(), 0.1);
                assertEquals(cell.getMinX(), title.getMinX(), 0.1);
                assertTrue(title.getHeight() >= expectedNameMinimum);
                assertTrue(title.getMinY() >= art.getMaxY());
                final Text renderedName = (Text) name.lookup(".text");
                assertEquals(name.getText(), renderedName.getText());
                assertTrue(
                        renderedName.getLayoutBounds()
                                .getHeight() <= name.getHeight() + 1,
                        name.getText());
                assertTrue(title.getMaxX() <= cell.getMaxX() + 0.1);
                final Node worker = building.lookup(".canvas");
                if (worker != null) {
                    assertTrue(building.isPickOnBounds(),
                            "The whole building remains a hover and drop target");
                    final Bounds slots = worker
                            .localToScene(worker.getLayoutBounds());
                    assertEquals(expectedWorkerSize, slots.getHeight(), 0.1);
                    assertEquals(cell.getMinX(), slots.getMinX(), 0.1);
                    assertEquals(title.getMaxY(), slots.getMinY(), 0.1);
                }
                final Node output = building.lookup(".production-icon");
                if (output != null) {
                    final Bounds production = output.getParent()
                            .localToScene(output.getParent().getLayoutBounds());
                    assertEquals(expectedOutputGap,
                            ((javafx.scene.layout.HBox) top).getSpacing());
                    // JavaFX snaps the row's fractional image width to pixels.
                    assertEquals(expectedOutputGap,
                            production.getMinX() - art.getMaxX(), 1);
                    assertTrue(production.getMaxX() <= cell.getMaxX() + 0.1);
                    final Node value = output.getParent().lookup(".label");
                    assertTrue(value.localToScene(value.getLayoutBounds())
                            .getMinY() >= output
                                    .localToScene(output.getBoundsInLocal())
                                    .getMaxY());
                }
            }
            assertTrue(grid.getHeight() < 280,
                    "Two building rows must use less than 280 px");
        });
    }

    public void verifyActionNames(final boolean expanded,
            final String... expected) {
        final String[] ids = getNodeFinder().lookup("#colonyButtons")
                .queryAs(javafx.scene.layout.Pane.class).getChildren().stream()
                .filter(Node::isVisible).map(Node::getId)
                .toArray(String[]::new);
        getRobot().interact(() -> {
            assertEquals(ids.length, expected.length);
            final Node toolbar = getNodeFinder().lookup(".screen-toolbar")
                    .query();
            final Bounds bounds = toolbar
                    .localToScene(toolbar.getLayoutBounds());
            double right = 0;
            for (int i = 0; i < ids.length; i++) {
                final Button button = getButtonById(ids[i]);
                assertEquals(expected[i], button.getText(), ids[i]);
                assertEquals(expected[i], button.getAccessibleText(), ids[i]);
                assertNotNull(button.getAccessibleHelp(), ids[i]);
                assertFalse(button.getAccessibleHelp().isBlank(), ids[i]);
                assertEquals(
                        expanded || i == ids.length - 1 ? ContentDisplay.LEFT
                                : ContentDisplay.GRAPHIC_ONLY,
                        button.getContentDisplay(), ids[i]);
                final Bounds actual = button
                        .localToScene(button.getLayoutBounds());
                assertTrue(bounds.contains(actual),
                        ids[i] + " stays in toolbar");
                assertTrue(actual.getMinX() >= right,
                        ids[i] + " does not overlap");
                right = actual.getMaxX();
                if (expanded || i == ids.length - 1) {
                    final Text text = (Text) button.lookup(".text");
                    assertTrue(text.isVisible(), ids[i]);
                    assertEquals(expected[i], text.getText(),
                            ids[i] + " is not truncated");
                }
            }
        });
    }

    public void verifyConditionalActions(final boolean exports,
            final boolean treasure) {
        assertEquals(exports, getButtonById("customHouseOpen").isVisible());
        assertEquals(exports, getButtonById("customHouseOpen").isManaged());
        assertSame(getButtonById("customHouseOpen"), getNodeFinder()
                .lookup(".colony-stock").query().lookup("#customHouseOpen"));
        assertNull(getNodeFinder().lookup("#colonyButtons").query()
                .lookup("#customHouseOpen"));
        assertEquals(treasure, getButtonById("treasureOpen").isVisible());
        assertEquals(treasure, getButtonById("treasureOpen").isManaged());
        verifyRemovedCargoActions();
    }

    public void verifyStockExportAction(final String expectedText) {
        getRobot().interact(() -> {
            final Button button = getButtonById("customHouseOpen");
            final Node stock = getNodeFinder().lookup(".colony-stock").query();
            assertEquals(expectedText, button.getText());
            assertEquals(expectedText, button.getAccessibleText());
            assertEquals(ContentDisplay.LEFT, button.getContentDisplay());
            assertFalse(button.getAccessibleHelp().isBlank());
            assertTrue(stock.localToScene(stock.getLayoutBounds())
                    .contains(button.localToScene(button.getLayoutBounds())));
            assertEquals(expectedText,
                    ((Text) button.lookup(".text")).getText());
        });
    }

    public void verifyRemovedCargoActions() {
        for (final String id : List.of("quickLoad", "quickUnload",
                "tradeRouteCargoOpen", "tradeRouteOpen")) {
            assertTrue(getNodeFinder().lookup("#" + id).tryQuery().isEmpty(),
                    id);
        }
    }

    public void hoverAction(final String id) {
        revealGameContent(getButtonById(id));
        getRobot().moveTo(getButtonById(id));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void hoverActionGap() {
        final Node panel = getNodeFinder().lookup("#colonyButtons").query();
        getRobot().moveTo(panel.localToScreen(1, 1));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void leaveActions() {
        getRobot().moveTo(getLabeledById("colony-politics"));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyActionExplanation(final String expected) {
        getRobot().interact(() -> {
            final Label status = (Label) getLabeledById("statusBarLabel");
            assertEquals(expected, status.getText());
            final Text text = (Text) status.lookup(".text");
            assertEquals(expected, text.getText(),
                    "Complete explanation is rendered");
            assertTrue(status.isVisible() && text.isVisible());
            final Node bar = getNodeFinder().lookup("#statusBar").query();
            assertTrue(
                    bar.localToScene(bar.getLayoutBounds()).contains(
                            text.localToScene(text.getLayoutBounds())),
                    "Explanation fits in the bottom bar");
            assertTrue(Window.getWindows().stream().noneMatch(
                    window -> window instanceof Tooltip && window.isShowing()));
        });
    }

    public void verifyNoActionExplanation() {
        getRobot().interact(() -> {
            assertEquals("", getLabeledById("statusBarLabel").getText());
            assertTrue(Window.getWindows().stream().noneMatch(
                    window -> window instanceof Tooltip && window.isShowing()));
        });
    }

    private double mapTopBeforeTileClick;

    public void selectTile(final int column, final int row) {
        final Canvas canvas = getNodeFinder().lookup("#colony-field-map")
                .queryAs(Canvas.class);
        revealGameContent(canvas);
        getRobot().interact(() -> {
            // Settle wrapped overview sizes before comparing viewport
            // positions.
            getNodeFinder().lookup(".colony-layout").queryAs(Region.class)
                    .requestLayout();
            canvas.getScene().getRoot().applyCss();
            canvas.getScene().getRoot().layout();
            mapTopBeforeTileClick = canvas
                    .localToScene(canvas.getLayoutBounds()).getMinY();
        });
        getRobot().clickOn(
                canvas.localToScreen((column + .5) * canvas.getWidth() / 3,
                        (row + .5) * canvas.getHeight() / 3));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyTileClickKeepsScroll() {
        getRobot().interact(() -> {
            final Node map = getNodeFinder().lookup("#colony-field-map")
                    .query();
            assertEquals(mapTopBeforeTileClick,
                    map.localToScene(map.getLayoutBounds()).getMinY(), 1,
                    "Selecting a tile keeps the map at the same screen position");
        });
        verifyMapFocused();
    }

    public void moveSelection(final KeyCode key) {
        getRobot().push(key);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void chooseOutput(final GoodsType type) {
        revealGameContent(getNodeFinder()
                .lookup("#colony-field-output-" + type.name()).query());
        getRobot().clickOn("#colony-field-output-" + type.name());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void chooseOutputWithKeyboard(final GoodsType type) {
        final VBox output = getNodeFinder().lookup("#colony-field-output")
                .queryAs(VBox.class);
        final RadioButton selected = output.getChildren().stream()
                .map(node -> (RadioButton) node).filter(RadioButton::isSelected)
                .findFirst().orElseThrow();
        final RadioButton target = getNodeFinder()
                .lookup("#colony-field-output-" + type.name())
                .queryAs(RadioButton.class);
        final int difference = output.getChildren().indexOf(target)
                - output.getChildren().indexOf(selected);
        for (int index = 0; index < Math.abs(difference); index++) {
            moveSelection(difference < 0 ? KeyCode.UP : KeyCode.DOWN);
        }
        moveSelection(KeyCode.SPACE);
    }

    public void changeSourceCropWithoutRefresh(final GoodsType type) {
        getRobot().interact(() -> getModel().getColonyById(0).orElseThrow()
                .getColonyFieldInDirection(Direction.west)
                .setProducedGoodsType(type));
    }

    public void showStock() {
        revealGameContent(getNodeFinder().lookup(".colony-stock").query());
    }

    public void verifyLayout(final String colonyName,
            final int expectedUnbuilt) {
        getRobot().interact(() -> {
            final GridPane grid = getNodeFinder().lookup(".colony-structures")
                    .queryAs(GridPane.class);
            assertEquals(16, grid.getChildren().size());
            assertEquals(expectedUnbuilt, grid.getChildren().stream().filter(
                    node -> node.getStyleClass().contains("building-empty"))
                    .count());
            for (int i = 0; i < 16; i++) {
                final Node cell = grid.getChildren().get(i);
                assertEquals(i % 8, GridPane.getColumnIndex(cell));
                assertEquals(i / 8, GridPane.getRowIndex(cell));
                for (int j = i + 1; j < 16; j++) {
                    final Bounds a = cell.localToScene(cell.getLayoutBounds());
                    final Node next = grid.getChildren().get(j);
                    final Bounds b = next.localToScene(next.getLayoutBounds());
                    assertTrue(
                            a.getMaxX() <= b.getMinX() + 1
                                    || b.getMaxX() <= a.getMinX() + 1
                                    || a.getMaxY() <= b.getMinY() + 1
                                    || b.getMaxY() <= a.getMinY() + 1,
                            "Buildings overlap");
                }
            }
            final Node stock = getNodeFinder().lookup(".colony-stock").query();
            final javafx.scene.layout.Pane cards = getNodeFinder()
                    .lookup("#colony-overviews")
                    .queryAs(javafx.scene.layout.Pane.class);
            final Node detail = getNodeFinder().lookup("#colony-detail")
                    .query();
            assertEquals(2, cards.getChildren().size());
            assertTrue(
                    grid.localToScene(grid.getLayoutBounds()).getMaxY() <= stock
                            .localToScene(stock.getLayoutBounds()).getMinY());
            assertTrue(stock.localToScene(stock.getLayoutBounds())
                    .getMaxY() <= cards.localToScene(cards.getLayoutBounds())
                            .getMinY());
            final Node area = getNodeFinder().lookup("#colony-card-area")
                    .query();
            assertSame(detail, area.lookup("#colony-detail"));
            assertTrue(area.localToScene(area.getLayoutBounds())
                    .contains(detail.localToScene(detail.getLayoutBounds())));
            for (Node card : cards.getChildren()) {
                final Bounds bounds = card.localToScene(card.getLayoutBounds());
                assertTrue(card.isVisible());
                assertTrue(bounds.getMinX() >= 0);
                assertTrue(bounds.getMaxX() <= card.getScene().getWidth());
                for (Node other : cards.getChildren()) {
                    if (other == card)
                        continue;
                    final Bounds next = other
                            .localToScene(other.getLayoutBounds());
                    assertTrue(
                            bounds.getMaxX() <= next.getMinX() + 1
                                    || next.getMaxX() <= bounds.getMinX() + 1
                                    || bounds.getMaxY() <= next.getMinY() + 1
                                    || next.getMaxY() <= bounds.getMinY() + 1,
                            "Colony overviews overlap");
                }
            }
            assertTrue(isCssIdVisible("colony-politics"));
            assertFalse(isCssIdVisible("colony-summary"));
            assertFalse(isCssIdVisible("townCommons"));
        });
    }

    public void verifyOverviewSectionsVisible() {
        getRobot().interact(() -> {
            for (final String section : List.of("area", "construction",
                    "school")) {
                final VBox card = getNodeFinder()
                        .lookup("#colony-card-" + section).queryAs(VBox.class);
                final Node body = card.getChildren().get(1);
                assertTrue(body.isVisible(), section);
                assertTrue(body.isManaged(), section);
                final Node heading = card.lookup("#colony-title-" + section);
                assertTrue(heading instanceof Label, section);
                assertTrue(heading.isVisible(), section);
                assertTrue(heading.isManaged(), section);
                assertFalse(heading.getPseudoClassStates().contains(
                        javafx.css.PseudoClass.getPseudoClass("selected")));
            }
            final Node detail = getNodeFinder().lookup("#colony-detail")
                    .query();
            assertTrue(detail.isVisible());
            assertTrue(detail.isManaged());
        });
    }

    public void verifyEmptyConstructionMeters() {
        new ConstructionPage(getContext()).verifyEmptyProgress();
        getRobot().interact(() -> {
            final javafx.scene.control.Label status = getNodeFinder()
                    .lookup("#statusBar .label")
                    .queryAs(javafx.scene.control.Label.class);
            assertEquals(14, status.getFont().getSize(), 0.01);
            for (Node node : getNodeFinder().lookup(".colony-overview .label")
                    .queryAll()) {
                assertEquals(
                        node.getStyleClass().contains("colony-heading") ? 24
                                : status.getFont().getSize(),
                        ((javafx.scene.control.Label) node).getFont().getSize(),
                        0.01,
                        "Colony overview inherits the shared default font");
            }
        });
    }

    public void verifySimplifiedCards() {
        assertTrue(getNodeFinder().lookup("#colony-move-right-area").queryAll()
                .isEmpty());
        assertTrue(getNodeFinder().lookup("#constructionOpen").queryAll()
                .isEmpty());
        verifyAreaHeading();
        assertEquals("Plan",
                getLabeledById("colony-section-construction").getText());
        assertEquals("Teaching",
                getLabeledById("colony-section-school").getText());
        for (String id : java.util.List.of("colony-section-cargo",
                "colony-section-people", "educationOpen", "tradeRouteOpen")) {
            assertTrue(getNodeFinder().lookup("#" + id).queryAll().isEmpty());
        }
        assertEquals("No transport units in the cargo depot.",
                getLabeledById("europe-cargo-title").getText());
        assertEquals("Outside colony",
                getLabeledById("colony-outside-title").getText());
        final VBox card = getNodeFinder().lookup("#colony-card-area")
                .queryAs(VBox.class);
        assertTrue(card.getBorder() == null
                || card.getBorder().getStrokes().isEmpty() || card.getBorder()
                        .getStrokes().get(0).getWidths().getTop() == 0);
    }

    public void verifyAreaHeading() {
        getRobot().interact(() -> {
            final Label area = getNodeFinder().lookup("#colony-title-area")
                    .queryAs(Label.class);
            final Label construction = getNodeFinder()
                    .lookup("#colony-title-construction").queryAs(Label.class);
            assertEquals(getContext().getClassFromGuice(I18n.class)
                    .get(ColonyMsg.overviewArea), area.getText());
            assertEquals(construction.getFont(), area.getFont());
            assertTrue(getNodeFinder().lookup("#colony-section-area").queryAll()
                    .isEmpty());
            assertFalse(area.getPseudoClassStates().contains(
                    javafx.css.PseudoClass.getPseudoClass("selected")));
        });
    }

    public void verifyConstructionLists() {
        final Node projects = getNodeFinder().lookup("#constructionProjects")
                .query();
        final Node queue = getNodeFinder().lookup("#constructionQueue").query();
        assertEquals(
                projects.localToScene(projects.getBoundsInLocal()).getMinY(),
                queue.localToScene(queue.getBoundsInLocal()).getMinY(), 0.5);
        assertEquals(projects.getBoundsInLocal().getHeight(),
                queue.getBoundsInLocal().getHeight(), 0.5);
        for (String id : java.util.List.of("constructionProjects",
                "constructionQueue")) {
            final javafx.scene.control.ListView<?> list = getNodeFinder()
                    .lookup("#" + id)
                    .queryAs(javafx.scene.control.ListView.class);
            assertTrue(list.getHeight() >= 150);
            assertTrue(list.getStyleClass().contains("paper-input"));
        }
    }

    public void placeCarrierAtColony(int carrier, int colony) {
        getRobot().interact(
                () -> getModel().getUnitById(carrier).placeToLocation(getModel()
                        .getColonyById(colony).orElseThrow().getLocation()));
    }

    public void clearDepot(final int colonyId) {
        getRobot().interact(() -> {
            final Colony colony = getModel().getColonyById(colonyId)
                    .orElseThrow();
            final org.akropia.model.Location destination = colony.getLocation()
                    .getNeighbors().get(0);
            new java.util.ArrayList<>(
                    getModel().getUnitsAt(colony.getLocation()))
                    .forEach(unit -> unit.placeToLocation(destination));
        });
    }

    public void verifyEmptyDepot() {
        getRobot().interact(() -> {
            assertEquals("No transport units in the cargo depot.",
                    getLabeledById("europe-cargo-title").getText());
            assertTrue(getNodeFinder().lookup("#colony-depot-empty").queryAll()
                    .isEmpty());
            assertEquals(
                    "No units ashore. Passengers aboard are not listed here. To disembark, select a ship and drag a passenger here from its hold.",
                    getLabeledById("colony-outside-title").getText());
            assertTrue(getNodeFinder().lookup("#colony-outside-empty")
                    .queryAll().isEmpty());
            assertTrue(getNodeFinder().lookup("#colony-outside-scroll").query()
                    .isManaged());
            final Node crate = getNodeFinder()
                    .lookup("#colony-cargo-depot .cratePanel").query();
            assertFalse(crate.getParent().isVisible());
            assertFalse(crate.getParent().isManaged());
            assertFalse(getNodeFinder().lookup("#europe-dock-scroll").query()
                    .isManaged());
        });
    }

    private final java.util.Map<String, Bounds> carrierGeometry = new java.util.HashMap<>();

    public int addSmallCarrier(final int colonyId) {
        final org.akropia.model.UnitType type = org.akropia.model.UnitType.CARAVEL;
        final int[] id = new int[1];
        getRobot().interact(() -> {
            final org.akropia.model.Player owner = getModel()
                    .getCurrentPlayer();
            owner.setGold(owner.getGold() + 10000);
            owner.buy(type);
            final org.akropia.model.Unit carrier = owner.getAllUnits().stream()
                    .filter(unit -> unit.getType() == type).findFirst()
                    .orElseThrow();
            carrier.placeToLocation(getModel().getColonyById(colonyId)
                    .orElseThrow().getLocation());
            id[0] = carrier.getId();
        });
        return id[0];
    }

    public void hoverCarrier(final int id) {
        hoverDepot();
        final Node carrier = getNodeFinder().lookup("#europe-dock-ship-" + id)
                .query();
        revealGameContent(carrier);
        getRobot().moveTo(carrier);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyCarrierSelected(final int id) {
        assertTrue(getNodeFinder().lookup("#europe-dock-ship-" + id)
                .queryAs(javafx.scene.control.ToggleButton.class).isSelected());
        assertEquals(1, getNodeFinder()
                .lookup("#colony-cargo-depot .harbor-unit").queryAll().stream()
                .filter(node -> ((javafx.scene.control.ToggleButton) node)
                        .isSelected())
                .count());
    }

    public void focusCarrier(final int id) {
        getRobot().interact(() -> getNodeFinder()
                .lookup("#europe-dock-ship-" + id).query().requestFocus());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyCarrierFocusWithoutBorder(final int focusedId,
            final int selectedId) {
        getRobot().interact(() -> {
            assertTrue(getNodeFinder().lookup("#europe-dock-ship-" + focusedId)
                    .query().isFocused());
            for (Node node : getNodeFinder()
                    .lookup("#colony-cargo-depot .harbor-unit").queryAll()) {
                final javafx.scene.control.ToggleButton button = (javafx.scene.control.ToggleButton) node;
                assertEquals(
                        button.getId().equals("europe-dock-ship-" + selectedId),
                        button.isSelected());
                assertEquals(button.isSelected() ? 1 : 0,
                        button.getBorder().getImages().size());
                for (var stroke : button.getBorder().getStrokes()) {
                    assertEquals(Color.TRANSPARENT, stroke.getTopStroke());
                    assertEquals(Color.TRANSPARENT, stroke.getRightStroke());
                    assertEquals(Color.TRANSPARENT, stroke.getBottomStroke());
                    assertEquals(Color.TRANSPARENT, stroke.getLeftStroke());
                }
            }
        });
    }

    public void prepareDepotScenario() throws Exception {
        final com.google.gson.JsonObject saved = new com.google.gson.Gson()
                .fromJson(java.nio.file.Files.readString(java.nio.file.Path
                        .of("src/test/scenarios/F227-colony-layout.akropia")),
                        com.google.gson.JsonObject.class);
        final var units = saved.getAsJsonObject("model")
                .getAsJsonArray("units");
        final var wagon = units.get(0).getAsJsonObject().deepCopy();
        wagon.addProperty("id", 139);
        wagon.addProperty("type", "WAGON");
        org.akropia.test.UnitNameFixture.assign(wagon);
        wagon.addProperty("movementThirds", 3);
        final var location = wagon.getAsJsonObject("placeMap")
                .getAsJsonObject("location");
        location.addProperty("x", 24);
        location.addProperty("y", 16);
        final var slots = new com.google.gson.JsonArray();
        slots.add(new com.google.gson.JsonObject());
        slots.add(new com.google.gson.JsonObject());
        wagon.getAsJsonObject("cargo").add("slots", slots);
        units.add(wagon);
        final com.google.gson.JsonObject colony = saved.getAsJsonObject("model")
                .getAsJsonArray("colonies").get(0).getAsJsonObject();
        for (var entry : colony.getAsJsonArray("constructions")) {
            final var construction = entry.getAsJsonObject();
            if (construction.get("type").getAsString().equals("TOWN_HALL")) {
                construction.getAsJsonArray("slots").get(0).getAsJsonObject()
                        .remove("workerId");
            }
            if (construction.get("type").getAsString()
                    .equals("CARPENTERS_STAND")) {
                construction.addProperty("type", "LUMBER_MILL");
                construction.getAsJsonArray("slots").get(0).getAsJsonObject()
                        .addProperty("workerId", 6);
            }
        }
        final java.io.File prepared = new java.io.File(
                System.getProperty("user.home"), "depot-lumber-mill.akropia");
        java.nio.file.Files.writeString(prepared.toPath(), saved.toString());
        org.mockito.Mockito.when(getContext()
                .getClassFromGuice(org.akropia.gui.FileSelectingService.class)
                .loadFile(org.mockito.ArgumentMatchers.any(java.io.File.class)))
                .thenReturn(prepared);
    }

    public void prepareFieldUnitSelectionScenario() throws Exception {
        final com.google.gson.JsonObject saved = new com.google.gson.Gson()
                .fromJson(java.nio.file.Files.readString(java.nio.file.Path
                        .of("src/test/scenarios/F227-colony-layout.akropia")),
                        com.google.gson.JsonObject.class);
        final var units = saved.getAsJsonObject("model")
                .getAsJsonArray("units");
        final var source = java.util.stream.StreamSupport
                .stream(units.spliterator(), false)
                .map(com.google.gson.JsonElement::getAsJsonObject)
                .filter(unit -> unit.get("id").getAsInt() == 4).findFirst()
                .orElseThrow();
        for (int id = 200; id <= 208; id++) {
            final var unit = source.deepCopy();
            unit.addProperty("id", id);
            org.akropia.test.UnitNameFixture.assign(unit);
            if (id == 207) {
                unit.addProperty("name",
                        "Alexandros Themistokles Nikandros Philon Demetrios Lysandros");
            }
            final var location = unit.getAsJsonObject("placeMap")
                    .getAsJsonObject("location");
            location.addProperty("x", id == 208 ? 25 : 23);
            location.addProperty("y", id == 208 ? 15 : 16);
            units.add(unit);
        }
        final java.io.File prepared = java.nio.file.Files
                .createTempFile("colony-field-units-", ".akropia").toFile();
        prepared.deleteOnExit();
        java.nio.file.Files.writeString(prepared.toPath(), saved.toString());
        org.mockito.Mockito.when(getContext()
                .getClassFromGuice(org.akropia.gui.FileSelectingService.class)
                .loadFile(org.mockito.ArgumentMatchers.any(java.io.File.class)))
                .thenReturn(prepared);
    }

    private javafx.scene.image.Image workerDragView;

    private void recordWorkerDragView(final Node source) {
        final var scene = source.getScene();
        final var dispatcher = scene.getEventDispatcher();
        workerDragView = null;
        scene.setEventDispatcher((event, tail) -> {
            final var result = dispatcher.dispatchEvent(event, tail);
            if (event
                    .getEventType() == javafx.scene.input.MouseEvent.DRAG_DETECTED) {
                // Read after bubbling: construction drag handlers live on
                // the parent of the canvas that starts the gesture.
                workerDragView = source
                        .startDragAndDrop(javafx.scene.input.TransferMode.MOVE)
                        .getDragView();
                scene.setEventDispatcher(dispatcher);
            }
            return result;
        });
    }

    public void verifyWorkerDragView(final int workerId) {
        getRobot().interact(() -> assertSame(
                getContext()
                        .getClassFromGuice(
                                org.akropia.gui.image.ImageProvider.class)
                        .getUnitImage(getModel().getUnitById(workerId)),
                workerDragView,
                "The dragged worker must supply its own cursor image"));
    }

    public void dragOutsideWorker(final int workerId) {
        final Node source = getNodeFinder().lookup("#colonyUnit-" + workerId)
                .query();
        revealGameContent(source);
        getRobot().interact(() -> recordWorkerDragView(source));
        getRobot().drag(source, javafx.scene.input.MouseButton.PRIMARY)
                .moveBy(20, 0);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void cancelWorkerDrag() {
        getRobot().push(KeyCode.ESCAPE)
                .release(javafx.scene.input.MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    private boolean carrierDragStarted;

    public void tryDraggingCarrier(final int carrierId) {
        final Node carrier = getNodeFinder()
                .lookup("#europe-dock-ship-" + carrierId).query();
        final var scene = carrier.getScene();
        final javafx.event.EventHandler<javafx.scene.input.DragEvent> observer = event -> {
            if (event.getGestureSource() == carrier) {
                carrierDragStarted = true;
            }
        };
        getRobot().interact(() -> {
            carrierDragStarted = false;
            scene.addEventFilter(javafx.scene.input.DragEvent.ANY, observer);
        });
        try {
            getRobot().drag(carrier, javafx.scene.input.MouseButton.PRIMARY)
                    .moveBy(30, 0)
                    .release(javafx.scene.input.MouseButton.PRIMARY);
            WaitForAsyncUtils.waitForFxEvents();
        } finally {
            getRobot().release(javafx.scene.input.MouseButton.PRIMARY);
            getRobot().interact(() -> scene.removeEventFilter(
                    javafx.scene.input.DragEvent.ANY, observer));
        }
    }

    public void verifyCarrierCannotDrag(final int carrierId) {
        getRobot()
                .interact(() -> assertFalse(carrierDragStarted, "Depot carrier "
                        + carrierId + " must not start a native drag"));
    }

    public void dragLumberWorkerToOutside() {
        final javafx.scene.Parent building = getNodeFinder()
                .lookup("#id_carpenter").queryAs(javafx.scene.Parent.class);
        final Canvas canvas = (Canvas) building.getChildrenUnmodifiable()
                .stream().filter(node -> node instanceof Canvas).findFirst()
                .orElseThrow();
        final Node target = getNodeFinder().lookup("#colony-outside-title")
                .query();
        revealGameContent(canvas);
        getRobot().interact(() -> recordWorkerDragView(canvas));
        getRobot().drag(canvas.localToScreen(16, 16),
                javafx.scene.input.MouseButton.PRIMARY).moveBy(20, 0);
        WaitForAsyncUtils.waitForFxEvents();
        revealGameContent(target);
        getRobot().moveTo(target);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyOutsideHighlight(final boolean expected) {
        getRobot().interact(() -> {
            final javafx.scene.layout.Region area = getNodeFinder()
                    .lookup("#colony-outside-area")
                    .queryAs(javafx.scene.layout.Region.class);
            final boolean highlighted = area.getBackground() != null
                    && area.getBackground().getFills().stream().anyMatch(
                            fill -> Color.BURLYWOOD.equals(fill.getFill()));
            assertEquals(expected, highlighted);
        });
    }

    public void dropWorkerOutside() {
        getRobot().release(javafx.scene.input.MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyWorkerOutside(final int workerId, final int colonyId) {
        final Colony colony = getModel().getColonyById(colonyId).orElseThrow();
        final org.akropia.model.Unit worker = getModel().getUnitById(workerId);
        assertTrue(worker.isAtPlaceLocation());
        assertEquals(colony.getLocation(), worker.getLocation());
        assertTrue(colony.getUnitsOutSideColony().contains(worker));
        assertEquals("Outside colony",
                getLabeledById("colony-outside-title").getText());
        assertTrue(colony.getConstructions().stream()
                .filter(c -> c.getType() == ConstructionType.LUMBER_MILL)
                .findFirst().orElseThrow().getConstructionSlots().get(0)
                .isEmpty());
    }

    public void rememberCarrierGeometry() {
        carrierGeometry.clear();
        getRobot().interact(() -> {
            for (Node node : getNodeFinder()
                    .lookup("#colony-cargo-depot .harbor-unit").queryAll()) {
                final Node icon = ((javafx.scene.control.ToggleButton) node)
                        .getGraphic();
                carrierGeometry.put(node.getId(),
                        icon.localToScene(icon.getBoundsInLocal()));
            }
        });
    }

    public void verifyCarrierGeometryUnchanged() {
        getRobot().interact(() -> {
            for (var entry : carrierGeometry.entrySet()) {
                final Node icon = getNodeFinder().lookup("#" + entry.getKey())
                        .queryAs(javafx.scene.control.ToggleButton.class)
                        .getGraphic();
                final Bounds actual = icon
                        .localToScene(icon.getBoundsInLocal());
                assertEquals(entry.getValue().getMinX(), actual.getMinX(), 0.1);
                assertEquals(entry.getValue().getMinY(), actual.getMinY(), 0.1);
                assertEquals(entry.getValue().getWidth(), actual.getWidth(),
                        0.1);
                assertEquals(entry.getValue().getHeight(), actual.getHeight(),
                        0.1);
            }
        });
    }

    public void verifyAvailableContainers(final int expectedCount) {
        getRobot().interact(() -> {
            final java.util.Set<Node> crates = getNodeFinder()
                    .lookup("#colony-cargo-depot .cratePanel").queryAll();
            assertEquals(expectedCount,
                    crates.stream().filter(Node::isVisible).count());
            assertEquals(expectedCount,
                    crates.stream().filter(Node::isManaged).count());
        });
    }

    public void hoverDepot() {
        final Node title = getNodeFinder().lookup("#europe-cargo-title")
                .query();
        revealGameContent(title);
        getRobot().moveTo(title);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void hoverContainer() {
        final Node crate = getNodeFinder()
                .lookup("#colony-cargo-depot .cratePanel").queryAll().stream()
                .filter(Node::isVisible).findFirst().orElseThrow();
        revealGameContent(crate);
        getRobot().moveTo(crate);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void pressCarrier(final int id) {
        final Node carrier = getNodeFinder().lookup("#europe-dock-ship-" + id)
                .query();
        getRobot().moveTo(carrier)
                .press(javafx.scene.input.MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void releaseCarrier() {
        getRobot().release(javafx.scene.input.MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyDepotSpacing() {
        getRobot().interact(() -> {
            final VBox depot = getNodeFinder().lookup("#colony-cargo-depot")
                    .queryAs(VBox.class);
            final Node title = depot.lookup("#colony-outside-area");
            assertEquals(9, depot.getSpacing() + VBox.getMargin(title).getTop(),
                    0.01);
            final javafx.scene.layout.Region scroll = (javafx.scene.layout.Region) depot
                    .lookup("#europe-dock-scroll");
            assertEquals(57.6, scroll.getPrefHeight(), 0.01);
        });
    }

    public void verifyDepot(String expectedTitle) {
        getRobot().interact(() -> {
            final VBox depot = getNodeFinder().lookup("#colony-cargo-depot")
                    .queryAs(VBox.class);
            assertEquals(expectedTitle,
                    getLabeledById("europe-cargo-title").getText());
            assertNotNull(depot.lookup("#colony-outside-scroll"));
            final javafx.scene.layout.Region dock = (javafx.scene.layout.Region) depot
                    .lookup(".panel-dock");
            assertTrue(dock.getBackground().getFills().stream().allMatch(
                    fill -> Color.TRANSPARENT.equals(fill.getFill())));
            assertTrue(depot.isVisible());
            assertTrue(depot.lookupAll(".separator").isEmpty());
            assertTrue(depot.lookup("#europe-dock-scroll").isManaged());
            for (Node node : depot.lookupAll(".harbor-crate-face")) {
                final javafx.scene.shape.SVGPath face = (javafx.scene.shape.SVGPath) node;
                assertEquals(Color.TRANSPARENT, face.getFill());
                assertEquals(Color.BLACK, face.getStroke());
                assertEquals(2, face.getStrokeWidth());
                if (!face.getParent().getPseudoClassStates().contains(
                        javafx.css.PseudoClass.getPseudoClass("closed"))) {
                    assertEquals("M 3 3 L 42 2 L 43 42 L 2 43 Z ",
                            face.getContent());
                }
            }
            assertTrue(depot.getBorder() == null || depot.getBorder()
                    .getInsets().equals(javafx.geometry.Insets.EMPTY));
            Node title = getNodeFinder().lookup("#europe-cargo-title").query();
            Node area = getNodeFinder().lookup("#colony-title-area").query();
            final Bounds areaBounds = area
                    .localToScene(area.getBoundsInLocal());
            final Bounds titleBounds = title
                    .localToScene(title.getBoundsInLocal());
            final Bounds depotBounds = depot
                    .localToScene(depot.getBoundsInLocal());
            assertTrue(titleBounds.getMinY() >= areaBounds.getMaxY());
            final Node depotHeading = depot.lookup("#colony-title-depot");
            assertEquals(depotBounds.getMinY() + depot.getInsets().getTop() + 8,
                    depotHeading.localToScene(depotHeading.getLayoutBounds())
                            .getMinY(),
                    2);
            assertTrue(titleBounds.getMinY() >= depotHeading
                    .localToScene(depotHeading.getLayoutBounds()).getMaxY());
            assertTrue(titleBounds.getMaxY() <= depotBounds.getMaxY());
        });
    }

    public void revealSummaries() {
        revealGameContent(
                getNodeFinder().lookup("#colony-card-school").query());
    }

    public void revealOverviewControl(final String id) {
        final Node control = getNodeFinder().lookup("#" + id).query();
        revealGameContent(
                control instanceof Label ? control.lookup(".text") : control);
    }

    public void verifyOverviewControlVisible(final String id) {
        getRobot().interact(() -> {
            final Region control = getNodeFinder().lookup("#" + id)
                    .queryAs(Region.class);
            final Node viewport = getNodeFinder()
                    .lookup(".screen-scroll > .viewport").query();
            final Bounds visible = viewport
                    .localToScene(viewport.getBoundsInLocal());
            final Node target = control instanceof Label
                    ? control.lookup(".text")
                    : control;
            final Bounds bounds = target
                    .localToScene(target.getBoundsInLocal());
            assertTrue(control.getWidth() > 60, id);
            assertTrue(bounds.getMinX() >= visible.getMinX() - 1, id);
            assertTrue(bounds.getMaxX() <= visible.getMaxX() + 1, id);
        });
    }

    public void verifySummaryPanels() {
        getRobot().interact(() -> {
            for (String section : List.of("construction", "school")) {
                Region card = getNodeFinder().lookup("#colony-card-" + section)
                        .queryAs(Region.class);
                assertTrue(card.getWidth() >= 320, "Summary remains readable");
                assertEquals(360, card.getHeight(), .1);
            }
            assertTrue(getNodeFinder().lookup("#colony-scroll-construction")
                    .queryAll().isEmpty());
            javafx.scene.control.ScrollPane scroll = getNodeFinder()
                    .lookup("#colony-scroll-school")
                    .queryAs(javafx.scene.control.ScrollPane.class);
            assertTrue(scroll.isVisible());
            assertTrue(scroll.isFitToWidth());
            assertTrue(scroll.getViewportBounds().getHeight() > 200);
            assertTrue(getNodeFinder().lookup("#schoolPanel .combo-box")
                    .queryAll().isEmpty());
            assertEquals("School not built",
                    getLabeledById("schoolState").getText());
        });
    }

    public void verifySectionOrder(final String... expected) {
        final javafx.scene.layout.Pane cards = getNodeFinder()
                .lookup("#colony-overviews")
                .queryAs(javafx.scene.layout.Pane.class);
        assertEquals(java.util.Arrays.asList(expected), cards.getChildren()
                .stream().map(Node::getId).collect(Collectors.toList()));
    }

    public void verifyOverviewRows() {
        getRobot().interact(() -> {
            final Region overviews = getNodeFinder().lookup("#colony-overviews")
                    .queryAs(Region.class);
            final Node area = overviews.lookup("#colony-card-area");
            final Node depot = getNodeFinder().lookup("#colony-cargo-depot")
                    .query();
            final Node buildings = getNodeFinder().lookup(".colony-structures")
                    .query();
            final Node stock = getNodeFinder().lookup(".colony-stock").query();
            final Node construction = overviews
                    .lookup("#colony-card-construction");
            final Node school = overviews.lookup("#colony-card-school");
            final Bounds areaBounds = area.localToScene(area.getLayoutBounds());
            final Bounds depotBounds = depot
                    .localToScene(depot.getLayoutBounds());
            final Bounds buildingBounds = buildings
                    .localToScene(buildings.getLayoutBounds());
            final Bounds stockBounds = stock
                    .localToScene(stock.getLayoutBounds());
            final Bounds constructionBounds = construction
                    .localToScene(construction.getLayoutBounds());
            final Bounds schoolBounds = school
                    .localToScene(school.getLayoutBounds());
            assertEquals(overviews.getWidth(), areaBounds.getWidth(), 1);
            assertEquals(areaBounds.getWidth(), buildingBounds.getWidth(), 1);
            assertTrue(buildingBounds.getMaxY() <= stockBounds.getMinY());
            assertTrue(stockBounds.getMaxY() <= areaBounds.getMinY());
            assertEquals(areaBounds.getMaxY() + 16, schoolBounds.getMinY(), 1);
            assertEquals(schoolBounds.getMinY(), constructionBounds.getMinY(),
                    1);
            assertEquals(areaBounds.getMinX(), schoolBounds.getMinX(), 1);
            assertEquals(schoolBounds.getMinY(), depotBounds.getMinY(), 1);
            assertEquals(schoolBounds.getMaxX() + 16, depotBounds.getMinX(), 1);
            assertEquals(depotBounds.getMaxX() + 16,
                    constructionBounds.getMinX(), 1);
            assertEquals(schoolBounds.getWidth(), depotBounds.getWidth(), 1);
            assertEquals(schoolBounds.getWidth(), constructionBounds.getWidth(),
                    1);
            assertEquals(areaBounds.getMaxX(), constructionBounds.getMaxX(), 1);
        });
    }

    public void verifyPageHorizontalScrolling(final boolean expected) {
        getRobot().interact(() -> {
            final ScrollPane scroll = getNodeFinder().lookup(".screen-scroll")
                    .queryAs(ScrollPane.class);
            final javafx.scene.control.ScrollBar bar = getNodeFinder()
                    .lookup(".screen-scroll > .scroll-bar:horizontal")
                    .queryAs(javafx.scene.control.ScrollBar.class);
            assertEquals(expected, bar.isVisible());
            assertEquals(expected, scroll.getContent().getLayoutBounds()
                    .getWidth() > scroll.getViewportBounds().getWidth() + 1);
        });
    }

    public void scrollWorkspaceRight() {
        final Node thumb = getNodeFinder()
                .lookup(".screen-scroll > .scroll-bar:horizontal .thumb")
                .query();
        final Node track = getNodeFinder()
                .lookup(".screen-scroll > .scroll-bar:horizontal .track")
                .query();
        final Bounds bounds = track.localToScreen(track.getBoundsInLocal());
        getRobot().drag(thumb, javafx.scene.input.MouseButton.PRIMARY)
                .dropTo(bounds.getMaxX(), bounds.getCenterY());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyWorkspaceAtRightEdge() {
        final ScrollPane scroll = getNodeFinder().lookup(".screen-scroll")
                .queryAs(ScrollPane.class);
        assertEquals(scroll.getHmax(), scroll.getHvalue(), .01);
    }

    public void verifyDetail(final String expectedControl) {
        final Node detail = getNodeFinder().lookup("#colony-detail").query();
        final Node control = detail.lookup("#" + expectedControl);
        assertNotNull(control);
        assertTrue(control.isVisible());
        assertTrue(control.isManaged());
        assertEquals(2, getNodeFinder().lookup("#colony-overviews")
                .queryAs(javafx.scene.layout.Pane.class).getChildren().size());
    }

    public void selectFieldUnit(final int unitId) {
        final ListView<Unit> units = getNodeFinder()
                .lookup("#colony-field-units").queryAs(ListView.class);
        final Unit target = units.getItems().stream()
                .filter(unit -> unit.getId() == unitId).findFirst()
                .orElseThrow();
        getRobot().interact(() -> units.scrollTo(target));
        WaitForAsyncUtils.waitForFxEvents();
        final Node cell = getNodeFinder().lookup("#colony-field-unit-" + unitId)
                .query();
        revealGameContent(cell);
        getRobot().clickOn(cell);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void repaintColony() {
        getRobot().interact(() -> getContext()
                .getClassFromGuice(com.google.common.eventbus.EventBus.class)
                .post(new org.akropia.gui.screen.colony.RepaintColonyEvent()));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyFieldUnits(final int... expectedIds) {
        getRobot().interact(() -> {
            final ListView<Unit> units = getNodeFinder()
                    .lookup("#colony-field-units").queryAs(ListView.class);
            assertEquals(
                    java.util.Arrays.stream(expectedIds).sorted().boxed()
                            .collect(Collectors.toList()),
                    units.getItems().stream().map(Unit::getId).sorted()
                            .collect(Collectors.toList()));
        });
    }

    public void verifyFieldUnitLabel(final int unitId,
            final String expectedProfession, final String expectedWork) {
        getRobot().interact(() -> {
            final javafx.scene.control.Labeled cell = getLabeledById(
                    "colony-field-unit-" + unitId);
            final String name = getModel().getUnitById(unitId).getName()
                    .orElseThrow();
            final String identity = expectedUnitLabel(unitId,
                    expectedProfession);
            final String expected = name + "\n"
                    + identity.substring(name.length() + 3)
                    + (expectedWork.isEmpty() ? "" : "\n" + expectedWork);
            assertEquals(expected, cell.getText());
            final Text rendered = (Text) cell.lookup(".text");
            assertEquals(expected, rendered.getText(),
                    "The complete unit label is visible");
            assertTrue(cell.localToScene(cell.getLayoutBounds()).contains(
                    rendered.localToScene(rendered.getBoundsInLocal())));
            final ListView<?> units = getNodeFinder()
                    .lookup("#colony-field-units").queryAs(ListView.class);
            assertTrue(units.lookupAll(".scroll-bar").stream()
                    .map(javafx.scene.control.ScrollBar.class::cast)
                    .noneMatch(bar -> bar
                            .getOrientation() == javafx.geometry.Orientation.HORIZONTAL
                            && bar.isVisible()),
                    "Long unit labels wrap without horizontal scrolling");
        });
    }

    public void verifyFieldUnitsScrollable() {
        getRobot().interact(() -> {
            final ListView<?> units = getNodeFinder()
                    .lookup("#colony-field-units").queryAs(ListView.class);
            assertTrue(units.lookupAll(".scroll-bar").stream()
                    .map(javafx.scene.control.ScrollBar.class::cast)
                    .anyMatch(bar -> bar
                            .getOrientation() == javafx.geometry.Orientation.VERTICAL
                            && bar.isVisible() && bar.getMax() > bar.getMin()),
                    "All field units remain reachable by local scrolling");
        });
    }

    public void verifySelectedFieldUnit(final int expectedId,
            final String expectedState) {
        getRobot().interact(() -> {
            final ListView<Unit> units = getNodeFinder()
                    .lookup("#colony-field-units").queryAs(ListView.class);
            assertSame(getModel().getUnitById(expectedId),
                    units.getSelectionModel().getSelectedItem());
            final String cell = getLabeledById(
                    "colony-field-unit-" + expectedId).getText();
            assertFalse(cell.isBlank());
            getModel().getUnitById(expectedId).getName().ifPresent(
                    name -> assertTrue(cell.startsWith(name + "\n")));
            final Label state = (Label) getLabeledById(
                    "colony-field-worker-state");
            final I18n texts = getContext().getClassFromGuice(I18n.class);
            if (expectedState.equals(texts.get(ColonyMsg.fieldWorking))) {
                assertTrue(cell.endsWith("\n" + expectedState));
                assertFalse(state.isVisible());
                assertFalse(state.isManaged());
                assertEquals(texts.get(ColonyMsg.outputLabel),
                        getLabeledById("colony-field-activity-title")
                                .getText());
                final Region production = getNodeFinder()
                        .lookup("#colony-field-production-scroll")
                        .queryAs(Region.class);
                assertTrue(production.isVisible());
                assertEquals(
                        units.localToScene(units.getLayoutBounds()).getMinY(),
                        production.localToScene(production.getLayoutBounds())
                                .getMinY(),
                        1);
            } else {
                assertTrue(state.isVisible());
                assertEquals(expectedState, state.getText());
            }
        });
    }

    public void verifyNoFieldUnitSelected(final String expectedLabel) {
        getRobot().interact(() -> {
            final ListView<?> units = getNodeFinder()
                    .lookup("#colony-field-units").queryAs(ListView.class);
            assertNull(units.getSelectionModel().getSelectedItem());
            assertTrue(getLabeledById("colony-field-prompt").isVisible());
            assertEquals(expectedLabel,
                    getLabeledById("colony-field-prompt").getText());
        });
    }

    public void verifyFieldYield(final Goods... expected) {
        final I18n texts = getContext().getClassFromGuice(I18n.class);
        final Label label = (Label) getLabeledById("colony-field-yield");
        if (expected.length == 1) {
            final Goods item = expected[0];
            assertEquals(texts.get(ColonyMsg.fieldRate,
                    texts.get(org.akropia.gui.GoodsTypeName
                            .getNameForGoodsType(item.getType())),
                    item.getAmount()), label.getText());
            assertNotNull(((javafx.scene.image.ImageView) label.getGraphic())
                    .getImage());
            return;
        }
        assertEquals(0, expected.length);
        assertNull(label.getGraphic());
        assertEquals(texts.get(ColonyMsg.yieldSummary, "0"), label.getText());
    }

    public void verifyFieldColumns(final double height) {
        getRobot().interact(() -> {
            getContext().getPrimaryStage().getScene().getRoot().layout();
            final Region panel = getNodeFinder().lookup("#colony-fields-panel")
                    .queryAs(Region.class);
            final Region management = getNodeFinder()
                    .lookup("#colony-management").queryAs(Region.class);
            assertEquals(height, panel.getHeight(), 1);
            assertEquals(management.getWidth(), panel.getWidth(), 1);
            final List<String> columns = List.of("left", "selection",
                    "activity");
            final List<String> below = List.of("colony-card-school",
                    "colony-cargo-depot", "colony-card-construction");
            final List<String> titles = List.of("detail", "units", "activity");
            final Node map = panel.lookup("#colony-field-map");
            final Bounds mapBounds = map.localToScene(map.getLayoutBounds());
            for (int i = 0; i < columns.size(); i++) {
                final Region column = (Region) panel
                        .lookup("#colony-field-" + columns.get(i));
                final Node card = management.lookup("#" + below.get(i));
                final Bounds bounds = column
                        .localToScene(column.getLayoutBounds());
                final Bounds cardBounds = card
                        .localToScene(card.getLayoutBounds());
                assertEquals(cardBounds.getMinX(), bounds.getMinX(), 1,
                        columns.get(i));
                assertEquals(cardBounds.getWidth(), bounds.getWidth(), 1);
                assertEquals(height, bounds.getHeight(), 1);
                final Label caption = (Label) column
                        .lookup("#colony-field-" + titles.get(i) + "-title");
                assertEquals(bounds.getMinY(), caption
                        .localToScene(caption.getLayoutBounds()).getMinY(), 1);
                assertEquals(24, caption.getHeight(), 1);
                assertEquals(caption.getText(),
                        ((Text) caption.lookup(".text")).getText());
            }
            final ListView<?> units = (ListView<?>) panel
                    .lookup("#colony-field-units");
            final Bounds listBounds = units
                    .localToScene(units.getLayoutBounds());
            assertEquals(mapBounds.getMinY(), listBounds.getMinY(), 1);
            assertEquals(height - 30, listBounds.getHeight(), 1);
            assertSame(units, panel.lookup("#colony-field-selection")
                    .lookup("#colony-field-units"));
            final Node activity = panel.lookup("#colony-field-activity");
            assertNull(activity.lookup("#colony-field-units"));
            assertNull(activity.lookup("#colony-field-worker"));
            final boolean producing = activity
                    .lookup("#colony-field-production-scroll").isVisible();
            assertEquals(producing,
                    activity.lookup("#colony-field-rate-title").isVisible());
            assertEquals(
                    getContext().getClassFromGuice(I18n.class)
                            .get(producing ? ColonyMsg.outputLabel
                                    : ColonyMsg.fieldActivity),
                    getLabeledById("colony-field-activity-title").getText());
            final ScrollPane detail = (ScrollPane) panel
                    .lookup("#colony-field-detail-scroll");
            final Bounds facts = detail.localToScene(detail.getLayoutBounds());
            assertEquals(mapBounds.getMaxX() + 12, facts.getMinX(), 1);
            assertEquals(mapBounds.getMinY(), facts.getMinY(), 1);
            assertTrue(facts.getMaxX() < listBounds.getMinX());
            final Node content = detail.getContent();
            final Node preview = content.lookup("#colony-field-preview");
            final Node name = content.lookup("#colony-field-name");
            assertSame(preview.getParent(), name.getParent());
            assertTrue(preview.getBoundsInParent().getMaxX() < name
                    .getBoundsInParent().getMinX());
            double previousBottom = preview.getParent().getBoundsInParent()
                    .getMaxY();
            for (String id : List.of("colony-field-info",
                    "colony-field-yield")) {
                final Node fact = content.lookup("#" + id);
                assertSame(content, fact.getParent());
                assertTrue(fact.getBoundsInParent().getMinY() >= previousBottom,
                        id);
                previousBottom = fact.getBoundsInParent().getMaxY();
            }
            assertTrue(getNodeFinder().lookup("#colony-detail").query()
                    .isVisible());
        });
    }

    public void showFieldDetail(final String id) {
        final Node control = getNodeFinder().lookup("#" + id).query();
        revealGameContent(
                control instanceof Label ? control.lookup(".text") : control);
    }

    public void verifyFieldDetailVisible(final String id) {
        getRobot().interact(() -> {
            final Node detail = getNodeFinder().lookup("#" + id).query();
            final ScrollPane scroll = getNodeFinder()
                    .lookup("#colony-field-detail-scroll")
                    .queryAs(ScrollPane.class);
            assertTrue(detail.isVisible(), id);
            assertTrue(detail.isManaged(), id);
            assertSame(detail, scroll.getContent().lookup("#" + id));
            for (final Node viewport : List.of(scroll.lookup(".viewport"),
                    getNodeFinder().lookup(".screen-scroll > .viewport")
                            .query())) {
                final Bounds visible = viewport
                        .localToScene(viewport.getBoundsInLocal());
                assertTrue(
                        visible.contains(
                                detail.localToScene(detail.getLayoutBounds())),
                        id + " remains reachable in " + viewport);
                if (detail instanceof Label) {
                    final Label label = (Label) detail;
                    final Text rendered = (Text) label.lookup(".text");
                    assertEquals(label.getText(), rendered.getText(), id);
                    assertTrue(label.getHeight() + 1 >= label
                            .prefHeight(label.getWidth()), id);
                    assertTrue(
                            visible.contains(rendered
                                    .localToScene(rendered.getLayoutBounds())),
                            id);
                }
            }
        });
    }

    public void verifyCenter(final int colonyId) {
        verifyNoProductionChoices();
        final I18n texts = getContext().getClassFromGuice(I18n.class);
        verifyNoFieldUnitSelected(texts.get(ColonyMsg.automaticProduction));
        final String goods = getModel().getColonyById(colonyId).orElseThrow()
                .getTownCommonsProduction().stream()
                .map(item -> texts
                        .get(org.akropia.gui.GoodsTypeName
                                .getNameForGoodsType(item.getType()))
                        + ": " + item.getAmount())
                .collect(Collectors.joining(", "));
        assertEquals(
                texts.get(ColonyMsg.yieldSummary,
                        goods.isEmpty() ? "0" : goods),
                getLabeledById("colony-field-yield").getText());
        assertNull(getLabeledById("colony-field-yield").getGraphic());
    }

    public void verifyEmptyField() {
        verifyNoProductionChoices();
        verifyNoFieldUnitSelected(getContext().getClassFromGuice(I18n.class)
                .get(ColonyMsg.noWorker));
        verifyFieldYield();
    }

    public void verifyNoProductionChoices() {
        final VBox output = getNodeFinder().lookup("#colony-field-output")
                .queryAs(VBox.class);
        assertTrue(output.getChildren().isEmpty());
        final Node production = getNodeFinder()
                .lookup("#colony-field-production-scroll").query();
        assertFalse(production.isVisible());
        assertFalse(production.isManaged());
    }

    private javafx.scene.image.WritableImage snapshotCanvas(
            final Canvas canvas) {
        javafx.scene.Scene scene = canvas.getScene();
        javafx.scene.layout.Region root = (javafx.scene.layout.Region) scene
                .getRoot();
        double width = scene.getWidth(), height = scene.getHeight();
        double preferredWidth = root.getPrefWidth(),
                preferredHeight = root.getPrefHeight();
        try {
            // A node snapshot must not autosize the live scene to all scroll
            // content.
            root.setPrefSize(width, height);
            return canvas.snapshot(null, null);
        } finally {
            root.setPrefSize(preferredWidth, preferredHeight);
            root.resize(width, height);
            root.layout();
        }
    }

    public void verifyPreviewMatchesMap(final int column, final int row) {
        getRobot().interact(() -> {
            final Canvas map = getNodeFinder().lookup("#colony-field-map")
                    .queryAs(Canvas.class);
            final Canvas preview = getNodeFinder()
                    .lookup("#colony-field-preview").queryAs(Canvas.class);
            final int size = (int) (map.getWidth() / 3);
            final Bounds actual = preview
                    .localToScene(preview.getLayoutBounds());
            assertEquals(size, actual.getWidth(), .01);
            assertEquals(size, actual.getHeight(), .01);
            final javafx.scene.image.PixelReader mapPixels = snapshotCanvas(map)
                    .getPixelReader();
            final javafx.scene.image.PixelReader detailPixels = snapshotCanvas(
                    preview).getPixelReader();
            // Compare terrain and worker pixels outside the map's crop badge
            // and frame.
            for (int x = 28; x < size - 4; x++) {
                for (int y = 4; y < size - 4; y++) {
                    assertEquals(
                            mapPixels.getArgb(column * size + x,
                                    row * size + y),
                            detailPixels.getArgb(x, y),
                            "Preview pixel " + x + "," + y);
                }
            }
        });
    }

    /**
     * The west field lists each product once with this field's yield, both for
     * a product whose best field is this one and for a product yielding more on
     * another field.
     */
    public void revealProductionChoices() {
        final VBox output = getNodeFinder().lookup("#colony-field-output")
                .queryAs(VBox.class);
        revealGameContent(output.getChildren().stream()
                .map(RadioButton.class::cast).filter(RadioButton::isSelected)
                .findFirst().orElseThrow());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void hoverProductionChoices() {
        final VBox output = getNodeFinder().lookup("#colony-field-output")
                .queryAs(VBox.class);
        final RadioButton selected = output.getChildren().stream()
                .map(RadioButton.class::cast).filter(RadioButton::isSelected)
                .findFirst().orElseThrow();
        revealGameContent(selected);
        getRobot().moveTo(selected);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyTileFacts(final int colonyId, final String expectedHelp) {
        assertTrue(getNodeFinder().lookup("#colony-field-output").query()
                .isHover());
        final I18n texts = getContext().getClassFromGuice(I18n.class);
        org.akropia.model.Terrain terrain = getModel().getMap()
                .getTerrainAt(getModel().getColonyById(colonyId).orElseThrow()
                        .getColonyFieldInDirection(Direction.west)
                        .getLocation());
        String facts = getNodeFinder().lookup("#colony-field-info")
                .queryLabeled().getText();
        assertTrue(facts.contains(
                texts.get(ColonyMsg.tileMovement, terrain.getMoveCost())));
        assertTrue(facts.contains(texts.get(ColonyMsg.tileDefense,
                terrain.isHasTrees()
                        ? terrain.getTerrainType().getDefenseBonusWithTree()
                        : terrain.getTerrainType().getDefenseBonus())));
        javafx.scene.layout.Region production = (javafx.scene.layout.Region) getNodeFinder()
                .lookup("#colony-field-production-scroll").query();
        final Region workerColumn = getNodeFinder()
                .lookup("#colony-field-activity").queryAs(Region.class);
        assertTrue(production.getWidth() <= workerColumn.getWidth());
        assertNotNull(getNodeFinder().lookup("#colony-field-detail-scroll")
                .query().lookup("#colony-field-info"));
        assertTrue(production.lookupAll(".label").stream().noneMatch(
                node -> node instanceof Label && texts.get(ColonyMsg.outputHelp)
                        .equals(((Label) node).getText())));
        assertEquals(expectedHelp, getNodeFinder().lookup("#statusBarLabel")
                .queryLabeled().getText());
    }

    public void verifyProductionChoices(final int colonyId,
            final GoodsType bestHere, final GoodsType betterElsewhere,
            final String expectedFoodHelp) {
        getRobot().interact(() -> {
            final Colony colony = getModel().getColonyById(colonyId)
                    .orElseThrow();
            final org.akropia.model.ColonyField field = colony
                    .getColonyFieldInDirection(Direction.west);
            final List<ColonyJobChoice> all = colony
                    .getJobChoices(field.getUnit().orElseThrow());
            final ColonyJobChoice here = bestChoice(all, bestHere);
            assertEquals(field.getLocation(),
                    here.getTargetLocation().orElseThrow(),
                    bestHere + " is best on the selected field");
            final ColonyJobChoice elsewhere = bestChoice(all, betterElsewhere);
            assertNotEquals(field.getLocation(),
                    elsewhere.getTargetLocation().orElseThrow(),
                    betterElsewhere + " is best on another field");
            assertTrue(elsewhere.getPotential().orElseThrow()
                    .getAmount() > all.stream().filter(choice -> choice
                            .getKind() == ColonyJobChoice.Kind.CURRENT_FIELD
                            && choice.getPotential().map(Goods::getType)
                                    .orElse(null) == betterElsewhere)
                            .findFirst().orElseThrow().getPotential()
                            .orElseThrow().getAmount(),
                    betterElsewhere + " yields more on another field");
            final List<ColonyJobChoice> expected = all.stream()
                    .filter(choice -> choice
                            .getKind() == ColonyJobChoice.Kind.CURRENT_FIELD
                            && choice.getUnavailableReason().isEmpty())
                    .collect(Collectors.toList());
            final VBox output = getNodeFinder().lookup("#colony-field-output")
                    .queryAs(VBox.class);
            final ScrollPane production = getNodeFinder()
                    .lookup("#colony-field-production-scroll")
                    .queryAs(ScrollPane.class);
            assertSame(output, production.getContent());
            assertTrue(production.isVisible());
            assertTrue(production.isManaged());
            assertEquals(expected.size(), output.getChildren().size());
            assertEquals(expected.size(),
                    output.getChildren().stream().map(Node::getUserData)
                            .distinct().count(),
                    "Each product is offered once");
            assertTrue(expected.stream().anyMatch(choice -> choice
                    .getPotential().orElseThrow().getType() == bestHere));
            assertTrue(
                    expected.stream().anyMatch(choice -> choice.getPotential()
                            .orElseThrow().getType() == betterElsewhere));
            assertTrue(expected.size() > 1);
            final I18n texts = getContext().getClassFromGuice(I18n.class);
            for (final ColonyJobChoice choice : expected) {
                final Goods goods = choice.getPotential().orElseThrow();
                assertEquals(1,
                        getNodeFinder()
                                .lookup("#colony-field-output-"
                                        + goods.getType().name())
                                .queryAll().size(),
                        goods.getType() + " row");
                final RadioButton option = getNodeFinder()
                        .lookup("#colony-field-output-"
                                + goods.getType().name())
                        .queryAs(RadioButton.class);
                assertTrue(option.isVisible());
                assertFalse(option.isDisabled());
                assertEquals(goods.getType(), option.getUserData());
                assertEquals(Integer.toString(goods.getAmount()),
                        getLabeledById(
                                "colony-field-yield-" + goods.getType().name())
                                .getText());
                final String name = texts.get(org.akropia.gui.GoodsTypeName
                        .getNameForGoodsType(goods.getType()));
                assertEquals(
                        name + ", "
                                + texts.get(ColonyMsg.yieldSummary,
                                        goods.getAmount()),
                        option.getAccessibleText());
                assertEquals(
                        (goods.getType() == GoodsType.GRAIN
                                ? expectedFoodHelp + " "
                                : "") + texts.get(ColonyMsg.outputHelp),
                        option.getAccessibleHelp());
                assertTrue(option.lookupAll(".label").stream().anyMatch(
                        node -> name.equals(((Label) node).getText())));
                assertTrue(
                        output.localToScene(output.getLayoutBounds()).contains(
                                option.localToScene(option.getLayoutBounds())));
            }
            assertEquals(1, output.getChildren().stream()
                    .filter(node -> ((RadioButton) node).isSelected()).count());
        });
    }

    public List<GoodsType> getProductionChoices() {
        return getNodeFinder().lookup("#colony-field-output")
                .queryAs(VBox.class).getChildren().stream()
                .map(node -> (GoodsType) node.getUserData())
                .collect(Collectors.toList());
    }

    public void showProductionChoice(final GoodsType type) {
        revealGameContent(getNodeFinder()
                .lookup("#colony-field-output-" + type.name()).query());
    }

    public void verifyProductionOptionVisible(final GoodsType type) {
        final Node option = getNodeFinder()
                .lookup("#colony-field-output-" + type.name()).query();
        getRobot().interact(() -> {
            final ScrollPane production = getNodeFinder()
                    .lookup("#colony-field-production-scroll")
                    .queryAs(ScrollPane.class);
            for (final Node viewport : List.of(production.lookup(".viewport"),
                    getNodeFinder().lookup(".screen-scroll > .viewport")
                            .query())) {
                final Bounds visible = viewport
                        .localToScene(viewport.getBoundsInLocal());
                assertTrue(
                        visible.contains(
                                option.localToScene(option.getLayoutBounds())),
                        "Product remains reachable in " + viewport);
                for (final Node node : option.lookupAll(".label")) {
                    final Label label = (Label) node;
                    final Text rendered = (Text) label.lookup(".text");
                    assertEquals(label.getText(), rendered.getText(),
                            "Complete product text");
                    assertTrue(
                            visible.contains(rendered
                                    .localToScene(rendered.getLayoutBounds())),
                            label.getText());
                }
            }
        });
    }

    private ColonyJobChoice bestChoice(final List<ColonyJobChoice> choices,
            final GoodsType type) {
        return choices.stream().filter(
                choice -> choice.getKind() == ColonyJobChoice.Kind.BEST_FIELD
                        && choice.getUnavailableReason().isEmpty()
                        && choice.getPotential().map(Goods::getType)
                                .orElse(null) == type)
                .findFirst().orElseThrow();
    }

    public void verifyOutputFocused(final GoodsType expected) {
        final Node option = getNodeFinder()
                .lookup("#colony-field-output-" + expected.name()).query();
        assertTrue(option.isFocused());
        verifyProductionOptionVisible(expected);
    }

    public void verifyMapFocused() {
        assertTrue(getNodeFinder().lookup("#colony-field-map").query()
                .isFocused());
    }

    public void verifyMapTileSize(final double expectedTileSize) {
        getRobot().interact(() -> {
            final Canvas canvas = getNodeFinder().lookup("#colony-field-map")
                    .queryAs(Canvas.class);
            final Bounds bounds = canvas.localToScene(canvas.getLayoutBounds());
            assertEquals(3 * expectedTileSize, bounds.getWidth(), .01,
                    "Surrounding map width");
            assertEquals(3 * expectedTileSize, bounds.getHeight(), .01,
                    "Surrounding map height");
        });
    }

    public void verifySelectedTileColor(final int column, final int row,
            final Color expected) {
        getRobot().interact(() -> {
            final Canvas canvas = getNodeFinder().lookup("#colony-field-map")
                    .queryAs(Canvas.class);
            final double size = canvas.getWidth() / 3;
            final Color actual = snapshotCanvas(canvas).getPixelReader()
                    .getColor((int) ((column + .5) * size),
                            (int) (row * size + 2));
            assertEquals(expected, actual, "Selected tile frame color");
        });
    }

    public void verifyOutput(final GoodsType expected,
            final int expectedYield) {
        final RadioButton output = getNodeFinder()
                .lookup("#colony-field-output-" + expected.name())
                .queryAs(RadioButton.class);
        assertFalse(output.isDisabled());
        assertTrue(output.isSelected());
        assertEquals(Integer.toString(expectedYield),
                getLabeledById("colony-field-yield-" + expected.name())
                        .getText());
    }

    public void verifyBuildingLevel(final String id,
            final ConstructionType expected) {
        assertSame(expected,
                getNodeFinder().lookup("#" + id).query().getUserData());
    }
}
