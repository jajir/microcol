package org.akropia.gui.screen.europe;

import static org.akropia.gui.Tile.TILE_WIDTH_IN_PX;

import java.util.Optional;

import org.akropia.gui.LocalizationHelper;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.dialog.DialogMessage;
import org.akropia.gui.dialog.DialogOrdainMissionary;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.util.BackgroundHighlighter;
import org.akropia.gui.util.ClipboardEval;
import org.akropia.gui.util.From;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.Repaintable;
import org.akropia.gui.util.UpdatableLanguage;
import org.akropia.i18n.I18n;
import org.akropia.model.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;

import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.control.ScrollPane;

/**
 * Panels shows list of people already recruited. People from this panel could
 * be immediately embark.
 */
public final class PanelPortPier
        implements JavaFxComponent, UpdatableLanguage, Repaintable {

    private final Logger logger = LoggerFactory.getLogger(PanelPortPier.class);

    private final GameModelController gameModelController;

    private final EuropeCallback europeDialog;

    private final ImageProvider imageProvider;

    private final EventBus eventBus;

    private final I18n i18n;

    private final DialogEuropeEquipment equipmentDialog;
    private final DialogMessage orderMessage;
    private final DialogOrdainMissionary ordinationDialog;
    private final LocalizationHelper unitLabels;

    private final Pane panelUnits;
    private final ScrollPane scroll;

    @Inject
    public PanelPortPier(final GameModelController gameModelController,
            final EuropeCallback europeDialogCallback,
            final ImageProvider imageProvider, final EventBus eventBus,
            final I18n i18n, final DialogEuropeEquipment equipmentDialog,
            final DialogMessage orderMessage,
            final DialogOrdainMissionary ordinationDialog,
            final LocalizationHelper unitLabels) {
        this.unitLabels = unitLabels;
        this.orderMessage = orderMessage;
        this.ordinationDialog = Preconditions.checkNotNull(ordinationDialog);
        this.gameModelController = Preconditions
                .checkNotNull(gameModelController);
        this.europeDialog = Preconditions.checkNotNull(europeDialogCallback);
        this.imageProvider = Preconditions.checkNotNull(imageProvider);
        this.eventBus = Preconditions.checkNotNull(eventBus);
        this.i18n = Preconditions.checkNotNull(i18n);
        this.equipmentDialog = Preconditions.checkNotNull(equipmentDialog);
        panelUnits = new HBox();
        panelUnits.getStyleClass().add("panel-port-pier");
        final BackgroundHighlighter backgroundHighlighter = new BackgroundHighlighter(
                panelUnits, this::isItCorrectObject);
        panelUnits.setOnDragEntered(backgroundHighlighter::onDragEntered);
        panelUnits.setOnDragExited(backgroundHighlighter::onDragExited);
        panelUnits.setOnDragOver(this::onDragOver);
        panelUnits.setOnDragDropped(this::onDragDropped);
        panelUnits.setMinHeight(TILE_WIDTH_IN_PX);
        panelUnits.setOnMouseEntered(this::onMouseEntered);
        panelUnits.setOnMouseExited(this::onMouseExited);
        scroll = new ScrollPane(panelUnits);
        scroll.setId("europe-pier-scroll");
        scroll.getStyleClass().add("harbor-scroll");
        scroll.setFitToHeight(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        panelUnits.minWidthProperty().bind(scroll.widthProperty().subtract(4));
    }

    private void onMouseEntered(
            @SuppressWarnings("unused") final MouseEvent event) {
        eventBus.post(new StatusBarMessageEvent(i18n.get(Europe.statusBarPier),
                Source.EUROPE));
    }

    private void onMouseExited(
            @SuppressWarnings("unused") final MouseEvent event) {
        eventBus.post(new StatusBarMessageEvent(Source.EUROPE));
    }

    @Override
    public void repaint() {
        panelUnits.getChildren().clear();
        gameModelController.getModel().getEurope().getPier()
                .getUnits(gameModelController.getHumanPlayer())
                .forEach(unit -> panelUnits.getChildren()
                        .add(new PanelPortPierUnit(unit, imageProvider,
                                equipmentDialog, i18n, europeDialog,
                                gameModelController, orderMessage,
                                ordinationDialog, unitLabels)));
    }

    boolean isEmpty() {
        return panelUnits.getChildren().isEmpty();
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        // panelUnits.setTitle(i18n.get(Europe.europePier));
    }

    private void onDragOver(final DragEvent event) {
        if (isItCorrectObject(event.getDragboard())) {
            event.acceptTransferModes(TransferMode.MOVE);
            event.consume();
        }
    }

    private void onDragDropped(final DragEvent event) {
        logger.debug("Object was dropped on ship cargo slot.");
        final Optional<Unit> oUnit = ClipboardEval
                .make(gameModelController.getModel(), event.getDragboard())
                .getUnit();
        if (oUnit.isPresent()) {
            try {
                oUnit.get().placeToEuropePortPier();
            } catch (IllegalStateException rejected) {
                event.setDropCompleted(false);
                event.consume();
                gameModelController.showPassengerTransferRejection();
                return;
            }
            europeDialog.repaintAfterGoodMoving();
            event.acceptTransferModes(TransferMode.MOVE);
            event.setDropCompleted(true);
            event.consume();
        }
    }

    private boolean isItCorrectObject(final Dragboard db) {
        return ClipboardEval.make(gameModelController.getModel(), db)
                .filterUnit(Unit::canDisembarkToEuropePier)
                .filterFrom(from -> From.VALUE_FROM_EUROPE_PORT_PIER != from
                        && From.VALUE_FROM_EUROPE_SHOP != from)
                .isNotEmpty();
    }

    @Override
    public Region getContent() {
        return scroll;
    }

}
