package org.akropia.gui.screen.game.components;

import java.util.Objects;
import java.util.function.Consumer;

import org.akropia.gui.event.ShowHelpEvent;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.preferences.ContextualHelpMode;
import org.akropia.gui.preferences.GamePreferences;
import org.akropia.gui.screen.GameFeatureVisibility;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.util.Listener;
import org.akropia.i18n.I18n;
import org.akropia.model.ColonyBuildingItemConstruction;
import org.akropia.model.Model;
import org.akropia.model.event.ColonyProjectCompletedEvent;
import org.akropia.model.event.ColonyWasFoundEvent;
import org.akropia.model.event.TurnStartedEvent;
import org.akropia.model.event.TurnFinishedEvent;
import org.akropia.model.event.UnitMoveFinishedEvent;
import org.akropia.model.event.UnitMovedToLocationEvent;
import org.akropia.model.game.GameModel;

import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.Subscribe;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;

import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * An inline part of the scrollable map details. Never takes focus on arrival.
 */
@Listener
@Singleton
public final class AdviceCard {
    private final GameModelController controller;
    private final GameFeatureVisibility visibility;
    private final GamePreferences preferences;
    private final I18n i18n;
    private final EventBus events;
    private final Button toggle = ActionButtons.button(ButtonIcon.HELP);
    private final Button dismiss = ActionButtons.button(ButtonIcon.CANCEL);
    private final Button more = ActionButtons.button(ButtonIcon.NEXT);
    private final Label friend = new Label();
    private final Label body = new Label();
    private final VBox details = new VBox(6, friend, body, more);
    private final VBox card = new VBox(4);
    private ContextualHelpMode mode = ContextualHelpMode.OFF;
    private MapAdvice current;
    private GameModel game;
    private boolean refreshPending;
    private final GuidePresenter guide;

    @Inject
    AdviceCard(GameModelController controller, GameFeatureVisibility visibility,
            GamePreferences preferences, I18n i18n, EventBus events,
            GuidePresenter guide, @Named("GamePanel") StatusBar status) {
        this.controller = controller;
        this.guide = guide;
        this.visibility = visibility;
        this.preferences = preferences;
        this.i18n = i18n;
        this.events = events;
        card.setId("mapAdvice");
        toggle.setId("adviceToggle");
        dismiss.setId("adviceDismiss");
        more.setId("adviceMore");
        friend.setId("adviceFriend");
        body.setId("adviceBody");
        final HBox row = new HBox(4, toggle, dismiss);
        row.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(toggle, Priority.ALWAYS);
        toggle.setMaxWidth(Double.MAX_VALUE);
        dismiss.setMinWidth(Region.USE_PREF_SIZE);
        for (Label label : new Label[] { friend, body }) {
            label.setWrapText(true);
            label.setMinHeight(Region.USE_PREF_SIZE);
            label.setMinWidth(0);
        }
        toggle.setMinWidth(0);
        toggle.setWrapText(true);
        card.setMinWidth(0);
        card.getChildren().addAll(row, details);
        for (VBox box : new VBox[] { card, details }) {
            box.managedProperty().bind(box.visibleProperty());
            box.setVisible(false);
        }
        toggle.setOnAction(event -> expand(!details.isVisible()));
        dismiss.setOnAction(event -> {
            if (current != null && game == controller.getGameModel()) {
                current.kind().dismiss(game);
                show(null);
            }
        });
        more.setOnAction(event -> open());
        status.bindHint(toggle, this::toggleHint);
        status.bindHint(dismiss, () -> i18n.get(AdviceText.dismiss));
        status.bindHint(more, this::linkHint);
    }

    Region content() {
        return card;
    }

    public void onMapShown() {
        mode = preferences.getContextualHelpMode();
        refresh();
    }

    private String toggleHint() {
        return i18n.get(
                details.isVisible() ? AdviceText.collapse : AdviceText.expand);
    }

