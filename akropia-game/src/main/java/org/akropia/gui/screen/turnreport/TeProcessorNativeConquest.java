package org.akropia.gui.screen.turnreport;

import java.util.function.Function;

import org.akropia.gui.Loc;
import org.akropia.gui.UnitTypes;
import org.akropia.gui.screen.game.components.StatusBarMessageService;
import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventNativeConquest;
import org.akropia.model.turnevent.TurnEventNativeConquestLoss;

import com.google.inject.Inject;

/**
 * Display a recorded native conquest and the individual pupil or missionary
 * lost with it; neither is repeated or changes the game (R-0174).
 */
public final class TeProcessorNativeConquest extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorNativeConquest(I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    public TeItemSimple apply(TurnEvent event) {
        if (event instanceof TurnEventNativeConquest) {
            final TurnEventNativeConquest conquest = (TurnEventNativeConquest) event;
            return new TeItemSimple(
                    getI18n().get(Loc.nativeConquestTurnEvent,
                            getI18n().get(StatusBarMessageService
                                    .nationLabel(conquest.getNation()))),
                    conquest.getLocation());
        }
        if (event instanceof TurnEventNativeConquestLoss) {
            final TurnEventNativeConquestLoss loss = (TurnEventNativeConquestLoss) event;
            return new TeItemSimple(
                    getI18n().get(
                            loss.isPupil() ? Loc.nativeConquestLossPupil
                                    : Loc.nativeConquestLossMissionary,
                            unitLabels.getUnitName(loss.getUnitName(),
                                    loss.getUnitType(), loss.getUnitId()),
                            getI18n().get(StatusBarMessageService
                                    .nationLabel(loss.getNation()))),
                    loss.getLocation()).withUnitIcon(loss.getUnitType());
        }
        return null;
    }
}
