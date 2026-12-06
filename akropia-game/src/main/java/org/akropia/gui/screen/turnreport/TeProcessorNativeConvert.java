package org.akropia.gui.screen.turnreport;

import java.util.function.Function;

import org.akropia.gui.Loc;
import org.akropia.i18n.I18n;
import org.akropia.model.turnevent.TurnEvent;
import org.akropia.model.turnevent.TurnEventNativeConvert;

import com.google.inject.Inject;

/** Display a recorded native convert notice without changing the convert. */
public final class TeProcessorNativeConvert extends AbstractTeProcessor
        implements Function<TurnEvent, TeItemSimple> {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    @Inject
    TeProcessorNativeConvert(I18n i18n,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(i18n);
        this.unitLabels = unitLabels;
    }

    public TeItemSimple apply(TurnEvent event) {
        if (!(event instanceof TurnEventNativeConvert))
            return null;
        final TurnEventNativeConvert notice = (TurnEventNativeConvert) event;
        final Loc message;
        if (notice.getKind() == TurnEventNativeConvert.Kind.ACQUIRED) {
            message = Loc.nativeConvertJoined;
        } else if (notice.getKind() == TurnEventNativeConvert.Kind.FREED) {
            message = Loc.nativeConvertFreed;
        } else {
            message = Loc.nativeConvertReturned;
        }
        return new TeItemSimple(getI18n().get(message,
                notice.getKind() == TurnEventNativeConvert.Kind.FREED ? ""
                        : unitLabels.getUnitName(notice.getUnitName(),
                                notice.getUnitType(), notice.getUnitId())))
                .withUnitIcon(org.akropia.model.UnitType.COLONIST);
    }
}
