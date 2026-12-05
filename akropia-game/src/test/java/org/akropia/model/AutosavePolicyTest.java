package org.akropia.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.akropia.model.game.po.AutosavePolicy;

class AutosavePolicyTest {

    private boolean slots(final int turn, final boolean fresh,
            final boolean human, final boolean enabled) {
        return AutosavePolicy.shouldSaveTurn(new Calendar(1490, 1800, turn),
                fresh, human, enabled);
    }

    @Test
    void firstTurnAndDecadeCrossingsUseOnlyTheRing() {
        assertEquals(true, slots(0, true, true, true));
        assertEquals(true, slots(9, true, true, true));
        assertEquals(true, slots(10, true, true, true));
        assertEquals(true, slots(11, true, true, true));
        assertEquals(true, slots(20, true, true, true));
    }

    @Test
    void seasonalDecadeCrossingWritesOnce() {
        assertEquals(true, slots(149, true, true, true));
        assertEquals(true, slots(150, true, true, true));
        for (int turn = 151; turn <= 153; turn++) {
            assertEquals(true, slots(turn, true, true, true));
        }
    }

    @Test
    void resumedComputerOrDisabledTurnWritesNothing() {
        for (int turn : new int[] { 0, 10, 150 }) {
            assertEquals(false, slots(turn, false, true, true));
            assertEquals(false, slots(turn, true, false, true));
            assertEquals(false, slots(turn, true, true, false));
        }
    }

    @Test
    void readyNewGameIsAFirstSnapshotOnlyWithAutosave() {
        assertEquals(true, AutosavePolicy.shouldSaveNewGame(true, true));
        assertEquals(false, AutosavePolicy.shouldSaveNewGame(true, false));
        assertEquals(false, AutosavePolicy.shouldSaveNewGame(false, true));
    }
}
