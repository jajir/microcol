package org.akropia.gui.screen.game.components;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.util.UnitContextMenu;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.buttonpanel.AbstractButtonsPanel;
import org.akropia.gui.screen.congress.CongressText;
import org.akropia.gui.buttonpanel.Buttons;
import org.akropia.gui.shortcut.KeyboardShortcuts;
import org.akropia.gui.shortcut.ShortcutAction;
import org.akropia.gui.shortcut.ShortcutButtons;
import org.akropia.gui.buttonpanel.RequestNextTurnEvent;
import org.akropia.gui.event.ShowHelpEvent;
import org.akropia.gui.event.BuildColonyEvent;
import org.akropia.gui.event.CenterViewEvent;
import org.akropia.gui.event.DeclareIndependenceEvent;
import org.akropia.gui.event.BuildRoadEvent;
import org.akropia.gui.event.ClearForestEvent;
import org.akropia.gui.event.PlowFieldEvent;
import org.akropia.gui.event.StartMoveEvent;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.GameFeatureVisibility;
import org.akropia.gui.screen.GameFeatureVisibility.Feature;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.screen.game.gamepanel.TradeRoutePlanning;
import org.akropia.i18n.I18n;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.AccessibleAction;
import java.util.function.Consumer;
import org.akropia.model.Unit;
import org.akropia.model.ColonyJobChoice;
import org.akropia.gui.Loc;
import org.akropia.gui.UnitTypes;
import javafx.scene.control.Menu;
import javafx.scene.control.RadioMenuItem;
import javafx.event.ActionEvent;
import javafx.scene.control.CustomMenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import java.util.ArrayList;
import java.util.List;
import org.akropia.gui.MainStageBuilder;
import org.akropia.gui.util.UpdatableLanguage;
import org.akropia.gui.event.SelectNextUnitEvent;
import org.akropia.gui.event.SkipUnitTurnEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Labeled;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.ImageView;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Singleton
public class ButtonsGamePanel extends AbstractButtonsPanel
        implements UpdatableLanguage {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    private final static Logger LOGGER = LoggerFactory
            .getLogger(ButtonsGamePanel.class);

    public final static String BUTTON_NEXT_TURN_ID = "nextTurn";

    public final static String BUTTON_HELP_ID = "help";

    private final static String BUTTON_CENTER_ID = "center";

    private final static String BUTTON_STATISTICS_ID = "statistics";

    private final static String BUTTON_EXIT_ID = "exit";

    private final static String BUTTON_GOALS_ID = "goals";

    public final static String BUTTON_TURN_REPORT_ID = "turnReport";

    public final static String BUTTON_EUROPE_ID = "europe";

    private final static String BUTTON_MOVE_ID = "move";

    private final static String BUTTON_PLOW_FIELD_ID = "plowField";

    private final static String BUTTON_CANCEL_PLOW_FIELD_ID = "cancelPlowField";

    private final static String BUTTON_CLEAR_FOREST_ID = "clearForest";

    private final static String BUTTON_CANCEL_CLEAR_FOREST_ID = "cancelClearForest";

    private final static String BUTTON_BUILD_ROAD_ID = "buildRoad";

    private final static String BUTTON_CANCEL_BUILD_ROAD_ID = "cancelBuildRoad";

    private final static String BUTTON_BUILD_COLONY_ID = "buildColony";

    public final static String BUTTON_DECLARE_INDEPENDENCE_ID = "declareIndependence";

    private Buttons plowFieldProblem;

    private final UnitContextMenu unitActions = new UnitContextMenu();
    private boolean colonyActions;
    private Runnable beforeUnitCommand = () -> {
    };
    private final CustomMenuItem disbandItem;
    private final Menu unitChoices = new Menu();
    private final List<Button> unitCommands = new ArrayList<>();

    private final Button buttonSentry = ActionButtons.button(ButtonIcon.SENTRY);
    private boolean sentryActive;
    private final Button buttonFortify = ActionButtons
            .button(ButtonIcon.FORTIFY);
    private boolean fortifying;
    private boolean fortified;
    private final Button buttonGoTo = ActionButtons.button(ButtonIcon.CENTER);
    private final Button buttonGoToColony = ActionButtons
            .button(ButtonIcon.COLONIES);
    private final Button buttonDisband = ActionButtons
            .button(ButtonIcon.DISBAND);
    private final Button buttonJettison = ActionButtons
            .button(ButtonIcon.JETTISON);
    private final Label goToStatus = new Label();
    private boolean goToOrdered;
    private boolean goToPaused;
    private String goToDestination;
    private I18n currentI18n;
    private final ImageProvider toolbarImages;
    private final EventBus toolbarEvents;
    private final Map<Labeled, Buttons> toolbarLabels = new LinkedHashMap<>();
    private final Map<Labeled, Buttons> toolbarExplanations = new LinkedHashMap<>();

    private final Button buttonCongress = ActionButtons
            .button(ButtonIcon.CONGRESS);

    private final Button buttonRetire = ActionButtons.button(ButtonIcon.RETIRE);

    private final Button buttonWait = ActionButtons.button(ButtonIcon.WAIT);
    private final Button buttonSkipUnitTurn = ActionButtons
            .button(ButtonIcon.NEXT);

    private final Button buttonCenter;
    private final Button buttonHelp;
    private final Button buttonStatistics;
    private final Button buttonExit;

    private final Button buttonGoals;
    private final Button buttonTurnReport;
    private final Button buttonNextTurn;
    private final Button buttonEurope;
    private final Button buttonDeclareIndependence;

    /**
     * Unit related buttons
     */
    private final Button buttonMove;
    private final Button buttonPlowField;
    private final Button buttonCancelPlowField;
    private final Button buttonClearForest;
    private final Button buttonCancelClearForest;
    private final Button buttonBuildRoad;
    private final Button buttonCancelBuildRoad;
    private final Button buttonBuildColony;
    private boolean foundingWaitingForMovement;
    private boolean controlsDisabled;

    /**
     * Texts followed by the current shortcut of their action.
     */
    private static final Map<Buttons, ShortcutAction> HINTS = new EnumMap<>(
            Buttons.class);

    static {
        HINTS.put(Buttons.coloniesExplanation, ShortcutAction.COLONIES);
        HINTS.put(Buttons.congressExplanation, ShortcutAction.CONGRESS);
        HINTS.put(Buttons.buttonCenter, ShortcutAction.CENTER_VIEW);
        HINTS.put(Buttons.buttonStatistics, ShortcutAction.STATISTICS);
        HINTS.put(Buttons.buttonTurnReport, ShortcutAction.TURN_REPORT);
        HINTS.put(Buttons.buttonGoals, ShortcutAction.GOALS);
        HINTS.put(Buttons.buttonHelp, ShortcutAction.HELP);
        HINTS.put(Buttons.buttonEurope, ShortcutAction.EUROPE);
        HINTS.put(Buttons.nextTurnExplanation, ShortcutAction.END_TURN);
        HINTS.put(Buttons.buttonMove, ShortcutAction.MOVE);
        HINTS.put(Buttons.buttonGoToColony, ShortcutAction.GO_TO);
        HINTS.put(Buttons.buttonGoTo, ShortcutAction.GO_TO_TILE);
        HINTS.put(Buttons.buttonCancelGoTo, ShortcutAction.GO_TO_TILE);
        HINTS.put(Buttons.buttonWait, ShortcutAction.NEXT_UNIT);
        HINTS.put(Buttons.buttonSkipUnitTurn, ShortcutAction.SKIP_UNIT);
        HINTS.put(Buttons.buttonBuildColony, ShortcutAction.BUILD_COLONY);
        HINTS.put(Buttons.buttonPlowField, ShortcutAction.PLOW);
        HINTS.put(Buttons.buttonClearForest, ShortcutAction.CLEAR_FOREST);
        HINTS.put(Buttons.buttonBuildRoad, ShortcutAction.BUILD_ROAD);
        HINTS.put(Buttons.buttonFortify, ShortcutAction.FORTIFY);
        HINTS.put(Buttons.buttonCancelFortified, ShortcutAction.FORTIFY);
        HINTS.put(Buttons.buttonCancelFortifying, ShortcutAction.FORTIFY);
        HINTS.put(Buttons.buttonSentry, ShortcutAction.SENTRY);
        HINTS.put(Buttons.buttonActivateSentry, ShortcutAction.SENTRY);
    }

    private final KeyboardShortcuts shortcuts;
    private final Map<ShortcutAction, List<Button>> shortcutButtons = new EnumMap<>(
            ShortcutAction.class);
    private final TradeRoutePlanningPanel tradeRoutePlanningPanel;
    private final GameFeatureVisibility visibility;
    private final org.akropia.gui.util.ViewUtil routeView;
    private final org.akropia.gui.event.model.GameModelController routeGame;

    @Inject
    ButtonsGamePanel(final ImageProvider imageProvider, final EventBus eventBus,
            final I18n i18n, final ColoniesMenu coloniesMenu,
            final InGameMenu gameMenu,
            final TradeRoutePlanningPanel tradeRoutePlanningPanel,
            final TradeRoutePlanning tradeRoutePlanning,
            final org.akropia.gui.util.ViewUtil routeView,
            final org.akropia.gui.event.model.GameModelController routeGame,
            final GameFeatureVisibility visibility,
            final KeyboardShortcuts shortcuts,
            final org.akropia.gui.LocalizationHelper unitLabels) {

        super(imageProvider, eventBus, Source.GAME, i18n);
        this.unitLabels = unitLabels;
        currentI18n = i18n;
        this.shortcuts = shortcuts;
        toolbarImages = imageProvider;
        toolbarEvents = eventBus;
        this.tradeRoutePlanningPanel = tradeRoutePlanningPanel;
        this.routeView = routeView;
        this.routeGame = routeGame;

        buttonCongress.setId("congress");
        this.visibility = visibility;
        visibility.bind(buttonCongress, Feature.KNOWLEDGE);
        visibility.bind(coloniesMenu.getContent(), Feature.COLONIES);
        visibility.bind(tradeRoutePlanningPanel.getToggle(),
                Feature.TRADE_ROUTES);
        buttonCongress.setText(i18n.get(CongressText.title));
        buttonCongress.setOnAction(
                event -> eventBus.post(new ShowScreenEvent(Screen.CONGRESS)));
        buttonFortify.setId("fortifyUnit");
        buttonFortify.setDisable(true);
        buttonGoTo.setId("goToUnit");
        buttonGoTo.setDisable(true);
        buttonGoToColony.setId("goToColonyUnit");
        buttonGoToColony.setDisable(true);
        buttonDisband.setId("disbandUnit");
        buttonDisband.setDisable(true);
        buttonDisband.setVisible(false);
        buttonDisband.setManaged(false);
        buttonJettison.setId("jettisonUnit");
        buttonJettison.setDisable(true);
        buttonJettison.setVisible(false);
        buttonJettison.setManaged(false);
        goToStatus.setId("goToStatus");
        goToStatus.setVisible(false);
        goToStatus.setManaged(false);
        buttonSentry.setId("sentryUnit");
        buttonSentry.setDisable(true);
        buttonWait.setId("waitUnit");
        buttonWait
                .setOnAction(event -> eventBus.post(new SelectNextUnitEvent()));
        buttonSkipUnitTurn.setId("skipUnitTurn");
        buttonSkipUnitTurn
                .setOnAction(event -> eventBus.post(new SkipUnitTurnEvent()));
        setUnitOrdersEnabled(false, false);

        buttonCenter = makeButton(ButtonIcon.CENTER, Buttons.buttonCenter);
        buttonCenter.setOnAction(event -> eventBus.post(new CenterViewEvent()));
        buttonCenter.setId(BUTTON_CENTER_ID);
        buttonHelp = makeButton(ButtonIcon.HELP, Buttons.buttonHelp);
        buttonHelp.setOnAction(event -> eventBus.post(new ShowHelpEvent()));
        buttonHelp.setId(BUTTON_HELP_ID);
        buttonStatistics = makeButton(ButtonIcon.STATISTICS,
                Buttons.buttonStatistics);
        buttonStatistics.setOnAction(
                event -> eventBus.post(new ShowScreenEvent(Screen.STATISTICS)));
        buttonStatistics.setId(BUTTON_STATISTICS_ID);
        buttonExit = makeButton(ButtonIcon.BACK, Buttons.buttonExit);
        gameMenu.setAnchor(buttonExit);
        buttonExit.setOnAction(event -> gameMenu.show());
        buttonExit.setId(BUTTON_EXIT_ID);
        buttonGoals = makeButton(ButtonIcon.GOALS, Buttons.buttonGoals);
        buttonGoals.setOnAction(
                event -> eventBus.post(new ShowScreenEvent(Screen.GOALS)));
        buttonGoals.setId(BUTTON_GOALS_ID);
        buttonTurnReport = makeButton(ButtonIcon.REPORT,
                Buttons.buttonTurnReport);
        buttonTurnReport.setOnAction(event -> eventBus
                .post(new ShowScreenEvent(Screen.TURN_REPORT)));
        buttonTurnReport.setId(BUTTON_TURN_REPORT_ID);
        buttonEurope = makeButton(ButtonIcon.EUROPE, Buttons.buttonEurope);
        buttonEurope.setOnAction(
                event -> eventBus.post(new ShowScreenEvent(Screen.EUROPE)));
        buttonEurope.setId(BUTTON_EUROPE_ID);
        buttonNextTurn = makeButton(ButtonIcon.NEXT, Buttons.buttonNextTurn);
        buttonNextTurn.setId(BUTTON_NEXT_TURN_ID);
        buttonNextTurn.setOnAction(event -> {
            eventBus.post(new RequestNextTurnEvent());
        });
        buttonMove = makeButton(ButtonIcon.CENTER, Buttons.buttonMove);
        buttonMove.setOnAction(event -> {
            if (colonyActions) {
                eventBus.post(new ShowScreenEvent(Screen.GAME));
            }
            eventBus.post(new StartMoveEvent());
        });
        buttonMove.setId(BUTTON_MOVE_ID);
        buttonPlowField = makeButton(ButtonIcon.PLOW, Buttons.buttonPlowField);
        buttonPlowField
                .setOnAction(event -> eventBus.post(new PlowFieldEvent()));
        buttonPlowField.setId(BUTTON_PLOW_FIELD_ID);
        buttonCancelPlowField = makeButton(ButtonIcon.PLOW,
                Buttons.buttonCancelPlowField);
        buttonCancelPlowField.setId(BUTTON_CANCEL_PLOW_FIELD_ID);
        buttonClearForest = makeButton(ButtonIcon.CUT_TREE,
                Buttons.buttonClearForest);
        buttonClearForest
                .setOnAction(event -> eventBus.post(new ClearForestEvent()));
        buttonClearForest.setId(BUTTON_CLEAR_FOREST_ID);
        buttonCancelClearForest = makeButton(ButtonIcon.CUT_TREE,
                Buttons.buttonCancelClearForest);
        buttonCancelClearForest.setId(BUTTON_CANCEL_CLEAR_FOREST_ID);
        buttonBuildRoad = makeButton(ButtonIcon.ROAD, Buttons.buttonBuildRoad);
        buttonBuildRoad
                .setOnAction(event -> eventBus.post(new BuildRoadEvent()));
        buttonBuildRoad.setId(BUTTON_BUILD_ROAD_ID);
        buttonCancelBuildRoad = makeButton(ButtonIcon.ROAD,
                Buttons.buttonCancelBuildRoad);
        buttonCancelBuildRoad.setId(BUTTON_CANCEL_BUILD_ROAD_ID);
        buttonBuildColony = makeButton(ButtonIcon.COLONIES,
                Buttons.buttonBuildColony);
        buttonBuildColony
                .setOnAction(event -> eventBus.post(new BuildColonyEvent()));
        buttonBuildColony.setId(BUTTON_BUILD_COLONY_ID);
        buttonDeclareIndependence = makeButton(ButtonIcon.PLOW,
                Buttons.buttonDeclareIndependence);
        buttonDeclareIndependence.setOnAction(
                event -> eventBus.post(new DeclareIndependenceEvent()));
        buttonDeclareIndependence.setId(BUTTON_DECLARE_INDEPENDENCE_ID);
        buttonRetire.setId("retire");
        buttonRetire.setVisible(false);
        buttonRetire.setManaged(false);
        buttonRetire.setDisable(true);

        updateLanguage(i18n);

        // Each command runs its existing control; a work order's start and
        // cancel controls share one action, whichever is offered now.
        shortcutButtons.put(ShortcutAction.END_TURN, List.of(buttonNextTurn));
        shortcutButtons.put(ShortcutAction.PLOW,
                List.of(buttonCancelPlowField));
        shortcutButtons.put(ShortcutAction.CLEAR_FOREST,
                List.of(buttonCancelClearForest));
        shortcutButtons.put(ShortcutAction.BUILD_ROAD,
                List.of(buttonBuildRoad, buttonCancelBuildRoad));
        shortcutButtons.put(ShortcutAction.FORTIFY, List.of(buttonFortify));
        shortcutButtons.put(ShortcutAction.SENTRY, List.of(buttonSentry));
        shortcutButtons.put(ShortcutAction.GO_TO_TILE, List.of(buttonGoTo));
        shortcutButtons.put(ShortcutAction.DISBAND, List.of(buttonDisband));
        shortcutButtons.put(ShortcutAction.JETTISON, List.of(buttonJettison));
        shortcutButtons.put(ShortcutAction.DECLARE_INDEPENDENCE,
                List.of(buttonDeclareIndependence));
        shortcutButtons.put(ShortcutAction.RETIRE, List.of(buttonRetire));
        shortcutButtons.put(ShortcutAction.TRADE_ROUTES,
                List.of(tradeRoutePlanningPanel.getToggle()));
        shortcutButtons.put(ShortcutAction.NEW_TRADE_ROUTE,
                List.of(tradeRoutePlanningPanel.getNewRouteButton()));
        // Saved shortcut changes rename every hint at once.
        shortcuts.addListener(() -> updateLanguage(currentI18n));

        unitActions.setId("unitActionsMenu");
        unitActions.setConsumeAutoHidingEvents(false);
        // Act on release so Space cannot also reach the map's skip-turn
        // handler.
        unitActions.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (shortcuts.matches(ShortcutAction.BUILD_COLONY, event)
                    && buttonBuildColony.isVisible()
                    && !buttonBuildColony.isDisabled()) {
                beforeUnitCommand.run();
                unitActions.hide();
                eventBus.post(new BuildColonyEvent());
                event.consume();
                return;
            }
            if (event.getCode() == KeyCode.SPACE) {
                event.consume();
            }
        });
        unitActions.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
            if (event.getCode() == KeyCode.SPACE) {
                final Node focused = unitActions.getScene().getFocusOwner();
                if (focused != null) {
                    focused.executeAccessibleAction(AccessibleAction.FIRE);
                }
                event.consume();
            }
        });
        unitChoices.setId("unitChoices");
        unitChoices.setGraphic(ButtonIcon.CENTER.createView());
        unitActions.getItems().add(unitChoices);
        addUnitCommand(buttonMove, Buttons.buttonMove);
        addUnitCommand(buttonGoTo, null);
        addUnitCommand(buttonGoToColony, null);
        addUnitCommand(buttonWait, null);
        addUnitCommand(buttonSkipUnitTurn, null);
        addUnitCommand(buttonSentry, null);
        addUnitCommand(buttonFortify, null);
        addUnitCommand(buttonBuildColony, Buttons.buttonBuildColony);
        addUnitCommand(buttonPlowField, Buttons.buttonPlowField);
        addUnitCommand(buttonCancelPlowField, Buttons.cancelPlowingLabel);
        addUnitCommand(buttonClearForest, Buttons.buttonClearForest);
        addUnitCommand(buttonCancelClearForest, Buttons.cancelClearingLabel);
        addUnitCommand(buttonBuildRoad, Buttons.buttonBuildRoad);
        addUnitCommand(buttonCancelBuildRoad, Buttons.cancelRoadLabel);
        addUnitCommand(buttonJettison, null);
        disbandItem = addUnitCommand(buttonDisband, null);
        disbandItem.getStyleClass().add("unit-disband-item");

        // New trade route keeps the colony screen's Trade route button face.
        // It is shown only in the route planner, where centering on the
        // selected unit gives way to it, so the bar keeps its width.
        final Button newTradeRoute = tradeRoutePlanningPanel
                .getNewRouteButton();
        getButtonPanel().getChildren().add(newTradeRoute);
        tradeRoutePlanning.addListener(() -> {
            buttonCenter.setVisible(!tradeRoutePlanning.isActive());
            buttonCenter.setManaged(!tradeRoutePlanning.isActive());
        });
        getButtonPanel().getChildren().add(buttonDeclareIndependence);
        getButtonPanel().getChildren().add(coloniesMenu.getContent());
        getButtonPanel().getChildren().add(buttonCongress);
        getButtonPanel().getChildren().add(buttonCenter);
        getButtonPanel().getChildren().add(buttonStatistics);
        getButtonPanel().getChildren().add(buttonTurnReport);
        getButtonPanel().getChildren().add(buttonGoals);
        getButtonPanel().getChildren().add(buttonHelp);
        getButtonPanel().getChildren().add(buttonEurope);
        getButtonPanel().getChildren().add(buttonNextTurn);
        getButtonPanel().getChildren().add(buttonRetire);
        getButtonPanel().getChildren().add(buttonExit);
        addToolbarControl(coloniesMenu.getContent(), Buttons.toolbarColonies,
                Buttons.coloniesExplanation);
        addToolbarControl(buttonCongress, Buttons.toolbarCongress,
                Buttons.congressExplanation);
        addToolbarControl(buttonCenter, Buttons.toolbarCenter,
                Buttons.buttonCenter);
        addToolbarControl(buttonStatistics, Buttons.toolbarStatistics,
                Buttons.buttonStatistics);
        addToolbarControl(buttonTurnReport, Buttons.toolbarTurnReport,
                Buttons.buttonTurnReport);
        addToolbarControl(buttonGoals, Buttons.toolbarGoals,
                Buttons.buttonGoals);
        addToolbarControl(buttonHelp, Buttons.toolbarHelp, Buttons.buttonHelp);
        addToolbarControl(buttonEurope, Buttons.toolbarEurope,
                Buttons.buttonEurope);
        addToolbarControl(buttonNextTurn, Buttons.toolbarNextTurn,
                Buttons.nextTurnExplanation);
        addToolbarControl(buttonRetire, Buttons.toolbarRetire,
                Buttons.retireExplanation);
        addToolbarControl(buttonExit, Buttons.toolbarExit, Buttons.buttonExit);
        addToolbarControl(buttonDeclareIndependence,
                Buttons.toolbarIndependence, Buttons.buttonDeclareIndependence);
        updateToolbarSeason(false);
    }

    private void addToolbarControl(final Labeled control, final Buttons label,
            final Buttons explanation) {
        toolbarLabels.put(control, label);
        toolbarExplanations.put(control, explanation);
        control.getStyleClass().remove("image-button");
        control.getStyleClass().add("game-toolbar-control");
        control.setBackground(null);
        control.setMinSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        control.setContentDisplay(ContentDisplay.LEFT);
        control.setText(currentI18n.get(label));
        control.accessibleTextProperty().bind(control.textProperty());
        final ImageView icon = new ImageView();
        icon.setFitWidth(32);
        icon.setFitHeight(32);
        icon.setMouseTransparent(true);
        control.setGraphic(icon);
        control.setOnMouseEntered(event -> refreshToolbarExplanation(control));
        control.setOnMouseExited(event -> refreshToolbarExplanation(null));
        control.focusedProperty().addListener(
                (observable, oldValue, newValue) -> refreshToolbarExplanation(
                        newValue ? control : null));
    }

    void updateToolbarSeason(final boolean winter) {
        for (final Labeled control : toolbarLabels.keySet()) {
            ((ImageView) control.getGraphic()).setImage(control == buttonExit
                    ? ButtonIcon.MENU.createView().getImage()
                    : toolbarImages.getImage("gameToolbar_" + control.getId()
                            + (winter ? "_winter" : "_summer")));
        }
    }

    private void refreshToolbarExplanation(final Labeled preferred) {
        final Labeled active = preferred != null ? preferred
                : toolbarLabels.keySet().stream().filter(
                        control -> control.isFocused() && !control.isDisabled())
                        .findFirst().orElse(null);
        toolbarEvents
                .post(active == null ? new StatusBarMessageEvent(Source.GAME)
                        : new StatusBarMessageEvent(
                                text(toolbarExplanations.get(active)),
                                Source.GAME));
    }

    private CustomMenuItem addUnitCommand(final Button button,
            final Buttons labelKey) {
        unitCommands.add(button);
        button.getStyleClass().remove("image-button");
        button.setMaxWidth(Double.MAX_VALUE);
        button.setMinHeight(Region.USE_PREF_SIZE);
        if (labelKey != null) {
            button.setText(text(labelKey));
            button.getProperties().put("unitLabel", labelKey);
        }
        button.setText(button.getText().replace('\n', ' '));
        final Label caption = new Label();
        caption.getStyleClass().add("unit-action-caption");
        caption.setWrapText(true);
        final Label shortcut = new Label();
        shortcut.getStyleClass().add("unit-action-shortcut");
        shortcut.setMinWidth(Region.USE_PREF_SIZE);
        shortcut.managedProperty().bind(shortcut.visibleProperty());
        final Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        final HBox face = new HBox(8, button.getGraphic(), caption, spacer,
                shortcut);
        face.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        // Fixed menu column, independent of the button's first layout pass.
        face.setPrefWidth(266);
        face.setMouseTransparent(true);
        button.setGraphic(face);
        button.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        // Advertise the graphic's horizontal content bias to the menu layout.
        button.setWrapText(true);
        button.textProperty().addListener((observable, oldText,
                newText) -> updateUnitCaption(newText, caption, shortcut));
        updateUnitCaption(button.getText(), caption, shortcut);
        button.addEventFilter(ActionEvent.ACTION, event -> {
            beforeUnitCommand.run();
            unitActions.hide();
        });
        // Stop the menu skin forwarding the button's action back into its menu
        // item.
        button.addEventHandler(ActionEvent.ACTION, event -> event.consume());
        final VBox row = new VBox(2) {
            @Override
            protected double computePrefHeight(final double width) {
                // ContextMenu measures custom rows without a width. Use the
                // menu column so wrapped captions do not reserve narrow lines.
                return super.computePrefHeight(
                        width < 0 ? getPrefWidth() : width);
            }
        };
        row.getChildren().add(button);
        row.setPrefWidth(290);
        // JavaFX custom rows focus themselves but leave sibling submenus open.
        row.setOnMouseEntered(event -> unitChoices.hide());
        final CustomMenuItem item = new CustomMenuItem(row, true);
        // The embedded button handles its click; the menu item handles keyboard
        // selection.
        button.addEventHandler(MouseEvent.MOUSE_CLICKED,
                event -> event.consume());
        item.getStyleClass().add("unit-command-item");
        item.setOnAction(event -> button.fire());
        item.disableProperty().bind(button.disableProperty());
        item.visibleProperty().bind(
                button.visibleProperty().and(button.disabledProperty().not()));
        unitActions.getItems().add(item);
        return item;
    }

    private void updateUnitCaption(final String text, final Label caption,
            final Label shortcut) {
        // Existing translations own both the action and its displayed shortcut.
        final String label = text.replace('\n', ' ');
        final int keyStart = label.lastIndexOf(" (");
        final boolean hasKey = keyStart >= 0 && label.endsWith(")");
        caption.setText(hasKey ? label.substring(0, keyStart) : label);
        shortcut.setText(
                hasKey ? label.substring(keyStart + 2, label.length() - 1)
                        : "");
        shortcut.setVisible(hasKey);
    }

    /** Keep the selected unit's route visible independently of its menu. */
    public void addUnitStatus(final VBox card, final Unit carrier) {
        final Label route = new Label();
        route.setId("goToStatus");
        route.setWrapText(true);
        route.textProperty().bind(goToStatus.textProperty());
        route.visibleProperty().bind(goToStatus.visibleProperty());
        route.managedProperty().bind(route.visibleProperty());
        card.getChildren().add(route);
        final org.akropia.model.Model model = routeGame.getModel();
        if (visibility.isVisible(Feature.TRADE_ROUTES)
                && model.isTradeRouteCarrier(carrier)) {
            final Label assignment = new Label(
                    org.akropia.gui.screen.colony.DialogCarrierTradeRoute
                            .describe(currentI18n, model, carrier));
            assignment.setId("carrierRouteStatus");
            assignment.setWrapText(true);
            assignment.setMaxWidth(230);
            card.getChildren().add(assignment);
            if (carrier.isAtHighSea()) {
                final Label reason = new Label(currentI18n.get(
                        org.akropia.gui.screen.colony.TradeRouteText.carrierRouteVoyage));
                reason.setWrapText(true);
                card.getChildren().add(reason);
            }
        }

    }

    private String routeActionText(final org.akropia.model.Model model,
            final Unit carrier) {
        return currentI18n
                .get(model.getTradeRouteAssignment(carrier).isPresent()
                        ? org.akropia.gui.screen.colony.TradeRouteText.carrierRouteChange
                        : org.akropia.gui.screen.colony.TradeRouteText.carrierRouteAssign);
    }

    private void showCarrierRoute(final org.akropia.model.Model model,
            final Unit carrier) {
        new org.akropia.gui.screen.colony.DialogCarrierTradeRoute(routeView,
                currentI18n, model, carrier,
                () -> toolbarEvents.post(
                        new org.akropia.gui.event.RefreshRightPanelEvent()))
                .showAndWait();
    }

    private void addMapJob(final String text, final String id,
            final ButtonIcon icon, final Runnable command,
            final boolean disabled) {
        if (disabled) {
            return;
        }
        final MenuItem item = new MenuItem(text, icon.createView());
        item.setUserData("mapJob");
        item.setId(id);
        item.setDisable(disabled);
        item.setOnAction(event -> {
            try {
                command.run();
            } catch (IllegalArgumentException
                    | IllegalStateException rejected) {
                toolbarEvents.post(StatusBarMessageEvent.outcome(
                        currentI18n.get(Loc.workUnavailable), Source.GAME));
            }
        });
        unitActions.getItems().add(item);
    }

    public void showUnitActions(final Node owner, final double screenX,
            final double screenY, final List<Unit> units, final Unit selected,
            final Consumer<Unit> selectUnit,
            final org.akropia.model.Model model) {
        showUnitActions(owner, screenX, screenY, units, selected, selectUnit,
                model, null);
    }

    public void showUnitActions(final Node owner, final double screenX,
            final double screenY, final List<Unit> units, final Unit selected,
            final Consumer<Unit> selectUnit,
            final org.akropia.model.Model model,
            final org.akropia.model.Colony workColony) {
        colonyActions = workColony != null;
        unitActions.setUnit(unitLabels, selected);
        unitChoices.setText(currentI18n.get(Buttons.chooseUnit));
        unitChoices.getItems().clear();
        unitChoices.setVisible(units.size() > 1);
        for (int i = 0; i < units.size(); i++) {
            final Unit unit = units.get(i);
            final int choiceNumber = i + 1;
            final RadioMenuItem choice = new RadioMenuItem();
            unitLabels.bindText(choice.textProperty(),
                    () -> unitLabels.getUnitName(unit) + " (" + choiceNumber
                            + ")");
            choice.setId("selectUnit-" + unit.getId());
            choice.getStyleClass().add("unit-choice");
            choice.setSelected(unit.equals(selected));
            choice.setOnAction(event -> selectUnit.accept(unit));
            unitChoices.getItems().add(choice);
        }
        unitActions.getItems()
                .removeIf(item -> "mapJob".equals(item.getUserData()));
        final java.util.Map<org.akropia.model.Colony, List<ColonyJobChoice>> jobs = new java.util.LinkedHashMap<>();
        for (final ColonyJobChoice job : selected.getMapJobChoices()) {
            if (workColony == null || job.getColony() == workColony) {
                jobs.computeIfAbsent(job.getColony(),
                        ignored -> new java.util.ArrayList<>()).add(job);
            }
        }
        jobs.forEach((colony, choices) -> {
            final Menu work = new Menu(
                    currentI18n.get(Loc.workForColony, colony.getName()));
            work.setGraphic(ButtonIcon.LABOR.createView());
            work.setId("workForColony-" + colony.getId());
            work.setUserData("mapJob");
            final org.akropia.model.GoodsType current = selected
                    .isAtPlaceColonyField()
                    && selected.getWorkingColony().orElse(null) == colony
                            ? selected.getPlaceColonyField()
                                    .getProducedGoodsType()
                            : null;
            final javafx.scene.layout.VBox table = org.akropia.gui.util.ProductionChoices
                    .table(choices, current, toolbarImages, currentI18n,
                            "mapJob-" + colony.getId() + "-", choice -> {
                                unitActions.hide();
                                try {
                                    choice.execute();
                                    toolbarEvents.post(
                                            new org.akropia.gui.screen.colony.RepaintColonyEvent());
                                    toolbarEvents.post(
                                            new org.akropia.gui.event.RefreshRightPanelEvent());
                                } catch (IllegalArgumentException
                                        | IllegalStateException rejected) {
                                    toolbarEvents.post(StatusBarMessageEvent
                                            .outcome(currentI18n
                                                    .get(Loc.workUnavailable),
                                                    workColony == null
                                                            ? Source.GAME
                                                            : Source.COLONY));
                                }
                            });
            final CustomMenuItem production = new CustomMenuItem(table, false);
            production.getStyleClass().add("production-menu-item");
            work.getItems().add(production);
            work.setOnShown(event -> javafx.application.Platform.runLater(
                    () -> org.akropia.gui.util.ProductionChoices.focus(table)));
            unitActions.getItems()
                    .add(unitActions.getItems().indexOf(unitChoices) + 1
                            + new java.util.ArrayList<>(jobs.keySet())
                                    .indexOf(colony),
                            work);
        });
        if (selected.getWorkingColony().isPresent() || selected.isFishing()) {
            addMapJob(currentI18n.get(Loc.cancelWork), "cancelColonyWork",
                    ButtonIcon.CANCEL, selected::cancelColonyWork,
                    !selected.canCancelColonyWork());
            addMapJob(currentI18n.get(Loc.returnToColony), "returnToColony",
                    ButtonIcon.COLONIES, selected::returnToWorkingColony,
                    !selected.canReturnToWorkingColony());
        }
        if (visibility.isVisible(Feature.TRADE_ROUTES)
                && model.isTradeRouteCarrier(selected)) {
            addMapJob(routeActionText(model, selected),
                    "changeCarrierRouteContext", ButtonIcon.TRADE,
                    () -> showCarrierRoute(model, selected),
                    selected.isAtHighSea());
        }
        if (model.getTradeRouteAssignment(selected).isPresent()) {
            addMapJob(currentI18n.get(Loc.cancelWork), "cancelTradeRouteWork",
                    ButtonIcon.CANCEL,
                    () -> model.cancelTradeRouteAssignment(selected),
                    model.getTradeRouteCancelProblem(selected).isPresent());
        }
        if (workColony != null) {
            toolbarEvents.post(
                    new org.akropia.gui.screen.colony.ConfigureColonyWorkMenuEvent(
                            selected, unitActions, jobs.isEmpty()));

        }
        unitActions.getItems().remove(disbandItem);
        unitActions.getItems().add(disbandItem);
        unitActions.show(owner, screenX, screenY);
        unitActions.getScene().getStylesheets().setAll(
                MainStageBuilder.STYLE_SHEET_AKROPIA,
                MainStageBuilder.STYLE_SHEET_RIGHT_PANEL);
    }

    void beforeUnitCommand(final Runnable prepare) {
        beforeUnitCommand = prepare;
    }

    void appendUnitActions(final java.util.List<MenuItem> items) {
        for (final MenuItem item : items) {
            item.setUserData("mapJob");
            if (!item.isDisable()) {
                unitActions.getItems()
                        .add(unitActions.getItems().indexOf(disbandItem), item);
            }
        }
    }

    void onUnitActionsClosed(final Runnable closed) {
        unitActions.setOnHidden(event -> Platform.runLater(() -> {
            if (!unitActions.isShowing()) {
                closed.run();
            }
        }));
    }

    public void hideUnitActions() {
        if (Platform.isFxApplicationThread()) {
            unitActions.hide();
        } else {
            Platform.runLater(unitActions::hide);
        }
    }

    void disableAllButtons() {
        LOGGER.debug("Disabling buttons bar");
        hideUnitActions();
        setDisable(true);
    }

    void disableTurnCommands() {
        disableAllButtons();
        // Recovery must remain reachable if turn preparation fails.
        buttonExit.setDisable(false);
    }

    void allowPendingImmigrationNavigation() {
        disableTurnCommands();
        buttonEurope.setDisable(false);
    }

    /**
     * While spring 1800 waits for the player's choice, the statistics screen
     * stays reachable: its base score tab reopens the choice (R-0193).
     */
    void allowScoreBoundaryNavigation() {
        disableTurnCommands();
        buttonStatistics.setDisable(false);
    }

    void enableAllButtons() {
        LOGGER.debug("Enabling buttons bar");
        setDisable(false);
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        currentI18n = i18n;
        for (final Button command : unitCommands) {
            final Buttons key = (Buttons) command.getProperties()
                    .get("unitLabel");
            if (key != null) {
                command.setText(text(key));
            }
        }
        buttonCongress.setText(i18n.get(CongressText.title));
        updateSentryText();
        updateFortifyText();
        updateGoToText();
        buttonWait.setText(text(Buttons.buttonWait).replace('\n', ' '));
        buttonSkipUnitTurn
                .setText(text(Buttons.buttonSkipUnitTurn).replace('\n', ' '));
        buttonPlowField.setAccessibleHelp(
                plowFieldProblem == null ? "" : i18n.get(plowFieldProblem));
        buttonWait.setAccessibleHelp(i18n.get(Buttons.waitExplanation));
        buttonSkipUnitTurn
                .setAccessibleHelp(i18n.get(Buttons.skipUnitTurnExplanation));
        buttonDisband.setText(i18n.get(Buttons.buttonDisband));
        buttonDisband.setAccessibleHelp(i18n.get(Buttons.disbandExplanation));
        buttonJettison.setText(i18n.get(Buttons.buttonJettison));
        buttonJettison.setAccessibleHelp(i18n.get(Buttons.jettisonExplanation));
        buttonBuildRoad
                .setAccessibleHelp(i18n.get(Buttons.buildRoadExplanation));
        buttonRetire.setText(i18n.get(Buttons.buttonRetire));
        buttonRetire.setAccessibleHelp(i18n.get(Buttons.retireExplanation));
        toolbarLabels.forEach((control, key) -> control.setText(i18n.get(key)));
        tradeRoutePlanningPanel.updateLanguage(i18n);
    }

    void setRetireAction(final Runnable action) {
        buttonRetire.setOnAction(event -> action.run());
    }

    /**
     * The control is shown only where the model offers a retirement. It stays
     * clickable while the human may act, so a refusal can explain itself.
     *
     * @param visible whether the model offers the retirement now
     * @param enabled whether the human may use the control now
     */
    void setRetireOrder(final boolean visible, final boolean enabled) {
        buttonRetire.setVisible(visible);
        buttonRetire.setManaged(visible);
        buttonRetire.setDisable(!enabled);
    }

    void setUnitOrdersEnabled(final boolean wait, final boolean skip) {
        buttonWait.setDisable(!wait);
        buttonSkipUnitTurn.setDisable(!skip);
        buttonWait.setAccessibleHelp(currentI18n
                .get(wait ? Buttons.waitExplanation : Buttons.waitUnavailable));
        buttonSkipUnitTurn.setAccessibleHelp(
                currentI18n.get(skip ? Buttons.skipUnitTurnExplanation
                        : Buttons.skipUnavailable));
    }

    void setSentryAction(final Runnable action) {
        buttonSentry.setOnAction(event -> action.run());
    }

    void setSentryOrder(final boolean active, final boolean enabled) {
        sentryActive = active;
        buttonSentry.setDisable(!enabled);
        updateSentryText();
    }

    private void updateSentryText() {
        buttonSentry.setText(text(sentryActive ? Buttons.buttonActivateSentry
                : Buttons.buttonSentry));
        buttonSentry.setAccessibleHelp(currentI18n
                .get(buttonSentry.isDisabled() ? Buttons.sentryUnavailable
                        : sentryActive ? Buttons.activateSentryExplanation
                                : Buttons.sentryExplanation));
    }

    /**
     * Starts a go-to order with the map pick, or cancels the order shown.
     *
     * @param action required action of the button
     */
    void setGoToAction(final Runnable action) {
        buttonGoTo.setOnAction(event -> action.run());
    }

    /**
     * Opens the list of the model's friendly colonies as go-to destinations.
     *
     * @param action required action of the button
     */
    void setGoToColonyAction(final Runnable action) {
        buttonGoToColony.setOnAction(event -> action.run());
    }

    /**
     * Shows the go-to state of the selected unit. A paused order keeps its
     * destination visible and says so.
     *
     * @param ordered       whether the unit has a go-to order
     * @param paused        whether the order is paused for lack of a route
     * @param enabled       whether the button may be used now
     * @param colonyEnabled whether the model offers at least one colony
     * @param destination   destination name, or {@code null} without an order
     */
    void setGoToOrder(final boolean ordered, final boolean paused,
            final boolean enabled, final boolean colonyEnabled,
            final String destination, final boolean ship) {
        goToOrdered = ordered;
        goToPaused = paused;
        goToDestination = destination;
        buttonGoTo.setDisable(!enabled);
        buttonGoToColony.setDisable(!colonyEnabled);
        buttonGoToColony.setVisible(!ordered || ship);
        buttonGoToColony.setManaged(!ordered || ship);
        updateGoToText();
    }

    private void updateGoToText() {
        goToStatus.setVisible(goToOrdered);
        goToStatus.setManaged(goToOrdered);
        goToStatus.setText(
                goToOrdered
                        ? currentI18n.get(
                                goToPaused ? Buttons.goToStatusPaused
                                        : Buttons.goToStatusActive,
                                goToDestination)
                        : "");
        buttonGoTo.setText(text(
                goToOrdered ? Buttons.buttonCancelGoTo : Buttons.buttonGoTo));
        buttonGoToColony.setText(text(Buttons.buttonGoToColony));
        buttonGoTo.setAccessibleHelp(
                currentI18n.get(goToOrdered ? Buttons.goToCancelExplanation
                        : Buttons.goToExplanation));
        buttonGoToColony.setAccessibleHelp(currentI18n.get(
                buttonGoToColony.isDisabled() ? Buttons.goToColonyUnavailable
                        : Buttons.goToColonyExplanation));
    }

    void setDisbandAction(final Runnable action) {
        buttonDisband.setOnAction(event -> action.run());
    }

    /**
     * The control is shown for the selected own unit. It stays clickable while
     * the human may act, so a refusal can explain its reason.
     */
    void setDisbandOrder(final boolean visible, final boolean enabled) {
        // The button stays in the panel, like the go-to status; the shared
        // setVisibleNode only adds or removes a node and never shows it.
        buttonDisband.setVisible(visible);
        buttonDisband.setManaged(visible);
        buttonDisband.setDisable(!enabled);
    }

    void setJettisonAction(final Runnable action) {
        buttonJettison.setOnAction(event -> action.run());
    }

    /**
     * The control is shown for an owned ship that may offer goods at sea. It
     * stays clickable while the human may act, so a refusal can explain itself.
     */
    void setJettisonOrder(final boolean visible, final boolean enabled) {
        buttonJettison.setVisible(visible);
        buttonJettison.setManaged(visible);
        buttonJettison.setDisable(!enabled);
    }

    void setFortifyAction(final Runnable action) {
        buttonFortify.setOnAction(event -> action.run());
    }

    void setFortifyOrder(final boolean ordered, final boolean effective,
            final boolean enabled) {
        fortifying = ordered;
        fortified = effective;
        buttonFortify.setDisable(!enabled);
        updateFortifyText();
    }

    private void updateFortifyText() {
        buttonFortify.setText(text(fortifying
                ? (fortified ? Buttons.buttonCancelFortified
                        : Buttons.buttonCancelFortifying)
                : Buttons.buttonFortify));
        buttonFortify.setAccessibleHelp(currentI18n
                .get(buttonFortify.isDisabled() ? Buttons.fortifyUnavailable
                        : fortifying
                                ? (fortified ? Buttons.fortifiedExplanation
                                        : Buttons.fortifyingExplanation)
                                : Buttons.fortifyExplanation));
    }

    private void setDisable(final boolean disable) {
        controlsDisabled = disable;
        // Unit moves report start and finish from their own thread; the scene
        // graph may change only on the FX thread, in the reported order.
        if (Platform.isFxApplicationThread()) {
            applyDisable(disable);
        } else {
            Platform.runLater(() -> applyDisable(disable));
        }
    }

    private void applyDisable(final boolean disable) {
        buttonCongress.setDisable(disable);
        buttonSentry.setDisable(disable);
        buttonFortify.setDisable(disable);
        buttonGoTo.setDisable(disable);
        buttonGoToColony.setDisable(disable);
        buttonDisband.setDisable(disable);
        buttonJettison.setDisable(disable);
        buttonWait.setDisable(disable);
        buttonSkipUnitTurn.setDisable(disable);
        buttonCenter.setDisable(disable);
        buttonHelp.setDisable(disable);
        buttonStatistics.setDisable(disable);
        buttonRetire.setDisable(disable);
        buttonExit.setDisable(disable);

        buttonGoals.setDisable(disable);
        buttonTurnReport.setDisable(disable);
        buttonNextTurn.setDisable(disable);
        buttonEurope.setDisable(disable);

        buttonMove.setDisable(disable);
        buttonPlowField.setDisable(disable || plowFieldProblem != null);
        buttonCancelPlowField.setDisable(disable);
        buttonClearForest.setDisable(disable);
        buttonCancelClearForest.setDisable(disable);
        buttonBuildRoad.setDisable(disable);
        buttonCancelBuildRoad.setDisable(disable);
        buttonBuildColony.setDisable(disable || foundingWaitingForMovement);
        buttonDeclareIndependence.setDisable(disable);
        tradeRoutePlanningPanel.setControlsDisabled(disable);
    }

    public void setVisibleButtonMove(final boolean isVisible) {
        setVisibleNode(buttonMove, isVisible);
    }

    public void setVisibleButtonPlowField(final boolean isVisible) {
        setVisibleNode(buttonPlowField, isVisible);
    }

    void setPlowFieldProblem(final Buttons problem) {
        plowFieldProblem = problem;
        buttonPlowField.setDisable(controlsDisabled || problem != null);
        buttonPlowField.setAccessibleHelp(
                problem == null ? "" : currentI18n.get(problem));
    }

    void setCancelPlowFieldAction(final Runnable action) {
        buttonCancelPlowField.setOnAction(event -> action.run());
    }

    public void setVisibleButtonCancelPlowField(final boolean isVisible) {
        setVisibleNode(buttonCancelPlowField, isVisible);
    }

    public void setVisibleButtonClearForest(final boolean isVisible) {
        setVisibleNode(buttonClearForest, isVisible);
    }

    void setCancelClearForestAction(final Runnable action) {
        buttonCancelClearForest.setOnAction(event -> action.run());
    }

    public void setVisibleButtonCancelClearForest(final boolean isVisible) {
        setVisibleNode(buttonCancelClearForest, isVisible);
    }

    public void setVisibleButtonBuildRoad(final boolean isVisible) {
        setVisibleNode(buttonBuildRoad, isVisible);
    }

    void setCancelBuildRoadAction(final Runnable action) {
        buttonCancelBuildRoad.setOnAction(event -> action.run());
    }

    public void setVisibleButtonCancelBuildRoad(final boolean isVisible) {
        setVisibleNode(buttonCancelBuildRoad, isVisible);
    }

    public void setBuildColonyWaitingForMovement(final boolean waiting) {
        Platform.runLater(() -> {
            foundingWaitingForMovement = waiting;
            buttonBuildColony.setDisable(waiting || controlsDisabled);
            buttonBuildColony.setAccessibleHelp(waiting
                    ? currentI18n.get(Buttons.buildColonyWaitingForMovement)
                    : "");
        });
    }

    public void setVisibleButtonBuildColony(final boolean isVisible) {
        setVisibleNode(buttonBuildColony, isVisible);
    }

    public void setVisibleButtonDeclareIndependence(final boolean isVisible) {
        setVisibleNode(buttonDeclareIndependence, isVisible);
    }

    private void setVisibleNode(final Node node, final boolean isVisible) {
        Platform.runLater(() -> {
            if (unitCommands.contains(node)) {
                node.setVisible(isVisible);
                node.setManaged(isVisible);
                return;
            }
            if (isContaining(node)) {
                if (!isVisible) {
                    remove(node);
                }
            } else {
                if (isVisible) {
                    getButtonPanel().getChildren().add(0, node);
                }
            }
        });
    }

    /**
     * Run the action's own control, so its visibility and availability guards
     * stay the only conditions.
     *
     * @param action action with its own control
     * @return <code>true</code> when the control ran
     */
    public boolean fireShortcut(final ShortcutAction action) {
        for (final Button button : shortcutButtons.getOrDefault(action,
                List.of())) {
            // Unit commands live in the unit menu, which may be closed.
            if (unitCommands.contains(button)) {
                if (button.isVisible() && !button.isDisabled()) {
                    button.fire();
                    return true;
                }
            } else if (ShortcutButtons.fire(button)) {
                return true;
            }
        }
        return false;
    }

    private String text(final Buttons key) {
        final ShortcutAction action = HINTS.get(key);
        final String text = currentI18n.get(key);
        return action == null ? text : shortcuts.withHint(text, action);
    }

    /**
     * @return the buttonNextTurn
     */
    public Button getButtonNextTurn() {
        return buttonNextTurn;
    }

}
