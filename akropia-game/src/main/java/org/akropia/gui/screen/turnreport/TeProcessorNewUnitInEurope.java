package org.akropia.gui.screen.turnreport;

import java.util.function.Function;

import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventNewUnitInEurope;

import com.google.inject.Inject;

/**
 * Define function that for input model turn event create front-end object.
 */
public class TeProcessorNewUnitInEurope extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorNewUnitInEurope(final I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(final TurnEvent turnEvent) {
        if (turnEvent instanceof TurnEventNewUnitInEurope) {
            final TurnEventNewUnitInEurope unit = (TurnEventNewUnitInEurope) turnEvent;
            return new TeItemEurope(getI18n().get(TurnEvents.newUnitIsInEurope,
                    unitLabels.getUnitName(unit.getUnitName(),
                            unit.getUnitType(), unit.getUnitId())))
                    .withUnitIcon(unit.getUnitType());
        }
        return null;
    }

}
