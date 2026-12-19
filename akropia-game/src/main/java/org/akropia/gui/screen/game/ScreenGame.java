package org.akropia.gui.screen.game;

import java.util.function.Consumer;

import org.akropia.gui.screen.GameScreen;
import org.akropia.gui.buttonpanel.Buttons;
import org.akropia.gui.util.GameScreenHeader;
import org.akropia.gui.util.ListenerRegistrations;
import org.akropia.gui.screen.game.components.AdviceCard;
import org.akropia.gui.screen.game.components.ButtonsGamePanel;
import org.akropia.gui.screen.game.components.RightPanel;
import org.akropia.gui.screen.game.components.WorldMinimap;
import org.akropia.gui.screen.game.components.StatusBar;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.screen.game.components.TradeRoutePlanningPanel;
import org.akropia.gui.screen.game.gamepanel.GamePanelComponent;
import org.akropia.gui.screen.game.gamepanel.VisibleAreaService;
import org.akropia.gui.screen.game.gamepanel.TradeRoutePlanning;
import org.akropia.gui.shortcut.KeyboardShortcuts;
import org.akropia.gui.shortcut.ReleaseGesture;
import org.akropia.gui.shortcut.ShortcutAction;
import org.akropia.gui.shortcut.ShortcutInput;
import org.akropia.i18n.I18n;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.shape.SVGPath;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

@Singleton
public class ScreenGame implements GameScreen {

    public static final String STYLE_SHEET_GAME_PANEL = ScreenGame.class
            .getResource("/gui/GamePanel.css").toExternalForm();

    private static final String WORLD_MAP_TITLE = "Mappa mundi";

    private static final double PANEL_WIDTH = 260;
    private static final double PANEL_OUTER_MARGIN = 16;
    private static final double PANEL_PADDING = 16;
    private static final double MINIMAP_HEIGHT = 180;
    private static final double MINIMAP_BOTTOM_GAP = PANEL_PADDING;
    private static final double MINIMUM_SCROLL_HEIGHT = 120;

    private final javafx.animation.PauseTransition windowFrameMeasurementDelay = new javafx.animation.PauseTransition(
            javafx.util.Duration.millis(150));
    private final ListenerRegistrations stageListeners = new ListenerRegistrations();

    private javafx.stage.Stage windowStage;
    private double osWindowFrameHeight = Double.NaN;

    private final VBox mainBox;

    private final GamePanelComponent gamePanelComponents;

    private final StatusBar statusBar;

    private final RightPanel rightPanel;
    private final ButtonsGamePanel buttonGamePanel;
    private final AdviceCard advice;

    private final StackPane mainPanel;

    private final GameScreenHeader header = new GameScreenHeader();

    private final StackPane mapArea = new StackPane();
    private final VBox sidebar = new VBox(MINIMAP_BOTTOM_GAP);
    private final StackPane panelContent = new StackPane();

    private final TradeRoutePlanning tradeRoutePlanning;

    private final TradeRoutePlanningPanel tradeRoutePlanningPanel;

