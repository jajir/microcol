package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;
import java.util.List;
import java.util.stream.Collectors;
import org.akropia.model.PlaceCargoSlot;
import org.akropia.model.PlaceHighSea;
import org.akropia.model.UnitType;
import org.akropia.model.unit.UnitFreeColonist;
import org.akropia.model.unit.UnitWithCargo;
import org.testfx.util.WaitForAsyncUtils;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.stage.Window;

/** Player gestures and observations for the European equipment offer. */
public final class EuropeEquipmentPage extends AbstractScreen {
    public EuropeEquipmentPage(TestContext context) {
        super(context);
    }

    public void open(int unitId, String action) {
        revealGameContent(
                getNodeFinder().lookup("#europe-pier-unit-" + unitId).query());
        getRobot().clickOn("#europe-pier-unit-" + unitId).clickOn(action);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void openContextMenu(int unitId) {
        revealGameContent(
                getNodeFinder().lookup("#europe-pier-unit-" + unitId).query());
        getRobot().clickOn("#europe-pier-unit-" + unitId,
                MouseButton.SECONDARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void openWithKeyboard(int unitId, int choice) {
        revealGameContent(
                getNodeFinder().lookup("#europe-pier-unit-" + unitId).query());
        getRobot().clickOn("#europe-pier-unit-" + unitId).push(KeyCode.ESCAPE)
                .push(KeyCode.ENTER);
        for (int i = 0; i <= choice; i++)
            getRobot().push(KeyCode.DOWN);
        getRobot().push(KeyCode.ENTER);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void confirm() {
        clickOnButtonWithId("europeEquipmentConfirm");
    }

    public void confirmWithEnter() {
        getRobot().push(KeyCode.ENTER);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void cancel() {
        clickOnButtonWithId("europeEquipmentCancel");
    }

    public void escape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyMarketUnavailable(String message) {
        assertTrue(getNodeFinder().lookup("#europeMarketGoods").query()
                .isDisabled());
        assertTrue(isCssIdVisible("europeMarketRestriction"));
        assertEquals(message,
                getLabeledById("europeMarketRestriction").getText());
    }

    /**
     * A Crown-seized pier colonist (R-0187) offers no equipment or ordination:
     * the pier menu shows those entries disabled, and no equipment offer is
     * open. The model records the seizure; the caller checks the state.
     */
    public void verifySeizedPierMenu(int unitId) {
        getRobot().clickOn("#europe-pier-unit-" + unitId);
        WaitForAsyncUtils.waitForFxEvents();
        List<MenuItem> items = showingMenuItems();
        for (String id : List.of("europe-equipment-WEAPONS",
                "europe-equipment-HORSE", "europe-equipment-TOOLS",
                "europe-ordain-" + unitId)) {
            assertTrue(item(items, id).isDisable(), "Disabled entry " + id);
        }
        assertFalse(isCssIdVisible("europeEquipmentDialog"));
        assertTrue(getModel().getUnitById(unitId).isCrownSeized(),
                "mother city seizure of " + unitId);
        escape();
    }

    private List<MenuItem> showingMenuItems() {
        return Window.getWindows().stream()
                .filter(window -> window instanceof ContextMenu
                        && window.isShowing())
                .<List<MenuItem>>map(
                        window -> ((ContextMenu) window).getItems())
                .findFirst().orElse(List.of());
    }

    private static MenuItem item(List<MenuItem> items, String id) {
        return items.stream().filter(item -> id.equals(item.getId()))
                .findFirst().orElseThrow(() -> new IllegalStateException(
                        "No pier menu item " + id));
    }

    public void verifyMenu(String... choices) {
        assertEquals(List.of(choices),
                getListOfNodes(".context-menu .menu-item .label").stream()
                        .map(n -> ((Label) n).getText())
                        .collect(Collectors.toList()));
    }

    public void verifyChoice(String caption, boolean enabled, String message) {
        assertTrue(isCssIdVisible("europeEquipmentDialog"));
        assertEquals(caption,
                getLabeledById("europeEquipmentCaption").getText());
        assertEquals(!enabled,
                getButtonById("europeEquipmentConfirm").isDisabled());
        assertEquals(message,
                getLabeledById("europeEquipmentMessage").getText());
    }

    public void verifyQuote(String expected) {
        assertEquals(expected, getLabeledById("europeEquipmentCost").getText());
    }

    public void verifyState(int id, int gold, boolean guns, boolean horses,
            int tools, Class<?> placeType) {
        UnitFreeColonist unit = (UnitFreeColonist) getModel().getUnitById(id);
        assertEquals(id, unit.getId());
        assertSame(getModel().getPlayerByName("Dutch"), unit.getOwner());
        assertEquals(UnitType.COLONIST, unit.getType());
        assertEquals(gold, unit.getOwner().getGold());
        assertEquals(guns, unit.isHoldingWeapons());
        assertEquals(horses, unit.isMounted());
        assertEquals(tools, unit.getTools());
        assertTrue(placeType.isInstance(unit.getPlace()),
                "Expected " + placeType.getSimpleName());
        assertEquals(1, getModel().getAllUnits().stream()
                .filter(u -> u.getId() == id).count());
    }

    public void embark(int id) throws Exception {
        getRobot().drag("#europe-pier-unit-" + id, MouseButton.PRIMARY)
                .dropTo(PageComponentPanelDock.of(getContext())
                        .getListOfCrates().get(0));
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> getModel().getUnitById(id).isAtCargoSlot());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void depart(int shipId) throws Exception {
        final javafx.scene.control.ToggleButton carrier = getNodeFinder()
                .lookup("#europe-dock-ship-" + shipId)
                .queryAs(javafx.scene.control.ToggleButton.class);
        if (!carrier.isSelected()) {
            getRobot().clickOn(carrier);
        }
        clickOnButtonWithId("europe-depart");
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS,
                () -> getModel().getUnitById(shipId).isAtHighSea());
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyPassenger(int id, int shipId) {
        UnitFreeColonist unit = (UnitFreeColonist) getModel().getUnitById(id);
        assertTrue(unit.getPlace() instanceof PlaceCargoSlot);
        assertEquals(shipId, unit.getPlaceCargoSlot().getOwnerUnit().getId());
        assertSame(unit, ((UnitWithCargo) getModel().getUnitById(shipId))
                .getCargo().getSlotByIndex(0).getUnit().orElseThrow());
    }

    public void verifyLandedPassenger(int id, int shipId,
            org.akropia.model.Location location) {
        UnitFreeColonist unit = (UnitFreeColonist) getModel().getUnitById(id);
        assertTrue(unit.isAtPlaceLocation());
        assertEquals(location, unit.getLocation());
        UnitWithCargo ship = (UnitWithCargo) getModel().getUnitById(shipId);
        assertEquals(location, ship.getLocation());
        assertTrue(ship.getCargo().getSlotByIndex(0).isEmpty());
        assertEquals(
                org.akropia.model.Goods.of(org.akropia.model.GoodsType.ORE, 7),
                ship.getCargo().getSlotByIndex(1).getGoods().orElseThrow());
    }

    public void verifyVoyage(int shipId, int turns) {
        assertTrue(getModel().getUnitById(shipId)
                .getPlace() instanceof PlaceHighSea);
        PlaceHighSea sea = (PlaceHighSea) getModel().getUnitById(shipId)
                .getPlace();
        assertFalse(sea.isTravelToEurope());
        assertEquals(turns, sea.getRemainigTurns());
    }

    public int getVoyageWeather(final int shipId) {
        return ((PlaceHighSea) getModel().getUnitById(shipId).getPlace())
                .getWeather();
    }

    public int verifyVoyageSample(final int shipId) {
        final org.akropia.model.Unit ship = getModel().getUnitById(shipId);
        final PlaceHighSea voyage = (PlaceHighSea) ship.getPlace();
        assertFalse(voyage.isTravelToEurope());
        assertTrue(voyage.getWeather() >= -1 && voyage.getWeather() <= 1);
        final int expected = Math.max(1, Math.min(4, 3 + voyage.getWeather()
                - (ship.getType().getSpeed() >= 6 ? 1 : 0)));
        assertEquals(expected, voyage.getOriginalTurns());
        assertEquals(expected, voyage.getRemainigTurns());
        return expected;
    }

    public void verifyVoyageMetadata(final int shipId, final int weather,
            final int originalTurns, final int remainingTurns) {
        final PlaceHighSea voyage = (PlaceHighSea) getModel()
                .getUnitById(shipId).getPlace();
        assertFalse(voyage.isTravelToEurope());
        assertEquals(weather, voyage.getWeather());
        assertEquals(originalTurns, voyage.getOriginalTurns());
        assertEquals(remainingTurns, voyage.getRemainigTurns());
    }

    public void showSeaRoute(org.akropia.model.Location from,
            org.akropia.model.Location to) throws Exception {
        javafx.scene.canvas.Canvas canvas = getContext().getClassFromGuice(
                org.akropia.gui.screen.game.gamepanel.GamePanelComponent.class)
                .getCanvas();
        java.util.function.BooleanSupplier visible = () -> {
            double left = Math.min(
                    getContext().getArea().convertToCanvasPoint(from).getX(),
                    getContext().getArea().convertToCanvasPoint(to).getX());
            double right = Math.max(
                    getContext().getArea().convertToCanvasPoint(from).getX(),
                    getContext().getArea().convertToCanvasPoint(to).getX());
            return left >= 0 && right <= canvas.getWidth()
                    - org.akropia.gui.Tile.TILE_WIDTH_IN_PX;
        };
        if (!visible.getAsBoolean()) {
            double left = Math.min(
                    getContext().getArea().convertToCanvasPoint(from).getX(),
                    getContext().getArea().convertToCanvasPoint(to).getX());
            KeyCode direction = left < 0 ? KeyCode.A : KeyCode.D;
            getRobot().press(direction);
            try {
                WaitForAsyncUtils.waitFor(20, TimeUnit.SECONDS,
                        visible::getAsBoolean);
            } finally {
                getRobot().release(direction);
            }
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    public void verifyCarrierAt(int shipId,
            org.akropia.model.Location location) {
        assertEquals(location, getModel().getUnitById(shipId).getLocation());
    }

    public void verifyArrived(int shipId) {
        assertTrue(getModel().getUnitById(shipId).isAtPlaceLocation());
    }
}
