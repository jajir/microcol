package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.Map;
import java.util.LinkedHashMap;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import org.akropia.gui.Point;
import org.akropia.gui.screen.game.gamepanel.FogFrameProbe;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.model.Player;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

import org.akropia.gui.screen.game.components.StatusBarView;
import org.akropia.gui.screen.game.gamepanel.TradeRoutePlanning;
import org.akropia.model.Location;
import org.akropia.model.TradeRouteKind;
import org.akropia.model.TradeRoutePreview;
import org.testfx.util.WaitForAsyncUtils;

import com.google.common.collect.Lists;

import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

/**
 * Map trade route planner: the switch in the map's upper-left corner, the New
 * trade route button of the game bar and the planner's right panel. Routes are
 * chosen by clicking the map, as a player would; the model and the planner
 * state are only read to verify.
 */
public final class TradeRoutePlanningPage extends AbstractScreen {

    private static final String PANEL = "tradeRoutePlanningPanel";

    private final Map<Location, Image> mapFog = new LinkedHashMap<>();

    public void rememberMapFog() {
        getRobot().interact(() -> {
            mapFog.clear();
            final Image frame = FogFrameProbe.captureCanvas(getContext());
            final Player player = getContext()
                    .getClassFromGuice(GameModelController.class)
                    .getHumanPlayer();
            final Location size = getContext().getModel().getMap().getMapSize();
            for (int y = 1; y <= size.getY(); y++) {
                for (int x = 1; x <= size.getX(); x++) {
                    final Location location = Location.of(x, y);
                    final Point point = getContext().getArea()
                            .convertToCanvasPoint(location);
                    if (!player.isVisible(location) && point.getX() >= 0
                            && point.getY() >= 60
                            && point.getX() + 45 <= frame.getWidth()
                            && point.getY() + 45 <= frame.getHeight()) {
                        mapFog.put(location,
                                new WritableImage(frame.getPixelReader(),
                                        point.getX(), point.getY(), 45, 45));
                    }
                }
            }
        });
    }

    public void verifyPlannerFog() {
        getRobot().interact(() -> {
            final Image frame = FogFrameProbe.captureCanvas(getContext());
            int checked = 0;
            int ink = 0;
            for (final Map.Entry<Location, Image> entry : mapFog.entrySet()) {
                final Point point = getContext().getArea()
                        .convertToCanvasPoint(entry.getKey());
                if (point.getX() < 0 || point.getY() < 60
                        || point.getX() + 45 > frame.getWidth()
                        || point.getY() + 45 > frame.getHeight()) {
                    continue;
                }
                assertEquals(0xFF464647,
                        frame.getPixelReader().getArgb(point.getX() + 4,
                                point.getY() + 4),
                        "Planner fog background at " + entry.getKey());
                for (int y = 4; y < 41; y++) {
                    for (int x = 4; x < 41; x++) {
                        final boolean expectedInk = entry.getValue()
                                .getPixelReader().getColor(x, y)
                                .getBrightness() == 0;
                        final boolean actualInk = frame.getPixelReader()
                                .getColor(point.getX() + x, point.getY() + y)
                                .getBrightness() == 0;
                        assertEquals(expectedInk, actualInk,
                                "Question mark stays at " + entry.getKey()
                                        + " pixel " + x + "," + y);
                        if (expectedInk) {
                            ink++;
                        }
                    }
                }
                checked++;
            }
            assertTrue(checked > 0,
                    "Compared visible unexplored tiles across both maps");
            assertTrue(ink > 0,
                    "Compared at least one question mark across both maps");
        });
    }

    public TradeRoutePlanningPage(final TestContext context) {
        super(context);
    }

