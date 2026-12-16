package org.akropia.gui.screen.game.components;

import java.util.function.Supplier;

import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.UpdatableLanguage;
import org.akropia.i18n.I18n;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;

import javafx.scene.layout.Region;
import javafx.scene.Node;

public class StatusBar implements JavaFxComponent, UpdatableLanguage {

    private final StatusBarPresenter statusBarPresenter;

    private final StatusBarView statusBarView;

    private Supplier<String> hoveredHint;
    private Supplier<String> focusedHint;

    @Inject
    public StatusBar(final StatusBarView statusBarView,
            final StatusBarPresenter statusBarPresenter) {
        this.statusBarView = Preconditions.checkNotNull(statusBarView);
        this.statusBarPresenter = Preconditions
                .checkNotNull(statusBarPresenter);
        statusBarPresenter.setStatusBarView(statusBarView);
    }

    @Override
    public Region getContent() {
        return statusBarView.getContent();
    }

    @Override
    public void updateLanguage(I18n i18n) {
        statusBarPresenter.updateLanguage(i18n);
        refreshHint();
    }

    /** Explain the hovered or focused element without losing page context. */
    public void bindHint(final Node node, final Supplier<String> text) {
        node.hoverProperty().addListener((value, before, hovered) -> {
            hoveredHint = hovered ? text : null;
            refreshHint();
        });
        node.focusedProperty().addListener((value, before, focused) -> {
            focusedHint = focused ? text : null;
            refreshHint();
        });
    }

    private void refreshHint() {
        final Supplier<String> hint = hoveredHint != null ? hoveredHint
                : focusedHint;
        statusBarPresenter.setHint(hint == null ? null : hint.get());
    }

    /**
     * @param showEventsFromSource the showEventsFromSource to set
     */
    public void setShowEventsFromSource(final Source showEventsFromSource) {
        statusBarPresenter.setShowEventsFromSource(showEventsFromSource);
    }

}
