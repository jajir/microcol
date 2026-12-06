package org.akropia.gui;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.akropia.i18n.I18n;
import org.akropia.model.TerrainType;

/**
 * Test LocalizationHelper.
 */
public class LocalizationHelperTest {

    private final I18n i18n = mock(I18n.class);

    @Test
    public void test_getTerrain_verify_that_correct_key_is_loaded()
            throws Exception {
        when(i18n.get(TerrainTypes.GRASSLAND_name)).thenReturn("grassland");
        when(i18n.get(TerrainTypes.OCEAN_name)).thenReturn("ocean");

        final LocalizationHelper helper = new LocalizationHelper(i18n);

        assertEquals("grassland", helper.getTerrainName(TerrainType.GRASSLAND));
        assertEquals("ocean", helper.getTerrainName(TerrainType.OCEAN));
    }

    @Test
    public void test_every_terrain_has_name_and_description_key() {
        for (final TerrainType type : TerrainType.TERRAINS) {
            assertNotNull(TerrainTypes.getTerrainName(type), type.name());
            assertNotNull(TerrainTypes.getTerrainDescription(type),
                    type.name());
        }
    }

    @Test
    void identitiesKeepUnicodeAndAddIdOnlyInDeveloperMode() {
        final I18n i18n = mock(I18n.class);
        when(i18n.get(UnitTypes.COLONIST_name)).thenReturn("Free Colonist");
        final org.akropia.gui.preferences.DeveloperMode mode = developerMode();
        final LocalizationHelper labels = new LocalizationHelper(i18n, mode);
        final org.akropia.model.Unit unit = mock(org.akropia.model.Unit.class);
        when(unit.getName()).thenReturn(java.util.Optional.of("Nikías 𐀀"));
        when(unit.getType()).thenReturn(org.akropia.model.UnitType.COLONIST);
        when(unit.getId()).thenReturn(7);
        final javafx.beans.property.StringProperty displayed = new javafx.beans.property.SimpleStringProperty();
        labels.bindUnitName(displayed, unit);
        assertEquals("Nikías 𐀀 · Free Colonist", labels.getUnitName(unit));
        assertEquals(labels.getUnitName(unit), displayed.get());
        mode.setEnabled(true);
        assertEquals("Nikías 𐀀 · Free Colonist #7", labels.getUnitName(unit));
        assertEquals(labels.getUnitName(unit), displayed.get());
        mode.setEnabled(false);
        assertEquals("Nikías 𐀀 · Free Colonist", labels.getUnitName(unit));
        assertEquals(labels.getUnitName(unit), displayed.get());
    }

    private static org.akropia.gui.preferences.DeveloperMode developerMode() {
        final org.akropia.gui.preferences.SettingService settings = org.mockito.Mockito
                .mock(org.akropia.gui.preferences.SettingService.class);
        org.mockito.Mockito.when(settings.load())
                .thenReturn(new org.akropia.gui.preferences.Setting());
        return new org.akropia.gui.preferences.DeveloperMode(settings);
    }
}
