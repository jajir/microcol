package org.akropia.gui.screen.europe;

import org.akropia.gui.screen.GameScreen;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.util.InGamePage;
import org.akropia.gui.util.Repaintable;
import org.akropia.i18n.I18n;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.scene.layout.Region;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

@Singleton
public class ScreenEurope implements GameScreen, Repaintable {

    public static final String STYLE_SHEET_EUROPE = ScreenEurope.class
            .getResource("/gui/Europe.css").toExternalForm();

    private final InGamePage page;

    private final EuropePanel europePanel;

    @Inject
    ScreenEurope(final EuropePanel europePanel, final InGamePage page,
            final EuropeButtonsPanel buttons) {
        this.page = Preconditions.checkNotNull(page);
        this.europePanel = Preconditions.checkNotNull(europePanel);
        page.setStatusSource(Source.EUROPE);
        europePanel.bindCoastHints(page);

        page.getContent().getStylesheets().add(STYLE_SHEET_EUROPE);
        VBox.setVgrow(europePanel.getContent(), Priority.ALWAYS);
        page.getContent().getStyleClass().addAll("illustrated-page",
                "europe-page");
        final HBox actions = new HBox(europePanel.getImmigration(),
                buttons.getContent());
        actions.setAlignment(Pos.CENTER_LEFT);
        buttons.getContent().setMinSize(0, 0);
        HBox.setHgrow(buttons.getContent(), Priority.ALWAYS);
        page.setToolbar(actions);
        page.alignTitleDetail(europePanel.getImmigration());
        page.setContent(europePanel.getContent());
    }

    @Override
    public Region getContent() {
        return page.getContent();
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        page.setTitle(i18n.get(Europe.title));
        europePanel.updateLanguage(i18n);
        page.updateLanguage(i18n);
    }

    @Override
    public void repaint() {
        europePanel.repaint();
    }

    @Override
    public void beforeShow() {
        page.beforeShow();
        repaint();
    }

    @Override
    public void beforeHide() {
        // Intentionally do nothing.
    }

}
