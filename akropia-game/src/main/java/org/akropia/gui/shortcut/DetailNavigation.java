package org.akropia.gui.shortcut;

import java.util.List;
import java.util.Optional;
import java.util.function.IntConsumer;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.KeyEvent;

/** Cyclic navigation on colony and trade-route detail pages. */
public final class DetailNavigation {

    private DetailNavigation() {
    }

    /** Installs page-local shortcuts, leaving text and popup input alone. */
    public static void install(final Node page,
            final KeyboardShortcuts shortcuts, final IntConsumer move) {
        final EventHandler<KeyEvent> handler = event -> {
            if (event.isConsumed() || page.getScene() == null || ShortcutInput
                    .isOwnedByText(page.getScene().getFocusOwner(), event)) {
                return;
            }
            for (Node node = page; node != null; node = node.getParent()) {
                if (!node.isVisible()) {
                    return;
                }
            }
            if (shortcuts.matches(ShortcutAction.PREVIOUS_DETAIL, event)) {
                move.accept(-1);
                event.consume();
            } else if (shortcuts.matches(ShortcutAction.NEXT_DETAIL, event)) {
                move.accept(1);
                event.consume();
            }
        };
        page.sceneProperty().addListener((property, before, after) -> {
            if (before != null) {
                before.removeEventHandler(KeyEvent.KEY_PRESSED, handler);
            }
            if (after != null) {
                after.addEventHandler(KeyEvent.KEY_PRESSED, handler);
            }
        });
        if (page.getScene() != null) {
            page.getScene().addEventHandler(KeyEvent.KEY_PRESSED, handler);
        }
    }

    /** Uses the visible list's order; missing or sole selections stay put. */
    public static <T> Optional<T> adjacent(final List<T> items, final T current,
            final int direction) {
        if (current == null || items.size() < 2) {
            return Optional.empty();
        }
        final int index = items.indexOf(current);
        if (index < 0) {
            return Optional.empty();
        }
        return Optional
                .of(items.get(Math.floorMod(index + direction, items.size())));
    }
}