    @Inject
    ScreenGame(final @Named("GamePanel") StatusBar statusBar,
            final RightPanel rightPanel, final ButtonsGamePanel buttonGamePanel,
            final GamePanelComponent gamePanelComponents, final I18n i18n,
            final TradeRoutePlanning tradeRoutePlanning,
            final TradeRoutePlanningPanel tradeRoutePlanningPanel,
            final WorldMinimap minimap, final AdviceCard advice,
            final @Named("game") VisibleAreaService visibleArea) {
        this.statusBar = Preconditions.checkNotNull(statusBar);
        this.rightPanel = Preconditions.checkNotNull(rightPanel);
        this.advice = advice;
        this.buttonGamePanel = Preconditions.checkNotNull(buttonGamePanel);
        this.gamePanelComponents = Preconditions
                .checkNotNull(gamePanelComponents);
        this.tradeRoutePlanning = Preconditions
                .checkNotNull(tradeRoutePlanning);
        this.tradeRoutePlanningPanel = Preconditions
                .checkNotNull(tradeRoutePlanningPanel);
        this.statusBar.setShowEventsFromSource(Source.GAME);
        windowFrameMeasurementDelay.setOnFinished(event -> {
            if (windowStage == null || !windowStage.isShowing()
                    || windowStage.isFullScreen()
                    || windowStage.getScene() == null
                    || windowStage.getScene().getHeight() <= 0) {
                return;
            }
            // Measure only after windowed layout settles, never during
            // resizing.
            osWindowFrameHeight = Math.max(0, windowStage.getHeight()
                    - windowStage.getScene().getHeight());
            updateWindowMinimum();
        });

        mapArea.setId("mainBox");
        VBox.setVgrow(mapArea, javafx.scene.layout.Priority.ALWAYS);
        mapArea.setMinHeight(0);
        mapArea.getChildren().add(gamePanelComponents.getContent());
        final StackPane overlay = new StackPane(sidebar);
        overlay.getStyleClass().add("screen-content-limit");
        overlay.setPickOnBounds(false);
        overlay.setMinHeight(0);
        StackPane.setAlignment(sidebar, Pos.TOP_RIGHT);
        overlay.maxWidthProperty().bind(javafx.beans.binding.Bindings.min(1440,
                mapArea.widthProperty().subtract(2 * PANEL_OUTER_MARGIN)));
        StackPane.setMargin(sidebar,
                new Insets(PANEL_OUTER_MARGIN, 0, PANEL_OUTER_MARGIN, 0));
        sidebar.setId("floatingMapPanel");
        sidebar.setMinWidth(PANEL_WIDTH);
        sidebar.setPrefWidth(PANEL_WIDTH);
        sidebar.setMaxWidth(PANEL_WIDTH);
        sidebar.setMaxHeight(Region.USE_PREF_SIZE);
        sidebar.setPadding(new Insets(PANEL_PADDING));
        final SVGPath outline = new SVGPath();
        outline.setContent("M2 2 Q65 0 130 2 T258 2 Q260 150 258 300 "
                + "T258 598 Q195 600 130 598 T2 598 Q0 450 2 300 T2 2 Z");
        sidebar.setShape(outline);
        sidebar.setScaleShape(true);
        sidebar.setCenterShape(true);
        // The projection's 4px safety margin is internal to the canvas.
        minimap.setTranslateX(-4);
        minimap.setTranslateY(-4);
        final StackPane minimapSlot = new StackPane(minimap);
        minimapSlot.setId("floatingMinimapSlot");
        minimapSlot.setAlignment(Pos.TOP_LEFT);
        minimapSlot.minHeightProperty().bind(minimap.prefHeightProperty());
        minimapSlot.prefHeightProperty().bind(minimap.prefHeightProperty());
        minimapSlot.maxHeightProperty().bind(minimap.prefHeightProperty());
        panelContent.setMinHeight(Region.USE_COMPUTED_SIZE);
        VBox.setVgrow(panelContent, javafx.scene.layout.Priority.ALWAYS);
        panelContent.getChildren().add(rightPanel.getContent());
        sidebar.getChildren().addAll(minimapSlot, panelContent);
        sidebar.addEventHandler(MouseEvent.ANY, MouseEvent::consume);
        sidebar.addEventHandler(ScrollEvent.ANY, ScrollEvent::consume);
        mapArea.getChildren().add(overlay);
        sidebar.boundsInParentProperty()
                .addListener((p, old, bounds) -> visibleArea.setFocusWidth(
                        (int) (overlay.getLayoutX() + bounds.getMinX())));
        overlay.layoutXProperty()
                .addListener((p, old, value) -> visibleArea
                        .setFocusWidth((int) (value.doubleValue()
                                + sidebar.getBoundsInParent().getMinX())));
        // The planner switch sits in the map's upper-left corner; the planner
        // panel takes the place of the normal right panel while it is on.
        gamePanelComponents.addMapControl(tradeRoutePlanningPanel.getToggle(),
                header.getTitle());
        tradeRoutePlanning.addListener(() -> showRightPanel(i18n));

        mainBox = new VBox();
        mainBox.setId("mainPanel");
        // Reserve the toolbar layout; its ink may overlap the map edge.
        header.setActions(buttonGamePanel.getContent());
        header.getTitle().setId("mapHeading");
        header.getTitle().setText(WORLD_MAP_TITLE);
        header.getTitle().setFocusTraversable(true);
        statusBar.bindHint(header.getTitle(),
                () -> i18n.get(tradeRoutePlanning.isActive()
                        ? Buttons.tradeMapHeadingExplanation
                        : Buttons.mapHeadingExplanation));
        mainBox.paddingProperty()
                .bind(javafx.beans.binding.Bindings
                        .createObjectBinding(
                                () -> new javafx.geometry.Insets(
                                        header.getHeight(), 0, 0, 0),
                                header.heightProperty()));
        mainBox.getChildren().add(mapArea);
        mainBox.getChildren().add(statusBar.getContent());
        mapArea.heightProperty()
                .addListener((p, old, value) -> updateWindowMinimum());
        header.heightProperty()
                .addListener((p, old, value) -> updateWindowMinimum());

        mainPanel = new StackPane();
        mainPanel.getStyleClass().add("game-screen");
        mainPanel.getStylesheets().add(STYLE_SHEET_GAME_PANEL);
        mainPanel.getChildren().add(mainBox);
        mainPanel.getChildren().add(header);
        StackPane.setAlignment(header, javafx.geometry.Pos.TOP_CENTER);
    }

