package org.akropia.gui.screen.turnreport;

import java.util.function.Function;

import org.akropia.gui.UnitTypes;
import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventFieldPlowed;

import com.google.inject.Inject;

/** Display the recorded finished plowing without reading the current world. */
public final class TeProcessorFieldPlowed extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorFieldPlowed(final I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(final TurnEvent turnEvent) {
        if (!(turnEvent instanceof TurnEventFieldPlowed)) {
            return null;
        }
        final TurnEventFieldPlowed plowed = (TurnEventFieldPlowed) turnEvent;
        return new TeItemSimple(getI18n().get(TurnEvents.fieldPlowed,
                unitLabels.getUnitName(plowed.getUnitName(),
                        plowed.getUnitType(), plowed.getUnitId()),
                plowed.getLocation().getX(), plowed.getLocation().getY()),
                plowed.getLocation()).withUnitIcon(plowed.getUnitType());
    }

}
