package org.akropia.gui.screen.colony;

import org.akropia.gui.MainStageBuilder;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.Listener;
import org.akropia.gui.util.UpdatableLanguage;
import org.akropia.i18n.I18n;
import org.akropia.model.Colony;
import org.akropia.model.event.ColonyProjectCompletedEvent;
import org.akropia.model.event.UnitMovedToColonyFieldEvent;
import org.akropia.model.event.UnitMovedToConstructionEvent;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.Subscribe;
import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;

import com.google.inject.Provider;
import org.akropia.gui.screen.colony.buildingqueue.QueueDialog;
import javafx.scene.control.Button;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.geometry.Insets;
import org.akropia.gui.dock.PanelCrateView;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Priority;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;

/**
 * The colony workspace, using shared model operations and cargo controls.
 */
@Listener
public final class ColonyPanel implements JavaFxComponent, UpdatableLanguage {

    private final VBox mainPanel;
    private final VBox overview = new VBox(16);
    private final VBox detail = new VBox(8);
    private final VBox dockDetail = new VBox();
    private final VBox schoolSummary = new VBox(4);
    private final Label politics = new Label();
    private final Provider<QueueDialog> queue;
    private QueueDialog activeQueue;
    private SchoolPanel school;
    private final Provider<DialogEducation> education;
    private final java.util.Map<String, Button> sections = new java.util.LinkedHashMap<>();

    private final Label goodsTitle = new Label();
    private final PanelColonyConstruction construction;
    private final I18n i18n;

    private final PanelColonyName panelColonyName;

    private final PanelColonyFields colonyFields;

    private final PanelColonyStructures colonyStructures;

    private final PanelColonyGoods goods;

    private final PanelDockColony panelDock;

    private final PanelOutsideColony panelOutsideColony;

    private Colony colony;
    private final ColonyButtonsPanel buttons;

    private final EventBus eventBus;

    @Inject
    public ColonyPanel(final PanelColonyFields panelColonyFields,
            final PanelColonyStructures panelColonyStructures,
            final PanelOutsideColony panelOutsideColony,
            final PanelColonyGoods panelColonyGoods,
            final ColonyButtonsPanel colonyButtonsPanel,
            final PanelDockColony panelDockColony,
            final PanelColonyName panelColonyName, final EventBus eventBus,
            final PanelColonyConstruction construction, final I18n i18n,
            final Provider<QueueDialog> queue,
            final Provider<DialogEducation> education) {
        this.queue = queue;
        this.education = education;
        this.construction = construction;
        this.i18n = i18n;
        this.buttons = colonyButtonsPanel;
        this.eventBus = Preconditions.checkNotNull(eventBus);
        this.colonyFields = Preconditions.checkNotNull(panelColonyFields);
        this.colonyStructures = Preconditions
                .checkNotNull(panelColonyStructures);
        this.panelDock = Preconditions.checkNotNull(panelDockColony);
        this.goods = Preconditions.checkNotNull(panelColonyGoods);
        this.panelOutsideColony = Preconditions
                .checkNotNull(panelOutsideColony);
        this.panelColonyName = Preconditions.checkNotNull(panelColonyName);

        final ScrollPane outside = new ScrollPane(
                panelOutsideColony.getContent());
        outside.setId("colony-outside-scroll");
        outside.setFitToHeight(true);
        outside.setFitToWidth(true);
        outside.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        outside.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        outside.getStyleClass().add("colony-unit-scroll");
        final Label outsideTitle = new Label();
        outsideTitle.setId("colony-outside-title");
        outsideTitle.setWrapText(true);
        final VBox outsideArea = new VBox(6, outsideTitle, outside);
        outsideArea.setId("colony-outside-area");
        VBox.setMargin(outsideArea, new Insets(3, 0, 0, 0));
        panelOutsideColony.setDropTarget(outsideArea);
        panelDock.getContent().setPickOnBounds(true);
        panelDock.getContent().setOnMouseEntered(this::showDepotHelp);
        // Controls may consume mouse movement before it bubbles to the depot.
        panelDock.getContent().addEventFilter(MouseEvent.MOUSE_MOVED,
                this::showDepotHelp);
        panelDock.getContent().setOnMouseExited(event -> eventBus
                .post(new StatusBarMessageEvent(Source.COLONY)));
        dockDetail.getChildren().addAll(panelDock.getContent(), outsideArea);
        dockDetail.setId("colony-cargo-depot");
        dockDetail.getStyleClass().add("colony-depot");
        dockDetail.getStyleClass().add("colony-harbor");
        overview.setId("colony-overviews");
        detail.setId("colony-detail");
        detail.getStyleClass().add("colony-detail");
        detail.getChildren().add(colonyFields.getContent());
        politics.setId("colony-politics");
        dockDetail.setMinWidth(320);
        final VBox schoolCard = addSection("school", schoolSummary);
        final VBox constructionCard = addSection("construction",
                construction.getContent());
        final FlowPane management = new FlowPane(16, 16, schoolCard, dockDetail,
                constructionCard);
        management.setId("colony-management");
        management.setMinWidth(0);
        management.setRowValignment(javafx.geometry.VPos.TOP);
        final var wide = management.widthProperty().greaterThanOrEqualTo(992);
        // Round down so pixel snapping cannot wrap a full row.
        final var columnWidth = javafx.beans.binding.Bindings
                .createDoubleBinding(
                        () -> Math.floor(
                                wide.get() ? (management.getWidth() - 32) / 3
                                        : (management.getWidth() - 16) / 2),
                        management.widthProperty());
        schoolCard.prefWidthProperty().bind(columnWidth);
        dockDetail.prefWidthProperty().bind(columnWidth);
        constructionCard.prefWidthProperty()
                .bind(javafx.beans.binding.Bindings.when(wide).then(columnWidth)
                        .otherwise(management.widthProperty()));
        overview.getChildren().addAll(addSection("area", detail), management);
        goodsTitle.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(goodsTitle, Priority.ALWAYS);
        final HBox stockHeader = new HBox(8, goodsTitle,
                buttons.getExportsButton());
        stockHeader.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        final VBox stock = new VBox(2, stockHeader, goods.getContent());
        stock.getStyleClass().add("colony-stock");
        mainPanel = new VBox(16, politics, colonyStructures.getContent(), stock,
                overview);
        mainPanel.getStyleClass().add("colony-layout");
        mainPanel.setMinWidth(860);
        updateLanguage(i18n);

        mainPanel.getStylesheets().add(MainStageBuilder.STYLE_SHEET_AKROPIA);
    }

