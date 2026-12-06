package org.akropia.gui.screen.turnreport;

import java.util.function.Function;
import java.util.stream.Collectors;

import org.akropia.gui.GoodsTypeName;
import org.akropia.gui.UnitTypes;

import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventFaminePlagueColony;

import com.google.inject.Inject;

/**
 * Define function that for input model turn event create front-end object.
 */
public class TeProcessorFaminePlagueColony extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorFaminePlagueColony(final I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    @Override
    public TeItemSimple apply(final TurnEvent turnEvent) {
        if (turnEvent instanceof TurnEventFaminePlagueColony) {
            final TurnEventFaminePlagueColony te = (TurnEventFaminePlagueColony) turnEvent;
            if (te.getStocks().isEmpty()) {
                return new TeItemSimple(
                        getI18n().get(TurnEvents.faminePlagueColonyDestroyed,
                                te.getColonyName(),
                                unitLabels.getUnitName(te.getUnitName(),
                                        te.getVictim(), te.getVictimId())))
                        .withColonyIcon();
            }
            return new TeItemColony(
                    getI18n().get(TurnEvents.faminePlagueColony,
                            te.getColonyName(),
                            unitLabels.getUnitName(
                                    te.getUnitName(), te.getVictim(),
                                    te.getVictimId()),
                            te.getStocks().stream().filter(goods -> goods
                                    .isNotZero()
                                    || goods.getType().equals(
                                            org.akropia.model.GoodsType.GRAIN))
                                    .map(goods -> getI18n()
                                            .get(GoodsTypeName
                                                    .getNameForGoodsType(
                                                            goods.getType()))
                                            + ": " + goods.getAmount())
                                    .collect(Collectors.joining(", "))),
                    te.getColonyId());
        }
        return null;
    }

}
