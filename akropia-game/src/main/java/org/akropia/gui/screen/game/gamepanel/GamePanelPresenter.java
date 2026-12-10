package org.akropia.gui.screen.game.gamepanel;

import javafx.application.Platform;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.akropia.gui.dialog.ChoosePassengerDialog;

import org.akropia.gui.Loc;
import org.akropia.gui.screen.game.components.StatusBarMessageService;
import org.akropia.gui.dialog.DialogColonyWasCaptured;
import org.akropia.gui.dialog.DialogMessage;
import org.akropia.gui.dialog.DialogUnitCantMoveHere;
import org.akropia.gui.screen.foreigncolony.DialogForeignColonyTrade;
import org.akropia.gui.screen.nativesettlements.DialogNativeAttack;
import org.akropia.gui.screen.nativesettlements.DialogNativeMission;
import org.akropia.gui.event.CenterViewEvent;
import org.akropia.gui.buttonpanel.Buttons;
import org.akropia.gui.event.EndMoveEvent;
import org.akropia.gui.event.RefreshRightPanelEvent;
import org.akropia.gui.event.StartGoToEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.event.StartMoveEvent;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.preferences.GamePreferences;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.util.Listener;
import org.akropia.gui.util.UnitUtil;
import org.akropia.gui.util.ViewUtil;
import org.akropia.i18n.I18n;
import org.akropia.model.AttackOrder;
import org.akropia.model.CargoSlot;
import org.akropia.model.Colony;
import org.akropia.model.ForeignColonyTradeProblem;
import org.akropia.model.Model;
import org.akropia.model.Location;
import org.akropia.model.NativeConquestQuote;
import org.akropia.model.NativeConquestResult;
import org.akropia.model.NativeMissionView;
import org.akropia.model.NativeSettlement;
import org.akropia.model.Unit;
import org.akropia.model.event.ColonyWasCapturedEvent;
import org.akropia.model.event.GameStartedEvent;
import org.akropia.model.unit.UnitWithCargo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.Subscribe;
import com.google.inject.Inject;
import com.google.inject.name.Named;

@Listener
public final class GamePanelPresenter {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    private final Logger logger = LoggerFactory
            .getLogger(GamePanelPresenter.class);

    private final GamePreferences gamePreferences;

    private final GameModelController gameModelController;

    private final GamePanelPainter gamePanelView;

    private final SelectedTileManager selectedTileManager;

    private final SelectedUnitManager selectedUnitManager;

    private final ViewUtil viewUtil;

    private final EventBus eventBus;

    private final I18n i18n;

    private final DialogColonyWasCaptured dialogColonyWasCaptured;

    private final ModeController modeController;

    private final VisibleAreaService visibleArea;

    private final UnitUtil unitUtil;

    private final MoveModeController moveModeController;
    /** Whether the next normal map click chooses a go-to destination. */
    private boolean goToPicking;

    private final ChoosePassengerDialog choosePassenger;

    private final OneTurnMoveHighlighter oneTurnMoveHighlighter;

