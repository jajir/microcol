package org.akropia.gui.screen.europe;

import java.util.Optional;
import org.akropia.gui.UnitTypes;
import org.akropia.model.GoodsType;
import org.akropia.model.unit.Ship;
import org.akropia.model.unit.UnitTreasure;
import org.akropia.model.unit.UnitWithCargo;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.util.InGamePage;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.Repaintable;
import org.akropia.gui.util.UpdatableLanguage;
import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.image.ImageProvider;
import org.akropia.i18n.I18n;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Region;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;

/**
 * Panel with Europe port.
 */
@Singleton
public final class EuropePanel
        implements JavaFxComponent, UpdatableLanguage, Repaintable {

    private final EuropeButtonsPanel europeButtonsPanel;

    private final VBox mainPanel = new VBox(26);
    private final Label pending = new Label();
    private final Label servicesTitle = new Label();
    private final Label cargoCount = new Label();
    private final Label identity = new Label();
    private final Label emptyDock = new Label();
    private final Label emptyPier = new Label();
    private final ImageView colonies;
    private final ImageView homePort;
    private final ImageView shipIcon = new ImageView();
    private final HBox order = new HBox(12);
    private final GridPane sections = new GridPane();
    private final VBox services;
    private final ImageProvider images;

    private final Label immigration = new Label();
    private final Label dockTitle = new Label();
    private final Label pierTitle = new Label();
    private final Button depart = ActionButtons.button(ButtonIcon.BACK);

    private final GameModelController controller;

    private final I18n i18n;

    private final PanelDockEurope europeDock;

    private final PanelHighSeas<Europe> shipsTravelingToNewWorld;

    private final PanelHighSeas<Europe> shipsTravelingToEurope;

    private final PanelPortPier panelPortPier;

    private final PanelEuropeGoods panelGoods;

    private final BooleanProperty propertyShiftWasPressed;

    @Inject
    public EuropePanel(final GameModelController gameModelController,
            final PanelHighSeas<Europe> shipsTravelingToNewWorld,
            final PanelHighSeas<Europe> shipsTravelingToEurope,
            final PanelPortPier panelPortPier,
            final PanelEuropeGoods panelEuropeGoods,
            final EuropeButtonsPanel europeButtonsPanel,
            final EventBus eventBus, final I18n i18n,
            final PanelDockEurope panelDockEurope,
            final ImageProvider imageProvider) {
        this.europeButtonsPanel = europeButtonsPanel;
        this.controller = gameModelController;
        this.i18n = i18n;
        propertyShiftWasPressed = new SimpleBooleanProperty(false);
        Preconditions.checkNotNull(gameModelController);
        this.panelPortPier = Preconditions.checkNotNull(panelPortPier);
        this.europeDock = Preconditions.checkNotNull(panelDockEurope);

        this.shipsTravelingToEurope = Preconditions
                .checkNotNull(shipsTravelingToEurope);
        this.shipsTravelingToEurope.setShownShipsTravelingToEurope(true);
        this.shipsTravelingToEurope.setTitleKey(Europe.shipsTravelingToEurope);
        this.shipsTravelingToEurope
                .setOnMouseEnteredKey(Europe.statusBarShipsToEurope);
        this.shipsTravelingToEurope.addStyle("to-europe");
        this.shipsTravelingToNewWorld = Preconditions
                .checkNotNull(shipsTravelingToNewWorld);
        this.shipsTravelingToNewWorld.setShownShipsTravelingToEurope(false);
        this.shipsTravelingToNewWorld
                .setTitleKey(Europe.shipsTravelingToNewWorld);
        this.shipsTravelingToNewWorld
                .setOnMouseEnteredKey(Europe.statusBarShipsToNewWorld);
        this.shipsTravelingToNewWorld.addStyle("to-new-world");

        depart.setId("europe-depart");
        // Preserve the full action label. The ship name can use a second line.
        depart.setMinWidth(Region.USE_PREF_SIZE);
        images = imageProvider;
        depart.setOnAction(event -> europeDock.getSelectedShip()
                .ifPresent(shipsTravelingToNewWorld::depart));
        europeDock.setSelectionListener(this::showSelection);

        europeDock.getContent().setOnMouseEntered(e -> {
            eventBus.post(new StatusBarMessageEvent(
                    i18n.get(Europe.statusBarEuropeDock), Source.EUROPE));
        });
        europeDock.getContent().setOnMouseExited(event -> eventBus
                .post(new StatusBarMessageEvent(Source.EUROPE)));

        this.panelGoods = Preconditions.checkNotNull(panelEuropeGoods);

        mainPanel.getStyleClass().add("europe-harbor");
        // The page must scroll instead of squeezing the market behind the
        // footer.
        mainPanel.setMinHeight(Region.USE_PREF_SIZE);
        mainPanel.setId("europe-harbor-scene");

        immigration.setId("immigration-progress");
        final ImageView torch = new ImageView(
                images.getGoodsTypeImage(GoodsType.TORCHES));
        torch.setFitWidth(24);
        torch.setFitHeight(24);
        immigration.setGraphic(torch);
        immigration.setMinWidth(Region.USE_PREF_SIZE);
        pending.setId("europe-pending");
        pending.setWrapText(true);
        pending.visibleProperty().bind(pending.textProperty().isNotEmpty());
        pending.managedProperty().bind(pending.visibleProperty());

        final VBox voyages = new VBox(4, shipsTravelingToEurope.getContent(),
                shipsTravelingToNewWorld.getContent());
        voyages.setMinWidth(0);
        HBox.setHgrow(voyages, javafx.scene.layout.Priority.ALWAYS);
        colonies = coast("colonies", 196);
        homePort = coast("harbor", 346);
        final HBox panorama = new HBox(8, colonies, voyages, homePort);
        panorama.setAlignment(Pos.BOTTOM_CENTER);

        dockTitle.setId("europe-dock-count");
        pierTitle.setId("europe-pier-count");
        cargoCount.setId("europe-cargo-count");
        cargoCount.visibleProperty()
                .bind(cargoCount.textProperty().isNotEmpty());
        cargoCount.managedProperty().bind(cargoCount.visibleProperty());
        shipIcon.setFitHeight(32);
        shipIcon.setFitWidth(32);
        identity.setGraphic(shipIcon);
        identity.setId("europe-cargo-title");
        identity.setMinWidth(0);
        identity.setTextOverrun(
                javafx.scene.control.OverrunStyle.CENTER_ELLIPSIS);
        identity.setWrapText(true);
        identity.setMaxHeight(56);
        depart.managedProperty().bind(order.visibleProperty());
        order.getChildren().addAll(identity, depart);
        order.setAlignment(Pos.CENTER_LEFT);
        order.managedProperty().bind(order.visibleProperty());
        order.setId("europe-order");
        final VBox dock = new VBox(10, new HarborHeading(dockTitle, cargoCount),
                withPlaceholder(europeDock.getContent(), emptyDock), order);
        dock.setId("europe-dock");
        final HBox hiring = new HBox(8, europeButtonsPanel.getButtonRecruit(),
                europeButtonsPanel.getButtonBuyUnit());
        final VBox pier = new VBox(10, new HarborHeading(pierTitle),
                withPlaceholder(panelPortPier.getContent(), emptyPier), hiring);
        pier.setId("europe-quay");
        services = new VBox(16, new HarborHeading(servicesTitle),
                europeButtonsPanel.getButtonRepairs(),
                europeButtonsPanel.getButtonTreasure());
        services.setId("europe-services");
        sections.setHgap(24);
        GridPane.setValignment(dock, javafx.geometry.VPos.TOP);
        GridPane.setValignment(pier, javafx.geometry.VPos.TOP);
        GridPane.setValignment(services, javafx.geometry.VPos.TOP);
        sections.addRow(0, dock, pier, services);
        sections.getColumnConstraints().addAll(new ColumnConstraints(),
                new ColumnConstraints());
        mainPanel.getChildren().addAll(pending, panorama, sections,
                panelGoods.getContent());
    }

    private ImageView coast(final String name, final int width) {
        final ImageView coast = new ImageView(
                images.getImage("europe-" + name + ".png"));
        coast.setId("europe-" + name);
        coast.setPreserveRatio(true);
        // Keep room for a scrollable ship and a complete destination at 900 px.
        coast.fitWidthProperty().bind(javafx.beans.binding.Bindings.min(width,
                mainPanel.widthProperty().multiply(width / 1024.0)));
        // Keep the hint steady across transparent gaps in the drawing.
        coast.setPickOnBounds(true);
        return coast;
    }

    void bindCoastHints(final InGamePage page) {
        page.bindStatusHint(colonies);
        page.bindStatusHint(homePort);
    }

    private static StackPane withPlaceholder(final Region content,
            final Label placeholder) {
        placeholder.setMouseTransparent(true);
        placeholder.getStyleClass().add("harbor-placeholder");
        final StackPane stack = new StackPane(content, placeholder);
        stack.setAlignment(Pos.CENTER_LEFT);
        return stack;
    }

    Label getImmigration() {
        return immigration;
    }

    private void showSelection(final Optional<UnitWithCargo> selection) {
        emptyDock.setVisible(selection.isEmpty());
        order.setVisible(selection.isPresent());
        depart.setDisable(selection.isEmpty());
        identity.setText(selection
                .map(ship -> UnitTypes.label(i18n, ship) + " #" + ship.getId())
                .orElse(""));
        shipIcon.setImage(selection.map(images::getUnitImage).orElse(null));
        cargoCount.setText(selection.map(ship -> {
            final var slots = ship.getCargo().getSlots();
            return i18n.get(Europe.harborCargo,
                    slots.stream().filter(slot -> !slot.isEmpty()).count(),
                    slots.size());
        }).orElse(""));
    }

    private static void display(final Region node, final boolean visible) {
        node.setManaged(visible);
        node.setVisible(visible);
    }

    private void updateServices() {
        final var units = controller.getHumanPlayer().getAllUnits();
        final long damaged = units.stream().filter(Ship.class::isInstance)
                .map(Ship.class::cast).filter(Ship::isDamaged).count();
        final boolean treasure = units.stream()
                .filter(UnitTreasure.class::isInstance)
                .anyMatch(unit -> controller.getModel()
                        .quoteTreasureRedemption(unit, null).isPresent());
        final Button repairs = europeButtonsPanel.getButtonRepairs();
        repairs.setText(i18n.get(Europe.repairsOpen) + " (" + damaged + ")");
        display(repairs, damaged > 0);
        display(europeButtonsPanel.getButtonTreasure(), treasure);
        final boolean hasServices = damaged > 0 || treasure;
        display(services, hasServices);
        final var columns = sections.getColumnConstraints();
        columns.get(0).setPercentWidth(hasServices ? 44 : 55);
        columns.get(1).setPercentWidth(hasServices ? 31 : 45);
        if (hasServices && columns.size() == 2) {
            final ColumnConstraints office = new ColumnConstraints();
            office.setPercentWidth(25);
            columns.add(office);
        } else if (!hasServices && columns.size() == 3) {
            columns.remove(2);
        }
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        colonies.setAccessibleText(i18n.get(Europe.statusBarColonies));
        homePort.setAccessibleText(i18n.get(Europe.statusBarHomePort));
        depart.setText(i18n.get(Europe.sailToNewWorld));
        dockTitle.setText(i18n.get(Europe.harborDock));
        pierTitle.setText(i18n.get(Europe.harborPier));
        servicesTitle.setText(i18n.get(Europe.harborServices));
        emptyDock.setText(i18n.get(Europe.emptyDock));
        emptyPier.setText(i18n.get(Europe.emptyPier));
        europeButtonsPanel.updateLanguage(i18n);
        shipsTravelingToNewWorld.updateLanguage(i18n);
        shipsTravelingToEurope.updateLanguage(i18n);
        panelGoods.updateLanguage(i18n);
        panelPortPier.updateLanguage(i18n);
        europeDock.updateLanguage(i18n);
    }

    @Override
    public void repaint() {
        final org.akropia.model.Player player = controller.getHumanPlayer();
        final boolean earnedChoice = controller.getModel()
                .isAwaitingImmigrationChoice();
        final boolean taxChoice = controller.getModel().isAwaitingTaxDecision();
        final boolean pendingChoice = earnedChoice || taxChoice;
        europeDock.getContent().setDisable(pendingChoice);
        order.setDisable(pendingChoice);
        shipsTravelingToEurope.getContent().setDisable(pendingChoice);
        shipsTravelingToNewWorld.getContent().setDisable(pendingChoice);
        panelPortPier.getContent().setDisable(pendingChoice);
        panelGoods.getContent().setDisable(pendingChoice);
        // A declared nation's home port is closed to hiring and purchases
        // (R-0187); the model refuses them too.
        final boolean closed = !player.canTradeInEurope();
        europeButtonsPanel.getButtonBuyUnit()
                .setDisable(pendingChoice || closed);
        europeButtonsPanel.getButtonRecruit().setDisable(taxChoice || closed);
        europeButtonsPanel.getButtonTax().setVisible(taxChoice);
        europeButtonsPanel.getButtonTax().setManaged(taxChoice);
        final boolean backTaxes = !player.getTaxArrears().isEmpty();
        europeButtonsPanel.getButtonBackTax().setVisible(backTaxes);
        europeButtonsPanel.getButtonBackTax().setManaged(backTaxes);
        europeButtonsPanel.getButtonBackTax()
                .setDisable(pendingChoice || !player.canTradeInEurope());
        europeButtonsPanel.getButtonRecruit().setText(i18n
                .get(earnedChoice ? Europe.earnedOpen : Europe.recruitOpen));
        immigration.setText(i18n.get(Europe.immigrationProgress,
                player.getImmigrationTorches(), player.getImmigrationTarget()));
        pending.setText(taxChoice ? i18n.get(Europe.taxPending)
                : player.hasPendingImmigrant()
                        ? i18n.get(earnedChoice ? Europe.earnedPending
                                : Europe.immigrationPending)
                        : "");
        europeDock.repaint();
        shipsTravelingToEurope.repaint();
        shipsTravelingToNewWorld.repaint();
        panelPortPier.repaint();
        panelGoods.repaint();
        updateCounts();
    }

    public void repaintAfterGoodMoving() {
        europeDock.repaintCurrectShipsCrates();
        panelPortPier.repaint();
        updateCounts();
    }

    private void updateCounts() {
        showSelection(europeDock.getSelectedShip());
        emptyPier.setVisible(panelPortPier.isEmpty());
        updateServices();
    }

    public BooleanProperty getPropertyShiftWasPressed() {
        return propertyShiftWasPressed;
    }

    @Override
    public Region getContent() {
        return mainPanel;
    }

}
