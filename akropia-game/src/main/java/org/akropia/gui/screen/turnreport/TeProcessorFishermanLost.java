package org.akropia.gui.screen.turnreport;

import java.util.function.Function;
import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventFishermanLost;
import com.google.inject.Inject;

public final class TeProcessorFishermanLost extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    public TeProcessorFishermanLost(final I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(final TurnEvent event) {
        if (!(event instanceof TurnEventFishermanLost)) {
            return null;
        }
        final TurnEventFishermanLost lost = (TurnEventFishermanLost) event;
        return new TeItemColony(getI18n().get(
                lost.getReason() == TurnEventFishermanLost.Reason.NO_CARGO_SPACE
                        ? TurnEvents.fishermanLostCargo
                        : TurnEvents.fishermanLostLand,
                unitLabels.getUnitName(lost.getUnitName(), lost.getUnitType(),
                        lost.getUnitId()),
                lost.getColonyName(), lost.getLocation().getX(),
                lost.getLocation().getY()), lost.getColonyId(),
                lost.getLocation()).withUnitIcon(lost.getUnitType());
    }
}