    @Inject
    public GamePanelPresenter(final GamePanelPainter gamePanelPainter,
            final DialogColonyWasCaptured dialogColonyWasCaptured,
            final GameModelController gameModelController,
            final GamePreferences gamePreferences,
            final SelectedTileManager selectedTileManager,
            final ViewUtil viewUtil, final EventBus eventBus,
            final ModeController modeController,
            final SelectedUnitManager selectedUnitManager, final I18n i18n,
            final @Named("game") VisibleAreaService visibleArea,
            final OneTurnMoveHighlighter oneTurnMoveHighlighter,
            final UnitUtil unitUtil,
            final MoveModeController moveModeController,
            final ChoosePassengerDialog choosePassenger,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        this.unitLabels = unitLabels;
        this.gameModelController = Preconditions
                .checkNotNull(gameModelController);
        this.gamePreferences = gamePreferences;
        this.choosePassenger = Preconditions.checkNotNull(choosePassenger);
        this.gamePanelView = Preconditions.checkNotNull(gamePanelPainter);
        this.dialogColonyWasCaptured = Preconditions
                .checkNotNull(dialogColonyWasCaptured);
        this.selectedTileManager = Preconditions
                .checkNotNull(selectedTileManager);
        this.viewUtil = Preconditions.checkNotNull(viewUtil);
        this.eventBus = Preconditions.checkNotNull(eventBus);
        this.i18n = Preconditions.checkNotNull(i18n);
        this.modeController = Preconditions.checkNotNull(modeController);
        this.selectedUnitManager = Preconditions
                .checkNotNull(selectedUnitManager);
        this.visibleArea = Preconditions.checkNotNull(visibleArea);
        this.oneTurnMoveHighlighter = Preconditions
                .checkNotNull(oneTurnMoveHighlighter);
        this.unitUtil = Preconditions.checkNotNull(unitUtil);
        this.moveModeController = Preconditions
                .checkNotNull(moveModeController);
    }

    @Subscribe
    private void onStartMove(
            @SuppressWarnings("unused") final StartMoveEvent event) {
        if (gameModelController.isHumanTurnReady()) {
            goToPicking = false;
            swithToMoveMode();
        }
    }

    /**
     * The next map click chooses the go-to destination of the selected unit;
     * Escape leaves the unit unchanged.
     */
    @Subscribe
    private void onStartGoTo(
            @SuppressWarnings("unused") final StartGoToEvent event) {
        if (gameModelController.isHumanTurnReady()
                && selectedUnitManager.getSelectedUnit()
                        .map(gameModelController.getModel()::canStartGoTo)
                        .orElse(false)) {
            goToPicking = true;
            swithToMoveMode();
            if (modeController.isMoveMode()) {
                eventBus.post(new StatusBarMessageEvent(
                        i18n.get(Buttons.goToPickingHint),
                        StatusBarMessageEvent.Source.GAME));
            } else {
                goToPicking = false;
            }
        }
    }

    @Subscribe
    private void onColonyWasCaptured(final ColonyWasCapturedEvent event) {
        Platform.runLater(() -> {
            if (gameModelController.isGameModelReady()
                    && gameModelController.getModel() == event.getModel()) {
                dialogColonyWasCaptured.showAndWait(event);
            }
        });
    }

    @Subscribe
    private void onGameStarted(final GameStartedEvent event) {
        visibleArea.setMapSize(event.getModel().getMap().getMapSize());
    }

    @Subscribe
    @SuppressWarnings("unused")
    private void onCenterView(final CenterViewEvent event) {
        logger.debug("Center view event");
        /**
         * Here could be verification of race conditions like centering to
         * bottom right corner of map. Luckily it's done by JViewport.
         */
        visibleArea.setOnCanvasReady(str -> {
            if (selectedTileManager.getSelectedTile().isPresent()) {
                gamePanelView.planScrollingAnimationToLocation(
                        selectedTileManager.getSelectedTile().get());
            }
        });
    }

    void tryToOpenColonyDetail(final Location currentLocation) {
        Preconditions.checkNotNull(currentLocation);
        final Optional<Unit> fisherman = gameModelController.getModel()
                .getUnitsAt(currentLocation).stream()
                .filter(unit -> unit.getOwner() == gameModelController
                        .getHumanPlayer() && unit.isFishing())
                .findFirst();
        if (fisherman.isPresent()) {
            final Unit worker = fisherman.get();
            eventBus.post(new ShowScreenEvent(Screen.COLONY,
                    worker.getFishingColony().orElseThrow()));
            eventBus.post(
                    new org.akropia.gui.screen.colony.SelectColonyWorkerEvent(
                            worker));
            return;
        }
        final Optional<Colony> oColony = gameModelController.getHumanPlayer()
                .getColoniesAt(currentLocation);
        if (oColony.isPresent()) {
            // show colony details
            eventBus.post(new ShowScreenEvent(Screen.COLONY, oColony.get()));
        }
    }

