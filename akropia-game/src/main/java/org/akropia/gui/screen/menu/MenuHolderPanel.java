package org.akropia.gui.screen.menu;

import org.akropia.gui.screen.ScreenLifeCycle;
import org.akropia.gui.util.CenteredPage;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.TitledPage;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** Shared scenery for the welcome screen and its light opening subpages. */
public final class MenuHolderPanel implements JavaFxComponent, ScreenLifeCycle {

    private static final double PAGE_GAP = 16;

    private final TitledPage titledPage;
    private final CenteredPage centeredPage;
    private final GameMenuBackground background;
    private final Label coastTitle = new Label();
    private final ScrollPane coastScroll = new ScrollPane();
    private final HBox coastActions = new HBox();
    private final VBox coastPanel = new VBox(coastScroll);
    private final BorderPane coastPage = new BorderPane();

    @Inject
    MenuHolderPanel(final GameMenuBackground background,
            final TitledPage titledPage, final CenteredPage centeredPages) {
        this.background = Preconditions.checkNotNull(background);
        this.centeredPage = Preconditions.checkNotNull(centeredPages);
        this.titledPage = Preconditions.checkNotNull(titledPage);
        centeredPages.setBackground(background);
        centeredPages.setMainPanel(titledPage);
        coastTitle.getStyleClass().add(TitledPage.MAIN_TITLE_STYLE_CLASS);
        coastTitle.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        coastActions.getStyleClass().add("coast-actions");
        coastActions.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        final StackPane header = new StackPane(coastTitle, coastActions);
        header.setMinHeight(GameMenuBackground.EDGE_HEIGHT);
        header.setPrefHeight(GameMenuBackground.EDGE_HEIGHT);
        header.setMaxHeight(GameMenuBackground.EDGE_HEIGHT);
        StackPane.setAlignment(coastTitle, Pos.CENTER_LEFT);
        StackPane.setAlignment(coastActions, Pos.CENTER_RIGHT);
        StackPane.setMargin(coastActions, new Insets(0, 112, 0, 0));
        TitledPage.alignTitleBottom(coastTitle, header,
                GameMenuBackground.SUN_BOTTOM);
        coastActions.translateYProperty()
                .bind(coastActions.heightProperty().divide(-2)
                        .subtract(header.heightProperty().divide(2))
                        .add(GameMenuBackground.SUN_BOTTOM));
        coastScroll.getStyleClass().addAll("screen-scroll", "coast-scroll");
        coastScroll.setFitToWidth(true);
        coastScroll.setFitToHeight(true);
        coastScroll.setMinSize(0, 0);
        coastScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        VBox.setVgrow(coastScroll, Priority.ALWAYS);
        coastPanel.setAlignment(Pos.TOP_LEFT);
        coastPanel.setSpacing(PAGE_GAP);
        coastPanel.setPadding(new Insets(PAGE_GAP, 0,
                GameMenuBackground.COAST_HEIGHT + PAGE_GAP, 0));
        coastPanel.getStyleClass().add("coast-panel");
        coastPage.setTop(header);
        coastPage.setCenter(coastPanel);
        coastPage.setMinSize(0, 0);
        coastPage.setMaxWidth(1408);
        StackPane.setMargin(coastPage, new Insets(0, PAGE_GAP, 0, PAGE_GAP));
        coastPage.getStyleClass().add("coast-page");
    }

    public void setMenuPanel(final JavaFxComponent menuPanel) {
        Preconditions.checkNotNull(menuPanel);
        titledPage.setContent(menuPanel);
    }

    public void alignTitleWithSun() {
        titledPage.alignTitleBottom(centeredPage.getContent(),
                GameMenuBackground.SUN_BOTTOM);
    }

    public void setTitle(final String menuTitle) {
        titledPage.setTitle(menuTitle);
        coastTitle.setText(menuTitle);
    }

    /**
     * Only the content scrolls; the title and the existing return control stay
     * in the shared header above it.
     *
     * @param content required page content
     * @param back    existing return control
     * @param width   preferred content width, reduced in a narrow window
     */
    public void showOnCoast(final Region content, final Node back,
            final double width) {
        // The in-game host may have adopted the same content node meanwhile.
        coastScroll.setContent(null);
        coastScroll.setContent(content);
        coastActions.getChildren().setAll(back);
        showCoastScroll(coastScroll, width);
    }

    /**
     * Hosts an editor with fixed actions below the title, clear of the sun.
     */
    public void showScrollOnCoast(final ScrollPane scroll, final Node actions,
            final double width) {
        coastActions.getChildren().clear();
        showCoastScroll(scroll, width);
        coastPanel.getChildren().add(0, actions);
    }

    private void showCoastScroll(final ScrollPane scroll, final double width) {
        if (!scroll.getStyleClass().contains("coast-scroll")) {
            scroll.getStyleClass().add("coast-scroll");
        }
        scroll.setPrefWidth(width);
        scroll.setMaxWidth(width);
        VBox.setVgrow(scroll, Priority.ALWAYS);
        coastPanel.getChildren().setAll(scroll);
        background.showLightCoast();
        // Subpages fill the viewport instead of inheriting the menu's
        // centering.
        centeredPage.getChildren().setAll(background.getContent(), coastPage);
    }

    @Override
    public Region getContent() {
        return centeredPage.getContent();
    }

    @Override
    public void beforeShow() {
        background.beforeShow();
    }

    @Override
    public void beforeHide() {
        background.beforeHide();
    }
}