    private String linkHint() {
        if (current == null) {
            return "";
        }
        return current.kind() == MapAdvice.Kind.DISCOVERY
                ? i18n.get(AdviceText.choose)
                : i18n.get(AdviceText.read,
                        current.kind().topic.getTitle(i18n));
    }

    private void expand(boolean open) {
        details.setVisible(open);
        toggle.setAccessibleHelp(toggleHint());
    }

    private void open() {
        if (current == null || game != controller.getGameModel()
                || !controller.isHumanTurnReady()
                || !current.kind().topic.isVisible(visibility)) {
            return;
        }
        if (current.kind() == MapAdvice.Kind.DISCOVERY) {
            events.post(new ShowScreenEvent(Screen.CONGRESS));
        } else {
            events.post(new ShowHelpEvent(current.kind().topic));
        }
    }

    private void show(MapAdvice advice) {
        boolean same = game == controller.getGameModel()
                && Objects.equals(current, advice);
        game = controller.getGameModel();
        current = advice;
        card.setVisible(current != null);
        expand(same && details.isVisible());
        if (current != null) {
            toggle.setText(i18n.get(current.kind().title));
            dismiss.setAccessibleText(i18n.get(AdviceText.dismiss));
            friend.setText(i18n.get(AdviceText.friend));
            body.setText(i18n.get(
                    mode == ContextualHelpMode.GUIDE ? current.instruction()
                            : current.kind().body,
                    current.place()));
            more.setText(i18n.get(current.kind() == MapAdvice.Kind.DISCOVERY
                    ? AdviceText.knowledge
                    : AdviceText.more));
            more.setAccessibleHelp(linkHint());
        }
    }

    private void refresh() {
        if (mode == ContextualHelpMode.GUIDE && controller.isHumanTurnReady()) {
            guide.onMapReady(card);
        }
        if (controller.isHumanTurnReady()) {
            show(MapAdvice
                    .select(controller.getGameModel(),
                            controller.getHumanPlayer(),
                            topic -> topic.isVisible(visibility), mode)
                    .orElse(null));
        } else {
            show(null);
        }
    }

    // Events can come from the turn worker. Apply milestones in order and
    // evaluate once on the FX thread after feature visibility has settled.
    private void update(Model source, Consumer<GameModel> milestone) {
        Platform.runLater(() -> {
            GameModel active = controller.getGameModel();
            if (active == null || active.getModel() != source) {
                return;
            }
            milestone.accept(active);
            if (!refreshPending) {
                refreshPending = true;
                Platform.runLater(() -> {
                    refreshPending = false;
                    if (card.getScene() != null) {
                        refresh();
                    }
                });
            }
        });
    }

    @Subscribe
    private void turn(TurnStartedEvent event) {
        if (event.getPlayer().isHuman()) {
            update(event.getModel(), game -> {
                if (event.isFreshStart()) {
                    MapAdvice.nextTurn(game);
                }
            });
        }
    }

    @Subscribe
    private void finished(TurnFinishedEvent event) {
        if (event.getPlayer().isHuman()) {
            update(event.getModel(), MapAdvice::turnEnded);
        }
    }

    @Subscribe
    private void founded(ColonyWasFoundEvent event) {
        update(event.getModel(), active -> {
            if (controller.getHumanPlayer().getColonies().size() == 1) {
                MapAdvice.founded(active);
            }
        });
    }

    @Subscribe
    private void completed(ColonyProjectCompletedEvent event) {
        if (event.getItem() instanceof ColonyBuildingItemConstruction) {
            update(event.getModel(), MapAdvice::built);
        }
    }

    @Subscribe
    private void landed(UnitMovedToLocationEvent event) {
        if (event.getUnit().getOwner().isHuman()) {
            update(event.getModel(), game -> {
            });
        }
    }

    @Subscribe
    private void moved(UnitMoveFinishedEvent event) {
        if (event.getUnit().getOwner().isHuman()) {
            update(event.getModel(), game -> {
            });
        }
    }
}