    @Subscribe
    private void onUnitMovedOutsideColony(
            @SuppressWarnings("unused") final UnitMovedOutsideColonyEvent event) {
        repaint();
    }

    @SuppressWarnings("unused")
    @Subscribe
    private void onUnitMovedToConstruction(
            final UnitMovedToConstructionEvent event) {
        // Keep the native drop target attached until its event finishes.
        javafx.application.Platform.runLater(this::repaint);
    }

    @SuppressWarnings("unused")
    @Subscribe
    private void onUnitMovedToField(final UnitMovedToColonyFieldEvent event) {
        repaint();
    }

    @SuppressWarnings("unused")
    @Subscribe
    private void onRepainColonyEvent(final RepaintColonyEvent event) {
        repaint();
    }

    /**
     * Method should show given colony.
     *
     * @param colony required colony to show
     */
    void showColony(final Colony colony) {
        this.colony = Preconditions.checkNotNull(colony);
        panelColonyName.setColony(colony);
        goods.setColony(colony);
        school = education.get().summary(colony);
        schoolSummary.getChildren().setAll(school);
        activeQueue = null;
        repaint();
    }

    @Subscribe
    private void onProjectCompleted(final ColonyProjectCompletedEvent event) {
        if (event.getColony() == colony) {
            repaint(false);
        }
    }

    void repaint() {
        repaint(true);
    }

    private void repaint(final boolean repaintStructures) {
        if (colony != null) {
            if (!colony.isValid()) {
                colony = null;
                eventBus.post(new ShowScreenEvent(Screen.GAME));
                return;
            }
            buttons.setColony(colony);
            colonyFields.setColony(colony);
            goods.repaint();
            panelDock.repaint();
            if (repaintStructures) {
                colonyStructures.repaint(colony);
            }
            construction.repaint(colony);
            panelOutsideColony.setColony(colony);
            panelOutsideColony.repaint();
            final boolean outsideEmpty = colony.getUnitsOutSideColony()
                    .isEmpty();
            ((Label) dockDetail.lookup("#colony-outside-title"))
                    .setText(i18n.get(outsideEmpty ? ColonyMsg.emptyOutside
                            : ColonyMsg.overviewPeople));
            school.refresh();
            refreshOverview();
            if (activeQueue != null) {
                if (repaintStructures) {
                    activeQueue.refreshSelection();
                } else {
                    activeQueue.refresh();
                }
            }
        }
    }

