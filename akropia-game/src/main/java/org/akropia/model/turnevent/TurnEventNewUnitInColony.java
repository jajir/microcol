package org.akropia.model.turnevent;

import org.akropia.model.store.TurnEventPo;

import com.google.common.base.Preconditions;

public class TurnEventNewUnitInColony extends AbstractTurnEvent {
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

    private final int colonyId;

    private final String colonyName;

    TurnEventNewUnitInColony(final String playerName, final int colonyId,
            final String colonyName, final String unitName,
            final org.akropia.model.UnitType unitType, final Integer unitId) {
        super(playerName);
        com.google.common.base.Preconditions.checkArgument(
                unitId != null && unitId >= 0 && unitType != null,
                "Missing unit identity");
        this.unitName = org.akropia.model.UnitNames.validate(unitType,
                unitName);
        this.unitType = unitType;
        this.unitId = unitId;
        Preconditions.checkArgument(colonyId >= 0, "Invalid colony id");
        this.colonyId = colonyId;
        this.colonyName = Preconditions.checkNotNull(colonyName);
    }

    public int getColonyId() {
        return colonyId;
    }

    public String getColonyName() {
        return colonyName;
    }

    @Override
    public TurnEventPo save() {
        final TurnEventPo out = new TurnEventPo();
        out.setType(getClass().getSimpleName());
        out.setPlayerName(getPlayerName());
        out.setUnitName(unitName);
        out.setSubjectUnitType(unitType);
        out.setSubjectUnitId(unitId);
        out.setColonyId(colonyId);
        out.setColonyName(getColonyName());
        return out;
    }

    public static TurnEventNewUnitInColony tryLoad(final TurnEventPo po) {
        if (TurnEventNewUnitInColony.class.getSimpleName()
                .equals(po.getType())) {
            final String playerName = po.getPlayerName();
            final String colonyName = po.getColonyName();
            return new TurnEventNewUnitInColony(playerName,
                    Preconditions.checkNotNull(po.getColonyId(),
                            "Missing colony id"),
                    colonyName, po.getUnitName(), po.getSubjectUnitType(),
                    po.getSubjectUnitId());
        }
        return null;
    }

}
