package org.akropia.gui.screen.turnreport;

import java.util.function.Function;

import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventNewUnitInColony;

import com.google.inject.Inject;

/**
 * Define function that for input model turn event create front-end object.
 */
public class TeProcessorNewUnitInColony extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorNewUnitInColony(final I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(final TurnEvent turnEvent) {
        if (turnEvent instanceof TurnEventNewUnitInColony) {
            final TurnEventNewUnitInColony te = (TurnEventNewUnitInColony) turnEvent;
            return new TeItemColony(
                    getI18n().get(TurnEvents.newUnitIsInColony,
                            te.getColonyName(),
                            unitLabels.getUnitName(te.getUnitName(),
                                    te.getUnitType(), te.getUnitId())),
                    te.getColonyId()).withUnitIcon(te.getUnitType());
        }
        return null;
    }

}
