package org.akropia.model.turnevent;

import org.akropia.model.store.TurnEventPo;

public class TurnEventNewUnitInEurope extends AbstractTurnEvent {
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

    TurnEventNewUnitInEurope(final String playerName, final String unitName,
            final org.akropia.model.UnitType unitType, final Integer unitId) {
        super(playerName);
        com.google.common.base.Preconditions.checkArgument(
                unitId != null && unitId >= 0 && unitType != null,
                "Missing unit identity");
        this.unitName = org.akropia.model.UnitNames.validate(unitType,
                unitName);
        this.unitType = unitType;
        this.unitId = unitId;
    }

    @Override
    public TurnEventPo save() {
        final TurnEventPo out = new TurnEventPo();
        out.setType(getClass().getSimpleName());
        out.setPlayerName(getPlayerName());
        out.setUnitName(unitName);
        out.setSubjectUnitType(unitType);
        out.setSubjectUnitId(unitId);
        return out;
    }

    public static TurnEventNewUnitInEurope tryLoad(final TurnEventPo po) {
        if (TurnEventNewUnitInEurope.class.getSimpleName()
                .equals(po.getType())) {
            final String playerName = po.getPlayerName();
            return new TurnEventNewUnitInEurope(playerName, po.getUnitName(),
                    po.getSubjectUnitType(), po.getSubjectUnitId());
        }
        return null;
    }

}