    private void swithToMoveMode() {
        Preconditions.checkArgument(
                selectedTileManager.getSelectedTile().isPresent(),
                "to move mode could be switched just when some tile is selected.");
        final List<Unit> units = gameModelController.getHumanPlayer()
                .getUnitsAt(selectedTileManager.getSelectedTile().get());
        Preconditions.checkState(!units.isEmpty(),
                "There is no moveable unit or other entity to interact with.");
        final Unit unit = selectedUnitManager.getSelectedUnit().get();
        // Another unit in the stack cannot supply this unit's movement.
        if (!goToPicking && unit.getMovementThirds() == 0) {
            return;
        }
        if (gameModelController.getModel().getGoToDestination(unit)
                .isPresent()) {
            // An ordered unit is not moved by hand; cancel the order first.
            final Model model = gameModelController.getModel();
            eventBus.post(new StatusBarMessageEvent(i18n.get(
                    model.isGoToPaused(unit) ? Buttons.goToPausedExplanation
                            : Buttons.goToActiveExplanation,
                    model.getGoToDestinationName(unit).get()),
                    StatusBarMessageEvent.Source.GAME));
            return;
        }
        if (unit.getAction()
                .getType() == org.akropia.model.unit.UnitActionType.sentry) {
            eventBus.post(
                    new org.akropia.gui.screen.game.components.StatusBarMessageEvent(
                            i18n.get(
                                    org.akropia.gui.buttonpanel.Buttons.activateSentryExplanation),
                            org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source.GAME));
            return;
        }
        if (unit.getAction()
                .getType() == org.akropia.model.unit.UnitActionType.fortify) {
            eventBus.post(
                    new org.akropia.gui.screen.game.components.StatusBarMessageEvent(
                            i18n.get(gameModelController.getModel().isFortified(
                                    unit) ? org.akropia.gui.buttonpanel.Buttons.fortifiedExplanation
                                            : org.akropia.gui.buttonpanel.Buttons.fortifyingExplanation),
                            org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source.GAME));
            return;
        }
        if (unit.hasAssignedWork()) {
            eventBus.post(new StatusBarMessageEvent(
                    i18n.get(org.akropia.gui.Loc.cancelWorkBeforeMoving),
                    StatusBarMessageEvent.Source.GAME));
            return;
        }
        oneTurnMoveHighlighter.setLocations(unit.getAvailableLocations());
        logger.debug("Switching '" + unit + "' to go mode.");
        moveModeController.setMoveModeOn();
    }

    @Subscribe
    private void onSelectedUnitWasChanged(
            @SuppressWarnings("unused") final SelectedUnitWasChangedEvent event) {
        goToPicking = false;
        if (modeController.isMoveMode()) {
            moveModeController.setMoveModeOff();
        }
    }

    /**
     * When move mode is enabled than it cancel it.
     */
    public void quitFromMoveMode() {
        if (modeController.isMoveMode()) {
            final Unit movingUnit = selectedUnitManager.getSelectedUnit().get();
            disableMoveMode(movingUnit);
        }
    }

