package org.akropia.page;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

import org.akropia.AkropiaApplication;
import org.akropia.model.Model;
import org.testfx.api.FxAssert;
import org.testfx.api.FxRobot;
import org.testfx.service.finder.NodeFinder;
import org.testfx.util.WaitForAsyncUtils;

import com.google.common.base.Preconditions;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Labeled;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

public abstract class AbstractScreen {

    private static final Set<String> UNIT_COMMANDS = Set.of("move",
            "buildColony", "plowField", "cancelPlowField", "clearForest",
            "cancelClearForest", "buildRoad", "cancelBuildRoad", "waitUnit",
            "skipUnitTurn", "sentryUnit", "fortifyUnit", "goToUnit",
            "goToColonyUnit", "disbandUnit", "jettisonUnit");

    private final TestContext context;

    AbstractScreen(final TestContext context) {
        this.context = Preconditions.checkNotNull(context);
    }

    protected TestContext getContext() {
        return context;
    }

    protected String expectedUnitLabel(final int unitId,
            final String profession) {
        final org.akropia.model.Unit unit = getModel().getUnitById(unitId);
        final boolean development = context
                .getClassFromGuice(
                        org.akropia.gui.preferences.DeveloperMode.class)
                .isEnabled();
        return unit.getName().map(name -> name + " · ").orElse("") + profession
                + (development ? " #" + unitId : "");
    }

    protected String expectedUnitLabel(final int unitId) {
        final org.akropia.i18n.I18n i18n = context
                .getClassFromGuice(org.akropia.i18n.I18n.class);
        return expectedUnitLabel(unitId, i18n.get(org.akropia.gui.UnitTypes
                .getUnitName(getModel().getUnitById(unitId).getType())));
    }

    protected AkropiaApplication getAkropia() {
        return context.getAkropia();
    }

    protected Stage getPrimaryStage() {
        return context.getPrimaryStage();
    }

    protected FxRobot getRobot() {
        return context.getRobot();
    }

    protected KeyCode[] getGoodsAmountModifiers() {
        // JavaFX LINK uses Control on macOS and Control+Shift on Linux/Windows.
        return System.getProperty("os.name").startsWith("Mac")
                ? new KeyCode[] { KeyCode.CONTROL }
                : new KeyCode[] { KeyCode.CONTROL, KeyCode.SHIFT };
    }

    protected boolean isMacPlatform() {
        return System.getProperty("os.name").startsWith("Mac");
    }

    protected KeyCode getQuickBuyModifier() {
        // The quick purchase uses Command on macOS and Ctrl elsewhere.
        return isMacPlatform() ? KeyCode.COMMAND : KeyCode.CONTROL;
    }

    protected Model getModel() {
        return context.getModel();
    }

    protected NodeFinder getNodeFinder() {
        return FxAssert.assertContext().getNodeFinder();
    }

    /**
     * Model completion precedes dismissal of the minimum-duration wait window.
     */
    protected void awaitTurnPresentation() throws Exception {
        WaitForAsyncUtils.waitFor(10, java.util.concurrent.TimeUnit.SECONDS,
                () -> WaitForAsyncUtils
                        .asyncFx(() -> !isCssIdShown("turn-wait")).get());
        WaitForAsyncUtils.waitForFxEvents();
    }

    protected void clickOnButtonWithId(final String buttonId) {
        if (UNIT_COMMANDS.contains(buttonId)) {
            openUnitActions();
        } else {
            closeUnitActions();
        }
        final String id = "#" + buttonId;
        revealGameContent(getNodeFinder().lookup(id).query());
        getRobot().clickOn(id);
        WaitForAsyncUtils.waitForFxEvents();
        if ("nextTurn".equals(buttonId)) {
            confirmEndTurnWarningsIfShown();
        }
    }

    /**
     * Existing journeys explicitly accept warnings when asking to end a turn.
     */
    protected void confirmEndTurnWarningsIfShown() {
        WaitForAsyncUtils.waitForFxEvents();
        getNodeFinder().lookup("#end-turn-proceed")
                .tryQueryAs(javafx.scene.control.Button.class)
                .ifPresent(button -> {
                    getRobot().interact(button::requestFocus);
                    getRobot().push(javafx.scene.input.KeyCode.SPACE);
                    WaitForAsyncUtils.waitForFxEvents();
                });
    }

