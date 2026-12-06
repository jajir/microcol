package org.akropia.model.turnevent;

import org.akropia.model.UnitType;

import org.akropia.model.Colony;
import org.akropia.model.Location;
import org.akropia.model.Unit;
import org.akropia.model.store.TurnEventPo;
import com.google.common.base.Preconditions;

/** One persisted explanation for a fisherman lost at sea. */
public final class TurnEventFishermanLost extends AbstractTurnEvent {
    private final UnitType unitType;

    public UnitType getUnitType() {
        return unitType;
    }

    private final String unitName;

    public String getUnitName() {
        return unitName;
    }

    public enum Reason {
        NO_CARGO_SPACE, NO_SAFE_LAND
    }

    private final int unitId;
    private final Location location;
    private final String colonyName;
    private final int colonyId;
    private final Reason reason;

    public TurnEventFishermanLost(final Unit unit, final Colony colony,
            final Reason reason) {
        this(unit.getOwner().getName(), unit.getId(), unit.getLocation(),
                colony.getId(), colony.getName(), reason,
                unit.getName().orElseThrow(), unit.getType());
    }

    private TurnEventFishermanLost(final String owner, final Integer unitId,
            final Location location, final int colonyId,
            final String colonyName, final Reason reason, final String unitName,
            final UnitType unitType) {
        super(owner);
        this.unitName = org.akropia.model.UnitNames.validate(unitType,
                unitName);
        this.unitType = java.util.Objects.requireNonNull(unitType);
        Preconditions.checkArgument(
                unitId != null && unitId >= 0 && colonyId >= 0
                        && location != null && colonyName != null
                        && !colonyName.isBlank() && reason != null,
                "Invalid fisherman loss notice");
        this.unitId = unitId;
        this.location = location;
        this.colonyName = colonyName;
        this.colonyId = colonyId;
        this.reason = reason;
    }

    public int getColonyId() {
        return colonyId;
    }

    public int getUnitId() {
        return unitId;
    }

    public Location getLocation() {
        return location;
    }

    public String getColonyName() {
        return colonyName;
    }

    public Reason getReason() {
        return reason;
    }

    @Override
    public TurnEventPo save() {
        final TurnEventPo out = new TurnEventPo();
        out.setType(getClass().getSimpleName());
        out.setPlayerName(getPlayerName());
        out.setUnitName(unitName);
        out.setSubjectUnitType(unitType);
        out.setFishermanUnitId(unitId);
        out.setFishermanLossReason(reason.name());
        out.setClearedX(location.getX());
        out.setClearedY(location.getY());
        out.setColonyName(colonyName);
        out.setColonyId(colonyId);
        return out;
    }

    public static TurnEventFishermanLost tryLoad(final TurnEventPo po) {
        if (!TurnEventFishermanLost.class.getSimpleName()
                .equals(po.getType())) {
            return null;
        }
        Preconditions.checkArgument(
                po.getClearedX() != null && po.getClearedY() != null,
                "Missing fisherman loss location");
        return new TurnEventFishermanLost(po.getPlayerName(),
                po.getFishermanUnitId(),
                Location.of(po.getClearedX(), po.getClearedY()),
                Preconditions.checkNotNull(po.getColonyId(),
                        "Missing colony id"),
                po.getColonyName(), Reason.valueOf(po.getFishermanLossReason()),
                po.getUnitName(), po.getSubjectUnitType());
    }
}
