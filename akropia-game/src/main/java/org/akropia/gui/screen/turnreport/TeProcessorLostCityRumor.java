package org.akropia.gui.screen.turnreport;

import java.util.function.Function;
import com.google.inject.Inject;
import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventLostCityRumor;

/**
 * Present the recorded result of a lost-city rumor; displaying the report never
 * resolves the rumor again.
 */
public final class TeProcessorLostCityRumor extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorLostCityRumor(I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(TurnEvent event) {
        if (event instanceof TurnEventLostCityRumor) {
            final TurnEventLostCityRumor rumor = (TurnEventLostCityRumor) event;
            return new TeItemSimple(unitLabels.getUnitName(rumor.getUnitName(),
                    rumor.getUnitType(), rumor.getUnitId()) + ": "
                    + text(rumor));
        }
        return null;
    }

    private String text(final TurnEventLostCityRumor rumor) {
        switch (rumor.getOutcome()) {
        case GOLD:
            return getI18n().get(RumorText.gold, rumor.getGold());
        case RECRUIT:
            return getI18n().get(RumorText.recruit);
        case EXPLORER_LOST:
            return getI18n().get(RumorText.explorerLost);
        case BURIAL:
            return getI18n()
                    .get(rumor.getNation() == null ? RumorText.burialNoNation
                            : RumorText.burial);
        default:
            return getI18n()
                    .get(rumor.isDeSotoAverted() ? RumorText.deSotoAverted
                            : RumorText.empty);
        }
    }
}