    /**
     * Scroll the report navigation before clicking a tab outside its viewport.
     */
    protected void clickOnStatisticsTab(final String id) {
        final javafx.scene.control.ScrollPane sidebar = getNodeFinder()
                .lookup("#statsSidebar")
                .queryAs(javafx.scene.control.ScrollPane.class);
        final Node tab = getNodeFinder().lookup("#" + id).query();
        for (int step = 0; step < 30; step++) {
            final Node viewport = sidebar.lookup(".viewport");
            final javafx.geometry.Bounds visible = viewport
                    .localToScreen(viewport.getBoundsInLocal());
            final javafx.geometry.Bounds bounds = tab
                    .localToScreen(tab.getBoundsInLocal());
            if (bounds.getMinY() >= visible.getMinY()
                    && bounds.getMaxY() <= visible.getMaxY()) {
                getRobot().clickOn(tab);
                WaitForAsyncUtils.waitForFxEvents();
                return;
            }
            getRobot().moveTo(sidebar);
            getRobot().scroll(2,
                    bounds.getMinY() < visible.getMinY()
                            ? javafx.geometry.VerticalDirection.UP
                            : javafx.geometry.VerticalDirection.DOWN);
            WaitForAsyncUtils.waitForFxEvents();
        }
        throw new IllegalStateException(
                "Statistics tab is outside its viewport: " + id);
    }