    /**
     * This is called when user ends action mode.
     *
     * @param moveToLocation required target location
     */
    public void switchToNormalMode(final Location moveToLocation) {
        Preconditions.checkArgument(modeController.isMoveMode(),
                "switch to move mode was called from move mode");
        final Location moveFromLocation = selectedTileManager.getSelectedTile()
                .get();
        logger.debug("Switching to normal mode, from " + moveFromLocation
                + " to " + moveToLocation);
        final Unit movingUnit = selectedUnitManager.getSelectedUnit().get();
        if (goToPicking) {
            // A click on the unit's own square chooses nothing: Escape or
            // another square still ends the pick without changing the unit.
            if (!moveFromLocation.equals(moveToLocation)) {
                issueGoTo(movingUnit, moveToLocation);
                disableMoveMode(movingUnit);
            }
            return;
        }

        if (moveFromLocation.equals(moveToLocation)) {
            disableMoveMode(movingUnit);
            // it's a click? is there a colony?
            return;
        }

        // Beside a foreign colony the trade choice opens instead of a move or
        // attack; war keeps the existing attack path and never trades (R-0167).
        final Optional<Colony> foreignColony = gameModelController.getModel()
                .getColonyAt(moveToLocation).filter(colony -> colony
                        .getOwner() != gameModelController.getHumanPlayer());
        if (foreignColony.isPresent() && isForeignTradeOffered(movingUnit,
                foreignColony.get(), moveToLocation)) {
            disableMoveMode(movingUnit);
            showForeignColonyTrade(movingUnit, foreignColony.get());
            return;
        }
        // Entering a known adjacent native settlement opens its chooser first,
        // so no move, embark or attack reaches the settlement square (R-0157).
        final Optional<NativeSettlement> settlement = gameModelController
                .getModel().getNativeSettlementKnownTo(
                        gameModelController.getHumanPlayer(), moveToLocation);
        if (settlement.isPresent() && movingUnit.isAtPlaceLocation()
                && movingUnit.getLocation().isNeighbor(moveToLocation)) {
            disableMoveMode(movingUnit);
            showNativeVisit(movingUnit, settlement.get());
            return;
        }

        if (movingUnit.isPossibleToEmbarkAt(moveToLocation)) {
            // embark
            final Optional<UnitWithCargo> oEmbartAtUnit = movingUnit
                    .getFirstUnitToEmbarkAt(moveToLocation);
            final Optional<CargoSlot> oCargoSlot = oEmbartAtUnit.get()
                    .getCargo().getEmptyCargoSlot();
            if (oCargoSlot.isPresent()) {
                gameModelController.embark(oCargoSlot.get(), movingUnit);
            }
            disableMoveMode(movingUnit);
            return;
        }

        if (unitUtil.isPossibleToDisembarkAt(movingUnit, moveToLocation)) {
            // try to disembark
            disableMoveMode(movingUnit);
            final List<Unit> passengers = ((UnitWithCargo) movingUnit)
                    .getCargo().getSlots().stream()
                    .flatMap(slot -> slot.getUnit().stream())
                    .filter(passenger -> passenger
                            .canUnitDisembarkAt(moveToLocation))
                    .collect(Collectors.toList());
            // A sole eligible passenger lands directly; several are chosen
            // with check boxes (R-0379).
            final List<Unit> landing = passengers.size() > 1
                    ? choosePassenger.choose(passengers, moveToLocation)
                    : passengers;
            if (!landing.isEmpty()) {
                gameModelController.disembark(landing, moveToLocation);
            }
            return;
        }

        final Optional<AttackOrder> attack = movingUnit
                .prepareAttack(moveToLocation, true);
        if (attack.isPresent()) {
            disableMoveMode(movingUnit);
            fight(attack.get());
            return;
        }
        final UnitMove unitMove = new UnitMove(movingUnit, moveToLocation);
        if (!unitMove.isOneTurnMove()) {
            new DialogUnitCantMoveHere(viewUtil, i18n);
        } else if (unitMove.isOneTurnMove()) {
            // user will move
            if (!unitMove.getPath().isEmpty()) {
                gameModelController.performMove(movingUnit, unitMove.getPath());
            }
        } else if (movingUnit.isPossibleToGoToPort(moveToLocation)) {
            if (movingUnit.getPath(moveToLocation).isPresent()) {
                final List<Location> path = movingUnit.getPath(moveToLocation)
                        .get();
                if (!path.isEmpty()) {
                    gameModelController.performMove(movingUnit, path);
                }
                selectedTileManager.setSelectedTile(moveToLocation,
                        ScrollToFocusedTile.smoothScroll);
            } else {
                /*
                 * This is case when user try to move to place where it's not
                 * possible. Form example ship can't move at ground.
                 */
                return;
            }
        } else {
            logger.error("It's not possible to determine correct operation");
            disableMoveMode(movingUnit);
            new DialogUnitCantMoveHere(viewUtil, i18n);
        }
        disableMoveMode(movingUnit);
    }

