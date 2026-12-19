package org.akropia.gui.screen;

import static org.akropia.gui.screen.GameFeatureVisibility.Feature.*;
import static org.akropia.gui.screen.GameFeatureVisibility.available;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.akropia.model.Colony;
import org.akropia.model.Location;
import org.akropia.model.Model;
import org.akropia.model.FeatureVisibilityFixture;
import org.akropia.model.Player;
import org.akropia.model.RebelSupport;
import org.akropia.model.Unit;
import org.junit.jupiter.api.Test;

class GameFeatureVisibilityTest {
    private final Model model = mock(Model.class);
    private final Player human = mock(Player.class);

    @Test
    void explorationFoundingAndTheSecondSettlementAreDifferentSteps() {
        when(human.getNationalRebelSupport()).thenReturn(RebelSupport.NONE);
        for (final var feature : GameFeatureVisibility.Feature.values()) {
            assertFalse(available(model, human, feature), feature.name());
        }
        when(human.hasDiscoveredLand()).thenReturn(true);
        assertTrue(available(model, human, FOUNDING));
        assertFalse(available(model, human, COLONIES));
        final Colony first = mock(Colony.class);
        when(human.getColonies()).thenReturn(List.of(first));
        when(human.hasFoundedFirstColony()).thenReturn(true);
        assertTrue(available(model, human, COLONIES));
        assertTrue(available(model, human, KNOWLEDGE));
        assertFalse(available(model, human, COLONY_OVERVIEW));
        assertFalse(available(model, human, TRADE_ROUTES));
        final Colony second = mock(Colony.class);
        when(human.getColonies()).thenReturn(List.of(first, second));
        assertTrue(available(model, human, COLONY_OVERVIEW));
        assertTrue(available(model, human, TRADE_ROUTES));
    }

    @Test
    void aPortCanTradeWithHomeAndExistingRoutesRemainManageable() {
        final Colony port = mock(Colony.class);
        final Location at = Location.of(2, 1);
        when(port.getLocation()).thenReturn(at);
        when(human.getColonies()).thenReturn(List.of(port));
        when(model.isOwnedCoastalPort(human, at)).thenReturn(true);
        assertTrue(available(model, human, TRADE_ROUTES));
        when(human.getColonies()).thenReturn(List.of());
        when(model.getTradeRoutes(human))
                .thenReturn(List.of(FeatureVisibilityFixture.route(human)));
        assertTrue(available(model, human, TRADE_ROUTES));
    }

    @Test
    void onlyPersonalContactRevealsTheCorrespondingReport() {
        final Player rival = mock(Player.class);
        when(rival.isColonialNation()).thenReturn(true);
        when(model.getPlayers()).thenReturn(List.of(human, rival));
        when(rival.hasContactWith(human)).thenReturn(true);
        assertFalse(available(model, human, DIPLOMACY));
        when(human.hasContactWith(rival)).thenReturn(true);
        assertTrue(available(model, human, DIPLOMACY));
        assertFalse(available(model, human, NATIVE_SETTLEMENTS));
        when(model.getNativeSettlementsKnownTo(human))
                .thenReturn(List.of(FeatureVisibilityFixture.settlement()));
        assertTrue(available(model, human, NATIVE_SETTLEMENTS));
    }

    @Test
    void armamentAndNationalSupportRevealDifferentSubjects() {
        final Unit unit = mock(Unit.class);
        when(human.getAllUnits()).thenReturn(List.of(unit));
        assertFalse(available(model, human, MILITARY));
        when(unit.canAttack()).thenReturn(true);
        assertTrue(available(model, human, MILITARY));
        when(human.getNationalRebelSupport())
                .thenReturn(FeatureVisibilityFixture.support(1));
        assertFalse(available(model, human, INDEPENDENCE));
        when(human.getNationalRebelSupport())
                .thenReturn(FeatureVisibilityFixture.support(2));
        assertTrue(available(model, human, INDEPENDENCE));
        when(human.getNationalRebelSupport()).thenReturn(RebelSupport.NONE);
        when(human.isDeclaredIndependence()).thenReturn(true);
        assertTrue(available(model, human, INDEPENDENCE));
    }
}
