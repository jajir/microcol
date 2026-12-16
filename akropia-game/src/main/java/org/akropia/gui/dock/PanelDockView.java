package org.akropia.gui.dock;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.image.ButtonIcon;
import java.util.Optional;
import java.util.function.Consumer;

import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.UnitTypes;
import org.akropia.gui.Loc;
import org.akropia.i18n.I18n;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.model.Unit;
import org.akropia.model.unit.UnitWithCargo;

import com.google.common.base.Preconditions;

import javafx.beans.value.ObservableValue;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Label;
import javafx.scene.control.ContentDisplay;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class PanelDockView implements JavaFxComponent {

    public static final String SHIP_IN_PORT_STYLE = "paneShip";

    private final ImageProvider imageProvider;

    private final HBox panelShips;

    private final ToggleGroup toggleGroup;

    private final VBox mainPanel;

    private Consumer<Optional<UnitWithCargo>> onSelectedUnitWasChanged;

    private boolean harborLayout;

    private boolean includeWagons;
    private I18n i18n;
    private final Label cargoTitle = new Label();
    private final Region crates;
    private boolean updatingShips;

    public PanelDockView(final ImageProvider imageProvider,
            final PanelDockCratesPresenter panelDockCratesPresenter) {
        this.imageProvider = Preconditions.checkNotNull(imageProvider);

        toggleGroup = new ToggleGroup();
        toggleGroup.selectedToggleProperty()
                .addListener(this::onToggleGroupWasChanged);

        panelShips = new HBox();
        panelShips.getStyleClass().add("ships");

        crates = panelDockCratesPresenter.getContent();
        mainPanel = new VBox(panelShips, crates);
        // Empty dock space must not intercept the colony buildings below it.
        mainPanel.setPickOnBounds(false);
        mainPanel.getStyleClass().add("panel-dock");
    }

    @SuppressWarnings("unused")
    private void onToggleGroupWasChanged(
            final ObservableValue<? extends Toggle> object,
            final Toggle oldValue, final Toggle newValue) {
        if (harborLayout && !updatingShips && newValue == null
                && oldValue != null) {
            toggleGroup.selectToggle(oldValue);
            return;
        }
        updateCargoTitle();
        if (onSelectedUnitWasChanged != null) {
            if (toggleGroup.getSelectedToggle() == null) {
                onSelectedUnitWasChanged.accept(Optional.empty());
            } else {
                onSelectedUnitWasChanged.accept(getSelectedShip());
            }
        }
    }

    /**
     * Set the visibility of ships and cargo slots.
     *
     * @param isVisible whether the dock is visible
     */
    void setVisible(final boolean isVisible) {
        mainPanel.setVisible(isVisible || harborLayout);
    }

    void cleanShips() {
        updatingShips = true;
        try {
            toggleGroup.selectToggle(null);
            toggleGroup.getToggles().clear();
            panelShips.getChildren().clear();
        } finally {
            updatingShips = false;
        }
        updateCargoTitle();
    }

    void enableHarborLayout(final boolean includeWagons) {
        harborLayout = true;
        this.includeWagons = includeWagons;
        mainPanel.getChildren().remove(crates);
        final ScrollPane scroll = new ScrollPane(panelShips);
        scroll.setId("europe-dock-scroll");
        scroll.getStyleClass().add("harbor-scroll");
        scroll.setFitToHeight(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        panelShips.setMinWidth(Region.USE_PREF_SIZE);
        cargoTitle.setId("europe-cargo-title");
        final VBox cargo = new VBox(crates);
        crates.getStyleClass().add("cargo-slots");
        cargo.getStyleClass().add("harbor-cargo");
        scroll.setMinWidth(0);
        scroll.setPrefViewportWidth(60);
        crates.visibleProperty()
                .bind(toggleGroup.selectedToggleProperty().isNotNull());
        cargo.visibleProperty().bind(crates.visibleProperty());
        cargo.managedProperty().bind(crates.visibleProperty());
        if (includeWagons) {
            scroll.visibleProperty().bind(javafx.beans.binding.Bindings
                    .isNotEmpty(panelShips.getChildren()));
            scroll.managedProperty().bind(scroll.visibleProperty());
            crates.managedProperty().bind(crates.visibleProperty());
            mainPanel.getChildren().setAll(cargoTitle, scroll, cargo);
        } else {
            mainPanel.getChildren().setAll(scroll, cargo);
        }
    }

    void updateLanguage(final I18n i18n) {
        this.i18n = i18n;
        updateCargoTitle();
    }

    private String shipLabel(final UnitWithCargo ship) {
        return (i18n == null ? ship.getType().name()
                : UnitTypes.label(i18n, ship)) + " #" + ship.getId();
    }

    private void updateCargoTitle() {
        if (includeWagons && i18n != null) {
            cargoTitle.setText(getSelectedShip().map(
                    ship -> i18n.get(Loc.selectedCarrierCargo, shipLabel(ship)))
                    .orElseGet(() -> panelShips.getChildren().isEmpty() ? i18n
                            .get(org.akropia.gui.screen.colony.ColonyMsg.emptyHarbor)
                            : i18n.get(Loc.selectCarrierCargo)));
        }
    }

    void addShip(final UnitWithCargo ship) {
        final ToggleButton toggleButtonShip = ActionButtons
                .toggle(ButtonIcon.SHIP);
        final javafx.scene.image.ImageView icon = new javafx.scene.image.ImageView(
                imageProvider.getUnitImage(ship));
        icon.setFitWidth(harborLayout ? 45 : 32);
        icon.setFitHeight(harborLayout ? 45 : 32);
        icon.setPreserveRatio(true);
        icon.setMouseTransparent(true);
        toggleButtonShip.getStyleClass().add(SHIP_IN_PORT_STYLE);
        toggleButtonShip.setGraphic(icon);
        toggleButtonShip.setToggleGroup(toggleGroup);
        toggleButtonShip.setUserData(ship);
        if (harborLayout) {
            toggleButtonShip.setId("europe-dock-ship-" + ship.getId());
            toggleButtonShip.getStyleClass().add("harbor-unit");
            toggleButtonShip.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
            toggleButtonShip.setAccessibleText(shipLabel(ship));
            if (!includeWagons && ship.getCargo().getSlots().stream()
                    .anyMatch(slot -> slot.getUnit().orElse(
                            null) instanceof org.akropia.model.unit.UnitTreasure)) {
                toggleButtonShip.getStyleClass().add("carries-treasure");
            }
            toggleButtonShip.setMinWidth(Region.USE_PREF_SIZE);
        }
        panelShips.getChildren().add(toggleButtonShip);
    }

    public void selectShip(final Optional<UnitWithCargo> oSelectedShip) {
        if (oSelectedShip.isPresent()) {
            final UnitWithCargo selectedShip = oSelectedShip.get();
            panelShips.getChildren().forEach(node -> {
                final ToggleButton button = (ToggleButton) node;
                final UnitWithCargo ship = (UnitWithCargo) button.getUserData();
                button.setSelected(selectedShip.equals(ship));
            });
        }
        if (toggleGroup.getSelectedToggle() == null) {
            if (!panelShips.getChildren().isEmpty()) {
                final ToggleButton button = (ToggleButton) panelShips
                        .getChildren().get(0);
                button.setSelected(true);
            }
        }
    }

    public Optional<UnitWithCargo> getSelectedShip() {
        if (toggleGroup.getSelectedToggle() == null) {
            return Optional.empty();
        }
        return Optional.of(
                (UnitWithCargo) toggleGroup.getSelectedToggle().getUserData());
    }

    @Override
    public Region getContent() {
        return mainPanel;
    }

    void setOnSelectedUnitWasChanged(
            final Consumer<Optional<UnitWithCargo>> onSelectedUnitWasChanged) {
        this.onSelectedUnitWasChanged = onSelectedUnitWasChanged;
    }

}
