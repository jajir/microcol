package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.europe.Europe;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.i18n.I18n;
import org.akropia.model.PlaceHighSea;
import org.akropia.model.Goods;
import org.akropia.model.unit.UnitWithCargo;
import org.testfx.util.WaitForAsyncUtils;
import com.google.common.eventbus.EventBus;

import javafx.geometry.Bounds;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ContentDisplay;
import javafx.scene.input.MouseButton;
import javafx.scene.paint.Color;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

/** The illustrated harbor keeps every unit reachable at its native size. */
public final class EuropeHarborPage extends AbstractScreen {
    private static final List<String> GROUPS = List.of("incoming", "outgoing",
            "dock", "pier");

    public EuropeHarborPage(final TestContext context) {
        super(context);
    }

    private ScrollPane group(final String name) {
        return getNodeFinder().lookup("#europe-" + name + "-scroll")
                .queryAs(ScrollPane.class);
    }

    private ScrollBar scrollbar(final ScrollPane scroll,
            final Orientation orientation) {
        // Node.lookup ignores pseudo-class state such as :horizontal.
        return scroll.getChildrenUnmodifiable().stream()
                .filter(ScrollBar.class::isInstance).map(ScrollBar.class::cast)
                .filter(bar -> bar.getOrientation() == orientation).findFirst()
                .orElseThrow();
    }

