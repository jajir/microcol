package org.akropia.gui.screen.game.gamepanel;

import org.akropia.gui.util.Listener;
import org.akropia.model.event.UnitAttackedEvent;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.Subscribe;
import com.google.inject.Inject;

/**
 * Listen when some unit attack another one. When this occurs than it schedule
 * attack animation.
 */
@Listener
public final class UnitAttackedEventListener {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    private final GamePanelPainter gamePanelView;

    private final com.google.common.eventbus.EventBus eventBus;
    private final org.akropia.i18n.I18n i18n;
    private final org.akropia.gui.dialog.DialogNavalOutcome navalDialog;

    @Inject
    public UnitAttackedEventListener(final GamePanelPainter gamePanelView,
            final com.google.common.eventbus.EventBus eventBus,
            final org.akropia.i18n.I18n i18n,
            final org.akropia.gui.dialog.DialogNavalOutcome navalDialog,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        this.unitLabels = unitLabels;
        this.navalDialog = navalDialog;
        this.eventBus = eventBus;
        this.i18n = i18n;
        this.gamePanelView = Preconditions.checkNotNull(gamePanelView);
    }

    @Subscribe
    private void onUnitAttacked(final UnitAttackedEvent event) {
        final String lossMessage = outcomeMessage(event);
        final String promotionMessage = event.getPromotion().map(promotion -> {
            final org.akropia.model.Unit winner = promotion.getUnitId() == event
                    .getAttacker().getId() ? event.getAttacker()
                            : event.getDefender();
            final String status = promotion.isVeteran()
                    ? i18n.get(
                            org.akropia.gui.dialog.Dialog.fight_veteranStatus)
                    : i18n.get(org.akropia.gui.UnitTypes
                            .getUnitName(promotion.getToType()));
            return i18n.get(org.akropia.gui.dialog.Dialog.fight_promoted,
                    winner.getOwner().getDisplayName(),
                    unitLabels.getUnitName(winner), status);
        }).orElse(null);
        final String message = lossMessage == null ? promotionMessage
                : promotionMessage == null ? lossMessage
                        : lossMessage + "\n" + promotionMessage;
        gamePanelView.addFightAnimation(
                event.getOriginalAttackerLocation()
                        .orElseGet(() -> event.getAttacker().getLocation()),
                event.getOriginalDefenderLocation().orElseGet(
                        () -> event.getDefender().getLocation()),
                () -> {
                    if (event.getNavalOutcome().isPresent() && (event
                            .getAttacker().getOwner().isHuman()
                            || event.getDefender().getOwner().isHuman())) {
                        javafx.application.Platform.runLater(() -> {
                            if (event.getModel().isGameRunning()) {
                                navalDialog.showOutcome(event);
                            }
                        });
                    }
                    if (message != null) {
                        javafx.application.Platform.runLater(() -> eventBus
                                .post(new org.akropia.gui.screen.game.components.StatusBarMessageEvent(
                                        message,
                                        org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source.GAME)));
                    }
                });
    }

    private String outcomeMessage(final UnitAttackedEvent event) {
        final java.util.Optional<org.akropia.model.ColonyBattleOutcome> colony = event
                .getColonyOutcome();
        if (colony.isEmpty()) {
            return equipmentMessage(event);
        }
        final org.akropia.model.ColonyBattleOutcome outcome = colony.get();
        if (outcome
                .getResult() == org.akropia.model.ColonyBattleOutcome.Result.COLONY_CAPTURED) {
            // Not an equipment loss: the colony and all its workers changed
            // hands.
            return i18n.get(org.akropia.gui.dialog.Dialog.fight_colonyCaptured,
                    event.getAttacker().getOwner().getDisplayName(),
                    outcome.getColony().getName());
        }
        if (outcome
                .getResult() == org.akropia.model.ColonyBattleOutcome.Result.WORKER_CAPTURED) {
            // One worker changed hands; the colony and its other jobs stay.
            return unitLabels.getUnitName(event.getDefeated()) + ": "
                    + i18n.get(
                            org.akropia.gui.dialog.Dialog.fight_workerCaptured,
                            event.getAttacker().getOwner().getDisplayName(),
                            outcome.getColony().getName());
        }
        final String equipment = equipmentMessage(event);
        if (!outcome.isMilitiaExited()) {
            return equipment;
        }
        final String exit = unitLabels.getUnitName(event.getDefender()) + ": "
                + i18n.get(org.akropia.gui.dialog.Dialog.fight_revereExit,
                        event.getDefender().getOwner().getDisplayName());
        return equipment == null ? exit : equipment + "\n" + exit;
    }

    private String equipmentMessage(final UnitAttackedEvent event) {
        // A defeated brave of any role is destroyed with its equipment.
        if (event
                .getDefeated() instanceof org.akropia.model.unit.UnitNativeBrave) {
            return i18n.get(org.akropia.gui.dialog.Dialog.fight_nativeDestroyed,
                    event.getDefeated().getOwner().getDisplayName());
        }
        // An unarmed colonist beaten by natives dies; it is not captured.
        if (event.wasDestroyed() && event
                .getDefeated() instanceof org.akropia.model.unit.UnitFreeColonist
                && !((org.akropia.model.unit.UnitFreeColonist) event
                        .getDefeated()).isHoldingWeapons()
                && (event
                        .getAttacker() instanceof org.akropia.model.unit.UnitNativeBrave
                        || event.getDefender() instanceof org.akropia.model.unit.UnitNativeBrave)) {
            return unitLabels.getUnitName(event.getDefeated()) + ": "
                    + i18n.get(
                            org.akropia.gui.dialog.Dialog.fight_settlerKilled,
                            event.getDefeated().getOwner().getDisplayName());
        }
        if (event
                .getDefeated() instanceof org.akropia.model.unit.UnitArtillery) {
            return i18n.get(event.wasDestroyed()
                    ? org.akropia.gui.dialog.Dialog.fight_artilleryDestroyed
                    : org.akropia.gui.dialog.Dialog.fight_artilleryDamaged,
                    event.getDefeated().getOwner().getDisplayName());
        }
        if (event.wasDestroyed() && event
                .getDefeated() instanceof org.akropia.model.unit.UnitFreeColonist) {
            // A defeated Continental or royal soldier leaves nothing behind.
            return unitLabels.getUnitName(event.getDefeated()) + ": "
                    + i18n.get(
                            org.akropia.gui.dialog.Dialog.fight_roleDestroyed,
                            event.getDefeated().getOwner().getDisplayName());
        }
        if (!event.wasDestroyed() && event
                .getDefeated() instanceof org.akropia.model.unit.UnitFreeColonist) {
            final org.akropia.model.unit.UnitFreeColonist defeated = (org.akropia.model.unit.UnitFreeColonist) event
                    .getDefeated();
            return unitLabels.getUnitName(defeated) + ": "
                    + i18n.get(defeated.isHoldingWeapons()
                            ? org.akropia.gui.dialog.Dialog.fight_lostHorses
                            : org.akropia.gui.dialog.Dialog.fight_lostWeapons,
                            defeated.getOwner().getDisplayName());
        }
        return null;
    }
}
