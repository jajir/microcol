package org.akropia.gui.screen.turnreport;

import java.util.function.Function;

import com.google.inject.Inject;
import org.akropia.gui.UnitTypes;
import org.akropia.gui.screen.europe.Europe;
import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventGoTo;

/** Translate a recorded go-to pause or cancellation without changing orders. */
public final class TeProcessorGoTo extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorGoTo(I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(TurnEvent event) {
        if (!(event instanceof TurnEventGoTo)) {
            return null;
        }
        TurnEventGoTo goTo = (TurnEventGoTo) event;
        String unit = unitLabels.getUnitName(goTo.getUnitName(),
                goTo.getUnitType(), goTo.getUnitId());
        Europe key = Europe.valueOf("goTo" + goTo.getKind().name());
        final String message = getI18n().get(key, unit,
                goTo.getDestinationName());
        if (goTo.isEurope()) {
            return new TeItemEurope(message).withUnitIcon(goTo.getUnitType());
        }
        return (goTo.getColonyId() == null
                ? new TeItemSimple(message, goTo.getLocation())
                : new TeItemColony(message, goTo.getColonyId(),
                        goTo.getLocation()))
                .withUnitIcon(goTo.getUnitType());
    }
}
