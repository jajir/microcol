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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.ColumnConstraints;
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

    private final Label goodsLegend = new Label();
    private final java.util.Map<String, Label> headings = new java.util.HashMap<>();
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
        dockDetail.getChildren().addAll(heading("depot"),
                panelDock.getContent(), outsideArea);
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
        final GridPane management = threeColumns(schoolCard, dockDetail,
                constructionCard);
        management.setId("colony-management");
        overview.getChildren().addAll(addSection("area", detail), management);
        final HBox stockHeader = heading("goods");
        goodsLegend.setId("colony-stock-legend");
        goodsLegend.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(goodsLegend, Priority.ALWAYS);
        stockHeader.getChildren().addAll(goodsLegend,
                buttons.getExportsButton());
        final VBox stock = new VBox(8, stockHeader, goods.getContent());
        stock.getStyleClass().add("colony-stock");
        final VBox buildings = new VBox(8, heading("buildings"),
                colonyStructures.getContent());
        final Label compactPolitics = new Label();
        compactPolitics.textProperty().bind(politics.textProperty());
        compactPolitics.visibleProperty()
                .bind(politics.visibleProperty().not());
        compactPolitics.managedProperty()
                .bind(compactPolitics.visibleProperty());
        compactPolitics.getStyleClass().add("colony-support");
        // The ruled headings use 8 px of the existing 20 px section gap.
        VBox.setMargin(compactPolitics, new Insets(0, 0, 8, 0));
        mainPanel = new VBox(12, compactPolitics, buildings, stock, overview);
        mainPanel.getStyleClass().add("colony-layout");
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

    static GridPane threeColumns(final Region left, final Region middle,
            final Region right) {
        final GridPane row = new GridPane();
        row.setHgap(16);
        row.addRow(0, left, middle, right);
        for (Region card : java.util.List.of(left, middle, right)) {
            final ColumnConstraints column = new ColumnConstraints(320, 320,
                    Double.MAX_VALUE);
            column.setPercentWidth(100.0 / 3);
            row.getColumnConstraints().add(column);
            GridPane.setValignment(card, javafx.geometry.VPos.TOP);
        }
        return row;
    }

    Label getPolitics() {
        return politics;
    }

    private HBox heading(final String key) {
        final Label label = new Label();
        headings.put(key, label);
        label.setId("colony-title-" + key);
        label.getStyleClass().add("colony-heading");
        label.setMinWidth(Region.USE_PREF_SIZE);
        final HBox header = new HBox(12, label);
        if (!"buildings".equals(key)) {
            header.getStyleClass().add("colony-rule");
        }
        header.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        header.setMinHeight(Region.USE_PREF_SIZE);
        return header;
    }

    private VBox addSection(final String key, final Region body) {
        final HBox header = heading(key);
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
        headings.get("buildings")
                .setText(i18n.get(ColonyMsg.structuresSection));
        headings.get("depot").setText(i18n.get(ColonyMsg.harborSection));
        headings.get("goods").setText(i18n.get(ColonyMsg.stockSection));
        goodsLegend.setText(i18n.get(ColonyMsg.stockLegend));
        headings.get("area").setText(i18n.get(ColonyMsg.overviewArea));
        headings.get("construction")
                .setText(i18n.get(ColonyMsg.buildingSection));
        headings.get("school").setText(i18n.get(ColonyMsg.schoolSection));
        sections.get("construction").setText(i18n.get(
                org.akropia.gui.screen.colony.buildingqueue.ConstructionText.plan));

        sections.get("school").setText(i18n.get(EducationText.teaching));
        ((Label) dockDetail.lookup("#colony-outside-title"))
                .setText(i18n.get(ColonyMsg.overviewPeople));
        repaint();
    }
}