    /** Switches the map to the planner with its corner switch. */
    public void open() {
        clickOnButtonWithId("tradeRoutePlanningToggle");
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Returns to the normal map with the same corner switch. */
    public void close() {
        clickOnButtonWithId("tradeRoutePlanningToggle");
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void pressEscape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Presses New trade route in the game bar; the editor opens modally. */
    public void newRoute() {
        clickOnButtonWithId("tradeRoutePlanningNew");
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Opens the selected route through a double-click on its map path. */
    public void editSelected() {
        final TradeRoutePreview selected = planning().getSelected()
                .orElseThrow();
        final Point point = revealRoutePoint(selected);
        final List<TradeRoutePreview> overlapping = planning()
                .getRoutesAt(point, getContext().getArea());
        final int index = overlapping.indexOf(selected);
        chooseRoute(overlapping
                .get((index + overlapping.size() - 1) % overlapping.size())
                .getRoute().getName());
        getRobot().sleep(600);
        doubleClickPoint(point);
    }

    /** Selects the named route using clicks on its drawn map path. */
    public void chooseRoute(final String name) {
        final Point point = revealRoutePoint(previewOf(name));
        for (int attempt = 0; attempt <= planning().getPreviews()
                .size(); attempt++) {
            if (planning().getSelected().filter(
                    selected -> selected.getRoute().getName().equals(name))
                    .isPresent()) {
                return;
            }
            hoverPoint(point);
            clickHoveredMap();
        }
        throw new IllegalStateException("Cannot select route on map: " + name);
    }

    /** A separate single click must not become the preceding click's double. */
    public void clickMap(final Location square) {
        getRobot().sleep(600);
        GamePage.of(getContext()).clickTile(square);
    }

    private Point revealRoutePoint(final TradeRoutePreview route) {
        GamePage.of(getContext()).revealTile(routeSquare(route));
        final int lane = planning().getPreviews().indexOf(route);
        final double offset = (Math.floorMod(lane, 5) - 2) * 3.5;
        return getContext().getArea().convertToCanvasPoint(routeSquare(route))
                .add(org.akropia.gui.Tile.TILE_CENTER)
                .add(Point.of(offset, -offset));
    }

    private void hoverPoint(final Point point) {
        final javafx.scene.canvas.Canvas canvas = getContext()
                .getClassFromGuice(
                        org.akropia.gui.screen.game.gamepanel.GamePanelComponent.class)
                .getCanvas();
        final javafx.geometry.Point2D screen = canvas
                .localToScreen(point.getX(), point.getY());
        getRobot().moveTo(screen.getX(), screen.getY());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void hoverRoute(final String name) {
        hoverPoint(revealRoutePoint(previewOf(name)));
    }

    public void hoverOverlappingRoutes(final String first,
            final String second) {
        final Point one = revealRoutePoint(previewOf(first));
        final Point two = revealRoutePoint(previewOf(second));
        hoverPoint(one.add(two).divide(2));
    }

    public void clickHoveredMap() {
        getRobot().sleep(600);
        getRobot().clickOn(MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void doubleClickRoute(final String name) {
        getRobot().sleep(600);
        doubleClickPoint(revealRoutePoint(previewOf(name)));
    }

    private void doubleClickPoint(final Point point) {
        hoverPoint(point);
        getRobot().doubleClickOn(MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** The center of a route tile can still be outside its shifted stroke. */
    public void clickBesideRoute(final String name, final boolean doubleClick) {
        final Point point = revealRoutePoint(previewOf(name))
                .add(Point.of(-12, -12));
        getRobot().sleep(600);
        hoverPoint(point);
        if (doubleClick) {
            getRobot().doubleClickOn(MouseButton.PRIMARY);
        } else {
            getRobot().clickOn(MouseButton.PRIMARY);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    private Location routeSquare(final TradeRoutePreview route) {
        final List<Location> squares = route.getConnections().get(0)
                .getSquares();
        final Location first = squares.get(0);
        final Location last = squares.get(squares.size() - 1);
        // The painter starts each dashed stroke at this canonical endpoint.
        return first.getX() < last.getX()
                || first.getX() == last.getX() && first.getY() <= last.getY()
                        ? first
                        : last;
    }

    public void doubleClickMap(final Location location) {
        GamePage.of(getContext()).hoverTile(location);
        getRobot().doubleClickOn(MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void resizeWindow(final double width, final double height) {
        getRobot().interact(() -> {
            getPrimaryStage().setWidth(width);
            getPrimaryStage().setHeight(height);
        });
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Saves the whole game window for visual review. */
    public void captureScreen(final String fileName) throws IOException {
        captureDialog("mainPanel", fileName);
    }

    private TradeRoutePlanning planning() {
        return getContext().getClassFromGuice(TradeRoutePlanning.class);
    }

    private boolean isInScene(final String id) {
        return getNodeFinder().lookup("#" + id).tryQuery()
                .filter(node -> node.getScene() != null
                        && node.getScene() == getPrimaryStage().getScene()
                        && node.isVisible())
                .isPresent();
    }

    /**
     * @param expected whether the planner replaces the normal right panel
     */
    public void verifyPlannerShown(final boolean expected) {
        assertEquals(expected, planning().isActive());
        assertEquals(expected, isInScene(PANEL));
        assertEquals(!expected, isInScene("rightPanel"));
    }

    public void hoverToggle() {
        getRobot().moveTo(getButtonById("tradeRoutePlanningToggle"));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyToggleHint(final String explanation) {
        final org.akropia.gui.shortcut.KeyboardShortcuts shortcuts = getContext()
                .getClassFromGuice(
                        org.akropia.gui.shortcut.KeyboardShortcuts.class);
        verifyStatusBar(shortcuts.withHint(explanation,
                org.akropia.gui.shortcut.ShortcutAction.TRADE_ROUTES));
    }

    public void verifyToggleText(final String expected) {
        assertEquals(expected,
                getButtonById("tradeRoutePlanningToggle").getText());
    }

    public void verifyToggleSharesContentEdge(final boolean wideWindow) {
        final Node toggle = getButtonById("tradeRoutePlanningToggle");
        final Node heading = getNodeFinder().lookup("#mapHeading").query();
        final Node status = getNodeFinder().lookup("#description").query();
        final double left = heading.localToScene(heading.getLayoutBounds())
                .getMinX();
        assertEquals(left,
                toggle.localToScene(toggle.getLayoutBounds()).getMinX(), 1,
                "The map mode switch follows the heading after resizing");
        assertEquals(left,
                status.localToScene(status.getLayoutBounds()).getMinX(), 1,
                "The heading, switch and status content share one left edge");
        if (wideWindow) {
            assertTrue(left > 80,
                    "Wide windows retain the centered maximum content width");
        }
    }

    /** The switch follows the heading while remaining at the top of the map. */
    public void verifyToggleInMapCorner() {
        final Button toggle = getButtonById("tradeRoutePlanningToggle");
        final Node canvas = getNodeFinder().lookup("#canvas").query();
        final Bounds map = canvas.localToScene(canvas.getLayoutBounds());
        final Bounds button = toggle.localToScene(toggle.getLayoutBounds());
        final Node heading = getNodeFinder().lookup("#mapHeading").query();
        assertEquals(heading.localToScene(heading.getLayoutBounds()).getMinX(),
                button.getMinX(), 1, "Toggle aligns with map heading");
        assertTrue(
                button.getMinY() >= map.getMinY()
                        && button.getMinY() < map.getMinY() + 40,
                button.toString());
    }

    /**
     * @param expectedText text of the button, or {@code null} when it is
     *                     expected to be hidden
     */
    public void verifyNewRouteButton(final String expectedText) {
        final Button button = getButtonById("tradeRoutePlanningNew");
        assertEquals(expectedText != null,
                button.isVisible() && button.isManaged());
        if (expectedText != null) {
            assertEquals(expectedText, button.getText());
            assertTrue(
                    button.getParent().getStyleClass().contains("buttonPanel"),
                    "New trade route is part of the game bar");
        }
    }

    public void verifyEmpty(final String expected) {
        final Node label = getNodeFinder().lookup("#tradeRoutePlanningEmpty")
                .query();
        assertTrue(label.isVisible());
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningEmpty").getText());
    }

    public void verifyMessage(final String expected) {
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningMessage").getText());
    }

    public void verifyPlannedRoutes(final String... expected) {
        assertEquals(List.of(expected),
                planning().getPreviews().stream()
                        .map(preview -> preview.getRoute().getName())
                        .collect(Collectors.toList()));
    }

    public void verifySelectedRoute(final String expected) {
        assertEquals(expected,
                planning().getSelected().orElseThrow().getRoute().getName());
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningName").getText());
    }

    public void verifyNoSelection(final String expectedHint) {
        assertTrue(planning().getSelected().isEmpty());
        assertEquals(expectedHint,
                getLabeledById("tradeRoutePlanningName").getText());
    }

    public void verifyKind(final String expected) {
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningKind").getText());
    }

    public void verifyCarriers(final String expected) {
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningCarriers").getText());
    }

    public void verifyPreviewNote(final String expected) {
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningPreviewFor").getText());
    }

    public void verifyStops(final String expected) {
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningStops").getText());
    }

    /** @param expectedLine one line of the selected route's path list */
    public void verifyLegsContain(final String expectedLine) {
        final String legs = getLabeledById("tradeRoutePlanningLegs").getText();
        assertTrue(
                List.of(legs.split("\n")).stream()
                        .anyMatch(line -> line.startsWith(expectedLine)),
                () -> "Expected a path line starting '" + expectedLine
                        + "' in:\n" + legs);
    }

    public void verifyDetailsOnlyPanel() {
        for (final String id : List.of("tradeRoutePlanningList",
                "tradeRoutePlanningEdit", "tradeRoutePlanningBack")) {
            assertFalse(isInScene(id), id + " was removed from the panel");
        }
    }

    public void verifyPathStatus(final String expected) {
        assertEquals(expected,
                getLabeledById("tradeRoutePlanningStatus").getText());
    }

    /**
     * The map draws the route over the square with the model's own preview.
     *
     * @param routeName required route name
     * @param square    required map square on its path
     */
    public void verifyRouteDrawnOver(final String routeName,
            final Location square) {
        assertTrue(
                planning().getRoutesAt(square).stream()
                        .anyMatch(preview -> preview.getRoute().getName()
                                .equals(routeName)),
                () -> routeName + " is not drawn over " + square);
    }

    /** @return the planner's preview of the named route */
    private TradeRoutePreview previewOf(final String routeName) {
        return planning().getPreviews().stream().filter(
                preview -> preview.getRoute().getName().equals(routeName))
                .findFirst().orElseThrow(() -> new IllegalStateException(
                        "Route is not planned: " + routeName));
    }

    private List<TradeRoutePreview.LegPath> drawnConnections(
            final String routeName, final TradeRouteKind kind) {
        return previewOf(routeName).getConnections().stream()
                .filter(path -> path.getKind() == kind)
                .collect(Collectors.toList());
    }

    /**
     * The map draws the route's connections of one transport as this many
     * lines.
     *
     * @param routeName required route name
     * @param kind      required transport
     * @param expected  number of drawn lines
     */
    public void verifyDrawnConnectionCount(final String routeName,
            final TradeRouteKind kind, final int expected) {
        assertEquals(expected, drawnConnections(routeName, kind).size(),
                () -> routeName + " " + kind + " lines: "
                        + drawnConnections(routeName, kind).stream()
                                .map(TradeRoutePreview.LegPath::getSquares)
                                .collect(Collectors.toList()));
    }

    /**
     * The map draws one line of the transport over exactly these squares, and
     * every leg of the route uses that same line in one direction or the other.
     *
     * @param routeName       required route name
     * @param kind            required transport
     * @param expectedSquares squares of the line from one end to the other
     */
    public void verifyDrawnConnection(final String routeName,
            final TradeRouteKind kind, final Location... expectedSquares) {
        final List<TradeRoutePreview.LegPath> lines = drawnConnections(
                routeName, kind);
        assertEquals(1, lines.size(),
                () -> routeName + " " + kind + " lines: "
                        + lines.stream()
                                .map(TradeRoutePreview.LegPath::getSquares)
                                .collect(Collectors.toList()));
        final List<Location> drawn = lines.get(0).getSquares();
        final List<Location> expected = List.of(expectedSquares);
        assertTrue(
                drawn.equals(expected) || Lists.reverse(drawn).equals(expected),
                () -> routeName + " is drawn over " + drawn + ", expected "
                        + expected);
        for (final TradeRoutePreview.Leg leg : previewOf(routeName).getLegs()) {
            leg.getPaths().stream().filter(path -> path.getKind() == kind)
                    .forEach(path -> assertTrue(
                            path.isSameConnection(lines.get(0)),
                            () -> "Leg " + leg.getFrom() + " to " + leg.getTo()
                                    + " leaves the drawn line: "
                                    + path.getSquares()));
        }
    }

    /** @param expected full text the status bar shows for the hovered square */
    public void verifyStatusBar(final String expected) {
        try {
            WaitForAsyncUtils.waitFor(10, TimeUnit.SECONDS,
                    () -> WaitForAsyncUtils.asyncFx(() -> expected.equals(
                            getLabeledById(StatusBarView.STATUS_BAR_LABEL_ID)
                                    .getText()))
                            .get(10, TimeUnit.SECONDS));
        } catch (TimeoutException notShown) {
            // The assertion below reports the text actually shown.
        }
        assertEquals(expected,
                getLabeledById(StatusBarView.STATUS_BAR_LABEL_ID).getText());
    }

    /**
     * In a small window the planner panel, its list and its buttons stay inside
     * the window.
     */
    public void verifyPanelFitsWindow() {
        final double width = getPrimaryStage().getScene().getWidth();
        final double height = getPrimaryStage().getScene().getHeight();
        for (final String id : List.of(PANEL, "tradeRoutePlanningScroll")) {
            final Node node = getNodeFinder().lookup("#" + id).query();
            final Bounds bounds = node.localToScene(node.getLayoutBounds());
            assertTrue(bounds.getMinX() >= 0 && bounds.getMaxX() <= width + 1,
                    id + " " + bounds);
            assertTrue(bounds.getMinY() >= 0 && bounds.getMaxY() <= height + 1,
                    id + " " + bounds);
        }
    }
}
