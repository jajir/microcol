package org.akropia.gui.screen.colony;

import static org.akropia.gui.Tile.TILE_WIDTH_IN_PX;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.akropia.gui.Point;
import org.akropia.gui.dialog.NativeLandDialog;
import org.akropia.gui.dialog.DialogMessage;
import org.akropia.gui.dialog.NativeLandGuard;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.i18n.I18n;
import org.akropia.gui.util.ClipboardEval;
import org.akropia.gui.util.ClipboardWritter;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.FontService;
import org.akropia.gui.util.PaintService;
import org.akropia.model.Colony;
import org.akropia.model.ColonyField;
import org.akropia.model.ColonyJobChoice;
import org.akropia.model.Direction;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.model.NativeLandStatus;
import org.akropia.model.Terrain;
import org.akropia.model.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.application.Platform;
import javafx.geometry.Bounds;
import javafx.geometry.VPos;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ContextMenu;
import javafx.scene.image.Image;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import org.akropia.gui.GoodsTypeName;
import org.akropia.gui.UnitTypes;
import org.akropia.gui.LocalizationHelper;
import org.akropia.model.Location;
import javafx.scene.paint.Color;
import javafx.scene.text.TextAlignment;

/**
 * Show 3 x 3 tiles occupied by colony. User can assign worker to work outside
 * of colony.
 */
@Singleton
public final class PanelColonyFields implements JavaFxComponent {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    private final Logger logger = LoggerFactory
            .getLogger(PanelColonyFields.class);

    private final Canvas canvas;

    private Colony colony;

    private final ImageProvider imageProvider;

    private final GameModelController gameModelController;

    private final ClickableArea clickableArea = new ClickableArea();

    private final PanelOutsideColony outsideColony;

    private final ContextMenu contextMenu;

    private final PaintService paintService;

    private final EventBus eventBus;

    private final NativeLandGuard nativeLand;
    private final DialogMessage dropMessage;

    private final javafx.scene.layout.FlowPane mainPanel = new javafx.scene.layout.FlowPane(
            10, 16);
    private final Label detailTitle = new Label();
    private final Canvas preview = new Canvas(TILE_WIDTH_IN_PX,
            TILE_WIDTH_IN_PX);
    private final Label tileName = new Label();
    private final Label workerName = new Label();
    private final Label workerState = new Label();
    private final Label unitsTitle = new Label();
    private final Label activityTitle = new Label();
    private final Label noUnits = new Label();
    private final ListView<Unit> units = new ListView<>();
    private Unit selectedUnit;
    private Unit workingUnit;
    private Location unitSelectionLocation;
    private boolean refreshingUnits;
    private final Label yield = new Label();
    private final VBox output = new VBox(3);
    private final Label productHeader = new Label();
    private final Label yieldHeader = new Label();
    private final Label tileInfo = new Label();
    private final VBox production;
    private int selectedX = 1;
    private int selectedY = 1;

    private final I18n i18n;