    /** Reveal targets in the scrollable game body before a mouse gesture. */
    protected void revealGameContent(final javafx.scene.Node... targets) {
        final java.util.LinkedHashSet<javafx.scene.control.ScrollPane> ancestors = new java.util.LinkedHashSet<>();
        for (Node target : targets) {
            for (Node ancestor = target; ancestor != null; ancestor = ancestor
                    .getParent()) {
                if (ancestor instanceof javafx.scene.control.ScrollPane)
                    ancestors.add((javafx.scene.control.ScrollPane) ancestor);
            }
        }
        for (final javafx.scene.control.ScrollPane scroll : ancestors) {
            getRobot().interact(() -> {
                final Node viewport = scroll.lookup(".viewport");
                final javafx.geometry.Bounds visible = viewport
                        .localToScene(viewport.getBoundsInLocal());
                double top = Double.POSITIVE_INFINITY;
                double bottom = Double.NEGATIVE_INFINITY;
                double left = Double.POSITIVE_INFINITY;
                double right = Double.NEGATIVE_INFINITY;
                for (final Node target : targets) {
                    Node ancestor = target;
                    while (ancestor != null && ancestor != scroll)
                        ancestor = ancestor.getParent();
                    if (ancestor == null)
                        continue;
                    final javafx.geometry.Bounds bounds = target
                            .localToScene(target.getBoundsInLocal());
                    top = Math.min(top, bounds.getMinY());
                    bottom = Math.max(bottom, bounds.getMaxY());
                    left = Math.min(left, bounds.getMinX());
                    right = Math.max(right, bounds.getMaxX());
                }
                final double range = scroll.getContent().getLayoutBounds()
                        .getHeight() - scroll.getViewportBounds().getHeight();
                final double delta = bottom > visible.getMaxY()
                        ? bottom - visible.getMaxY()
                        : top < visible.getMinY() ? top - visible.getMinY() : 0;
                if (range > 0) {
                    scroll.setVvalue(Math.max(0,
                            Math.min(1, scroll.getVvalue() + delta / range)));
                }
                final double horizontalRange = scroll.getContent()
                        .getLayoutBounds().getWidth()
                        - scroll.getViewportBounds().getWidth();
                final double horizontalDelta = right > visible.getMaxX()
                        ? right - visible.getMaxX()
                        : left < visible.getMinX() ? left - visible.getMinX()
                                : 0;
                if (horizontalRange > 0) {
                    scroll.setHvalue(Math.max(0, Math.min(1, scroll.getHvalue()
                            + horizontalDelta / horizontalRange)));
                }
            });
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    protected Labeled getLabeledById(final String cssId) {
        final String id = "#" + cssId;
        final Labeled label = getNodeFinder().lookup(id).queryLabeled();
        return Preconditions.checkNotNull(label,
                String.format("unable to find labeled by id '%s'", cssId));
    }

    protected Button getButtonById(final String cssId) {
        if (UNIT_COMMANDS.contains(cssId)) {
            openUnitActions();
        }
        final String id = "#" + cssId;
        final Button label = getNodeFinder().lookup(id).queryButton();
        return Preconditions.checkNotNull(label,
                String.format("unable to find button by id '%s'", cssId));
    }

    private boolean isUnitActionsOpen() {
        return javafx.stage.Window.getWindows().stream().anyMatch(
                window -> window instanceof javafx.scene.control.ContextMenu
                        && window.isShowing()
                        && "unitActionsMenu".equals(
                                ((javafx.scene.control.ContextMenu) window)
                                        .getId()));
    }

    public void verifyUnitCommandAvailable(final String id,
            final boolean available) {
        openUnitActions();
        org.junit.jupiter.api.Assertions.assertEquals(available,
                isCssIdShown(id));
        if (available) {
            org.junit.jupiter.api.Assertions
                    .assertFalse(getButtonById(id).isDisabled());
        }
        closeUnitActions();
    }

    protected void openUnitActions() {
        WaitForAsyncUtils.waitForFxEvents();
        if (!isUnitActionsOpen()) {
            final javafx.scene.canvas.Canvas canvas = getContext()
                    .getClassFromGuice(
                            org.akropia.gui.screen.game.gamepanel.GamePanelComponent.class)
                    .getCanvas();
            getRobot().interact(canvas::requestFocus);
            getRobot().push(KeyCode.SHIFT, KeyCode.F10);
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    protected void closeUnitActions() {
        final boolean[] open = new boolean[1];
        getRobot().interact(() -> open[0] = isUnitActionsOpen());
        if (open[0]) {
            getRobot().push(KeyCode.ESCAPE);
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    protected boolean isButtonBackVisible() {
        return isCssIdVisible("closeButtonId");
    }

    protected void moveToSubmenuRow(final Node row) {
        final javafx.geometry.Bounds target = row
                .localToScreen(row.getBoundsInLocal());
        final javafx.stage.PopupWindow popup = (javafx.stage.PopupWindow) row
                .getScene().getWindow();
        final Node owner = popup.getOwnerNode();
        final javafx.geometry.Bounds origin = owner
                .localToScreen(owner.getBoundsInLocal());
        // Cross into the submenu horizontally before moving down its rows.
        // A diagonal move crosses sibling menus and closes this submenu.
        getRobot().moveTo(target.getCenterX(), origin.getCenterY());
        getRobot().moveTo(target.getCenterX(), target.getCenterY());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void captureDialog(final String contentId, final String fileName)
            throws IOException {
        if (UNIT_COMMANDS.contains(contentId)) {
            openUnitActions();
        }
        final Node root = getNodeFinder().lookup("#" + contentId).query()
                .getScene().getRoot();
        final Path output = Path.of("target", "warehouse-qa", fileName);
        Files.createDirectories(output.getParent());
        // Snapshot layout otherwise uses the menu's oversized preferred
        // dimensions.
        final javafx.scene.image.WritableImage image = WaitForAsyncUtils
                .waitForAsyncFx(5000, () -> snapshotScene(root.getScene()));
        getRobot().robotContext().getCaptureSupport()
                .saveImage(getRobot().capture(image).getImage(), output);
    }

    public static javafx.scene.image.WritableImage snapshotScene(
            final javafx.scene.Scene scene) {
        final javafx.scene.layout.Region region = (javafx.scene.layout.Region) scene
                .getRoot();
        final double width = scene.getWidth();
        final double height = scene.getHeight();
        final double preferredWidth = region.getPrefWidth();
        final double preferredHeight = region.getPrefHeight();
        try {
            region.setPrefSize(width, height);
            return scene.snapshot(null);
        } finally {
            region.setPrefSize(preferredWidth, preferredHeight);
            region.resize(width, height);
            region.layout();
        }
    }

    protected boolean isCssIdVisible(final String cssId) {
        if (UNIT_COMMANDS.contains(cssId)) {
            openUnitActions();
            return isCssIdShown(cssId);
        }
        final String id = "#" + cssId;
        return getNodeFinder().lookup(id).tryQuery().isPresent();
    }

    /**
     * Unlike {@link #isCssIdVisible(String)}, which only finds the node, this
     * also requires the node and every parent to be visible, so a control
     * hidden in place with setVisible(false) does not count as shown.
     */
    protected boolean isCssIdShown(final String cssId) {
        final java.util.Optional<Node> found = getNodeFinder()
                .lookup("#" + cssId).tryQuery();
        if (found.isEmpty()) {
            return false;
        }
        for (Node node = found.get(); node != null; node = node.getParent()) {
            if (!node.isVisible()) {
                return false;
            }
        }
        return true;
    }

    protected <T extends Node> List<T> getListOfNodes(final String cssClass) {
        final Set<T> cratesSet = getNodeFinder().lookup(cssClass).queryAll();
        return new ArrayList<T>(cratesSet);
    }

}
