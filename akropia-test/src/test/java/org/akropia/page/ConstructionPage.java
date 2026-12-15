package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.stream.Collectors;
import org.akropia.model.Colony;
import org.akropia.model.ColonyBuildingItem;
import org.akropia.model.ColonyBuildingItemProgress;
import org.akropia.model.ConstructionType;
import org.akropia.model.GoodsType;
import org.akropia.model.Location;
import org.testfx.util.WaitForAsyncUtils;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

/** Player actions and separate observations for the construction picker. */
public final class ConstructionPage extends AbstractScreen {
    private javafx.scene.Node picker;
    private final java.util.Map<String, javafx.scene.Node> buildingCards = new java.util.LinkedHashMap<>();

    public ConstructionPage(final TestContext context) {
        super(context);
    }

    public void open() {
        if (picker != null && picker.getScene().getWindow().isShowing())
            return;
        clickOnButtonWithId("colony-section-construction");
        picker = getButtonById("constructionAdd");
    }

    public void openWithKeyboard() {
        if (picker != null && picker.getScene().getWindow().isShowing())
            return;
        pressWithKeyboard("colony-section-construction");
        picker = getButtonById("constructionAdd");
    }

    private void pressWithKeyboard(final String id) {
        final Button button = getButtonById(id);
        revealGameContent(button);
        for (int i = 0; i < 40 && !button.isFocused(); i++) {
            getRobot().push(KeyCode.TAB);
            WaitForAsyncUtils.waitForFxEvents();
        }
        if (!button.isFocused()) {
            throw new IllegalStateException(
                    "Construction control is not keyboard reachable: " + id);
        }
        getRobot().push(KeyCode.SPACE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    @SuppressWarnings("unchecked")
    public void focusList(final String id) {
        javafx.scene.Node list = getNodeFinder().lookup("#" + id).query();
        revealGameContent(list);
        getRobot().interact(list::requestFocus);
        org.testfx.util.WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyPaperListFocus(final String id) {
        ListView<?> list = getNodeFinder().lookup("#" + id)
                .queryAs(ListView.class);
        assertTrue(list.isFocused());
        assertEquals(javafx.scene.paint.Color.web("#FFF9EC"),
                list.getBackground().getFills().get(0).getFill());
    }

    public void verifyProjectOffered(final String type,
            final boolean expected) {
        ListView<ColonyBuildingItem> list = getNodeFinder()
                .lookup("#constructionProjects").queryAs(ListView.class);
        assertEquals(expected, list.getItems().stream()
                .anyMatch(item -> item.getName().equals(type)));
    }

    public void select(final String type) {
        final ListView<ColonyBuildingItem> list = getNodeFinder()
                .lookup("#constructionProjects").queryAs(ListView.class);
        final ColonyBuildingItem item = list.getItems().stream()
                .filter(value -> value.getName().equals(type)).findFirst()
                .orElseThrow();
        revealGameContent(list);
        getRobot().interact(list::requestFocus);
        getRobot().push(KeyCode.HOME);
        for (int index = 0; index < list.getItems().indexOf(item); index++) {
            getRobot().push(KeyCode.DOWN);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void doubleClickProject(final String type) {
        ListView<ColonyBuildingItem> list = getNodeFinder()
                .lookup("#constructionProjects").queryAs(ListView.class);
        ColonyBuildingItem item = list.getItems().stream()
                .filter(value -> value.getName().equals(type)).findFirst()
                .orElseThrow();
        revealGameContent(list);
        getRobot().interact(() -> list.scrollTo(item));
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().doubleClickOn("#project-" + type);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void doubleClickQueue(final String type) {
        ListView<ColonyBuildingItemProgress<?>> list = getNodeFinder()
                .lookup("#constructionQueue").queryAs(ListView.class);
        ColonyBuildingItemProgress<?> item = list.getItems().stream()
                .filter(value -> value.getName().equals(type)).findFirst()
                .orElseThrow();
        revealGameContent(list);
        getRobot().interact(() -> list.scrollTo(item));
        WaitForAsyncUtils.waitForFxEvents();
        javafx.scene.control.ListCell<?> cell = list.lookupAll(".list-cell")
                .stream().map(node -> (javafx.scene.control.ListCell<?>) node)
                .filter(row -> row.getItem() == item).findFirst().orElseThrow();
        // The next row can move under the pointer. End this click sequence.
        getRobot().doubleClickOn(cell).moveBy(20, 0);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyCompactEditor() {
        assertTrue(getNodeFinder().lookup("#constructionCancel").queryAll()
                .isEmpty());
        assertTrue(getNodeFinder().lookup((
                javafx.scene.Node node) -> node instanceof javafx.scene.control.Label
                        && ((javafx.scene.control.Label) node).getText() != null
                        && ((javafx.scene.control.Label) node).getText()
                                .startsWith("Construction —"))
                .queryAll().isEmpty());
    }

    public void confirm() {
        clickOnButtonWithId("constructionAdd");
    }

    public void confirmWithKeyboard() {
        pressWithKeyboard("constructionAdd");
    }

    public void confirmTwice() {
        final Button button = getButtonById("constructionAdd");
        revealGameContent(button);
        getRobot().clickOn(button);
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().interact(button::fire);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void closeWithEscape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void cancel() {
        clickOnButtonWithId("constructionClose");
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void selectQueue(final int index) {
        revealGameContent(getNodeFinder().lookup("#constructionQueue").query());
        getRobot().clickOn("#constructionQueue");
        getRobot().push(KeyCode.HOME);
        for (int i = 0; i < index; i++) {
            getRobot().push(KeyCode.DOWN);
        }
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void moveUp() {
        clickOnButtonWithId("constructionUp");
    }

    public void moveDown() {
        clickOnButtonWithId("constructionDown");
    }

    public void remove() {
        clickOnButtonWithId("constructionRemove");
    }

    public void assignCarpenter(final int unitId) throws Exception {
        if (isCssIdShown("constructionClose"))
            cancel();
        final javafx.scene.canvas.Canvas canvas = carpenterCanvas();
        revealGameContent(
                getNodeFinder().lookup("#colonyUnit-" + unitId).query());
        getRobot().drag("#colonyUnit-" + unitId, MouseButton.PRIMARY);
        getRobot().moveBy(12, 0);
        revealGameContent(canvas);
        getRobot().dropTo(canvas.localToScreen(51, 16));
        WaitForAsyncUtils.waitFor(5, java.util.concurrent.TimeUnit.SECONDS,
                () -> getModel().getUnitById(unitId)
                        .getPlace() instanceof org.akropia.model.PlaceConstructionSlot);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void moveCarpenterOutside(final int slot) {
        if (isCssIdShown("constructionClose"))
            cancel();
        final javafx.scene.canvas.Canvas canvas = carpenterCanvas();
        final javafx.scene.Node outside = getNodeFinder()
                .lookup("#colony-outside-area").query();
        revealGameContent(canvas);
        getRobot().drag(canvas.localToScreen(16 + 35 * slot, 16),
                MouseButton.PRIMARY);
        // Start the drag on this slot before scrolling changes its coordinates.
        getRobot().moveBy(12, 0);
        WaitForAsyncUtils.waitForFxEvents();
        revealGameContent(outside);
        getRobot().dropTo(outside);
        WaitForAsyncUtils.waitForFxEvents();
    }

    private javafx.scene.canvas.Canvas carpenterCanvas() {
        javafx.scene.Parent building = getNodeFinder().lookup("#id_carpenter")
                .queryAs(javafx.scene.Parent.class);
        return (javafx.scene.canvas.Canvas) building.getChildrenUnmodifiable()
                .stream()
                .filter(node -> node instanceof javafx.scene.canvas.Canvas)
                .findFirst().orElseThrow();
    }

    private Colony colony() {
        return getModel().getColonyAt(Location.of(24, 16)).orElseThrow();
    }

    public void verifyNextConstruction(final String expected) {
        final javafx.scene.Parent summary = getNodeFinder()
                .lookup("#colony-card-construction")
                .queryAs(javafx.scene.Parent.class);
        revealGameContent(summary);
        getRobot().interact(() -> {
            summary.applyCss();
            summary.layout();
            final javafx.scene.control.Label next = (javafx.scene.control.Label) summary
                    .lookup("#constructionNext");
            assertEquals(expected, next.getText());
            assertTrue(next.isVisible());
            assertTrue(
                    summary.localToScene(summary.getLayoutBounds()).contains(
                            next.localToScene(next.getLayoutBounds())),
                    "The next construction must fit inside the fixed summary");
            assertNull(summary.lookup(".scroll-pane"));
            assertNull(summary.lookup("#constructionNext-1"));
            assertNull(summary.lookup("#constructionNext-2"));
        });
    }

    public void verifyPickerClosed() {
        assertFalse(picker.getScene().getWindow().isShowing(),
                "Closing planning must return to the colony overview");
    }

    public void verifyOffer(final boolean available, final String reason,
            final int hammers, final int tools) {
        final String detail = getLabeledById("constructionDetail").getText();
        assertEquals(!available, getButtonById("constructionAdd").isDisabled(),
                detail);
        assertTrue(detail.contains(reason), detail);
        assertTrue(
                detail.contains(
                        "Cost: " + hammers + " hammers · " + tools + " tools"),
                detail);
    }

    public void verifyQueue(final List<String> expectedNames,
            final List<Integer> expectedIds, final int expectedHammerPool) {
        final List<ColonyBuildingItemProgress<?>> entries = colony()
                .getColonyBuildingQueue().getBuildingQueue();
        assertEquals(expectedNames,
                entries.stream().map(ColonyBuildingItemProgress::getName)
                        .collect(Collectors.toList()));
        assertEquals(expectedIds,
                entries.stream().map(ColonyBuildingItemProgress::getId)
                        .collect(Collectors.toList()));
        assertEquals(expectedHammerPool, colony().getWarehouse()
                .getGoods(GoodsType.HAMMERS).getAmount());
    }

    public void verifyOutsideUnits(final org.akropia.model.UnitType type,
            final long expected) {
        assertEquals(expected, getModel().getUnitsAt(colony().getLocation())
                .stream().filter(unit -> unit.getType() == type).count());
    }

    public void verifySharedHammerDisplay(final int expected) {
        assertEquals("Shared work: " + expected + " hammers.",
                getLabeledById("constructionHammerPool").getText());
    }

    public void verifyStocksAndPopulation(final int hammers, final int tools,
            final int population) {
        assertEquals(hammers, colony().getWarehouse()
                .getGoods(GoodsType.HAMMERS).getAmount());
        assertEquals(tools,
                colony().getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertEquals(population, colony().getUnitsInsideColony().size());
        assertEquals(10000, colony().getOwner().getGold());
    }

    /** Verify the colony at the fixture location in the given game. */
    public void verifyOwnerAndStocks(final org.akropia.model.Model model,
            final String ownerName, final int hammers, final int tools) {
        final Colony checked = model.getColonyAt(Location.of(24, 16))
                .orElseThrow();
        assertEquals(ownerName, checked.getOwner().getName());
        assertEquals(hammers,
                checked.getWarehouse().getGoods(GoodsType.HAMMERS).getAmount());
        assertEquals(tools,
                checked.getWarehouse().getGoods(GoodsType.TOOLS).getAmount());
        assertEquals(10000, model.getPlayerByName("Dutch").getGold());
    }

    public void rememberBuildingCards() {
        getRobot().interact(() -> {
            buildingCards.clear();
            getNodeFinder().lookup(".colony-structures")
                    .queryAs(javafx.scene.layout.GridPane.class).getChildren()
                    .forEach(card -> buildingCards.put(card.getId(), card));
        });
    }

    public void verifyBuildingCardsReplaced(final List<String> changedIds) {
        getRobot().interact(() -> {
            assertEquals(16, buildingCards.size());
            buildingCards.forEach((id, previous) -> {
                final javafx.scene.Node current = getNodeFinder()
                        .lookup("#" + id).query();
                if (changedIds.contains(id)) {
                    assertNotSame(previous, current, id);
                } else {
                    assertSame(previous, current, id);
                }
            });
        });
    }

    public void verifyDisplayedProduction(final String id,
            final String expected) {
        getRobot().interact(() -> {
            final javafx.scene.Node card = getNodeFinder().lookup("#" + id)
                    .query();
            assertEquals(expected, ((javafx.scene.control.Label) card
                    .lookup(".production .diffPositive")).getText());
        });
    }

    public void verifyDisplayedBuilding(final String id,
            final ConstructionType type, final String name,
            final boolean built) {
        getRobot().interact(() -> {
            final javafx.scene.Node card = getNodeFinder().lookup("#" + id)
                    .query();
            assertEquals(type, card.getUserData());
            assertEquals(name,
                    ((javafx.scene.control.Label) card.lookup(".building-name"))
                            .getText());
            assertEquals(!built,
                    card.getStyleClass().contains("building-empty"));
            assertTrue(card.isVisible());
        });
    }

    public void verifyBuilding(final ConstructionType type, final int count) {
        assertEquals(count, colony().getConstructions().stream()
                .filter(c -> c.getType() == type).count());
    }

    public void verifyResourceProgress(final String id, final String amount,
            final String rate, final String time, final double fraction,
            final boolean required) {
        final javafx.scene.control.ProgressBar bar = getNodeFinder()
                .lookup("#" + id + "Bar")
                .queryAs(javafx.scene.control.ProgressBar.class);
        assertEquals(fraction, bar.getProgress(), 0.001);
        assertEquals(amount, getLabeledById(id + "Amount").getText());
        assertEquals(rate, getLabeledById(id + "Rate").getText());
        assertEquals(time, getLabeledById(id + "Time").getText());
        assertEquals(required ? 1 : 0.5, bar.getParent().getOpacity(), 0.001);
        assertTrue(bar.isVisible());
        for (final String suffix : List.of("Name", "Amount", "Rate", "Time")) {
            final javafx.scene.control.Labeled label = getLabeledById(
                    id + suffix);
            final javafx.scene.text.Text rendered = (javafx.scene.text.Text) label
                    .lookup(".text");
            assertEquals(label.getText(), rendered.getText(),
                    id + suffix + " must not be truncated");
        }

        assertTrue(bar.getWidth() >= 70);
        final Node work = getNodeFinder().lookup("#constructionWorkBar")
                .query();
        final Node tools = getNodeFinder().lookup("#constructionToolsBar")
                .query();
        assertTrue(
                work.localToScene(work.getLayoutBounds()).getMaxY() < tools
                        .localToScene(tools.getLayoutBounds()).getMinY(),
                "Construction resources occupy separate rows");
        assertTrue(bar.getAccessibleText().contains(amount));
        final javafx.scene.image.ImageView icon = (javafx.scene.image.ImageView) getLabeledById(
                id + "Name").getGraphic();
        assertSame(getContext()
                .getClassFromGuice(org.akropia.gui.image.ImageCache.class)
                .getImage(id.equals("constructionWork")
                        ? "construction-hammer.png"
                        : "construction-tools.png"),
                icon.getImage());
    }

    public void verifyForecast(final String expected) {
        assertEquals(expected,
                getLabeledById("constructionForecast").getText());
    }

    public void verifyEmptyProgress() {
        verifyStatus(
                "Choose Plan to select a project. Work needs a carpenter and lumber.");
        final javafx.scene.control.Label instruction = (javafx.scene.control.Label) getLabeledById(
                "constructionStatus");
        final javafx.scene.text.Text rendered = (javafx.scene.text.Text) instruction
                .lookup(".text");
        assertEquals(instruction.getText(), rendered.getText(),
                "The complete instruction is visible");
        for (String id : List.of("constructionWork", "constructionTools")) {
            assertTrue(getNodeFinder().lookup("#" + id + "Bar").queryAll()
                    .isEmpty());
        }
    }

    public void verifyStatus(final String expected) {
        assertEquals(expected, getLabeledById("constructionStatus").getText());
        assertEquals(!expected.isEmpty(),
                getLabeledById("constructionStatus").isVisible());
    }

    public void verifyChangedOffer() {
        assertEquals(
                "The colony has changed. Select a project again to review its current requirements.",
                getLabeledById("constructionFeedback").getText());
        assertTrue(getButtonById("constructionAdd").isDisabled());
    }

    public void verifyCzechOffer() {
        assertEquals("Potvrdit a přidat",
                getButtonById("constructionAdd").getText());
        assertFalse(getButtonById("constructionAdd").isDisabled());
        assertTrue(getLabeledById("constructionDetail").getText()
                .contains("Cena: 52 kladiv · 0 nástrojů"));
    }

    public void verifyReplacedModelUnchanged(
            final org.akropia.model.Model previous) {
        assertNotSame(previous, getModel());
        assertTrue(previous.getColonyAt(Location.of(24, 16)).orElseThrow()
                .getColonyBuildingQueue().getBuildingQueue().isEmpty());
        assertTrue(
                colony().getColonyBuildingQueue().getBuildingQueue().isEmpty());
    }
}
