package org.akropia.gui.shortcut;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

/** Navigation follows the supplied menu order without changing its entries. */
class DetailNavigationTest {

    @Test
    void followsMenuOrderAndWrapsBothWays() {
        final List<String> items = List.of("Delft", "Amsterdam", "Haarlem");
        assertEquals(Optional.of("Amsterdam"),
                DetailNavigation.adjacent(items, "Delft", 1));
        assertEquals(Optional.of("Delft"),
                DetailNavigation.adjacent(items, "Amsterdam", -1));
        assertEquals(Optional.of("Delft"),
                DetailNavigation.adjacent(items, "Haarlem", 1));
        assertEquals(Optional.of("Haarlem"),
                DetailNavigation.adjacent(items, "Delft", -1));
    }

    @Test
    void emptySingleAndStaleSelectionsDoNotNavigate() {
        assertTrue(DetailNavigation.adjacent(List.of(), null, 1).isEmpty());
        assertTrue(DetailNavigation.adjacent(List.of("Delft"), "Delft", -1)
                .isEmpty());
        assertTrue(DetailNavigation
                .adjacent(List.of("Delft", "Haarlem"), "Lost", 1).isEmpty());
        assertTrue(DetailNavigation
                .adjacent(List.of("Delft", "Haarlem"), null, -1).isEmpty());
    }

    @Test
    void defaultsAndConflictsCoverOnlyTheTwoDetailScreens() {
        for (final ShortcutPlatform platform : ShortcutPlatform.values()) {
            final ShortcutConfiguration config = ShortcutController
                    .loadProfile(platform);
            assertEquals(List.of(KeyBinding.parse("Open Bracket")),
                    config.getBindings(ShortcutAction.PREVIOUS_DETAIL));
            assertEquals(List.of(KeyBinding.parse("Close Bracket")),
                    config.getBindings(ShortcutAction.NEXT_DETAIL));
            assertFalse(config
                    .with(ShortcutAction.NEXT_DETAIL,
                            List.of(KeyBinding.parse("C")))
                    .findConflicts().isEmpty());
        }
        assertTrue(ShortcutContext.DETAIL.overlaps(ShortcutContext.COLONY));
        assertTrue(ShortcutContext.DETAIL.overlaps(ShortcutContext.SESSION));
        assertTrue(ShortcutContext.DETAIL.overlaps(ShortcutContext.GLOBAL));
        assertFalse(ShortcutContext.DETAIL.overlaps(ShortcutContext.MAP));
        assertFalse(ShortcutContext.DETAIL.overlaps(ShortcutContext.EUROPE));
    }
}
