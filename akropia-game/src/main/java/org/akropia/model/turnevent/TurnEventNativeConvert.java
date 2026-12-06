package org.akropia.model.turnevent;

import org.akropia.model.store.TurnEventPo;

import com.google.common.base.Preconditions;

/**
 * Saved notice of a native convert (R-0149): it joined an owned colony as an
 * unassigned resident, or it returned to its tribe after the unassigned expiry.
 * Las Casas's join (R-0182) frees the converts already held; one notice covers
 * the whole join.
 */
public final class TurnEventNativeConvert extends AbstractTurnEvent {
    private final String unitName;
    private final org.akropia.model.UnitType unitType;
    private final Integer unitId;

    public String getUnitName() {
        return unitName;
    }

    public org.akropia.model.UnitType getUnitType() {
        return unitType;
    }

    public Integer getUnitId() {
        return unitId;
    }

    /** What happened to the convert. */
    public enum Kind {
        ACQUIRED, RETURNED, FREED
    }

    private final Kind kind;

    TurnEventNativeConvert(final String playerName, final Kind kind,
            final String unitName, final org.akropia.model.UnitType unitType,
            final Integer unitId) {
        super(playerName);
        if (kind == Kind.FREED) {
            com.google.common.base.Preconditions.checkArgument(
                    unitName == null && unitType == null && unitId == null,
                    "Collective notice has no individual identity");
            this.unitName = null;
        } else {
            com.google.common.base.Preconditions.checkArgument(
                    unitId != null && unitId >= 0 && unitType != null,
                    "Missing unit identity");
            this.unitName = org.akropia.model.UnitNames.validate(unitType,
                    unitName);
        }
        this.unitType = unitType;
        this.unitId = unitId;
        Preconditions.checkArgument(kind != null,
                "Invalid native convert notice");
        this.kind = kind;
    }

    public Kind getKind() {
        return kind;
    }

    @Override
    public TurnEventPo save() {
        final TurnEventPo po = new TurnEventPo();
        po.setType(getClass().getSimpleName());
        po.setPlayerName(getPlayerName());
        po.setUnitName(unitName);
        po.setSubjectUnitType(unitType);
        po.setSubjectUnitId(unitId);
        po.setNativeConvertKind(kind.name());
        return po;
    }

    public static TurnEventNativeConvert tryLoad(final TurnEventPo po) {
        if (!TurnEventNativeConvert.class.getSimpleName()
                .equals(po.getType())) {
            return null;
        }
        Preconditions.checkArgument(po.getNativeConvertKind() != null,
                "Incomplete native convert notice");
        return new TurnEventNativeConvert(po.getPlayerName(),
                Kind.valueOf(po.getNativeConvertKind()), po.getUnitName(),
                po.getSubjectUnitType(), po.getSubjectUnitId());
    }
}