    private VBox addSection(final String key, final Region body) {
        final Label heading = new Label();
        heading.setId("colony-title-" + key);
        heading.setWrapText(true);
        heading.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(heading, Priority.ALWAYS);
        final HBox header = new HBox(8, heading);
        header.setMinHeight(Region.USE_PREF_SIZE);
        final VBox card = new VBox(5, header, body);
        if (!"area".equals(key)) {
            final Button title = ActionButtons
                    .button("construction".equals(key) ? ButtonIcon.LABOR
                            : ButtonIcon.EDUCATION);
            title.setId("colony-section-" + key);
            title.setMinWidth(0);
            title.setWrapText(true);
            title.setOnAction(event -> {
                if ("construction".equals(key)) {
                    activeQueue = queue.get();
                    try {
                        activeQueue.showColony();
                    } finally {
                        activeQueue = null;
                        repaint();
                    }
                } else {
                    education.get().showFor(colony);
                    repaint();
                }
            });
            sections.put(key, title);
            header.getChildren().add(title);
            if (!"construction".equals(key)) {
                final ScrollPane scroll = new ScrollPane(body);
                scroll.setId("colony-scroll-" + key);
                scroll.setFitToWidth(true);
                scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
                scroll.getStyleClass().add("colony-summary-scroll");
                scroll.setMinHeight(0);
                VBox.setVgrow(scroll, Priority.ALWAYS);
                card.getChildren().set(1, scroll);
            }
            card.setMinSize(320, 360);
            card.setPrefSize(320, 360);
            card.setMaxSize(Double.MAX_VALUE, 360);
        }
        card.setId("colony-card-" + key);
        card.getStyleClass().add("colony-overview");
        return card;
    }

    private void refreshOverview() {
        final int support = colony.getRebelSupport().getDisplayPercent();
        politics.setText(i18n.get(ColonyMsg.overviewPolitics,
                colony.getPopulation(), support, 100 - support));
    }

    public Colony getColony() {
        return colony;
    }

    @Override
    public Region getContent() {
        return mainPanel;
    }

    private void showDepotHelp(final MouseEvent event) {
        Node node = (Node) event.getTarget();
        ColonyMsg message = ColonyMsg.depotHelp;
        while (node != null && node != panelDock.getContent()) {
            if (node.getStyleClass().contains(PanelCrateView.CRATE_CLASS)
                    || node.getStyleClass().contains("harbor-unit")) {
                final org.akropia.model.Unit carrier = node
                        .getUserData() instanceof org.akropia.model.Unit
                                ? (org.akropia.model.Unit) node.getUserData()
                                : panelDock.getSelectedShip().orElse(null);
                message = carrier != null && carrier.isShip()
                        ? ColonyMsg.containerHelp
                        : ColonyMsg.goodsContainerHelp;
                break;
            }
            node = node.getParent();
        }
        eventBus.post(
                new StatusBarMessageEvent(i18n.get(message), Source.COLONY));
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        panelDock.updateLanguage(i18n);
        goodsTitle.setText(i18n.get(ColonyMsg.stockSection));
        ((Label) overview.lookup("#colony-title-area"))
                .setText(i18n.get(ColonyMsg.overviewArea));
        sections.get("construction").setText(i18n.get(
                org.akropia.gui.screen.colony.buildingqueue.ConstructionText.plan));

        sections.get("school").setText(i18n.get(EducationText.teaching));
        ((Label) overview.lookup("#colony-title-construction"))
                .setText(i18n.get(ColonyMsg.buildingSection));
        ((Label) overview.lookup("#colony-title-school"))
                .setText(i18n.get(ColonyMsg.schoolSection));
        ((Label) dockDetail.lookup("#colony-outside-title"))
                .setText(i18n.get(ColonyMsg.overviewPeople));
        repaint();
    }
}