    /**
     * Whether the adjacent foreign colony offers its trade choice (R-0167).
     * Open trade is always offered. A refusal the player can fix, such as the
     * missing founder or empty holds, is explained in the same window, but
     * never hides an attack the unit could make. Refused access and war keep
     * the existing movement and attack path.
     */
    private boolean isForeignTradeOffered(final Unit unit, final Colony colony,
            final Location target) {
        final ForeignColonyTradeProblem access = gameModelController.getModel()
                .getForeignColonyTradeAccess(unit, colony);
        if (access == ForeignColonyTradeProblem.NONE) {
            return true;
        }
        final boolean explainable = access == ForeignColonyTradeProblem.FOUNDER_ABSENT
                || access == ForeignColonyTradeProblem.EMPTY_CARGO
                || access == ForeignColonyTradeProblem.DAMAGED_CARRIER;
        return explainable && unit.prepareAttack(target, true).isEmpty();
    }

    /**
     * Show the trade window and refresh the right panel after a completed
     * trade, because the carrier's cargo changed without any movement.
     */
    private void showForeignColonyTrade(final Unit carrier,
            final Colony colony) {
        final DialogForeignColonyTrade dialog = new DialogForeignColonyTrade(
                viewUtil, i18n, gameModelController, carrier, colony);
        dialog.showAndWait();
        if (dialog.isTraded()) {
            eventBus.post(new RefreshRightPanelEvent());
        }
    }

    /**
     * Open the chooser of a visitor beside a known native settlement (R-0157),
     * with its land contact and market admission (R-0159). An introduction or
     * market entry chosen in the chooser runs only after that window has closed
     * and its button handler has returned; a new chooser then shows the new
     * state. No chooser is opened from inside another chooser's handler.
     */
    private void showNativeVisit(final Unit visitor,
            final NativeSettlement settlement) {
        final Optional<NativeMissionView> mission = gameModelController
                .getModel().getNativeMissionPreview(visitor, settlement);
        if (mission.isPresent()) {
            confirmNativeMission(visitor, settlement, mission.get());
        } else if (gameModelController.getModel()
                .getNativeConquestQuote(visitor, settlement).isPresent()) {
            confirmNativeAttack(visitor, settlement);
        } else {
            final DialogMessage dialog = new DialogMessage(viewUtil, i18n);
            dialog.setText(i18n.get(Loc.nativeVisitTitle),
                    i18n.get(Loc.nativeVisitUnavailable));
            dialog.showAndWait();
        }
    }

    /**
     * Ask for an explicit confirmation of the mission after the chooser has
     * closed (R-0164). Only a confirmed mission reaches the model, which
     * re-checks the terms; a closed or cancelled confirmation changes nothing.
     * An established mission takes the missionary off the map, so it leaves the
     * selection.
     *
     * @return whether the player backed out of the confirmation, so the next
     *         chooser returns to the same offer
     */
    private boolean confirmNativeMission(final Unit visitor,
            final NativeSettlement settlement, final NativeMissionView shown) {
        if (shown == null) {
            return false;
        }
        final DialogNativeMission confirmation = new DialogNativeMission(
                viewUtil, i18n, shown);
        confirmation.showAndWait();
        if (!confirmation.isConfirmed()) {
            return true;
        }
        if (gameModelController.establishNativeMission(visitor, settlement,
                shown)) {
            selectedUnitManager.forgetRemovedUnit(visitor);
        }
        return false;
    }

    /**
     * Show the attack terms read from the model and ask for an explicit
     * confirmation (R-0174). Back changes nothing. A confirmed attack reaches
     * the model, which re-checks the frozen terms before its first draw; its
     * actual result is then reported.
     */
    private void confirmNativeAttack(final Unit visitor,
            final NativeSettlement settlement) {
        final Model model = gameModelController.getModel();
        final Optional<NativeConquestQuote> terms = model
                .getNativeConquestQuote(visitor, settlement);
        if (terms.isEmpty()) {
            return;
        }
        final DialogNativeAttack confirmation = new DialogNativeAttack(viewUtil,
                i18n, terms.get());
        confirmation.showAndWait();
        if (!confirmation.isConfirmed()) {
            return;
        }
        gameModelController
                .attack(visitor, settlement, confirmation.getShownQuote())
                .ifPresent(result -> showNativeAttackResult(result, visitor,
                        settlement));
    }

