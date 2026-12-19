package org.akropia.gui.screen.colony;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.Supplier;

import org.akropia.gui.screen.GameFeatureVisibility;
import org.akropia.gui.screen.GameFeatureVisibility.Feature;
import org.akropia.gui.shortcut.KeyboardShortcuts;
import org.akropia.gui.shortcut.ShortcutAction;
import org.akropia.gui.shortcut.ShortcutButtons;
import org.akropia.gui.Loc;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.model.unit.UnitTreasure;

import org.akropia.gui.buttonpanel.AbstractButtonsPanel;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.i18n.I18n;

import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;

@Singleton
public class ColonyButtonsPanel extends AbstractButtonsPanel {

    public static final String CLOSE_BUTTON_ID = "closeButtonId";

    private final Button buttonClose;
    private Button hintedButton;
    private final Button treasure = ActionButtons.button(ButtonIcon.GOLD);
    private final Button exports = ActionButtons.button(ButtonIcon.EXPORT);
    private final Button education = ActionButtons.button(ButtonIcon.EDUCATION);
    private final Button tradeRoute = ActionButtons.button(ButtonIcon.TRADE);
    private final Button tradeRouteCargo = ActionButtons
            .button(ButtonIcon.CARGO);
    private final I18n i18n;
    private final GameModelController game;
    private org.akropia.model.Colony colony;
    private KeyboardShortcuts shortcuts;
    private final Map<Button, ShortcutAction> hintActions = new java.util.HashMap<>();

    @Inject
    ColonyButtonsPanel(final ImageProvider imageProvider,
            final EventBus eventBus, final I18n i18n,
            final GameModelController game, final DialogCustomHouse customHouse,
            final DialogEducation school, final DialogTradeRoute routes,
            final DialogTradeRouteCargo routeCargo,
            final org.akropia.gui.dialog.TreasureDialog treasureDialog,
            final GameFeatureVisibility visibility,
            final KeyboardShortcuts shortcuts) {
        super(imageProvider, eventBus, Source.COLONY, i18n);

        this.i18n = i18n;
        treasure.setId("treasureOpen");
        treasure.setOnAction(event -> treasureDialog.showFor(colony));
        this.game = game;
        getButtonPanel().setId("colonyButtons");
        education.setId("educationOpen");
        education.setOnAction(event -> school.showFor(colony));
        education.setDisable(true);
        exports.setId("customHouseOpen");
        exports.setOnAction(event -> customHouse.showFor(colony));
        exports.setDisable(true);
        visibility.bind(tradeRoute, Feature.TRADE_ROUTES);
        visibility.bind(tradeRouteCargo, Feature.TRADE_ROUTES);
        tradeRoute.setId("tradeRouteOpen");
        tradeRoute.setOnAction(event -> routes.showFor(colony));
        tradeRoute.setDisable(true);
        tradeRouteCargo.setId("tradeRouteCargoOpen");
        tradeRouteCargo.setOnAction(event -> routeCargo.showFor(colony));
        tradeRouteCargo.setDisable(true);
        buttonClose = makeButton(ButtonIcon.BACK, Loc.backToGame);
        buttonClose.setId(CLOSE_BUTTON_ID);
        buttonClose.setOnAction(
                evnt -> eventBus.post(new ShowScreenEvent(Screen.GAME)));

        getButtonPanel().getChildren().addAll(treasure, buttonClose);
        exports.accessibleTextProperty().bind(exports.textProperty());
        exports.managedProperty().bind(exports.visibleProperty());
        treasure.managedProperty().bind(treasure.visibleProperty());
        getButtonPanel().getChildren().stream().map(Button.class::cast)
                .forEach(button -> button.accessibleTextProperty()
                        .bind(button.textProperty()));
        final Map<ShortcutAction, Supplier<? extends Button>> commands = new EnumMap<>(
                ShortcutAction.class);
        // The queue button is recreated with each repaint of the colony.
        commands.put(ShortcutAction.COLONY_CONSTRUCTION,
                () -> buttonClose.getScene() == null ? null
                        : (Button) buttonClose.getScene()
                                .lookup("#colony-section-construction"));
        commands.put(ShortcutAction.COLONY_CUSTOM_HOUSE, () -> exports);
        commands.put(ShortcutAction.COLONY_TREASURE, () -> treasure);
        ShortcutButtons.install(buttonClose, shortcuts, commands);
        this.shortcuts = shortcuts;
        // Keep the existing dialogs reachable after removing their toolbar
        // buttons.
        final boolean[] dialogShortcutsInstalled = { false };
        buttonClose.sceneProperty().addListener((property, before, scene) -> {
            if (scene == null || dialogShortcutsInstalled[0])
                return;
            dialogShortcutsInstalled[0] = true;
            scene.addEventHandler(javafx.scene.input.KeyEvent.KEY_PRESSED,
                    event -> {
                        if (event.isConsumed()
                                || buttonClose.getScene() != scene
                                || org.akropia.gui.shortcut.ShortcutInput
                                        .isOwnedByText(scene.getFocusOwner(),
                                                event))
                            return;
                        for (javafx.scene.Node node = buttonClose; node != null; node = node
                                .getParent()) {
                            if (!node.isVisible())
                                return;
                        }
                        if (shortcuts.matches(ShortcutAction.COLONY_EDUCATION,
                                event) && !education.isDisabled()) {
                            education.fire();
                            event.consume();
                        } else if (shortcuts.matches(
                                ShortcutAction.COLONY_TRADE_ROUTE, event)
                                && tradeRoute.isVisible()
                                && !tradeRoute.isDisabled()) {
                            tradeRoute.fire();
                            event.consume();
                        } else if (shortcuts.matches(
                                ShortcutAction.COLONY_ROUTE_CARGO, event)
                                && tradeRouteCargo.isVisible()
                                && !tradeRouteCargo.isDisabled()) {
                            tradeRouteCargo.fire();
                            event.consume();
                        }
                    });
        });
        hintActions.put(education, ShortcutAction.COLONY_EDUCATION);
        hintActions.put(exports, ShortcutAction.COLONY_CUSTOM_HOUSE);
        hintActions.put(tradeRoute, ShortcutAction.COLONY_TRADE_ROUTE);
        hintActions.put(tradeRouteCargo, ShortcutAction.COLONY_ROUTE_CARGO);
        hintActions.put(treasure, ShortcutAction.COLONY_TREASURE);
        exports.setOnMouseEntered(event -> eventBus
                .post(new StatusBarMessageEvent(hint(exports), Source.COLONY)));
        exports.setOnMouseExited(event -> eventBus
                .post(new StatusBarMessageEvent(Source.COLONY)));
        // Disabled buttons do not receive mouse events; their parent does.
        getButtonPanel().addEventFilter(MouseEvent.MOUSE_MOVED, event -> {
            final Button hovered = getButtonPanel().getChildren().stream()
                    .filter(Button.class::isInstance).map(Button.class::cast)
                    .filter(Button::isVisible)
                    .filter(button -> button.contains(button.sceneToLocal(
                            event.getSceneX(), event.getSceneY())))
                    .findFirst().orElse(null);
            if (hovered != hintedButton) {
                hintedButton = hovered;
                eventBus.post(new StatusBarMessageEvent(
                        hovered == null ? "" : hint(hovered), Source.COLONY));
            }
        });
        getButtonPanel().addEventHandler(MouseEvent.MOUSE_EXITED, event -> {
            hintedButton = null;
            eventBus.post(new StatusBarMessageEvent(Source.COLONY));
        });
    }

