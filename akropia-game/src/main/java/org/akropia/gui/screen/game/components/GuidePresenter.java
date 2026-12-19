package org.akropia.gui.screen.game.components;

import org.akropia.gui.event.ShowHelpEvent;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.preferences.ContextualHelpMode;
import org.akropia.gui.preferences.GamePreferences;
import org.akropia.gui.screen.GameFeatureVisibility;
import org.akropia.gui.screen.game.gamepanel.GamePanelController;
import org.akropia.gui.screen.game.gamepanel.ModeController;
import org.akropia.model.game.GameModel;

import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Provider;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.stage.Window;
import javafx.util.Duration;

/**
 * Wait for the map to settle, then choose from live advice. Never queue a
 * dialogue about the previous position or interrupt another window.
 */
final class GuidePresenter {
    private final GameModelController controller;
    private final GamePreferences preferences;
    private final GameFeatureVisibility visibility;
    private final ModeController mode;
    private final GamePanelController panel;
    private final EventBus events;
    private final Provider<DialogGuide> dialogs;
    private final PauseTransition pause = new PauseTransition(
            Duration.millis(350));
    private boolean speaking;

    @Inject
    GuidePresenter(GameModelController controller, GamePreferences preferences,
            GameFeatureVisibility visibility, ModeController mode,
            GamePanelController panel, EventBus events,
            Provider<DialogGuide> dialogs) {
        this.controller = controller;
        this.preferences = preferences;
        this.visibility = visibility;
        this.mode = mode;
        this.panel = panel;
        this.events = events;
        this.dialogs = dialogs;
    }

    void onMapReady(Node card) {
        if (speaking) {
            return;
        }
        GameModel game = controller.getGameModel();
        pause.setOnFinished(
                event -> Platform.runLater(() -> present(card, game)));
        pause.playFromStart();
    }

    private void present(Node card, GameModel game) {
        if (card.getScene() == null || speaking
                || game != controller.getGameModel() || panel.isUnitMoving()
                || !controller.isHumanTurnReady() || mode.isMoveMode()
                || preferences
                        .getContextualHelpMode() != ContextualHelpMode.GUIDE) {
            return;
        }
        Window owner = card.getScene().getWindow();
        if (owner == null || !owner.isShowing() || Window.getWindows().stream()
                .anyMatch(window -> window != owner && window.isShowing())) {
            return;
        }
        MapAdvice
                .guide(game, controller.getHumanPlayer(),
                        topic -> topic.isVisible(visibility))
                .ifPresent(advice -> speak(game, advice));
    }

    private void speak(GameModel game, MapAdvice advice) {
        speaking = true;
        try {
            GuideMilestone.heard(game, advice.kind());
            if (dialogs.get().present(advice)
                    && game == controller.getGameModel()
                    && controller.isHumanTurnReady()
                    && advice.kind().topic.isVisible(visibility)) {
                events.post(new ShowHelpEvent(advice.kind().topic));
            }
        } finally {
            speaking = false;
        }
    }
}
