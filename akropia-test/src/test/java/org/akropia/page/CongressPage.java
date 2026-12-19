package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.akropia.model.*;
import org.testfx.util.WaitForAsyncUtils;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.TitledPane;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Region;

/** Congress choices and persistent outcomes through the player's screen. */
public final class CongressPage extends AbstractScreen {
    private com.google.gson.JsonElement previousWorld;

    private int rememberedOwls;
    private double windowWidth;
    private double windowHeight;
    private boolean windowFullScreen;

    public CongressPage(TestContext context) {
        super(context);
    }

    private Player player() {
        return getModel().getCurrentPlayer();
    }

    public void verifyKnowledgeOnMap(final boolean visible) {
        getRobot().interact(() -> {
            assertFalse(isCssIdVisible("congressPage"));
            final var button = getButtonById("congress");
            assertEquals(visible, button.isVisible());
            assertEquals(visible, button.isManaged());
        });
    }

    public void open() {
        rememberWindow();
        clickOnButtonWithId("congress");
    }

    public void hoverOpenButton() {
        getRobot().moveTo(getButtonById("congress"));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void openWithShortcut() {
        rememberWindow();
        getRobot().push(javafx.scene.input.KeyCode.K);
        WaitForAsyncUtils.waitForFxEvents();
    }

    private void rememberWindow() {
        getRobot().interact(() -> {
            final javafx.stage.Stage stage = getContext().getPrimaryStage();
            windowWidth = stage.getWidth();
            windowHeight = stage.getHeight();
            windowFullScreen = stage.isFullScreen();
        });
    }

    public void closeWithEscape() {
        getRobot().push(javafx.scene.input.KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyHeading(final String expectedTitle) {
        assertEquals(expectedTitle,
                ((javafx.scene.control.Label) getNodeFinder()
                        .lookup("#congressHeading").query()).getText());
    }

    public void verifyFillsGameWindow(final String expectedReturnText) {
        getRobot().interact(() -> {
            final javafx.scene.Node page = getNodeFinder()
                    .lookup("#congressPage").query();
            final javafx.scene.Scene scene = getContext().getPrimaryStage()
                    .getScene();
            assertEquals(scene, page.getScene(),
                    "Congress uses the primary scene");
            final javafx.geometry.Bounds bounds = page
                    .localToScene(page.getLayoutBounds());
            assertEquals(0, bounds.getMinX(), 1);
            assertEquals(0, bounds.getMinY(), 1);
            assertEquals(scene.getWidth(), bounds.getWidth(), 1);
            assertEquals(scene.getHeight(), bounds.getHeight(), 1);
            assertEquals(expectedReturnText,
                    getButtonById("congressClose").getText());
            final javafx.scene.Node status = page.lookup("#statusBar");
            assertTrue(status.isVisible());
            assertTrue(insideScene(status),
                    "The live status bar stays in the game window");
            assertFalse(isCssIdVisible("congress"),
                    "The map toolbar is replaced");
            verifyWindowUnchanged();
        });
    }

    public void verifyReturnedToGame() throws Exception {
        WaitForAsyncUtils.waitFor(10, TimeUnit.SECONDS,
                () -> isCssIdVisible("congress"));
        assertFalse(isCssIdVisible("congressPage"));
        assertFalse(getButtonById("congress").isDisabled());
        getRobot().interact(this::verifyWindowUnchanged);
    }

    private void verifyWindowUnchanged() {
        final javafx.stage.Stage stage = getContext().getPrimaryStage();
        assertEquals(1,
                javafx.stage.Window.getWindows().stream()
                        .filter(javafx.stage.Window::isShowing).count(),
                "Congress creates no additional window");
        assertEquals(windowWidth, stage.getWidth(), 1);
        assertEquals(windowHeight, stage.getHeight(), 1);
        assertEquals(windowFullScreen, stage.isFullScreen());
    }

    public void close() {
        clickOnButtonWithId("congressClose");
    }

    public void select(Founder founder) {
        clickOnButtonWithId("founder-" + founder.name());
    }

    public void choose() {
        clickOnButtonWithId("congressChoose");
    }

    public void rememberWorld() {
        previousWorld = new com.google.gson.Gson()
                .toJsonTree(getModel().save());
    }

    public void chooseElsewhere(Founder founder) {
        getRobot().interact(
                () -> player().chooseFounder(player().getFounderOffers()
                        .stream().filter(offer -> offer.getFounder() == founder)
                        .findFirst().orElseThrow()));
    }

    public void verifyWorldUnchanged() {
        assertEquals(previousWorld,
                new com.google.gson.Gson().toJsonTree(getModel().save()));
    }

    private ToggleButton node(Founder founder) {
        return getNodeFinder()
                .lookup(founder == null ? "#knowledgeRoot"
                        : "#founder-" + founder.name())
                .queryAs(ToggleButton.class);
    }

    public void hoverDiscovery(Founder founder) {
        revealGameContent(node(founder));
        getRobot().moveTo(node(founder));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void followDiscovery(Founder founder) {
        clickOnButtonWithId("knowledgeLink-" + founder.name());
    }

    public void showNation() {
        if (!getNodeFinder().lookup("#knowledgeReport")
                .queryAs(ToggleButton.class).isSelected())
            clickOnButtonWithId("knowledgeReport");
    }

    public void verifyAvailableDiscoveries(Founder... expected) {
        getRobot().interact(() -> {
            Set<Founder> actual = java.util.EnumSet.noneOf(Founder.class);
            for (Founder founder : Founder.values()) {
                var style = node(founder).getGraphic().getStyleClass();
                if (style.contains("available") || style.contains("tooFew"))
                    actual.add(founder);
            }
            assertEquals(Set.of(expected), actual);
            assertEquals(actual, player().getFounderOffers().stream()
                    .map(FounderOffer::getFounder).collect(Collectors.toSet()));
        });
    }

    public void verifyTreeLayout() {
        getRobot().interact(() -> {
            final Region tree = getNodeFinder().lookup("#congressCandidates")
                    .queryAs(Region.class);
            final ScrollPane scroll = getNodeFinder().lookup("#knowledgeScroll")
                    .queryAs(ScrollPane.class);
            final Region panel = getNodeFinder().lookup("#knowledgeDetail")
                    .queryAs(Region.class);
            assertTrue(scroll.isVisible());
            assertTrue(scroll.localToScene(scroll.getLayoutBounds())
                    .getMaxX() <= panel.localToScene(panel.getLayoutBounds())
                            .getMinX() + 1);
            assertTrue(tree.getWidth() <= scroll.getViewportBounds().getWidth()
                    + 1, "Tree fits the viewport width");
            assertEquals(26, tree.lookupAll(".knowledge-node").size());
            assertEquals(6, Founder.firstDiscoveries().size());
            assertTrue(node(null).getGraphic().getStyleClass()
                    .contains("acquired"));
            assertTrue(node(null).isSelected());
            for (Founder f : Founder.values()) {
                ToggleButton button = node(f);
                assertEquals(f, button.getUserData());
                assertNotNull(button.getGraphic());
                assertTrue(button.getAccessibleText().length() > 20);
                assertTrue(button.getHeight() + 1 >= button
                        .prefHeight(button.getWidth()), f.name());
                assertTrue(button
                        .getLayoutY() > node(f.getPrerequisite().orElse(null))
                                .getBoundsInParent().getMaxY(),
                        f.name());
                assertTrue(button.getBoundsInParent().getMaxY() <= tree
                        .getHeight(), f.name());
            }
            final Region bar = getNodeFinder().lookup("#congressOwlProgress")
                    .queryAs(Region.class);
            assertTrue(bar.getHeight() > 0
                    && bar.getHeight() + 1 >= bar.prefHeight(bar.getWidth()),
                    "Owl bar must not shrink");
            assertTrue(insideScene(getButtonById("congressChoose")));
        });
    }

    public void verifyDiscoveryState(Founder founder, String style,
            String state, boolean canAcquire) {
        assertTrue(node(founder).isSelected());
        assertTrue(node(founder).getGraphic().getStyleClass().contains(style));
        assertEquals(state, getLabeledById("knowledgeState").getText());
        assertEquals(!canAcquire, getButtonById("congressChoose").isDisabled());
    }

    public void verifyFounderSelection(final Founder founder,
            final String expectedEffect) {
        verifyFounderSelection(founder, expectedEffect, true);
    }

    public void verifyFounderSelection(final Founder founder,
            final String expectedEffect, final boolean affordable) {
        final ToggleButton card = getNodeFinder()
                .lookup("#founder-" + founder.name())
                .queryAs(ToggleButton.class);
        assertTrue(card.isSelected());
        assertEquals(expectedEffect,
                getLabeledById("congressDetail").getText());
        assertEquals(!affordable, getButtonById("congressChoose").isDisabled());
        assertTrue(player().getSelectedFounder().isEmpty());
    }

    public void openKnowledgeHelp() {
        clickOnButtonWithId("knowledgeHelp");
    }

    public void verifyKnowledgeArtwork(final Founder founder) {
        final javafx.scene.image.ImageView image = getNodeFinder()
                .lookup("#knowledgeImage-" + founder.name())
                .queryAs(javafx.scene.image.ImageView.class);
        assertFalse(image.getImage().isError());
        assertTrue(image.getBoundsInParent().getWidth() > 0);
    }

    public void verifySelectionRequired() {
        assertTrue(getButtonById("congressChoose").isDisabled());
        assertTrue(player().getSelectedFounder().isEmpty());
    }

    public void verifyAcquiredKnowledge(String expected) {
        assertEquals(expected, getLabeledById("congressMembers").getText());
    }

    public void verifyProgress(int owls, int target, String objective,
            String members) {
        assertEquals("Owls: " + owls + " / " + target,
                getLabeledById("congressProgress").getText());
        assertEquals(objective, getLabeledById("congressObjective").getText());
        verifyAcquiredKnowledge("Acquired knowledge: " + members);
        assertEquals(owls, player().getCongressOwls());
        assertEquals(target, player().getCongressTarget());
    }

    public void verifyReward(int frigates, int gold, int colonyOwls) {
        assertEquals(frigates,
                player().getAllUnits().stream()
                        .filter(unit -> unit.getType() == UnitType.FRIGATE
                                && unit.isAtEuropePort())
                        .count());
        assertEquals(gold, player().getGold());
        assertEquals(colonyOwls, getModel().getColonyById(0).orElseThrow()
                .getWarehouse().getGoods(GoodsType.OWLS).getAmount());
        assertEquals(
                Set.of(Founder.HERNANDO_DE_SOTO, Founder.FERDINAND_MAGELLAN,
                        Founder.JOHN_PAUL_JONES),
                Set.copyOf(player().getCongressMembers()));
        assertFalse(player().isJonesDeliveryPending());
        assertEquals("Master shipbuilding: the free ship has been delivered.",
                getLabeledById("congressReward").getText());
    }

    public void verifyRoyalForce(int infantry, int cavalry, int artillery,
            int warGalleys, int remainder) {
        verifyRoyalForce(infantry, cavalry, artillery, warGalleys, remainder,
                false);
    }

    public void verifyRoyalForce(int infantry, int cavalry, int artillery,
            int warGalleys, int remainder, boolean shipped) {
        assertEquals(
                "Infantry of the mother city: " + infantry + " total, "
                        + (shipped ? 0 : infantry) + " reserve, "
                        + (shipped ? infantry : 0)
                        + " shipped, 0 destroyed, 0 captured",
                getLabeledById("congressRoyalInfantry").getText());
        assertEquals("Cavalry of the mother city: " + cavalry + " total, "
                + (shipped ? 0 : cavalry) + " reserve, "
                + (shipped ? cavalry : 0) + " shipped, 0 destroyed, 0 captured",
                getLabeledById("congressRoyalCavalry").getText());
        assertEquals(
                "Artillery of the mother city: " + artillery + " total, "
                        + (shipped ? 0 : artillery) + " reserve, "
                        + (shipped ? artillery : 0)
                        + " shipped, 0 destroyed, 0 captured",
                getLabeledById("congressRoyalArtillery").getText());
        assertEquals(
                "War Galleys: " + warGalleys + " total, "
                        + (shipped ? 0 : warGalleys) + " reserve, "
                        + (shipped ? warGalleys : 0)
                        + " shipped, 0 destroyed, 0 captured",
                getLabeledById("congressRoyalWarGalleys").getText());
        assertEquals(
                "Owls of the mother city toward the next unit: " + remainder
                        + " / 500",
                getLabeledById("congressRoyalOwls").getText());
        RoyalRoster crown = player().getCrownRoster().orElseThrow();
        assertEquals(infantry, crown.getTotal(RoyalRoster.Family.INFANTRY));
        assertEquals(cavalry, crown.getTotal(RoyalRoster.Family.CAVALRY));
        assertEquals(artillery, crown.getTotal(RoyalRoster.Family.ARTILLERY));
        assertEquals(warGalleys, crown.getTotal(RoyalRoster.Family.WAR_GALLEY));
        assertEquals(remainder, crown.getOwlRemainder());
        assertEquals(500, crown.getOwlThreshold());
    }

    /**
     * The support line shows the model's own national support, rounded down
     * (R-0203).
     */
    public void verifySupport(String label, int percent) {
        assertEquals(percent,
                player().getNationalRebelSupport().getDisplayPercent());
        assertEquals(label, getLabeledById("congressSupport").getText());
    }

    /**
     * Every Crown line equals the owner's live roster now, so neither a turn
     * nor Continue leaves the dialog on an older count (R-0203).
     */
    public void verifyRoyalForceMatchesModel() {
        RoyalRoster crown = player().getCrownRoster().orElseThrow();
        assertEquals(
                royalFamilyText("Infantry of the mother city", crown,
                        RoyalRoster.Family.INFANTRY),
                getLabeledById("congressRoyalInfantry").getText());
        assertEquals(
                royalFamilyText("Cavalry of the mother city", crown,
                        RoyalRoster.Family.CAVALRY),
                getLabeledById("congressRoyalCavalry").getText());
        assertEquals(
                royalFamilyText("Artillery of the mother city", crown,
                        RoyalRoster.Family.ARTILLERY),
                getLabeledById("congressRoyalArtillery").getText());
        assertEquals(
                royalFamilyText("War Galleys", crown,
                        RoyalRoster.Family.WAR_GALLEY),
                getLabeledById("congressRoyalWarGalleys").getText());
        assertEquals("Owls of the mother city toward the next unit: "
                + crown.getOwlRemainder() + " / " + crown.getOwlThreshold(),
                getLabeledById("congressRoyalOwls").getText());
    }

    private static String royalFamilyText(String label, RoyalRoster crown,
            RoyalRoster.Family family) {
        return label + ": " + crown.getTotal(family) + " total, "
                + crown.getCount(family, RoyalRoster.State.RESERVE)
                + " reserve, "
                + crown.getCount(family, RoyalRoster.State.SHIPPED)
                + " shipped, "
                + crown.getCount(family, RoyalRoster.State.DESTROYED)
                + " destroyed, "
                + crown.getCount(family, RoyalRoster.State.CAPTURED)
                + " captured";
    }

    /** Remember the Congress owls before a turn produces more of them. */
    public void rememberOwls() {
        rememberedOwls = player().getCongressOwls();
    }

    /** Congress keeps banking owls after independence; the Crown does not. */
    public void verifyOwlsProducedSinceRemembered() {
        assertTrue(player().getCongressOwls() > rememberedOwls,
                "The colony must produce owls after the declaration");
    }

    public void verifyRoyalGrowthRunning() {
        assertFalse(player().isDeclaredIndependence());
        assertEquals("", getLabeledById("congressRoyalStopped").getText());
    }

    public void verifyRoyalGrowthStopped() {
        assertTrue(player().isDeclaredIndependence());
        assertEquals("Army growth of the mother city stopped at independence.",
                getLabeledById("congressRoyalStopped").getText());
    }

    /** Before the rebel's first update there is no target, only the notice. */
    public void verifyInterventionAwaiting() {
        assertTrue(player().getIntervention().isEmpty());
        assertEquals(
                "Foreign intervention target is set at the next rebel update.",
                getLabeledById("congressIntervention").getText());
    }

    public void verifyInterventionProgress(final long owls, final int target) {
        final InterventionTarget state = player().getIntervention()
                .orElseThrow();
        assertEquals(target, state.getTarget());
        assertEquals(owls, state.getOwls());
        assertFalse(state.isEarned());
        assertEquals("Foreign intervention owls: " + owls + " / " + target,
                getLabeledById("congressIntervention").getText());
    }

    public void verifyInterventionEarned(final int target) {
        assertTrue(player().getIntervention().orElseThrow().isEarned());
        assertEquals(
                "Foreign intervention is earned: the target of " + target
                        + " owls is reached.",
                getLabeledById("congressIntervention").getText());
    }

    /** The earned forces wait until a free owned coastal colony is reached. */
    public void verifyInterventionForcesPending() {
        assertTrue(player().getIntervention().orElseThrow().isEarned());
        assertFalse(player().getIntervention().orElseThrow().isDelivered());
        assertEquals(
                "Foreign intervention forces wait for a free owned coastal colony that the sea reaches.",
                getLabeledById("congressInterventionForces").getText());
    }

    /** The earned forces have been delivered to the map. */
    public void verifyInterventionForcesArrived() {
        assertTrue(player().getIntervention().orElseThrow().isDelivered());
        assertEquals("Foreign intervention forces have arrived.",
                getLabeledById("congressInterventionForces").getText());
    }

    /** Every line of the Congress report, the ones that may wrap included. */
    private static final String[] TEXT_IDS = { "congressDetail",
            "congressFeedback", "congressSupport", "congressProgress",
            "congressObjective", "congressMembers", "congressReward",
            "congressRoyalInfantry", "congressRoyalCavalry",
            "congressRoyalArtillery", "congressRoyalWarGalleys",
            "congressRoyalOwls", "congressRoyalStopped", "congressIntervention",
            "congressInterventionForces" };

    /** The primary window is no larger than the given size (R-0203). */
    public void verifyWindowFits(int width, int height) {
        javafx.stage.Window window = getButtonById("congressClose").getScene()
                .getWindow();
        assertTrue(window.getWidth() <= width,
                "Congress width " + window.getWidth());
        assertTrue(window.getHeight() <= height,
                "Congress height " + window.getHeight());
    }

    /**
     * Each text line is laid out at the height its wrapped text needs, so no
     * line is cut off. The check reads the laid-out size, not the text.
     */
    public void verifyTextNotClipped() {
        for (String id : TEXT_IDS) {
            var label = getLabeledById(id);
            if (!label.getText().isEmpty()) {
                assertTrue(
                        label.getHeight() + 1 >= label
                                .prefHeight(label.getWidth()),
                        id + " is clipped");
            }
        }
    }

    /** The support line is inside the report viewport before any scrolling. */
    public void verifySupportVisible() throws Exception {
        scrollTo(0.0);
        final javafx.scene.Node support = getLabeledById("congressSupport");
        final boolean visible = WaitForAsyncUtils
                .asyncFx(() -> insideViewport(support))
                .get(5, TimeUnit.SECONDS);
        assertTrue(visible, "The support line must be inside the viewport");
    }

    /** Close stays fixed; the confirmation beside the detail is scrollable. */
    public void verifyCloseAlwaysVisible() throws Exception {
        for (double position : new double[] { 0.0, 1.0 }) {
            scrollTo(position);
            final javafx.scene.Node close = getButtonById("congressClose");
            final boolean visible = WaitForAsyncUtils.asyncFx(
                    () -> insideScene(close) && !insideViewportArea(close))
                    .get(5, TimeUnit.SECONDS);
            assertTrue(visible, "Close must stay visible at " + position);
        }
    }

    public void showFounderDecision() {
        revealGameContent(getButtonById("congressChoose"));
    }

    public void verifyFounderDecisionVisible() throws Exception {
        final javafx.scene.Node choose = getButtonById("congressChoose");
        final boolean reachable = WaitForAsyncUtils.asyncFx(
                () -> insideScene(choose) && !insideViewportArea(choose))
                .get(5, TimeUnit.SECONDS);
        assertTrue(reachable, "Founder confirmation must be reachable");
    }

    /**
     * Scrolled to the end, the last non-empty report line (the Crown roster and
     * any later line) ends inside the viewport, not below it.
     */
    public void verifyReportReachableByScrolling() throws Exception {
        scrollTo(1.0);
        javafx.scene.Node last = null;
        for (String id : TEXT_IDS) {
            if (!getLabeledById(id).getText().isEmpty()) {
                last = getLabeledById(id);
            }
        }
        final javafx.scene.Node end = last;
        final boolean reachable = WaitForAsyncUtils
                .asyncFx(() -> insideViewport(end)).get(5, TimeUnit.SECONDS);
        assertTrue(reachable, "The last report line must be reachable");
    }

    /** Show the top of the report, where the support line is. */
    public void scrollReportToStart() throws Exception {
        scrollTo(0.0);
    }

    /** Show the end of the report, where the Crown roster is. */
    public void scrollReportToEnd() throws Exception {
        showRoyalDetails();
        scrollTo(1.0);
    }

    public void showRoyalDetails() throws Exception {
        showNation();
        final TitledPane details = getNodeFinder()
                .lookup("#congressRoyalDetails").queryAs(TitledPane.class);
        if (details.isVisible() && !details.isExpanded()) {
            scrollTo(1.0);
            revealGameContent(details.lookup(".title"));
            getRobot().clickOn(details.lookup(".arrow-button"));
            WaitForAsyncUtils.waitForFxEvents();
        }
    }

    public void verifyRoyalDetailsExpanded() throws Exception {
        final TitledPane details = getNodeFinder()
                .lookup("#congressRoyalDetails").queryAs(TitledPane.class);
        WaitForAsyncUtils.waitFor(5, TimeUnit.SECONDS, () -> WaitForAsyncUtils
                .asyncFx(details::isExpanded).get(5, TimeUnit.SECONDS));
        assertTrue(
                WaitForAsyncUtils.asyncFx(details::isExpanded).get(5,
                        TimeUnit.SECONDS),
                "Royal deployment details must be expanded");
    }

    private void scrollTo(double position) throws Exception {
        final javafx.scene.control.ScrollPane scroll = getNodeFinder()
                .lookup("#congressScroll")
                .queryAs(javafx.scene.control.ScrollPane.class);
        WaitForAsyncUtils.asyncFx(() -> {
            scroll.setVvalue(position);
            return true;
        }).get(5, TimeUnit.SECONDS);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** The node lies within the scrolling report's visible area. */
    private boolean insideViewport(javafx.scene.Node node) {
        final javafx.scene.Node scroll = getNodeFinder()
                .lookup("#congressScroll").query();
        final javafx.geometry.Bounds area = scroll
                .localToScene(scroll.getBoundsInLocal());
        final javafx.geometry.Bounds bounds = node
                .localToScene(node.getBoundsInLocal());
        return bounds.getMinX() >= area.getMinX()
                && bounds.getMinY() >= area.getMinY()
                && bounds.getMaxX() <= area.getMaxX()
                && bounds.getMaxY() <= area.getMaxY();
    }

    /** The node overlaps the scrolling report's area at all. */
    private boolean insideViewportArea(javafx.scene.Node node) {
        final javafx.scene.Node scroll = getNodeFinder()
                .lookup("#congressScroll").query();
        return scroll.localToScene(scroll.getBoundsInLocal())
                .intersects(node.localToScene(node.getBoundsInLocal()));
    }

    private static boolean insideScene(javafx.scene.Node node) {
        final javafx.geometry.Bounds bounds = node
                .localToScene(node.getBoundsInLocal());
        return bounds.getMinX() >= 0 && bounds.getMinY() >= 0
                && bounds.getMaxX() <= node.getScene().getWidth()
                && bounds.getMaxY() <= node.getScene().getHeight();
    }

    public void verifyChanged() {
        assertEquals("The offer or game state changed. Reopen Knowledge.",
                getLabeledById("congressFeedback").getText());
        assertTrue(getButtonById("congressChoose").isDisabled());
    }
}