    /**
     * The hovered button's explanation followed by its current shortcut.
     */
    private String hint(final Button button) {
        final ShortcutAction action = hintActions.get(button);
        final String help = button.getAccessibleHelp() == null
                || button.getAccessibleHelp().isEmpty() ? button.getText()
                        : button.getAccessibleHelp();
        return action == null ? help : shortcuts.withHint(help, action);
    }

    void setColony(org.akropia.model.Colony colony) {
        this.colony = colony;
        treasure.setText(i18n.get(ColonyMsg.treasureAction));
        treasure.setAccessibleHelp(i18n.get(ColonyMsg.treasureHelp));
        treasure.setDisable(colony.getOwner() != game.getHumanPlayer());
        treasure.setVisible(game.getHumanPlayer().getAllUnits().stream()
                .anyMatch(unit -> unit instanceof UnitTreasure
                        && unit.isAtPlaceLocation()
                        && colony.getLocation().equals(unit.getLocation())));
        education.setText(i18n.get(EducationText.open));
        education.setAccessibleHelp(i18n.get(ColonyMsg.educationHelp));
        education.setDisable(false);
        tradeRoute.setText(i18n.get(TradeRouteText.open));
        tradeRoute.setAccessibleHelp(i18n.get(ColonyMsg.tradeRouteHelp));
        tradeRoute.setDisable(!game.isGameModelReady()
                || colony.getOwner() != game.getHumanPlayer());
        tradeRouteCargo.setText(i18n.get(TradeRouteText.cargoOpen));
        tradeRouteCargo.setAccessibleHelp(i18n.get(ColonyMsg.routeCargoHelp));
        tradeRouteCargo.setDisable(tradeRoute.isDisabled());
        exports.setText(i18n.get(ColonyMsg.exportsAction));
        exports.setDisable(!colony.isContainsConstructionByType(
                org.akropia.model.ConstructionType.CUSTOM_HOUSE));
        exports.setVisible(!exports.isDisabled());
        exports.setAccessibleHelp(
                i18n.get(exports.isDisabled() ? CustomHouseText.unavailable
                        : CustomHouseText.rule));
        buttonClose.setText(i18n.get(Loc.backToGame));
        buttonClose.setAccessibleHelp(i18n.get(ColonyMsg.backHelp));
    }

    /**
     * @return the buttonExit
     */
    public Button getButtonClose() {
        return buttonClose;
    }

    Button getExportsButton() {
        return exports;
    }

}