    /**
     * Report the actual outcome of the attack: the defenders overcome, whether
     * the settlement was conquered, a lost attacking unit and a trapped
     * colonist or missionary that died with the settlement.
     */
    private void showNativeAttackResult(final NativeConquestResult result,
            final Unit visitor, final NativeSettlement settlement) {
        final DialogMessage dialog = new DialogMessage(viewUtil, i18n);
        dialog.setTitle(i18n.get(Loc.nativeAttackTitle));
        final StringBuilder text = new StringBuilder(
                unitLabels.getUnitName(visitor))
                .append(": ")
                .append(i18n.get(
                        result.isConquered() ? Loc.nativeAttackConquered
                                : Loc.nativeAttackRepelled,
                        result.getDefendersDefeated()));
        if (result.isConquered()) {
            // The one draw of the conquest, reported with the outcome (R-0175).
            text.append(' ').append(result.getTreasureValue()
                    .map(value -> i18n.get(Loc.nativeAttackTreasure, value))
                    .orElseGet(() -> i18n.get(Loc.nativeAttackNoTreasure)));
        }
        if (result.isAttackerLost()) {
            text.append(' ').append(i18n.get(Loc.nativeAttackUnitLost));
        }
        result.getPromotion().ifPresent(promotion -> {
            final String status = promotion.isVeteran()
                    ? i18n.get(
                            org.akropia.gui.dialog.Dialog.fight_veteranStatus)
                    : i18n.get(org.akropia.gui.UnitTypes
                            .getUnitName(promotion.getToType()));
            text.append(' ')
                    .append(i18n.get(
                            org.akropia.gui.dialog.Dialog.fight_promoted,
                            visitor.getOwner().getDisplayName(),
                            unitLabels.getUnitName(visitor), status));
        });
        // Only the player's own pupil and missionary are named here; a rival's
        // loss reaches its owner through the saved turn report.
        for (final NativeConquestResult.Loss loss : result.getLosses()) {
            if (loss.getOwnerName().equals(visitor.getOwner().getName())) {
                text.append(' ')
                        .append(i18n.get(
                                loss.isPupil() ? Loc.nativeConquestLossPupil
                                        : Loc.nativeConquestLossMissionary,
                                unitLabels.getUnitName(loss.getUnitName(),
                                        loss.getType(), loss.getUnitId()),
                                i18n.get(StatusBarMessageService
                                        .nationLabel(settlement.getNation()))));
            }
        }
        dialog.setText(text.toString());
        dialog.showAndWait();
    }

    /**
     * Sends the unit to a map square, or to the friendly colony standing on it,
     * as chosen by the model. A destination that changed since it was offered
     * is rejected without any change.
     */
    private void issueGoTo(final Unit unit, final Location destination) {
        final Model model = gameModelController.getModel();
        final Optional<Colony> colony = model.getGoToColonies(unit).stream()
                .filter(candidate -> candidate.getLocation()
                        .equals(destination))
                .findFirst();
        gameModelController.performGoTo(unit, destination, colony.orElse(null));
    }

    public void disableMoveMode(final Unit movingUnit) {
        goToPicking = false;
        moveModeController.setMoveModeOff();
        eventBus.post(new EndMoveEvent(movingUnit));
    }

    private void fight(final AttackOrder order) {
        if ((!order.isDeclarationRequired() && !order.isSeaRaiderException()
                && !gamePreferences.isShowFightAdvisor())
                || gamePanelView.performFightDialog(order)) {
            gameModelController.performFight(order);
        }
    }

}