    public void resize(final double width, final double height) {
        getRobot().interact(() -> {
            getContext().getPrimaryStage().setWidth(width);
            getContext().getPrimaryStage().setHeight(height);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void hoverCoast(final String name) {
        getRobot().moveTo(node("#europe-" + name));
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Centre of the decorative sail in the 196 x 136 colony illustration. */
    public void hoverColonySail() {
        final Node coast = node("#europe-colonies");
        final Bounds bounds = coast.localToScreen(coast.getLayoutBounds());
        getRobot().moveTo(bounds.getMinX() + bounds.getWidth() * 164 / 196,
                bounds.getMinY() + bounds.getHeight() * 82 / 136);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Leave the drawing without crossing the adjacent voyage rows. */
    public void moveAboveCoast(final String name) {
        final Node coast = node("#europe-" + name);
        final Bounds bounds = coast.localToScreen(coast.getLayoutBounds());
        getRobot().moveTo(bounds.getCenterX(), bounds.getMinY() - 6);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void showContextMessage(final String message) {
        getRobot().interact(() -> getContext().getClassFromGuice(EventBus.class)
                .post(new StatusBarMessageEvent(message,
                        StatusBarMessageEvent.Source.EUROPE)));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void scrollGroup(final String name, final double position) {
        getRobot().interact(() -> group(name).setHvalue(position));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void dragGroupToEnd(final String name) {
        final ScrollBar bar = scrollbar(group(name), Orientation.HORIZONTAL);
        revealGameContent(bar);
        final Node thumb = bar.lookup(".thumb");
        final Node track = bar.lookup(".track");
        final Bounds bounds = track.localToScreen(track.getLayoutBounds());
        getRobot().drag(thumb, MouseButton.PRIMARY).dropTo(bounds.getMaxX() - 2,
                (bounds.getMinY() + bounds.getMaxY()) / 2);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyHorizontalScrollbars(final boolean expectedVisible) {
        getRobot().interact(() -> {
            for (final String name : GROUPS) {
                final ScrollBar bar = scrollbar(group(name),
                        Orientation.HORIZONTAL);
                assertEquals(expectedVisible, bar.isVisible(),
                        name + " viewport=" + group(name).getViewportBounds()
                                + " content="
                                + group(name).getContent().getLayoutBounds()
                                + " scroll=" + group(name).getLayoutBounds());
                if (expectedVisible) {
                    verifyHandDrawnScrollbar(bar);
                }
            }
        });
    }

    public void verifyPageVerticalScrollbar() {
        getRobot().interact(() -> {
            final ScrollPane page = getNodeFinder().lookup(".screen-scroll")
                    .queryAs(ScrollPane.class);
            final ScrollBar bar = scrollbar(page, Orientation.VERTICAL);
            assertTrue(bar.isVisible());
            verifyHandDrawnScrollbar(bar);
        });
    }

    private void verifyHandDrawnScrollbar(final ScrollBar bar) {
        final Region track = (Region) bar.lookup(".track");
        final Region thumb = (Region) bar.lookup(".thumb");
        assertNotNull(track.getShape(), "Hand-drawn rail");
        assertNotNull(thumb.getShape(), "Hand-drawn thumb");
        assertEquals(Color.web("#FFF9EC"),
                bar.getBackground().getFills().get(0).getFill());
        assertTrue(List.of(Color.web("#DEC79B"), Color.web("#CBB17F"))
                .contains(thumb.getBackground().getFills().get(0).getFill()));
    }

    public void selectShip(final int id, final boolean keyboard) {
        final ToggleButton button = getNodeFinder()
                .lookup("#europe-dock-ship-" + id).queryAs(ToggleButton.class);
        // Activating an already selected toggle would deselect it.
        if (button.isSelected()) {
            return;
        }
        revealGameContent(button);
        if (keyboard) {
            getRobot().interact(button::requestFocus);
            getRobot().push(KeyCode.SPACE);
        } else {
            getRobot().clickOn(button);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void selectVoyage(final int id) {
        final Node ship = getNodeFinder().lookup("#voyage-ship-" + id).query();
        revealGameContent(ship);
        getRobot().clickOn(ship);
        WaitForAsyncUtils.waitForFxEvents();
    }

    MenuItem voyageOrder(final int id, final String action) {
        return getNodeFinder().lookup("#voyage-ship-" + id)
                .queryAs(ToggleButton.class).getContextMenu().getItems()
                .stream().filter(item -> ("voyage-" + action + "-" + id)
                        .equals(item.getId()))
                .findFirst().orElseThrow();
    }

    public void openVoyageOrders(final int id, final boolean keyboard) {
        final ToggleButton ship = getNodeFinder().lookup("#voyage-ship-" + id)
                .queryAs(ToggleButton.class);
        revealGameContent(ship);
        if (keyboard) {
            getRobot().interact(ship::requestFocus);
            getRobot().push(KeyCode.SHIFT, KeyCode.F10);
        } else {
            getRobot().clickOn(ship, MouseButton.SECONDARY);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void closeVoyageOrders() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyVoyageOrdersShowing(final int id,
            final boolean expected) {
        assertEquals(expected, getNodeFinder().lookup("#voyage-ship-" + id)
                .queryAs(ToggleButton.class).getContextMenu().isShowing());
    }

    public void verifyVoyageActions(final int id) {
        assertTrue(getNodeFinder().lookup("#voyage-ship-" + id)
                .queryAs(ToggleButton.class).isSelected());
        assertFalse(voyageOrder(id, "reverse").isDisable());
        assertFalse(voyageOrder(id, "jettison").isDisable());
        assertTrue(getLabeledById("voyage-identity-" + id).getText()
                .endsWith("#" + id));
    }

    public void verifyGroups(final int expectedCount) {
        getRobot().interact(() -> {
            for (final String name : GROUPS) {
                final ScrollPane scroll = group(name);
                final Pane content = (Pane) scroll.getContent();
                assertEquals(expectedCount, content.getChildren().size(), name);
                assertEquals(ScrollPane.ScrollBarPolicy.AS_NEEDED,
                        scroll.getHbarPolicy());
                assertEquals(ScrollPane.ScrollBarPolicy.NEVER,
                        scroll.getVbarPolicy());
                assertTrue(scroll.isVisible(),
                        name + " remains available when empty");
                if (expectedCount > 20) {
                    assertTrue(content.getWidth() > scroll.getViewportBounds()
                            .getWidth(), name);
                }
            }
            final I18n i18n = getContext().getClassFromGuice(I18n.class);
            assertEquals(i18n.get(Europe.harborDock),
                    getLabeledById("europe-dock-count").getText());
            assertEquals(i18n.get(Europe.harborPier),
                    getLabeledById("europe-pier-count").getText());
        });
    }

    public void departSelectedShip(final boolean keyboard) {
        final Button button = getNodeFinder().lookup("#europe-depart")
                .queryAs(Button.class);
        revealGameContent(button);
        if (keyboard) {
            getRobot().interact(button::requestFocus);
            getRobot().push(KeyCode.SPACE);
        } else {
            getRobot().clickOn(button);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyDepartureDesign() {
        getRobot().interact(() -> {
            final Button button = getNodeFinder().lookup("#europe-depart")
                    .queryAs(Button.class);
            final Button toolbar = getNodeFinder().lookup("#closeButtonId")
                    .queryAs(Button.class);
            assertEquals(toolbar.getFont(), button.getFont());
            assertEquals(toolbar.getHeight(), button.getHeight(), 0.1);
            assertEquals(toolbar.getPadding(), button.getPadding());
            assertEquals(toolbar.getGraphicTextGap(),
                    button.getGraphicTextGap());
            final ImageView icon = (ImageView) button.getGraphic();
            assertEquals(32, icon.getFitWidth());
            assertEquals(32, icon.getFitHeight());
            assertFalse(button.isDisabled());
            assertEquals(1, icon.getScaleX(), 0.01,
                    "Departure points left toward the colonies");
            final I18n i18n = getContext().getClassFromGuice(I18n.class);
            assertEquals(i18n.get(Europe.sailToNewWorld), button.getText());
            assertEquals(button.getText(),
                    ((Text) button.lookup(".text")).getText());
            assertTrue(bounds(node("#europe-dock")).contains(bounds(button)));
            assertTrue(bounds(node("#europe-cargo-title"))
                    .getMaxX() < bounds(button).getMinX());
            for (final String name : List.of("europe", "new-world")) {
                final Label heading = getNodeFinder()
                        .lookup(".to-" + name + " .voyage-heading")
                        .queryAs(Label.class);
                assertEquals(18, heading.getFont().getSize(), 0.1);
                assertEquals(
                        i18n.get(name.equals("europe")
                                ? Europe.shipsTravelingToEurope
                                : Europe.shipsTravelingToNewWorld),
                        heading.getText());
            }
        });
    }

    public void verifyDepartedShip(final int id, final int slot,
            final Goods cargo, final int expectedDocked,
            final int expectedOutbound) {
        getRobot().interact(() -> {
            final UnitWithCargo ship = (UnitWithCargo) getModel()
                    .getUnitById(id);
            assertTrue(ship.isAtHighSea());
            assertFalse(((PlaceHighSea) ship.getPlace()).isTravelToEurope());
            new ShipWrapper(ship).verifyCargoGoods(slot, cargo);
            assertEquals(expectedDocked,
                    ((Pane) group("dock").getContent()).getChildren().size());
            assertEquals(expectedOutbound,
                    ((Pane) group("outgoing").getContent()).getChildren()
                            .size());
            assertTrue(getNodeFinder().lookup("#voyage-ship-" + id)
                    .queryAs(ToggleButton.class).isSelected());
        });
    }

    public void verifyScrollPositions(final double incoming,
            final double outgoing, final double dock, final double pier) {
        final double[] values = { incoming, outgoing, dock, pier };
        for (int i = 0; i < GROUPS.size(); i++) {
            assertEquals(values[i], group(GROUPS.get(i)).getHvalue(), 0.001,
                    GROUPS.get(i));
        }
    }

    public void verifyLastItemVisible(final String name) {
        getRobot().interact(() -> {
            final ScrollPane scroll = group(name);
            final Pane content = (Pane) scroll.getContent();
            final Node last = content.getChildren()
                    .get(content.getChildren().size() - 1);
            final Bounds item = last.localToScene(last.getBoundsInLocal());
            final Node viewport = scroll.lookup(".viewport");
            final Bounds visible = viewport
                    .localToScene(viewport.getBoundsInLocal());
            assertTrue(item.getMinX() >= visible.getMinX() - 1, name);
            assertTrue(item.getMaxX() <= visible.getMaxX() + 1, name);
        });
    }

    public void verifySelectedCargo(final int id, final int slot,
            final Goods expected) {
        final ToggleButton selected = getNodeFinder()
                .lookup("#europe-dock-ship-" + id).queryAs(ToggleButton.class);
        assertTrue(selected.isSelected());
        final UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(id);
        final Label identity = getNodeFinder().lookup("#europe-cargo-title")
                .queryAs(Label.class);
        final I18n i18n = getContext().getClassFromGuice(I18n.class);
        assertEquals(org.akropia.gui.UnitTypes.label(i18n, ship) + " #" + id,
                identity.getText());
        assertSame(
                getContext().getClassFromGuice(ImageProvider.class)
                        .getUnitImage(ship),
                ((ImageView) identity.getGraphic()).getImage());
        assertTrue(getButtonById("europe-depart").isVisible());
        assertFalse(getButtonById("europe-depart").isDisabled());
        final var slots = ship.getCargo().getSlots();
        assertEquals(
                i18n.get(Europe.harborCargo,
                        slots.stream().filter(hold -> !hold.isEmpty()).count(),
                        slots.size()),
                getLabeledById("europe-cargo-count").getText());
        new ShipWrapper((UnitWithCargo) getModel().getUnitById(id))
                .verifyCargoGoods(slot, expected);
        final javafx.scene.layout.StackPane crate = PageComponentPanelDock
                .of(getContext()).getListOfCrates().get(slot);
        final ImageView cargo = (ImageView) crate.lookup(".cargo");
        assertNotNull(cargo);
        final Label amount = (Label) crate.lookup(".cargo-amount");
        assertTrue(amount.isVisible());
        assertTrue(
                crate.getChildren().indexOf(amount) > crate.getChildren()
                        .indexOf(cargo),
                "Quantity is painted above the opaque goods artwork");
        assertSame(
                getContext().getClassFromGuice(ImageProvider.class)
                        .getGoodsTypeImage(expected.getType()),
                cargo.getImage());
        assertTrue(crate.lookupAll(".label").stream()
                .map(node -> ((Label) node).getText()).anyMatch(text -> text
                        .equals(Integer.toString(expected.getAmount()))));
    }

    private Bounds bounds(final Node node) {
        return node.localToScene(node.getLayoutBounds());
    }

    private Node node(final String selector) {
        return getNodeFinder().lookup(selector).query();
    }

    public void verifyServices(final int damaged, final boolean canRedeem) {
        getRobot().interact(() -> {
            final Node section = node("#europe-services");
            assertEquals(damaged > 0 || canRedeem, section.isManaged());
            assertEquals(section.isManaged(), section.isVisible());
            final Button repair = (Button) node("#shipRepairsButton");
            final Button treasure = (Button) node("#treasureOpen");
            assertEquals(damaged > 0, repair.isVisible());
            assertEquals(canRedeem, treasure.isVisible());
            if (damaged > 0) {
                final I18n i18n = getContext().getClassFromGuice(I18n.class);
                assertEquals(
                        i18n.get(Europe.repairsOpen) + " (" + damaged + ")",
                        repair.getText());
            }
            if (canRedeem) {
                final I18n i18n = getContext().getClassFromGuice(I18n.class);
                assertEquals(i18n.get(org.akropia.gui.dialog.TreasureText.open),
                        treasure.getText());
            }
            for (final Button action : List.of(repair, treasure)) {
                assertEquals(action.isVisible(), action.isManaged());
                if (action.isVisible()) {
                    assertTrue(bounds(section).contains(bounds(action)));
                    assertTrue(bounds(section)
                            .getMinX() > bounds(node("#europe-quay"))
                                    .getMaxX());
                    assertEquals(action.getText(),
                            ((Text) action.lookup(".text")).getText());
                    assertEquals(ContentDisplay.LEFT,
                            action.getContentDisplay());
                    assertNotNull(action.getGraphic());
                }
            }
        });
    }

    public void verifyEmptyDock() {
        assertFalse(node("#europe-order").isVisible());
        assertFalse(node("#europe-order").isManaged());
        assertTrue(getButtonById("europe-depart").isDisabled());
        assertFalse(node(".harbor-cargo").isVisible());
        assertFalse(node("#europe-cargo-count").isVisible());
        assertTrue(node("#europe-dock .harbor-placeholder").isVisible());
        assertTrue(node("#europe-quay .harbor-placeholder").isVisible());
    }

    public void verifyImmigrationAppearance() {
        getRobot().interact(() -> {
            final Label progress = (Label) node("#immigration-progress");
            assertTrue(progress.isVisible());
            assertFalse(progress.getText().isBlank());
            assertNotNull(progress.getGraphic());
            assertEquals(Color.web("#445b36"), progress.getTextFill());
            assertTrue(progress.getBackground().getFills().stream().allMatch(
                    fill -> Color.TRANSPARENT.equals(fill.getFill())));
            final Label title = (Label) node(".screen-toolbar .screen-title");
            final Bounds back = bounds(node("#closeButtonId"));
            assertTrue(bounds(title).getMaxX() < bounds(progress).getMinX());
            assertTrue(bounds(progress).getMaxX() < back.getMinX());
            GameToolbarPage.verifyHeadingBottom(title, node("#closeButtonId"));
            assertEquals(
                    title.localToScene(0, title.getBaselineOffset()).getY(),
                    progress.localToScene(0, progress.getBaselineOffset())
                            .getY(),
                    1.5, progress.getText());
            for (final Label label : List.of(title, progress)) {
                assertEquals(label.getText(),
                        ((Text) label.lookup(".text")).getText());
                assertTrue(bounds(node(".screen-toolbar"))
                        .contains(bounds(label)));
            }
        });
    }

    public void verifyLayoutAndNativeImages() {
        getRobot().interact(() -> {
            final Bounds ships = bounds(group("dock"));
            final Bounds pier = bounds(group("pier"));
            assertTrue(ships.getMaxX() < pier.getMinX());
            assertEquals(ships.getMinY(), pier.getMinY(), 1);
            final Region cargo = getNodeFinder().lookup(".harbor-cargo")
                    .queryAs(Region.class);
            final Bounds cargoBounds = bounds(cargo);
            final Bounds command = bounds(node("#europe-depart"));
            final Bounds identity = bounds(node("#europe-cargo-title"));
            assertTrue(ships.getMaxY() <= cargoBounds.getMinY());
            assertTrue(cargoBounds.getMaxY() < command.getMinY());
            assertTrue(cargoBounds.getMaxY() < identity.getMinY());
            assertEquals(identity.getCenterY(), command.getCenterY(), 1);
            assertTrue(identity.getMaxX() < command.getMinX());
            assertTrue(command.getMaxX() <= ships.getMaxX() + 1);
            assertTrue(command.getMaxY() < bounds(node("#europeMarketFrame"))
                    .getMinY());
            assertTrue(pier.getMaxY() < bounds(node("#recruitButtonId"))
                    .getMinY());
            assertTrue(cargo.getBackground().getFills().stream().allMatch(
                    fill -> Color.TRANSPARENT.equals(fill.getFill())));
            assertTrue(
                    cargo.getBorder() == null || cargo.getBorder().isEmpty());
            final Region market = getNodeFinder().lookup(".goods")
                    .queryAs(Region.class);
            assertEquals(Color.web("#FFF9EC"),
                    market.getBackground().getFills().get(0).getFill());
            for (final String name : List.of("dock", "incoming", "outgoing")) {
                for (final Node node : ((Pane) group(name).getContent())
                        .getChildren()) {
                    final ToggleButton ship = (ToggleButton) node;
                    assertEquals(ContentDisplay.GRAPHIC_ONLY,
                            ship.getContentDisplay());
                    assertTrue(ship.getText().isEmpty());
                    assertEquals(
                            ship.isSelected() ? Color.web("#E4EBCB")
                                    : Color.TRANSPARENT,
                            ship.getBackground().getFills().get(0).getFill());
                    assertEquals(ship.isSelected(), ship.getBorder() != null
                            && !ship.getBorder().getImages().isEmpty());
                    assertNotNull(ship.getAccessibleText());
                }
            }
            assertTrue(getNodeFinder().lookup(".europe-harbor Button")
                    .queryAll().stream()
                    .noneMatch(node -> node.getId() != null && (node.getId()
                            .startsWith("voyage-reverse-")
                            || node.getId().startsWith("voyage-jettison-"))));
            final ImageProvider images = getContext()
                    .getClassFromGuice(ImageProvider.class);
            for (final Node node : ((Pane) group("dock").getContent())
                    .getChildren()) {
                final ToggleButton button = (ToggleButton) node;
                final ImageView icon = (ImageView) button.getGraphic();
                assertEquals(45, icon.getFitWidth());
                assertEquals(45, icon.getFitHeight());
                assertSame(
                        images.getUnitImage(
                                (UnitWithCargo) button.getUserData()),
                        icon.getImage());
            }
            for (final String name : List.of("incoming", "outgoing")) {
                for (final Node card : ((Pane) group(name).getContent())
                        .getChildren()) {
                    final ImageView icon = (ImageView) ((ToggleButton) card)
                            .getGraphic();
                    assertEquals(45, icon.getBoundsInLocal().getWidth());
                    assertEquals(45, icon.getBoundsInLocal().getHeight());
                    final Bounds picture = icon
                            .localToScene(icon.getBoundsInLocal());
                    final Node viewport = group(name).lookup(".viewport");
                    final Bounds visible = viewport
                            .localToScene(viewport.getBoundsInLocal());
                    assertTrue(picture.getMinY() >= visible.getMinY() - 1,
                            name + " full ship artwork: " + picture
                                    + " viewport: " + visible);
                    assertTrue(picture.getMaxY() <= visible.getMaxY() + 1);
                }
            }
            for (final Node person : ((Pane) group("pier").getContent())
                    .getChildren()) {
                final ImageView icon = (ImageView) ((Pane) person).getChildren()
                        .get(0).lookup("ImageView");
                assertEquals(45, icon.getBoundsInLocal().getWidth());
                assertEquals(45, icon.getBoundsInLocal().getHeight());
                assertTrue(bounds(icon).getMinY() >= pier.getMinY());
                assertTrue(bounds(icon).getMaxY() <= pier.getMaxY());
            }
            assertEquals(16, getListOfNodes(".panelGoods").size());
        });
    }

    /**
     * Both directions run between the colonies on the left and home on the
     * right.
     */
    public void verifyVoyageHeadingSpacing() {
        getRobot().interact(() -> {
            final Bounds colonies = bounds(node("#europe-colonies"));
            final Bounds home = bounds(node("#europe-harbor"));
            final Bounds incoming = bounds(node(".to-europe"));
            final Bounds outgoing = bounds(node(".to-new-world"));
            assertTrue(incoming.getMaxY() < outgoing.getMinY());
            assertEquals(incoming.getMinX(), outgoing.getMinX(), 1);
            assertEquals(incoming.getMaxX(), outgoing.getMaxX(), 1);
            assertTrue(colonies.getMaxX() < incoming.getMinX());
            assertTrue(incoming.getMaxX() < home.getMinX());
            assertTrue(outgoing.getMaxY() < bounds(node("#europe-dock-count"))
                    .getMinY());
            for (final String name : List.of("europe", "new-world")) {
                final Label heading = (Label) node(
                        ".to-" + name + " .voyage-heading");
                final Bounds route = bounds(node(".to-" + name));
                assertTrue(route.contains(bounds(heading)));
                assertEquals(heading.getText(),
                        ((Text) heading.lookup(".text")).getText(), name);
                final ScrollPane scroll = group(
                        name.equals("europe") ? "incoming" : "outgoing");
                if (!((Pane) scroll.getContent()).getChildren().isEmpty()) {
                    assertTrue(bounds(scroll).getMaxX() < bounds(heading)
                            .getMinX());
                    assertTrue(bounds(scroll).getMinX() > route.getMinX());
                }
            }
        });
    }

    public void verifyGoodsContentWidth(final double expectedWidth) {
        getRobot().interact(() -> {
            final Node frame = getNodeFinder().lookup("#europeMarketFrame")
                    .query();
            final Node content = frame.lookup(".game-bar-content");
            final Bounds goods = content
                    .localToScene(content.getLayoutBounds());
            assertEquals(expectedWidth, goods.getWidth(), 1);
            for (final String selector : List.of(".screen-toolbar",
                    "#statusBar")) {
                final Node bar = getNodeFinder().lookup(selector).query();
                final Node inner = bar.lookup(".game-bar-content");
                final Bounds bounds = inner
                        .localToScene(inner.getLayoutBounds());
                assertEquals(bounds.getMinX(), goods.getMinX(), 1,
                        selector + " shares the left goods inset");
                assertEquals(bounds.getMaxX(), goods.getMaxX(), 1,
                        selector + " shares the right goods inset");
            }
        });
    }

    public void verifyContentAlignment() {
        getRobot().interact(() -> {
            final Node frame = getNodeFinder().lookup("#europeMarketFrame")
                    .query();
            final Node content = frame.lookup(".game-bar-content");
            final Bounds edges = content
                    .localToScene(content.getLayoutBounds());
            for (final String selector : List.of("#europe-dock-count",
                    "#europe-cargo-title",
                    "#europeMarketFrame .harbor-heading")) {
                final Label label = getNodeFinder().lookup(selector)
                        .queryAs(Label.class);
                final Bounds bounds = label
                        .localToScene(label.getLayoutBounds());
                assertEquals(edges.getMinX(), bounds.getMinX(), 1, selector);
                assertEquals(0, label.getPadding().getLeft(), 0.01, selector);
            }
            final Node crate = PageComponentPanelDock.of(getContext())
                    .getListOfCrates().get(0);
            assertEquals(edges.getMinX(),
                    crate.localToScene(crate.getLayoutBounds()).getMinX(), 1,
                    "Cargo starts at the common left edge");
            final List<Node> goods = getListOfNodes(".panelGoods");
            assertEquals(16, goods.size());
            final double rowTop = bounds(goods.get(0)).getMinY();
            double previousRight = 0;
            double expectedGap = 0;
            for (int index = 0; index < goods.size(); index++) {
                assertEquals(rowTop, bounds(goods.get(index)).getMinY(), 1);
                final ImageView icon = (ImageView) goods.get(index)
                        .lookup("ImageView");
                final Bounds bounds = icon.localToScene(icon.getLayoutBounds());
                assertEquals(45, bounds.getWidth(), 0.01);
                assertEquals(45, bounds.getHeight(), 0.01);
                if (index == 0) {
                    assertEquals(edges.getMinX(), bounds.getMinX(), 1,
                            "First goods icon starts at the left edge");
                } else if (index == 1) {
                    expectedGap = bounds.getMinX() - previousRight;
                    assertTrue(expectedGap >= 0, "Goods do not overlap");
                } else {
                    assertEquals(expectedGap, bounds.getMinX() - previousRight,
                            1, "Goods have equal gaps");
                }
                previousRight = bounds.getMaxX();
            }
            assertEquals(edges.getMaxX(), previousRight, 1,
                    "Last goods icon ends at the right edge");
            final Bounds pier = bounds(node("#europe-pier-count"));
            assertTrue(pier.getMinX() > bounds(node("#europe-dock")).getMaxX());
            assertEquals(bounds(node("#europe-dock-count")).getMinY(),
                    pier.getMinY(), 1);
        });
    }

    public void verifyGoodsPricesCentered() {
        getRobot().interact(() -> {
            final javafx.scene.layout.Region frame = getNodeFinder()
                    .lookup("#europeMarketFrame")
                    .queryAs(javafx.scene.layout.Region.class);
            assertEquals(0, frame.getPadding().getLeft(), 0.1);
            assertEquals(0, frame.getPadding().getRight(), 0.1);
            final List<Node> goods = getListOfNodes(".panelGoods");
            assertEquals(16, goods.size());
            for (final Node good : goods) {
                final ImageView icon = (ImageView) good.lookup("ImageView");
                final Label price = (Label) good.lookup(".label");
                final Node text = price.lookup(".text");
                final Bounds imageBounds = icon
                        .localToScene(icon.getBoundsInLocal());
                final Bounds textBounds = text
                        .localToScene(text.getBoundsInLocal());
                assertEquals(imageBounds.getCenterX(), textBounds.getCenterX(),
                        1, good.getId());
                assertTrue(textBounds.getMinY() >= imageBounds.getMaxY(),
                        good.getId() + " price is below its icon");
                assertEquals(TextAlignment.CENTER, price.getTextAlignment(),
                        good.getId() + " price lines are centered");
            }
        });
    }

    public void showGoods() {
        final ScrollPane page = getNodeFinder().lookup(".screen-scroll")
                .queryAs(ScrollPane.class);
        getRobot().interact(() -> page.setVvalue(page.getVmax()));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyAllGoodsVisible() {
        getRobot().interact(() -> {
            final ScrollPane page = getNodeFinder().lookup(".screen-scroll")
                    .queryAs(ScrollPane.class);
            final Node viewport = page.lookup(".viewport");
            final Bounds visible = viewport
                    .localToScene(viewport.getBoundsInLocal());
            for (final Node node : getListOfNodes(".panelGoods")) {
                final Bounds item = node.localToScene(node.getBoundsInLocal());
                assertTrue(item.getMinX() >= visible.getMinX() - 1);
                assertTrue(item.getMaxX() <= visible.getMaxX() + 1);
                assertTrue(item.getMinY() >= visible.getMinY() - 1);
                assertTrue(item.getMaxY() <= visible.getMaxY() + 1);
            }
        });
    }
}
