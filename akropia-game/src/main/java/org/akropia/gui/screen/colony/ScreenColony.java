package org.akropia.gui.screen.colony;

import java.util.Comparator;
import java.util.stream.Collectors;

import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.shortcut.DetailNavigation;
import org.akropia.gui.shortcut.KeyboardShortcuts;
import org.akropia.gui.screen.GameScreen;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.util.InGamePage;
import org.akropia.i18n.I18n;
import org.akropia.model.Colony;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.scene.layout.Region;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.geometry.Pos;
import org.akropia.gui.image.ImageProvider;

@Singleton
public class ScreenColony implements GameScreen {

    private static final String STYLE_SHEET_COLONY = ScreenColony.class
            .getResource("/gui/Colony.css").toExternalForm();

    private final InGamePage page;

    private final ColonyPanel colonyPanel;

    @Inject
    ScreenColony(final ColonyPanel colonyPanel, final InGamePage page,
            final ColonyButtonsPanel buttons, final PanelColonyName colonyName,
            final ColonyDialogCallback callback, final GameModelController game,
            final KeyboardShortcuts shortcuts, final ImageProvider images) {
        this.page = Preconditions.checkNotNull(page);
        this.colonyPanel = Preconditions.checkNotNull(colonyPanel);
        page.setStatusSource(Source.COLONY);

        page.getContent().getStylesheets().add(STYLE_SHEET_COLONY);
        page.getContent().getStyleClass().addAll("illustrated-page",
                "colony-page");
        final Label politics = colonyPanel.getPolitics();
        politics.setMinWidth(Region.USE_PREF_SIZE);
        final ImageView coast = new ImageView(
                images.getImage("colony-coast.png"));
        coast.setId("colony-coast");
        coast.setFitHeight(60);
        coast.setPreserveRatio(true);
        coast.setMouseTransparent(true);

        final Region actions = buttons.getContent();
        actions.setMinWidth(0);
        actions.setPrefWidth(320);
        actions.setMaxWidth(320);
        final Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        final HBox bar = new HBox(12, politics, spacer, coast, actions);
        bar.setAlignment(Pos.CENTER_LEFT);
        // Keep room for the back button and conditional treasure action.
        politics.visibleProperty()
                .bind(bar.widthProperty().greaterThanOrEqualTo(590));
        politics.managedProperty().bind(politics.visibleProperty());
        coast.visibleProperty()
                .bind(bar.widthProperty().greaterThanOrEqualTo(970));
        coast.managedProperty().bind(coast.visibleProperty());
        page.setToolbar(bar);
        page.setTitle((javafx.scene.control.Label) colonyName.getContent());
        page.alignTitleDetail(politics);
        page.setContent(colonyPanel.getContent());
        DetailNavigation.install(page.getContent(), shortcuts, direction -> {
            if (game.isGameModelReady()) {
                DetailNavigation
                        .adjacent(
                                game.getHumanPlayer().getColonies().stream()
                                        .filter(Colony::isValid)
                                        .sorted(Comparator
                                                .comparingInt(Colony::getId))
                                        .collect(Collectors.toList()),
                                colonyPanel.getColony(), direction)
                        .ifPresent(this::setColony);
            }
        });
        page.getContent().addEventFilter(
                javafx.scene.input.KeyEvent.KEY_PRESSED, event -> {
                    if (event.getCode() == javafx.scene.input.KeyCode.ESCAPE) {
                        callback.close();
                        event.consume();
                    }
                });
    }

    /**
     * Show given colony.
     *
     * @param colony required colony object
     */
    public void setColony(final Colony colony) {
        colonyPanel.showColony(colony);
        colonyPanel.repaint();
    }

    @Override
    public void updateLanguage(I18n i18n) {
        colonyPanel.updateLanguage(i18n);
        page.updateLanguage(i18n);
    }

    @Override
    public Region getContent() {
        return page.getContent();
    }

    @Override
    public void beforeShow() {
        page.beforeShow();
        // An activation key carried from the colony menu must not rename it.
        javafx.application.Platform
                .runLater(() -> page.getContent().requestFocus());
    }

    @Override
    public void beforeHide() {
        // Intentionally do nothing.
    }

}
