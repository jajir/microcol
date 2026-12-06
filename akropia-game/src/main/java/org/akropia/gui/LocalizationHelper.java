package org.akropia.gui;

import org.akropia.i18n.I18n;
import org.akropia.model.Difficulty;
import org.akropia.model.ResourceOverlay;
import org.akropia.model.TerrainType;
import org.akropia.model.UnitType;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;

/**
 * Helps localize messages.
 */
public final class LocalizationHelper {

    /**
     * Localization class.
     */
    private final I18n i18n;

    private final org.akropia.gui.preferences.DeveloperMode developerMode;

    public LocalizationHelper(final I18n i18n) {
        this(i18n, null);
    }

    @Inject
    public LocalizationHelper(final I18n i18n,
            final org.akropia.gui.preferences.DeveloperMode developerMode) {
        this.i18n = Preconditions.checkNotNull(i18n);
        this.developerMode = developerMode;
    }

    public void bindUnitName(final javafx.beans.property.StringProperty text,
            final org.akropia.model.Unit unit) {
        bindText(text, () -> getUnitName(unit));
    }

    public void bindText(final javafx.beans.property.StringProperty text,
            final java.util.function.Supplier<String> value) {
        text.bind(javafx.beans.binding.Bindings.createStringBinding(value::get,
                developerMode.enabledProperty()));
    }

    public String getUnitName(final org.akropia.model.Unit unit) {
        return getUnitName(unit.getName().orElse(null), unit.getType(),
                unit.getId());
    }

    public String getUnitName(final String name, final UnitType type,
            final int id) {
        return (name == null ? "" : name + " · ") + getUnitName(type)
                + (Preconditions.checkNotNull(developerMode,
                        "Unit identities require the runtime developer mode")
                        .isEnabled() ? " #" + id : "");
    }

    public String getTerrainName(final TerrainType terrainType) {
        return i18n.get(TerrainTypes.getTerrainName(terrainType));
    }

    public String getResourceOverlayName(final ResourceOverlay overlay) {
        return i18n.get(ResourceOverlayNames.getName(overlay));
    }

    public String getDifficultyName(final Difficulty difficulty) {
        Preconditions.checkNotNull(difficulty);
        return i18n.get(Loc.valueOf("difficulty_"
                + difficulty.name().toLowerCase(java.util.Locale.ROOT)));
    }

    public String getUnitName(final UnitType unitType) {
        return i18n.get(UnitTypes.getUnitName(unitType));
    }

}
