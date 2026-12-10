package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import org.akropia.model.CargoSlot;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.model.Location;
import org.akropia.model.Unit;
import org.akropia.model.unit.UnitFreeColonist;
import org.akropia.model.unit.UnitWithCargo;
import org.testfx.util.WaitForAsyncUtils;

import javafx.geometry.Bounds;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Labeled;
import javafx.scene.text.Text;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CountDownLatch;

import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.input.DragEvent;

/** Passenger choices and observations through the ordinary game controls. */
public final class PassengerTransferPage extends AbstractScreen {
    public PassengerTransferPage(TestContext context) {
        super(context);
    }

    /** Toggles the passenger's check box with the mouse. */
    public void choose(int unitId) {
        getRobot().clickOn("#passenger-choice-" + unitId);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Leaves only the requested passenger checked using ordinary controls. */
    public void chooseOnly(int unitId) {
        for (Node node : getNodeFinder()
                .lookup(candidate -> candidate instanceof CheckBox
                        && candidate.getId() != null
                        && candidate.getId().startsWith("passenger-choice-"))
                .queryAll()) {
            CheckBox choice = (CheckBox) node;
            boolean selected = choice.getId()
                    .equals("passenger-choice-" + unitId);
            if (choice.isSelected() != selected) {
                getRobot().clickOn(choice);
                WaitForAsyncUtils.waitForFxEvents();
            }
        }
    }

    /** Toggles the passenger's check box with Tab and Space. */
    public void chooseWithKeyboard(int unitId) {
        pressWithKeyboard(getNodeFinder().lookup("#passenger-choice-" + unitId)
                .queryAs(CheckBox.class));
    }

    public void confirm() {
        clickOnButtonWithId("passenger-confirm");
    }

    public void confirmWithKeyboard() {
        pressWithKeyboard(getButtonById("passenger-confirm"));
    }

    private void pressWithKeyboard(final Node control) {
        for (int i = 0; i < 12 && !control.isFocused(); i++) {
            getRobot().push(KeyCode.TAB);
            WaitForAsyncUtils.waitForFxEvents();
        }
        if (!control.isFocused()) {
            throw new IllegalStateException(
                    "Passenger control is not keyboard reachable: "
                            + control.getId());
        }
        getRobot().push(KeyCode.SPACE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void cancel() {
        clickOnButtonWithId("passenger-cancel");
    }

    public void escape() {
        getRobot().press(KeyCode.ESCAPE).release(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void closeRejection() {
        clickOnButtonWithId("buttonOk");
    }

    public void disembarkInPort(int unitId, int slotIndex, boolean europe)
            throws Exception {
        final Node crate = PageComponentPanelDock.of(getContext())
                .getListOfCrates().get(slotIndex);
        final Node pier = getNodeFinder()
                .lookup(europe ? ".panel-port-pier" : ".outside").query();
        revealGameContent(crate, pier);
        getRobot().drag(crate, MouseButton.PRIMARY).dropTo(pier);
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> europe ? getModel().getUnitById(unitId).isAtEuropePier()
                        : getModel().getUnitById(unitId).isAtPlaceLocation());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void dragPassengerToSlot(int unitId, int slotIndex, boolean europe)
            throws InterruptedException {
        final Node source = getNodeFinder().lookup(
                (europe ? "#europe-pier-unit-" : "#colonyUnit-") + unitId)
                .query();
        revealGameContent(source, PageComponentPanelDock.of(getContext())
                .getListOfCrates().get(slotIndex));
        final CountDownLatch finished = new CountDownLatch(1);
        final EventHandler<DragEvent> done = event -> finished.countDown();
        getRobot().interact(
                () -> source.addEventHandler(DragEvent.DRAG_DONE, done));
        try {
            getRobot().drag(source, MouseButton.PRIMARY)
                    .dropTo(PageComponentPanelDock.of(getContext())
                            .getListOfCrates().get(slotIndex));
            // A rejected native drop can outlive the robot and FX event queue.
            if (!finished.await(5, TimeUnit.SECONDS)) {
                throw new IllegalStateException(
                        "The native passenger drag must finish");
            }
            WaitForAsyncUtils.waitForFxEvents();
        } finally {
            getRobot().interact(
                    () -> source.removeEventHandler(DragEvent.DRAG_DONE, done));
        }
    }

    public void embarkInPort(int unitId, int slotIndex, boolean europe)
            throws Exception {
        dragPassengerToSlot(unitId, slotIndex, europe);
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> getModel().getUnitById(unitId).isAtCargoSlot());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyOnPier(int unitId, int moves, int tools) {
        UnitFreeColonist unit = (UnitFreeColonist) getModel()
                .getUnitById(unitId);
        assertTrue(unit.isAtEuropePier());
        assertEquals(moves, unit.getActionPoints());
        assertEquals(tools, unit.getTools());
        assertFalse(((UnitWithCargo) getModel().getUnitById(3)).getCargo()
                .getSlots().stream()
                .anyMatch(slot -> slot.getUnit().orElse(null) == unit));
    }

    public void verifyChoiceCount(int expectedCount) {
        assertEquals(expectedCount, getNodeFinder()
                .lookup(node -> node instanceof CheckBox && node.getId() != null
                        && node.getId().startsWith("passenger-choice-"))
                .queryAll().size());
    }

    public void verifyChoice(int unitId, boolean selected) {
        CheckBox choice = getNodeFinder().lookup("#passenger-choice-" + unitId)
                .queryAs(CheckBox.class);
        assertTrue(choice.isVisible());
        assertEquals(selected, choice.isSelected());
        assertTrue(isCssIdVisible("passenger-confirm"));
    }

    public void verifyConfirmEnabled(boolean enabled) {
        assertEquals(enabled, !getButtonById("passenger-confirm").isDisabled());
    }

    /**
     * Checks the captions and that the heading, every passenger and both
     * actions are drawn in full inside the dialog, not shortened with an
     * ellipsis.
     */
    public void verifyDialogText(String heading, String confirm,
            String cancel) {
        WaitForAsyncUtils.waitForFxEvents();
        assertEquals(heading, getLabeledById("passenger-heading").getText());
        assertEquals(confirm, getButtonById("passenger-confirm").getText());
        assertEquals(cancel, getButtonById("passenger-cancel").getText());
        final java.util.List<Labeled> shown = new java.util.ArrayList<>();
        shown.add(getLabeledById("passenger-heading"));
        shown.add(getButtonById("passenger-confirm"));
        shown.add(getButtonById("passenger-cancel"));
        getNodeFinder()
                .lookup(node -> node instanceof CheckBox && node.getId() != null
                        && node.getId().startsWith("passenger-choice-"))
                .queryAll().forEach(node -> shown.add((Labeled) node));
        for (Labeled labeled : shown) {
            final Text drawn = labeled.getChildrenUnmodifiable().stream()
                    .filter(child -> child instanceof Text
                            && child.getStyleClass().contains("text"))
                    .map(child -> (Text) child).findFirst().orElseThrow();
            assertEquals(labeled.getText(), drawn.getText(),
                    "Truncated caption of " + labeled.getId());
            final Bounds bounds = labeled
                    .localToScene(labeled.getLayoutBounds());
            final double sceneWidth = labeled.getScene().getWidth();
            assertTrue(bounds.getMinX() >= 0 && bounds.getMaxX() <= sceneWidth,
                    "Caption outside the dialog: " + labeled.getId());
            final Bounds text = labeled.localToScene(drawn.getBoundsInParent());
            assertTrue(
                    text.getMinX() >= bounds.getMinX() - 0.5
                            && text.getMaxX() <= bounds.getMaxX() + 0.5,
                    "Caption drawn outside its control: " + labeled.getId());
        }
    }

    public void verifyNoChoiceDialog() {
        WaitForAsyncUtils.waitForFxEvents();
        assertFalse(isCssIdVisible("passenger-confirm"));
    }

    public void verifyAboard(int unitId, int slotIndex, int moves, int tools) {
        verifyPassengerAboard(unitId, slotIndex, moves, tools);
        verifyCargoGoods(3, 0, Goods.of(GoodsType.ORE, 7));
    }

    public void verifyPassengerAboard(int unitId, int slotIndex, int moves,
            int tools) {
        UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(3);
        UnitFreeColonist unit = (UnitFreeColonist) getModel()
                .getUnitById(unitId);
        CargoSlot slot = ship.getCargo().getSlotByIndex(slotIndex);
        assertTrue(unit.isAtCargoSlot());
        assertSame(unit, slot.getUnit().orElseThrow());
        assertSame(slot, unit.getPlaceCargoSlot().getCargoSlot());
        assertEquals(moves, unit.getActionPoints());
        assertEquals(tools, unit.getTools());
    }

    public void verifyAshore(int unitId, Location location, int moves,
            int tools) {
        UnitFreeColonist unit = (UnitFreeColonist) getModel()
                .getUnitById(unitId);
        assertTrue(unit.isAtPlaceLocation());
        assertEquals(location, unit.getLocation());
        assertEquals(moves, unit.getActionPoints());
        assertEquals(tools, unit.getTools());
        assertFalse(((UnitWithCargo) getModel().getUnitById(3)).getCargo()
                .getSlots().stream()
                .anyMatch(slot -> slot.getUnit().orElse(null) == unit));
    }

    public void verifyWorkingPassenger(final int unitId,
            final Location location, final int movementThirds,
            final int warehouseTools) {
        final UnitFreeColonist unit = (UnitFreeColonist) getModel()
                .getUnitById(unitId);
        assertTrue(unit.hasAssignedWork());
        assertEquals(location, unit.getLocation());
        assertEquals(movementThirds, unit.getMovementThirds());
        assertEquals(0, unit.getTools());
        assertEquals(warehouseTools, unit.getWorkingColony().orElseThrow()
                .getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertFalse(((UnitWithCargo) getModel().getUnitById(3)).getCargo()
                .getSlots().stream()
                .anyMatch(slot -> slot.getUnit().orElse(null) == unit));
    }

    public void verifyIndoorPassenger(final int unitId,
            final org.akropia.model.ConstructionType building,
            final int slotIndex, final int movementThirds,
            final int warehouseTools) {
        final UnitFreeColonist unit = (UnitFreeColonist) getModel()
                .getUnitById(unitId);
        final org.akropia.model.Colony colony = unit.getWorkingColony()
                .orElseThrow();
        assertTrue(unit.isAtPlaceConstructionSlot());
        final org.akropia.model.ConstructionSlot slot = colony
                .getConstructionByType(building).getConstructionSlots()
                .get(slotIndex);
        assertSame(unit, slot.getUnit());
        assertSame(slot, unit.getPlaceConstruction().getConstructionSlot());
        assertEquals(movementThirds, unit.getMovementThirds());
        assertEquals(0, unit.getTools());
        assertEquals(warehouseTools,
                colony.getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertFalse(((UnitWithCargo) getModel().getUnitById(3)).getCargo()
                .getSlots().stream()
                .anyMatch(hold -> hold.getUnit().orElse(null) == unit));
    }

    public void verifyShip(Location location, int moves) {
        Unit ship = getModel().getUnitById(3);
        assertTrue(ship.isAtPlaceLocation());
        assertEquals(location, ship.getLocation());
        assertEquals(moves, ship.getActionPoints());
    }

    public void verifyFullShip(int shipId) {
        UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(shipId);
        assertTrue(ship.getCargo().getSlots().stream()
                .noneMatch(CargoSlot::isEmpty));
    }

    public void verifyCargoSlotEmpty(int shipId, int slotIndex) {
        UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(shipId);
        assertTrue(ship.getCargo().getSlotByIndex(slotIndex).isEmpty());
    }

    public void verifyCargoGoods(int shipId, int slotIndex, Goods expected) {
        UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(shipId);
        assertEquals(expected, ship.getCargo().getSlotByIndex(slotIndex)
                .getGoods().orElseThrow());
    }

    public void verifyForeignShip(int id, String owner, Location location) {
        UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(id);
        assertEquals(owner, ship.getOwner().getName());
        assertEquals(location, ship.getLocation());
        assertTrue(ship.getCargo().getSlots().stream()
                .allMatch(CargoSlot::isEmpty));
    }

    public void verifyMovementRejected() {
        assertTrue(isCssIdVisible("buttonOk"));
        assertTrue(getNodeFinder().lookup("I't not possible to move unit here.")
                .queryAs(javafx.scene.control.Label.class).isVisible());
    }

    public void verifyRejection() {
        assertTrue(isCssIdVisible("buttonOk"));
        assertTrue(getNodeFinder().lookup(
                "This passenger cannot transfer now. Check the ship, destination, free cargo space and remaining movement.")
                .queryAs(javafx.scene.control.Label.class).isVisible());
    }
}