    private void showRightPanel(final I18n i18n) {
        final Node wanted = tradeRoutePlanning.isActive()
                ? tradeRoutePlanningPanel.getContent()
                : rightPanel.getContent();
        if (panelContent.getChildren().get(0) != wanted) {
            header.getTitle()
                    .setText(tradeRoutePlanning.isActive() ? "Mappa mercatoria"
                            : WORLD_MAP_TITLE);
            statusBar.updateLanguage(i18n);
            panelContent.getChildren().set(0, wanted);
            panelContent.applyCss();
            updateWindowMinimum();
            javafx.application.Platform.runLater(this::updateWindowMinimum);
            if (!tradeRoutePlanning.isActive()) {
                rightPanel.refresh();
                advice.onMapShown();
            }
        }
    }

    /**
     * Handles unit shortcuts before focused controls can consume them. Skip
     * acts once on release of its accepted press, so holding it does not skip
     * multiple units. The route planner gives no unit orders, so Tab and Space
     * keep their ordinary keyboard meaning there; a focused text field keeps
     * its typing keys.
     *
     * @param shortcuts effective shortcuts
     * @param handler   required unit-order handler receiving
     *                  {@link ShortcutAction#NEXT_UNIT} or
     *                  {@link ShortcutAction#SKIP_UNIT}
     */
    void setOnUnitOrder(final KeyboardShortcuts shortcuts,
            final Consumer<ShortcutAction> handler) {
        final ReleaseGesture skip = new ReleaseGesture(shortcuts,
                ShortcutAction.SKIP_UNIT);
        // Moving focus or entering the planner forgets an accepted press.
        tradeRoutePlanning.addListener(skip::cancel);
        mainPanel.sceneProperty().addListener((property, before, after) -> {
            if (after != null) {
                after.focusOwnerProperty()
                        .addListener((owner, old, focused) -> skip.cancel());
            }
        });
        mainPanel.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (isNavigationControlFocused() || tradeRoutePlanning.isActive()
                    || ShortcutInput.isOwnedByText(
                            mainPanel.getScene().getFocusOwner(), event))
                return;
            if (shortcuts.matches(ShortcutAction.NEXT_UNIT, event)) {
                handler.accept(ShortcutAction.NEXT_UNIT);
                event.consume();
            } else if (skip.onPressed(event)) {
                event.consume();
            }
        });
        mainPanel.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
            if (skip.onReleased(event)) {
                event.consume();
                if (!isNavigationControlFocused()
                        && !tradeRoutePlanning.isActive()) {
                    handler.accept(ShortcutAction.SKIP_UNIT);
                }
            }
        });
    }

    private boolean isNavigationControlFocused() {
        for (Node node = mainPanel.getScene()
                .getFocusOwner(); node != null; node = node.getParent()) {
            if (node == header || "worldMinimap".equals(node.getId())
                    || "terrainToggle".equals(node.getId())
                    || "mapAdvice".equals(node.getId())
                    || node == tradeRoutePlanningPanel.getToggle()) {
                return true;
            }
        }
        return false;
    }

    /**
     * it's called when key is pressed on game screen.
     *
     * @param eventHandler required key event handler
     */
    void setOnKeyPressed(EventHandler<? super KeyEvent> eventHandler) {
        // A focused menu must not consume cancellation of a map preview.
        mainPanel.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                eventHandler.handle(event);
            }
        });
        mainPanel.setOnKeyPressed(event -> {
            if (event.getCode() != KeyCode.ESCAPE) {
                eventHandler.handle(event);
            }
        });
    }

    /**
     * it's called when key is release on game screen.
     *
     * @param eventHandler required key event handler
     */
    void setOnKeyReleased(EventHandler<? super KeyEvent> eventHandler) {
        mainPanel.setOnKeyReleased(eventHandler);
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        statusBar.updateLanguage(i18n);
        rightPanel.updateLanguage(i18n);
        buttonGamePanel.updateLanguage(i18n);
    }

    @Override
    public Region getContent() {
        if (!tradeRoutePlanning.isActive()) {
            rightPanel.refresh();
        }
        return mainPanel;
    }

    private void updateWindowMinimum() {
        if (mapArea.getScene() == null || !(mapArea.getScene()
                .getWindow() instanceof javafx.stage.Stage)) {
            return;
        }
        final javafx.stage.Stage stage = (javafx.stage.Stage) mapArea.getScene()
                .getWindow();
        if (windowStage == null) {
            windowStage = stage;
            stageListeners.add(stage.fullScreenProperty(),
                    (property, oldValue, fullScreen) -> {
                        windowFrameMeasurementDelay.stop();
                        if (!fullScreen) {
                            javafx.application.Platform
                                    .runLater(this::updateWindowMinimum);
                        }
                    });
        }
        if (stage.isFullScreen()) {
            return;
        }
        if (Double.isNaN(osWindowFrameHeight)) {
            windowFrameMeasurementDelay.playFromStart();
            return;
        }
        // Reserve the fixed minimap, a 120px scroll area and the planner
        // actions.
        final double panelContentWidth = PANEL_WIDTH - 2 * PANEL_PADDING;
        final double minimumPanelContentHeight = Math.max(MINIMUM_SCROLL_HEIGHT,
                tradeRoutePlanningPanel.getContent()
                        .minHeight(panelContentWidth));
        final double headerHeight = header.getHeight();
        final double statusBarHeight = statusBar.getContent().getHeight();
        final double minimumWindowHeight = Math.ceil(headerHeight
                + statusBarHeight + 2 * PANEL_OUTER_MARGIN + 2 * PANEL_PADDING
                + MINIMAP_HEIGHT + MINIMAP_BOTTOM_GAP
                + minimumPanelContentHeight + osWindowFrameHeight);
        stage.setMinHeight(minimumWindowHeight);
        if (stage.getHeight() < minimumWindowHeight) {
            stage.setHeight(minimumWindowHeight);
        }
    }

    /**
     * Releases listeners on the primary stage, which may outlive this
     * application.
     */
    public void releasePrimaryStage() {
        windowFrameMeasurementDelay.stop();
        stageListeners.removeAll();
        windowStage = null;
    }

    @Override
    public void beforeShow() {
        gamePanelComponents.beforeShow();
        advice.onMapShown();
        javafx.application.Platform.runLater(this::updateWindowMinimum);
    }

    @Override
    public void beforeHide() {
        gamePanelComponents.beforeHide();
    }

}