    @Inject
    PanelColonyFields(final ImageProvider imageProvider,
            final GameModelController gameModelController,
            final PaintService paintService, final EventBus eventBus,
            final I18n i18n, final FontService fontService,
            final NativeLandGuard nativeLand, final DialogMessage dropMessage,
            final PanelOutsideColony outsideColony,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        this.unitLabels = unitLabels;
        this.outsideColony = Preconditions.checkNotNull(outsideColony);
        this.dropMessage = Preconditions.checkNotNull(dropMessage);
        this.nativeLand = Preconditions.checkNotNull(nativeLand);
        this.i18n = Preconditions.checkNotNull(i18n);
        this.imageProvider = Preconditions.checkNotNull(imageProvider);
        this.gameModelController = Preconditions
                .checkNotNull(gameModelController);
        this.paintService = Preconditions.checkNotNull(paintService);
        this.eventBus = Preconditions.checkNotNull(eventBus);
        eventBus.register(this);
        final int size = 3 * TILE_WIDTH_IN_PX;

        canvas = new Canvas(size, size);
        canvas.setId("colony-field-map");
        canvas.setFocusTraversable(true);
        canvas.setOnKeyPressed(event -> {
            final KeyCode code = event.getCode();
            if (code == KeyCode.LEFT)
                selectedX = Math.max(0, selectedX - 1);
            else if (code == KeyCode.RIGHT)
                selectedX = Math.min(2, selectedX + 1);
            else if (code == KeyCode.UP)
                selectedY = Math.max(0, selectedY - 1);
            else if (code == KeyCode.DOWN)
                selectedY = Math.min(2, selectedY + 1);
            else if (code == KeyCode.ENTER || code == KeyCode.SPACE) {
                output.getChildren().stream()
                        .filter(node -> ((RadioButton) node).isSelected())
                        .findFirst().ifPresent(javafx.scene.Node::requestFocus);
                event.consume();
                return;
            } else
                return;
            unitSelectionLocation = null;
            paint(canvas.getGraphicsContext2D());
            refreshDetail();
            event.consume();
        });
        canvas.getGraphicsContext2D().setFont(fontService.getDefault(12));
        canvas.setOnDragOver(this::onDragOver);
        canvas.setOnDragDropped(this::onDragDropped);
        canvas.setOnDragExited(event -> clearMovementDropHint());
        canvas.setOnDragDone(event -> clearMovementDropHint());
        canvas.setOnDragDetected(this::onDragDetected);
        canvas.setOnMousePressed(this::onMousePressed);
        canvas.setOnContextMenuRequested(this::onContextMenuRequested);

        contextMenu = new ContextMenu();
        contextMenu.getStyleClass().add("popup");
        contextMenu.setAutoHide(true);

        canvas.addEventHandler(MouseEvent.MOUSE_PRESSED, event -> {
            canvas.requestFocus();
        });
        canvas.addEventHandler(javafx.scene.input.KeyEvent.KEY_PRESSED,
                event -> {
                    Platform.runLater(this::revealProduction);
                });
        workerName.setMinHeight(Region.USE_PREF_SIZE);
        final Region headerSpace = new Region();
        HBox.setHgrow(headerSpace, Priority.ALWAYS);
        final HBox columns = new HBox(8, productHeader, headerSpace,
                yieldHeader);
        columns.getStyleClass().add("field-output-header");
        production = new VBox(4, columns, output);
        production.setMaxWidth(Double.MAX_VALUE);
        production.setOnMouseEntered(
                event -> eventBus.post(new StatusBarMessageEvent(
                        i18n.get(ColonyMsg.outputHelp), Source.COLONY)));
        production.setOnMouseMoved(production.getOnMouseEntered());
        production.setOnMouseExited(event -> eventBus
                .post(new StatusBarMessageEvent(Source.COLONY)));
        final VBox detail = new VBox(6, detailTitle, preview, tileName,
                tileInfo, yield);
        detail.getStyleClass().add("tile-detail");
        final ScrollPane tileScroll = new ScrollPane(detail);
        tileScroll.setId("colony-field-detail-scroll");
        tileScroll.setFitToWidth(true);
        tileScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        tileScroll.setMinHeight(320);
        tileScroll.setPrefHeight(320);
        tileScroll.setMaxHeight(320);
        tileScroll.getStyleClass().add("colony-summary-scroll");
        VBox.setVgrow(tileScroll, Priority.ALWAYS);
        tileScroll.setMinWidth(220);
        tileScroll.setPrefWidth(220);
        tileScroll.setMaxWidth(220);
        final VBox left = new VBox(8, canvas);
        left.setAlignment(Pos.TOP_CENTER);
        left.setId("colony-field-left");
        left.setMinSize(160, 320);
        left.setPrefSize(160, 320);
        left.setMaxSize(160, 320);

        units.setId("colony-field-units");
        units.getStyleClass().add("field-unit-list");
        units.setMinHeight(0);
        units.setPrefHeight(280);
        VBox.setVgrow(units, Priority.ALWAYS);
        units.setPlaceholder(noUnits);
        units.setCellFactory(view -> new ListCell<>() {
            @Override
            protected void updateItem(final Unit unit, final boolean empty) {
                super.updateItem(unit, empty);
                setId(empty || unit == null ? null
                        : "colony-field-unit-" + unit.getId());
                textProperty().unbind();
                if (empty || unit == null) {
                    setText(null);
                } else {
                    unitLabels.bindText(textProperty(), () -> unit.getName()
                            .map(name -> name + "\n").orElse("")
                            + unitLabels.getUnitName(null, unit.getType(),
                                    unit.getId())
                            + (unit == workingUnit
                                    ? "\n" + i18n.get(ColonyMsg.fieldWorking)
                                    : ""));
                }
                setWrapText(true);
                setPrefWidth(0);
            }
        });
        units.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldUnit, unit) -> {
                    if (!refreshingUnits) {
                        selectedUnit = unit;
                        refreshDetail();
                    }
                });
        final ScrollPane productionScroll = new ScrollPane(production);
        productionScroll.setId("colony-field-production-scroll");
        productionScroll.setFitToWidth(true);
        productionScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        productionScroll.setMinHeight(0);
        productionScroll.getStyleClass().add("colony-summary-scroll");
        VBox.setVgrow(productionScroll, Priority.ALWAYS);
        final VBox selection = new VBox(6, unitsTitle, units);
        selection.setId("colony-field-selection");
        selection.setMinWidth(200);
        selection.setPrefWidth(220);
        final VBox activity = new VBox(6, activityTitle, workerName,
                workerState, productionScroll);
        activity.setId("colony-field-activity");
        activity.setMinWidth(280);
        activity.setPrefWidth(320);
        HBox.setHgrow(selection, Priority.ALWAYS);
        HBox.setHgrow(activity, Priority.ALWAYS);
        final HBox right = new HBox(10, selection, activity);
        right.setId("colony-field-right");
        right.setMinSize(510, 320);
        right.setPrefHeight(320);
        right.setMaxSize(Double.MAX_VALUE, 320);
        right.prefWidthProperty().bind(javafx.beans.binding.Bindings
                .when(mainPanel.widthProperty().greaterThanOrEqualTo(910))
                .then(mainPanel.widthProperty().subtract(400))
                .otherwise(mainPanel.widthProperty()));
        tileName.setWrapText(true);
        workerName.setWrapText(true);
        workerName.setMinHeight(Region.USE_PREF_SIZE);
        workerState.setWrapText(true);
        workerState.setMinHeight(Region.USE_PREF_SIZE);
        unitsTitle.setWrapText(true);
        unitsTitle.setMinHeight(42);
        activityTitle.setMinHeight(42);
        activityTitle.setId("colony-field-activity-title");
        yield.setWrapText(true);
        tileInfo.setWrapText(true);
        tileInfo.setId("colony-field-info");
        output.setId("colony-field-output");
        preview.setId("colony-field-preview");
        tileName.setId("colony-field-name");
        workerName.setId("colony-field-worker");
        workerState.setId("colony-field-worker-state");
        yield.setId("colony-field-yield");
        mainPanel.setId("colony-fields-panel");
        mainPanel.setMinWidth(0);
        mainPanel.getChildren().addAll(left, tileScroll, right);
        mainPanel.setRowValignment(javafx.geometry.VPos.TOP);
        mainPanel.setMaxHeight(Region.USE_PREF_SIZE);
        mainPanel.getStyleClass().add("colony-fields");
    }

    private Optional<Unit> fieldWorker(final ColonyField field) {
        if (field.isWorkedByAnotherColony()) {
            return Optional.empty();
        }
        return field.getUnit().or(() -> gameModelController.getModel()
                .getUnitsAt(field.getLocation()).stream()
                .filter(unit -> unit.getFishingColony().orElse(null) == colony)
                .findFirst());
    }

    private void onContextMenuRequested(final ContextMenuEvent event) {
        clickableArea.getDirection(fieldPoint(event.getX(), event.getY()))
                .map(loc -> colony.getColonyFieldInDirection(loc))
                .filter(field -> fieldWorker(field).isPresent()).ifPresent(
                        colonyField -> showContextMenuAtColonyField(colonyField,
                                event));
    }

    private void showContextMenuAtColonyField(final ColonyField colonyField,
            final ContextMenuEvent event) {
        final Unit expectedWorker = fieldWorker(colonyField).orElseThrow();
        eventBus.post(new ShowColonyUnitActionsEvent(canvas, event.getScreenX(),
                event.getScreenY(), expectedWorker, colony));
        event.consume();
    }

    @SuppressWarnings("unused")
    private void onMousePressed(final MouseEvent event) {
        canvas.requestFocus();
        selectedX = Math.min(2, Math.max(0, (int) (event.getX() / tileSize())));
        selectedY = Math.min(2, Math.max(0, (int) (event.getY() / tileSize())));
        unitSelectionLocation = null;
        paint(canvas.getGraphicsContext2D());
        refreshDetail();
        if (contextMenu.isShowing()) {
            contextMenu.hide();
        }
        // Keep the enclosing ScrollPane from taking keyboard focus.
        event.consume();
    }

    private void onDragDetected(final MouseEvent event) {
        logger.debug("Drag detected");
        final Optional<Direction> oLoc = clickableArea
                .getDirection(fieldPoint(event.getX(), event.getY()));
        oLoc.map(loc -> colony.getColonyFieldInDirection(loc))
                .filter(field -> fieldWorker(field).isPresent())
                .ifPresent(colonyField -> {
                    dragStartedAtColonyField(colonyField, oLoc.get());
                    event.consume();
                });
    }

    private void dragStartedAtColonyField(final ColonyField colonyField,
            final Direction direction) {
        final Unit unit = fieldWorker(colonyField).orElseThrow();
        final Image image = imageProvider.getUnitImage(unit);
        final Dragboard db = canvas.startDragAndDrop(TransferMode.MOVE);
        ClipboardWritter.make(db).addImage(image)
                .addTransferFromColonyField(direction.getVector()).addUnit(unit)
                .build();
    }

    private boolean movementDropHint;

    private void clearMovementDropHint() {
        if (movementDropHint) {
            movementDropHint = false;
            eventBus.post(new StatusBarMessageEvent(Source.COLONY));
        }
    }

    private void onDragOver(final DragEvent event) {
        clearMovementDropHint();
        if (clickableArea
                .isColonyCenter(fieldPoint(event.getX(), event.getY()))) {
            outsideColony.onDragOver(event);
            return;
        }
        final Optional<Unit> unit = ClipboardEval
                .make(gameModelController.getModel(), event.getDragboard())
                .getUnit();
        final Optional<ColonyField> field = clickableArea
                .getDirection(fieldPoint(event.getX(), event.getY()))
                .map(colony::getColonyFieldInDirection);
        if (unit.isPresent() && field.isPresent() && field.get()
                .canAccept(unit.get(), defaultGoods(field.get()))) {
            event.acceptTransferModes(TransferMode.MOVE);
            eventBus.post(new StatusBarMessageEvent(Source.COLONY));
        } else {
            // Accept the gesture so a refused release can explain the
            // rejection.
            if (unit.isPresent() && field.isPresent()) {
                event.acceptTransferModes(TransferMode.MOVE);
                movementDropHint = field.get().isWaitingForMovement(unit.get(),
                        defaultGoods(field.get()));
                eventBus.post(new StatusBarMessageEvent(
                        i18n.get(ColonyMsg.fieldDropRejected) + ". "
                                + i18n.get(
                                        dropProblem(field.get(), unit.get())),
                        Source.COLONY));
            }
        }
        event.consume();
    }

    private void onDragDropped(final DragEvent event) {
        clearMovementDropHint();
        if (clickableArea
                .isColonyCenter(fieldPoint(event.getX(), event.getY()))) {
            outsideColony.onDragDropped(event);
            return;
        }
        event.setDropCompleted(false);
        final Optional<Unit> unit = ClipboardEval
                .make(gameModelController.getModel(), event.getDragboard())
                .getUnit();
        clickableArea.getDirection(fieldPoint(event.getX(), event.getY()))
                .map(colony::getColonyFieldInDirection).ifPresent(field -> {
                    if (unit.isEmpty()) {
                        return;
                    }
                    if (!field.canAccept(unit.get(), defaultGoods(field))) {
                        final ColonyMsg reason = dropProblem(field, unit.get());
                        afterDrag(event, () -> showDropMessage(reason));
                        return;
                    }
                    // The land question comes only for a field the worker may
                    // take; any other drop is refused as before.
                    if (isUnpaidClaim(field)) {
                        // Ask after the drop gesture has finished; canceling
                        // leaves the worker where it was.
                        event.setDropCompleted(true);
                        afterDrag(event,
                                () -> placeAfterQuestion(unit.get(), field));
                        return;
                    }
                    if (place(unit.get(), field,
                            NativeLandDialog.Result.NOT_ASKED)) {
                        event.setDropCompleted(true);
                    } else {
                        final ColonyMsg reason = dropProblem(field, unit.get());
                        afterDrag(event, () -> showDropMessage(reason));
                    }
                });
        event.consume();
    }

    private GoodsType defaultGoods(final ColonyField field) {
        return GoodsType.GOOD_TYPES.stream().filter(field::canProduce)
                .findFirst().orElse(GoodsType.GRAIN);
    }

    private ColonyMsg dropProblem(final ColonyField field, final Unit unit) {
        return ColonyMsg.forWorkProblem(
                field.getAssignmentProblem(unit, defaultGoods(field)));
    }

    private void afterDrag(final DragEvent event, final Runnable action) {
        final javafx.scene.Node source = (javafx.scene.Node) event
                .getGestureSource();
        source.addEventHandler(DragEvent.DRAG_DONE,
                new javafx.event.EventHandler<DragEvent>() {
                    @Override
                    public void handle(final DragEvent done) {
                        source.removeEventHandler(DragEvent.DRAG_DONE, this);
                        Platform.runLater(action);
                    }
                });
    }

    private void showDropMessage(final ColonyMsg reason) {
        dropMessage.setText(i18n.get(ColonyMsg.fieldDropRejected),
                i18n.get(reason));
        dropMessage.showAndWait();
        if (reason != ColonyMsg.fieldInsufficientMovement) {
            eventBus.post(new StatusBarMessageEvent(
                    i18n.get(ColonyMsg.fieldDropRejected) + ". "
                            + i18n.get(reason),
                    Source.COLONY));
        }
    }

    private boolean isUnpaidClaim(final ColonyField field) {
        return gameModelController.getModel()
                .quoteNativeLand(gameModelController.getHumanPlayer(),
                        field.getLocation())
                .filter(quote -> quote.getStatus() == NativeLandStatus.UNPAID)
                .isPresent();
    }

    private void placeAfterQuestion(final Unit unit, final ColonyField field) {
        final NativeLandDialog.Result land = nativeLand.proceed(
                gameModelController.getModel(),
                gameModelController.getHumanPlayer(), field.getLocation());
        if (land != NativeLandDialog.Result.CANCELED) {
            if (!place(unit, field, land)) {
                showDropMessage(dropProblem(field, unit));
            }
        }
    }

    private boolean place(final Unit unit, final ColonyField field,
            final NativeLandDialog.Result land) {
        try {
            unit.placeToColonyField(field, defaultGoods(field));
            eventBus.post(new RepaintColonyEvent());
            return true;
        } catch (IllegalArgumentException | IllegalStateException rejected) {
            final ColonyMsg reason = dropProblem(field, unit);
            eventBus.post(new StatusBarMessageEvent(
                    nativeLand.rejection(land, i18n.get(reason)),
                    Source.COLONY));
            return false;
        }
    }

    private void showFieldProblem(final ColonyMsg message) {
        eventBus.post(StatusBarMessageEvent.outcome(i18n.get(message),
                Source.COLONY));
    }

    @com.google.common.eventbus.Subscribe
    public void selectWorker(final SelectColonyWorkerEvent event) {
        final Unit worker = event.getWorker();
        if (worker.getFishingColony().orElse(null) == colony
                && worker.isAtPlaceLocation()) {
            selectedX = worker.getLocation().getX()
                    - colony.getLocation().getX() + 1;
            selectedY = worker.getLocation().getY()
                    - colony.getLocation().getY() + 1;
            selectedUnit = worker;
            unitSelectionLocation = worker.getLocation();
            paint(canvas.getGraphicsContext2D());
            refreshDetail();
        }
    }

    public void setColony(final Colony colony) {
        contextMenu.hide();
        if (this.colony != colony) {
            selectedX = 1;
            selectedY = 1;
            unitSelectionLocation = null;
            selectedUnit = null;
        }
        this.colony = Preconditions.checkNotNull(colony);
        paint(canvas.getGraphicsContext2D());
        refreshDetail();
    }

    private void paint(final GraphicsContext gc) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.save();
        colony.getColonyFields()
                .forEach(colonyField -> paintColonyField(gc, colonyField));
        final Point colonyPoint = Point.of(TILE_WIDTH_IN_PX, TILE_WIDTH_IN_PX);
        paintService.paintTerrainOnTile(
                gc, colonyPoint, colony.getLocation(), gameModelController
                        .getModel().getMap().getTerrainAt(colony.getLocation()),
                false, 0);
        paintService.paintColony(gc, colonyPoint, colony, false);
        gc.restore();
        gc.setStroke(Color.web("#75815a", 0.65));
        gc.setLineWidth(1);
        gc.strokeRect(.5, .5, canvas.getWidth() - 1, canvas.getHeight() - 1);
        for (int index = 1; index < 3; index++) {
            gc.strokeLine(index * tileSize(), 0, index * tileSize(),
                    canvas.getHeight());
            gc.strokeLine(0, index * tileSize(), canvas.getWidth(),
                    index * tileSize());
        }
        gc.setStroke(Color.web("#c99638"));
        gc.setLineWidth(2);
        gc.strokeRect(selectedX * tileSize() + 2, selectedY * tileSize() + 2,
                tileSize() - 4, tileSize() - 4);
    }

    private void paintColonyField(final GraphicsContext gc,
            final ColonyField colonyField) {
        if (!colonyField.isValid()) {
            return;
        }
        final Terrain terrain = colonyField.getTerrain();
        final ColonyFieldTile colonyFieldTile = ColonyFieldTile
                .ofDirection(colonyField.getDirection());
        final Point point = colonyFieldTile.getTopLeftCorner();
        if (colonyField.isWorkedByAnotherColony()) {
            gc.setFill(Color.GRAY);
            gc.fillRect(point.getX(), point.getY(), TILE_WIDTH_IN_PX,
                    TILE_WIDTH_IN_PX);
            return;
        }
        paintService.paintTerrainOnTile(gc, point, colonyField.getLocation(),
                terrain, false, 0);
        if (colonyField.isEmpty()) {
            fieldWorker(colonyField).ifPresent(
                    unit -> paintService.paintUnitWithoutFlag(gc, point, unit));
        }
        if (!colonyField.isEmpty()) {
            final Goods production = colonyField.getProduction().get();
            final Unit unit = fieldWorker(colonyField).orElseThrow();
            paintService.paintUnitWithoutFlag(gc, point, unit);
            gc.drawImage(imageProvider.getProductionImage(production.getType(),
                    terrain, 25), point.getX(), point.getY(), 25, 25);
            gc.setTextAlign(TextAlignment.CENTER);
            gc.setTextBaseline(VPos.CENTER);
            gc.setFill(Color.BLACK);
            gc.fillText("x " + production.getAmount(), point.getX() + 10,
                    point.getY() + 28);
        }
    }

    private double tileSize() {
        return canvas.getWidth() / 3;
    }

    private Point fieldPoint(final double x, final double y) {
        return Point.of(x * TILE_WIDTH_IN_PX / tileSize(),
                y * TILE_WIDTH_IN_PX / tileSize());
    }

    private String describeTerrain(Terrain terrain) {
        java.util.List<String> facts = new java.util.ArrayList<>();
        facts.add(i18n.get(ColonyMsg.tileMovement, terrain.getMoveCost()));
        facts.add(i18n.get(ColonyMsg.tileDefense,
                terrain.isHasTrees()
                        ? terrain.getTerrainType().getDefenseBonusWithTree()
                        : terrain.getTerrainType().getDefenseBonus()));
        if (terrain.isHasTrees())
            facts.add(i18n.get(ColonyMsg.tileForest));
        if (terrain.isHasField())
            facts.add(i18n.get(ColonyMsg.tilePlowed));
        if (terrain.isHasRoad())
            facts.add(i18n.get(ColonyMsg.tileRoad));
        if (terrain.getRiverSize() != org.akropia.model.RiverSize.NONE)
            facts.add(i18n.get(
                    terrain.getRiverSize() == org.akropia.model.RiverSize.SMALL
                            ? ColonyMsg.tileSmallRiver
                            : ColonyMsg.tileLargeRiver));
        if (terrain
                .getResourceOverlay() != org.akropia.model.ResourceOverlay.NONE)
            facts.add(i18n.get(ColonyMsg.tileResource,
                    new LocalizationHelper(i18n).getResourceOverlayName(
                            terrain.getResourceOverlay())));
        return String.join(" · ", facts);
    }

    private void refreshDetail() {
        detailTitle.setText(i18n.get(ColonyMsg.selectedSection));
        productHeader.setText(i18n.get(ColonyMsg.outputLabel));
        yieldHeader.setText(i18n.get(ColonyMsg.outputYield));
        unitsTitle.setText(i18n.get(ColonyMsg.fieldUnits));
        activityTitle.setText(i18n.get(ColonyMsg.fieldActivity));
        noUnits.setText(i18n.get(ColonyMsg.fieldNoUnits));
        units.setAccessibleText(unitsTitle.getText());
        tileInfo.setText("");
        workerState.setText("");
        output.setAccessibleText(i18n.get(ColonyMsg.outputLabel));
        canvas.setAccessibleText(i18n.get(ColonyMsg.surroundingSection));
        final boolean center = selectedX == 1 && selectedY == 1;
        final ColonyField field = center ? null
                : colony.getColonyFieldInDirection(Direction
                        .valueOf(Location.of(selectedX - 1, selectedY - 1)));
        final Location location = center ? colony.getLocation()
                : field.getLocation();
        final GraphicsContext gc = preview.getGraphicsContext2D();
        gc.clearRect(0, 0, preview.getWidth(), preview.getHeight());
        output.getChildren().clear();
        production.setVisible(false);
        production.setManaged(false);
        workerName.textProperty().unbind();
        workerName.setText(i18n.get(ColonyMsg.noWorker));
        yield.setText(i18n.get(ColonyMsg.yieldSummary, "0"));
        if (!center && !field.isValid()) {
            refreshUnits(location, List.of(), null);
            tileName.setText(i18n.get(ColonyMsg.fieldChanged));
            return;
        }
        final Unit worker = center ? null : fieldWorker(field).orElse(null);
        final List<Unit> present = gameModelController.getHumanPlayer()
                .getObservedUnitsAt(location).stream()
                .filter(unit -> unit.getOwner() == colony.getOwner())
                .sorted(Comparator.comparingInt(Unit::getId)).toList();
        refreshUnits(location, present, worker);
        final Terrain terrain = gameModelController.getModel().getMap()
                .getTerrainAt(location);
        tileInfo.setText(describeTerrain(terrain));
        paintService.paintTerrainOnTile(gc, Point.of(0, 0), location, terrain,
                false, 0);
        if (center) {
            paintService.paintColony(gc, Point.of(0, 0), colony, false);
            tileName.setText(colony.getName());
            showYield(colony.getTownCommonsProduction());
        } else {
            tileName.setText(new LocalizationHelper(i18n)
                    .getTerrainName(field.getTerrainType()));
            showYield(field.getProduction().stream().toList());
        }
        if (selectedUnit == null) {
            workerName.setText(i18n.get(center ? ColonyMsg.automaticProduction
                    : present.isEmpty() ? ColonyMsg.noWorker
                            : ColonyMsg.fieldSelectUnit));
            if (!center && field.isWorkedByAnotherColony()) {
                workerState.setText(i18n.get(ColonyMsg.fieldWorked));
            } else if (!center && field.isMissingDock()) {
                workerState.setText(i18n.get(ColonyMsg.fieldMissingDock));
            }
            return;
        }
        paintService.paintUnitWithoutFlag(gc, Point.of(0, 0), selectedUnit);
        unitLabels.bindUnitName(workerName.textProperty(), selectedUnit);
        if (selectedUnit != worker) {
            workerState
                    .setText(i18n.get(!center && field.isWorkedByAnotherColony()
                            ? ColonyMsg.fieldWorked
                            : ColonyMsg.fieldNotWorking));
            return;
        }
        workerState
                .setText(i18n.get(field.isEmpty() ? ColonyMsg.fieldSelectProduct
                        : ColonyMsg.fieldWorking));
        final ToggleGroup group = new ToggleGroup();
        final GoodsType current = worker.isAtPlaceColonyField()
                ? worker.getPlaceColonyField().getProducedGoodsType()
                : null;
        // A best-field offer would repeat a product or move the worker.
        colony.getJobChoices(worker).stream().filter(
                choice -> choice.getKind() == ColonyJobChoice.Kind.CURRENT_FIELD
                        && choice.getTargetLocation().filter(location::equals)
                                .isPresent()
                        && choice.getUnavailableReason().isEmpty())
                .forEach(choice -> addOutputChoice(choice, current, group));
        production.setVisible(true);
        production.setManaged(true);
    }

    private void refreshUnits(final Location location, final List<Unit> present,
            final Unit worker) {
        workingUnit = worker;
        final boolean reset = !Objects.equals(unitSelectionLocation, location)
                || selectedUnit != null && !present.contains(selectedUnit);
        if (reset) {
            selectedUnit = worker;
        }
        unitSelectionLocation = location;
        refreshingUnits = true;
        try {
            if (!units.getItems().equals(present)) {
                units.getItems().setAll(present);
            }
            units.getSelectionModel().select(selectedUnit);
            if (reset && selectedUnit != null) {
                units.scrollTo(selectedUnit);
            }
            units.refresh();
        } finally {
            refreshingUnits = false;
        }
    }

    private void showYield(final List<Goods> goods) {
        final String text = goods.stream()
                .map(item -> i18n
                        .get(GoodsTypeName.getNameForGoodsType(item.getType()))
                        + ": " + item.getAmount())
                .collect(java.util.stream.Collectors.joining(", "));
        yield.setText(
                i18n.get(ColonyMsg.yieldSummary, text.isEmpty() ? "0" : text));
    }

    private void addOutputChoice(final ColonyJobChoice choice,
            final GoodsType current, final ToggleGroup group) {
        final Goods goods = choice.getPotential().orElseThrow();
        final RadioButton row = org.akropia.gui.util.ProductionChoices.row(
                output, choice, current, group, imageProvider, i18n,
                "colony-field-");
        final String help = org.akropia.gui.FoodText.terrain(choice)
                .filter(terrain -> goods.getType() == GoodsType.GRAIN)
                .map(terrain -> i18n.get(
                        org.akropia.gui.FoodText.source(terrain),
                        goods.getAmount()) + " "
                        + i18n.get(ColonyMsg.outputHelp))
                .orElseGet(() -> i18n.get(ColonyMsg.outputHelp));
        row.setAccessibleHelp(help);
        row.setOnMouseEntered(event -> eventBus.post(new StatusBarMessageEvent(
                row.getAccessibleHelp(), Source.COLONY)));
        row.setOnMouseMoved(event -> {
            eventBus.post(new StatusBarMessageEvent(row.getAccessibleHelp(),
                    Source.COLONY));
            event.consume();
        });
        // Runs after the scroll pane's own jump to the focused row.
        row.focusedProperty().addListener((observable, wasFocused, focused) -> {
            if (focused) {
                Platform.runLater(this::revealProduction);
                eventBus.post(new StatusBarMessageEvent(row.getAccessibleHelp(),
                        Source.COLONY));
            }
        });
        row.selectedProperty()
                .addListener((observable, wasSelected, selected) -> {
                    if (!selected) {
                        return;
                    }
                    try {
                        choice.execute();
                        eventBus.post(new RepaintColonyEvent());
                    } catch (IllegalArgumentException
                            | IllegalStateException rejected) {
                        showFieldProblem(ColonyMsg.fieldChanged);
                        paint(canvas.getGraphicsContext2D());
                        refreshDetail();
                    }
                    output.getChildren().stream().filter(
                            node -> node.getUserData() == goods.getType())
                            .findFirst()
                            .ifPresent(javafx.scene.Node::requestFocus);
                });
        output.getChildren().add(row);
    }

    /** Keeps the focused choice visible inside both the panel and the page. */
    private void revealProduction() {
        if (!production.isVisible() || production.getScene() == null) {
            return;
        }
        final Node choice = output.getChildren().stream()
                .filter(Node::isFocused).findFirst()
                .orElseGet(() -> output.getChildren().stream()
                        .filter(node -> ((RadioButton) node).isSelected())
                        .findFirst().orElse(production));
        Parent parent = choice.getParent();
        while (parent != null) {
            if (parent instanceof ScrollPane) {
                final ScrollPane scroll = (ScrollPane) parent;
                scroll.applyCss();
                scroll.layout();
                final Node content = scroll.getContent();
                final Bounds target = content.sceneToLocal(
                        choice.localToScene(choice.getLayoutBounds()));
                final Bounds view = scroll.getViewportBounds();
                final Bounds all = content.getLayoutBounds();
                final double width = all.getWidth() - view.getWidth();
                if (width > 0) {
                    scroll.setHvalue(
                            scrollValue(scroll.getHvalue(), scroll.getHmin(),
                                    scroll.getHmax(), width, target.getMinX(),
                                    target.getMaxX(), view.getWidth()));
                }
                final double height = all.getHeight() - view.getHeight();
                if (height > 0) {
                    scroll.setVvalue(
                            scrollValue(scroll.getVvalue(), scroll.getVmin(),
                                    scroll.getVmax(), height, target.getMinY(),
                                    target.getMaxY(), view.getHeight()));
                }
                scroll.layout();
            }
            parent = parent.getParent();
        }
    }

    private static double scrollValue(final double value, final double min,
            final double max, final double range, final double start,
            final double end, final double visible) {
        double offset = (value - min) / (max - min) * range;
        if (end > offset + visible) {
            offset = end - visible;
        }
        if (start < offset) {
            offset = start;
        }
        offset = Math.max(0, Math.min(range, offset));
        return min + offset / range * (max - min);
    }

    @Override
    public Region getContent() {
        return mainPanel;
    }

}
