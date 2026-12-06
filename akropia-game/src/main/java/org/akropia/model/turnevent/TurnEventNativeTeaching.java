package org.akropia.model.turnevent;

import org.akropia.model.UnitType;
import org.akropia.model.store.TurnEventPo;

import com.google.common.base.Preconditions;

/**
 * Saved notice of a native course that ended without the player's decision: the
 * skill was granted after the required owner updates, or the natives turned
 * tense and the colonist was released without it (R-0148).
 */
public final class TurnEventNativeTeaching extends AbstractTurnEvent {
    private final UnitType unitType;

    public UnitType getUnitType() {
        return unitType;
    }

    private final int unitId;

    public int getUnitId() {
        return unitId;
    }

    private final String unitName;

    public String getUnitName() {
        return unitName;
    }

    /** How the native course ended. */
    public enum Kind {
        COMPLETED, CANCELLED_HOSTILITY
    }

    private final Kind kind;
    private final UnitType skill;

    TurnEventNativeTeaching(final String playerName, final Kind kind,
            final UnitType skill, final String unitName,
            final UnitType unitType, final int unitId) {
        super(playerName);
        this.unitName = org.akropia.model.UnitNames.validate(unitType,
                unitName);
        this.unitType = java.util.Objects.requireNonNull(unitType);
        Preconditions.checkArgument(unitId >= 0, "Invalid pupil ID");
        this.unitId = unitId;
        Preconditions.checkArgument(kind != null && skill != null,
                "Invalid native teaching notice");
        this.kind = kind;
        this.skill = skill;
    }

    public Kind getKind() {
        return kind;
    }

    /** @return the skill the course offered */
    public UnitType getSkill() {
        return skill;
    }

    @Override
    public TurnEventPo save() {
        final TurnEventPo po = new TurnEventPo();
        po.setType(getClass().getSimpleName());
        po.setPlayerName(getPlayerName());
        po.setUnitName(unitName);
        po.setSubjectUnitType(unitType);
        po.setSubjectUnitId(unitId);
        po.setNativeTeachingKind(kind.name());
        po.setNativeTeachingSkill(skill.name());
        return po;
    }

    public static TurnEventNativeTeaching tryLoad(final TurnEventPo po) {
        if (!TurnEventNativeTeaching.class.getSimpleName()
                .equals(po.getType())) {
            return null;
        }
        Preconditions.checkArgument(
                po.getNativeTeachingKind() != null
                        && po.getNativeTeachingSkill() != null,
                "Incomplete native teaching notice");
        return new TurnEventNativeTeaching(po.getPlayerName(),
                Kind.valueOf(po.getNativeTeachingKind()),
                UnitType.valueOf(po.getNativeTeachingSkill()), po.getUnitName(),
                po.getSubjectUnitType(), Preconditions.checkNotNull(
                        po.getSubjectUnitId(), "Missing pupil ID"));
    }
}
