package org.akropia.gui.screen.turnreport;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.akropia.gui.LocalizationHelper;
import org.akropia.gui.UnitTypes;
import org.akropia.gui.preferences.DeveloperMode;
import org.akropia.gui.util.StreamReader;
import org.akropia.i18n.I18n;
import org.akropia.model.*;
import org.akropia.model.store.TurnEventPo;
import org.akropia.model.turnevent.*;
import org.junit.jupiter.api.Test;

class WorkerIdentityReportTest {
    @Test
    void savedReportRetainsNameAndOccupationAfterTheWorkerChangesOrDies() {
        final Unit unit = mock(Unit.class);
        final Player owner = mock(Player.class);
        when(owner.getName()).thenReturn("Dutch");
        when(unit.getName()).thenReturn(Optional.of("Nikias"));
        when(unit.getId()).thenReturn(7);
        when(unit.getType()).thenReturn(UnitType.CULTIVATOR);
        final TurnEventPo saved = TurnEventProvider
                .getFieldPlowed(owner, unit, Location.of(4, 5)).save();
        when(unit.getName()).thenReturn(Optional.of("Another worker"));
        when(unit.getType()).thenReturn(UnitType.COLONIST);
        final TurnEventFieldPlowed restored = TurnEventFieldPlowed
                .tryLoad(saved);
        assertEquals("Nikias", restored.getUnitName());
        assertEquals(UnitType.CULTIVATOR, restored.getUnitType());
        final DeveloperMode mode = developerMode();
        for (final Locale locale : List.of(Locale.ROOT,
                new Locale("cs", "CZ"))) {
            final I18n i18n = I18n.builder().setStreamReader(new StreamReader())
                    .setDefaultLocale(locale).build();
            final LocalizationHelper labels = new LocalizationHelper(i18n,
                    mode);
            final TeProcessorFieldPlowed processor = new TeProcessorFieldPlowed(
                    i18n, labels);
            final String identity = "Nikias · "
                    + i18n.get(UnitTypes.getUnitName(UnitType.CULTIVATOR));
            mode.setEnabled(false);
            assertTrue(processor.apply(restored).getMessage()
                    .startsWith(identity));
            assertFalse(processor.apply(restored).getMessage().contains("#"));
            mode.setEnabled(true);
            assertTrue(processor.apply(restored).getMessage()
                    .startsWith(identity + " #7"));
        }
        saved.setUnitName(null);
        assertThrows(IllegalArgumentException.class,
                () -> TurnEventFieldPlowed.tryLoad(saved));
    }

    @Test
    void famineNamesTheLostWorkerWithoutLookingUpTheLivingWorld() {
        final TurnEventPo po = new TurnEventPo();
        po.setType("TurnEventFaminePlagueColony");
        po.setPlayerName("Dutch");
        po.setColonyId(3);
        po.setColonyName("Delft");
        po.setFamineVictimId(7);
        po.setFamineVictim(UnitType.EXPERT_FARMER);
        po.setUnitName("Nikias");
        po.setFamineStocks(List.of());
        final TurnEventFaminePlagueColony restored = TurnEventFaminePlagueColony
                .tryLoad(po);
        final I18n i18n = I18n.builder().setStreamReader(new StreamReader())
                .setDefaultLocale(Locale.ROOT).build();
        final LocalizationHelper labels = new LocalizationHelper(i18n,
                developerMode());
        final String text = new TeProcessorFaminePlagueColony(i18n, labels)
                .apply(restored).getMessage();
        assertTrue(text.contains("Nikias · "
                + i18n.get(UnitTypes.getUnitName(UnitType.EXPERT_FARMER))));
        assertFalse(text.contains("#"));
        assertEquals("Nikias", TurnEventFaminePlagueColony
                .tryLoad(restored.save()).getUnitName());
    }

    private static org.akropia.gui.preferences.DeveloperMode developerMode() {
        final org.akropia.gui.preferences.SettingService settings = org.mockito.Mockito
                .mock(org.akropia.gui.preferences.SettingService.class);
        org.mockito.Mockito.when(settings.load())
                .thenReturn(new org.akropia.gui.preferences.Setting());
        return new org.akropia.gui.preferences.DeveloperMode(settings);
    }

    @Test
    void rumorNamesTheRecruitedWorkerAndKeepsTheExplorerAsItsCause() {
        final Unit recruit = mock(Unit.class);
        final Player owner = mock(Player.class);
        when(owner.getName()).thenReturn("Dutch");
        when(recruit.getName()).thenReturn(Optional.of("Xenon"));
        when(recruit.getId()).thenReturn(8);
        when(recruit.getType()).thenReturn(UnitType.COLONIST);
        final TurnEventPo saved = TurnEventProvider.getLostCityRumor(owner,
                LostCityRumorRules.Outcome.RECRUIT, 7, 0, null, false, recruit)
                .save();
        final TurnEventLostCityRumor restored = TurnEventLostCityRumor
                .tryLoad(saved);
        assertEquals(7, restored.getExplorerId());
        assertEquals(8, restored.getUnitId());
        assertEquals("Xenon", restored.getUnitName());
        final I18n i18n = I18n.builder().setStreamReader(new StreamReader())
                .setDefaultLocale(Locale.ROOT).build();
        final LocalizationHelper labels = new LocalizationHelper(i18n,
                developerMode());
        final String text = new TeProcessorLostCityRumor(i18n, labels)
                .apply(restored).getMessage();
        assertTrue(text.startsWith("Xenon · Free Colonist:"), text);
        assertFalse(text.contains("#"), text);
        saved.setSubjectUnitId(7);
        assertThrows(IllegalArgumentException.class,
                () -> TurnEventLostCityRumor.tryLoad(saved));
    }
}
