package org.akropia.model.game.po;

import org.akropia.model.Calendar;

import com.google.common.base.Preconditions;

/** Allows automatic saves at a completed human-turn boundary. */
public final class AutosavePolicy {

    private AutosavePolicy() {
    }

    public static boolean shouldSaveTurn(final Calendar calendar,
            final boolean fresh, final boolean human,
            final boolean autosaveEnabled) {
        Preconditions.checkNotNull(calendar);
        if (!fresh || !human || !autosaveEnabled) {
            return false;
        }
        return true;
    }

    /**
     * The ready start of a new game is its first turn snapshot (R-0388); a
     * loaded game never is.
     */
    public static boolean shouldSaveNewGame(final boolean human,
            final boolean autosaveEnabled) {
        return human && autosaveEnabled;
    }
}
