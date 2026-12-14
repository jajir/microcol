package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.akropia.gui.screen.colony.PanelColonyName;
import org.akropia.gui.screen.turnreport.TurnEventPanel;
import org.testfx.util.WaitForAsyncUtils;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

/**
 * Object allows to test one unit shown in right panel.
 */
public class ScreenTurnReport extends AbstractScreen {

    public static ScreenTurnReport of(final TestContext context) {
        return new ScreenTurnReport(context);

    }

    private Button retainedAction;

    private ScreenTurnReport(final TestContext context) {
        super(context);
    }

    public void verifyReady() {
        assertNotNull(getButtonOk());
    }

    public void close() {
        getRobot().clickOn(getButtonOk(), MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /**
     * Close the report with Escape; unlike a click, the pointer stays where it
     * rested on the map.
     */
    public void closeWithEscape() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public Button getButtonOk() {
        return getNodeFinder().lookup("#closeButtonId").queryAs(Button.class);
    }

    public void verifyCompletedHomeVoyage(final int shipId,
            final boolean automatic) {
        final org.akropia.model.Unit ship = getModel().getUnitById(shipId);
        assertTrue(
                ship.isAtEuropePort() || ship.isAtHighSea()
                        && !((org.akropia.model.PlaceHighSea) ship.getPlace())
                                .isTravelToEurope(),
                "The home voyage must have finished before checking its notice");
        assertEquals(automatic,
                getModel().getTradeRouteAssignment(ship).isPresent());
    }

    public void verifyNumberOfEvents(final int expectedNumberOfEvents) {
        assertEquals(expectedNumberOfEvents, getEventPanels().size(),
                String.format(
                        "Number of events '%s' is different from expected number of events '%s'",
                        getEventPanels().size(), expectedNumberOfEvents));
    }

    public void verifyFamineWorkerIdentity(final String colonyName,
            final org.akropia.model.UnitType profession) {
        final var player = getContext()
                .getClassFromGuice(
                        org.akropia.gui.event.model.GameModelController.class)
                .getHumanPlayer();
        final var losses = getModel().getTurnEventStore().getForPlayer(player)
                .stream()
                .filter(org.akropia.model.turnevent.TurnEventFaminePlagueColony.class::isInstance)
                .map(org.akropia.model.turnevent.TurnEventFaminePlagueColony.class::cast)
                .filter(loss -> loss.getColonyName().equals(colonyName)
                        && loss.getVictim() == profession)
                .collect(java.util.stream.Collectors.toList());
        assertEquals(1, losses.size(),
                "Expected one loss of the specified profession and colony");
        final var loss = losses.get(0);
        final var i18n = getContext()
                .getClassFromGuice(org.akropia.i18n.I18n.class);
        final boolean development = getContext()
                .getClassFromGuice(
                        org.akropia.gui.preferences.DeveloperMode.class)
                .isEnabled();
        final String identity = loss.getUnitName() + " · "
                + i18n.get(org.akropia.gui.UnitTypes.getUnitName(profession))
                + (development ? " #" + loss.getVictimId() : "");
        verifyThatAtLeastOneEventMessageContains(
                "Famine in colony " + colonyName + " killed " + identity + ".");
    }

    public void verifyColonyArrival(final String colonyName,
            final org.akropia.model.UnitType profession) {
        final var player = getContext()
                .getClassFromGuice(
                        org.akropia.gui.event.model.GameModelController.class)
                .getHumanPlayer();
        final var arrivals = getModel().getTurnEventStore().getForPlayer(player)
                .stream()
                .filter(org.akropia.model.turnevent.TurnEventNewUnitInColony.class::isInstance)
                .map(org.akropia.model.turnevent.TurnEventNewUnitInColony.class::cast)
                .filter(event -> event.getColonyName().equals(colonyName))
                .collect(java.util.stream.Collectors.toList());
        assertEquals(1, arrivals.size());
        final var arrival = arrivals.get(0);
        assertEquals(profession, arrival.getUnitType());
        verifyEventMessageCount("Colony " + colonyName + ": "
                + expectedUnitLabel(arrival.getUnitId()) + " has arrived.", 1);
    }

    public void verifyFamineLossCount(final int expectedCount) {
        final long actualCount = getEventPanels().stream()
                .map(panel -> (Label) panel.getChildren().get(1))
                .map(Label::getText)
                .filter(message -> message.startsWith("Famine in colony "))
                .count();
        assertEquals(expectedCount, actualCount);
    }

    public void verifyEventMessageCount(final String expectedPart,
            final int expectedCount) {
        final long count = getEventPanels().stream()
                .map(panel -> ((Label) panel.getChildren().get(1)).getText())
                .filter(message -> message.contains(expectedPart)).count();
        assertEquals(expectedCount, count,
                String.format(
                        "Unexpected number of turn events containing '%s'",
                        expectedPart));
    }

    public void verifyOpenColonyAction(final int colonyId,
            final String expectedText) {
        final Button button = getOpenColonyButton(colonyId);
        assertEquals(expectedText, button.getText());
        assertTrue(button.isVisible() && !button.isDisabled(),
                "Open colony action must be available");
        assertTrue(button.getWidth() >= button.prefWidth(-1),
                "Open colony label must not be truncated");
        final javafx.scene.layout.Region row = (javafx.scene.layout.Region) button
                .getParent();
        final javafx.scene.layout.Region report = (javafx.scene.layout.Region) row
                .getParent();
        assertTrue(row.getWidth() <= report.getWidth(),
                String.format(
                        "Open colony row width %s must fit the report width %s",
                        row.getWidth(), report.getWidth()));
    }

    /** The notice of the named colony offers Open colony. */
    public void verifyOpenColonyActionFor(final String colonyName,
            final String expectedText) {
        verifyOpenColonyAction(
                getModel().getColonyByName(colonyName).orElseThrow().getId(),
                expectedText);
    }

    /**
     * Reach the report's Open colony action with Tab and activate it with
     * Space.
     */
    public ColonyScreen openColonyWithKeyboard(final int colonyId,
            final String expectedColonyName) {
        final Button button = getOpenColonyButton(colonyId);
        for (int i = 0; i < 40 && !button.isFocused(); i++) {
            getRobot().push(KeyCode.TAB);
            WaitForAsyncUtils.waitForFxEvents();
        }
        if (!button.isFocused()) {
            throw new IllegalStateException(
                    "Open colony action is not keyboard reachable");
        }
        getRobot().push(KeyCode.SPACE);
        WaitForAsyncUtils.waitForFxEvents();
        return ColonyScreen.of(getContext(), expectedColonyName);
    }

    public ColonyScreen openColonyWithMouse(final int colonyId,
            final String expectedColonyName) {
        getRobot().clickOn(getOpenColonyButton(colonyId), MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
        return ColonyScreen.of(getContext(), expectedColonyName);
    }

    public void verifyColonyNoticeActions(final int colonyId,
            final int expectedCount) {
        assertEquals(expectedCount, getNodeFinder()
                .lookup("#turnEventOpenColony-" + colonyId).queryAll().size());
    }

    /** Keep the shown action so it can be used after the game changes. */
    public void retainOpenColonyAction(final int colonyId) {
        retainedAction = getOpenColonyButton(colonyId);
    }

    public void clickRetainedOpenColonyAction() {
        getRobot().clickOn(retainedAction, MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Fire the retained action even if its old report is no longer shown. */
    public void fireRetainedOpenColonyAction() {
        getRobot().interact(retainedAction::fire);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyShown() {
        assertTrue(isButtonBackVisible(), "The turn report must stay shown");
    }

    public void verifyOpenColonyActionAbsent(final int colonyId) {
        assertTrue(
                getNodeFinder().lookup("#turnEventOpenColony-" + colonyId)
                        .tryQuery().isEmpty(),
                "Open colony action must not be offered");
    }

    public void verifyColonyScreenNotShown() {
        assertFalse(isCssIdVisible(PanelColonyName.COLONY_NAME_ID),
                "The inaccessible colony must not be opened");
    }

    /**
     * The arrival notice offers Open Europe as a visible, untruncated action.
     */
    public void verifyOpenEuropeAction(final String expectedText) {
        final Button button = getOpenEuropeButton();
        assertEquals(expectedText, button.getText());
        assertTrue(button.isVisible() && !button.isDisabled(),
                "Open Home port action must be available");
        assertTrue(button.getWidth() >= button.prefWidth(-1),
                "Open Home port label must not be truncated");
    }

    public void verifyOpenEuropeActionsForVisibleEvents() {
        getRobot().interact(() -> {
            final long expected = getContext()
                    .getClassFromGuice(
                            org.akropia.gui.screen.turnreport.TeService.class)
                    .getMessages().stream()
                    .filter(org.akropia.gui.screen.turnreport.TeItemEurope.class::isInstance)
                    .count();
            assertEquals(expected,
                    getNodeFinder().lookup("#turnEventOpenEurope").queryAll()
                            .size(),
                    "Only displayed Home port events offer navigation");
        });
    }

    /** Activate the report's Open Europe action with the mouse. */
    public EuropePortScreen openEuropeWithMouse() {
        getRobot().clickOn(getOpenEuropeButton(), MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
        return EuropePortScreen.of(getContext());
    }

    /**
     * Close the report with its Close button. With the Europe opening
     * preference on, the arrival then shows Europe.
     */
    public EuropePortScreen closeIntoEurope() {
        close();
        return EuropePortScreen.of(getContext());
    }

    public void verifyNoticeIcon(final String messagePart,
            final String expectedIconId) {
        final Label message = getNodeFinder().lookup(".turn-event .label")
                .queryAllAs(Label.class).stream()
                .filter(label -> label.getText().contains(messagePart))
                .findFirst().orElseThrow();
        final javafx.scene.layout.GridPane row = (javafx.scene.layout.GridPane) message
                .getParent();
        final javafx.scene.layout.StackPane iconCell = (javafx.scene.layout.StackPane) row
                .getChildren().get(0);
        assertEquals(1, iconCell.getChildren().size());
        assertTrue(iconCell.getChildren()
                .get(0) instanceof javafx.scene.image.ImageView);
        final javafx.scene.image.ImageView icon = (javafx.scene.image.ImageView) iconCell
                .getChildren().get(0);
        assertEquals(expectedIconId, icon.getId());
        assertTrue(icon.isVisible());
        assertTrue(icon.getBoundsInParent().getWidth() > 0);
        assertTrue(icon.getImage() != null && !icon.getImage().isError());
    }

    public void verifyMapAction(final org.akropia.model.Location at,
            final String expectedText) {
        final Button button = getMapButton(at);
        assertEquals(expectedText, button.getText());
        assertTrue(button.isVisible() && !button.isDisabled());
    }

    public GamePage showOnMap(final org.akropia.model.Location at)
            throws Exception {
        revealGameContent(getMapButton(at));
        getRobot().clickOn(getMapButton(at), MouseButton.PRIMARY);
        WaitForAsyncUtils.waitFor(5, java.util.concurrent.TimeUnit.SECONDS,
                () -> isCssIdVisible(
                        org.akropia.gui.screen.game.components.ButtonsGamePanel.BUTTON_NEXT_TURN_ID)
                        && getContext().getArea().isLocationVisible(at));
        WaitForAsyncUtils.waitForFxEvents();
        return GamePage.of(getContext());
    }

    private Button getMapButton(final org.akropia.model.Location at) {
        return getNodeFinder()
                .lookup("#turnEventShowOnMap-" + at.getX() + "-" + at.getY())
                .queryAs(Button.class);
    }

    private javafx.scene.control.ScrollPane reportScroll() {
        return getNodeFinder().lookup(".turn-report-screen .screen-scroll")
                .queryAs(javafx.scene.control.ScrollPane.class);
    }

    public void scrollReport(final double position) {
        getRobot().interact(() -> reportScroll().setVvalue(position));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyScrollPosition(final double expected) {
        assertEquals(expected, reportScroll().getVvalue(), 0.01);
        assertTrue(reportScroll().getContent().getBoundsInLocal()
                .getHeight() > reportScroll().getViewportBounds().getHeight(),
                "Fixture must exercise an overflowing report");
    }

    public void verifyReportAppearance() {
        final javafx.scene.layout.Region root = getNodeFinder()
                .lookup(".turn-report-screen")
                .queryAs(javafx.scene.layout.Region.class);
        assertEquals(javafx.scene.paint.Color.web("#FFF9EC"),
                root.getBackground().getFills().get(0).getFill());
        for (TurnEventPanel panel : getEventPanels()) {
            assertTrue(
                    panel.getBorder() == null
                            || panel.getBorder().getStrokes().isEmpty(),
                    "Notices must not have separators");
            final Label message = (Label) panel.getChildren().get(1);
            assertTrue(message.isWrapText());
            assertTrue(message.getWidth() <= panel.getWidth());
        }
    }

    /**
     * All notices share the same three columns, including rows without icons.
     */
    public void verifyReportColumns() {
        getRobot().interact(() -> {
            Double messageX = null;
            Double actionsX = null;
            for (TurnEventPanel panel : getEventPanels()) {
                final Label message = (Label) panel.getChildren().get(1);
                final javafx.scene.layout.FlowPane actions = (javafx.scene.layout.FlowPane) panel
                        .getChildren().get(2);
                assertEquals(3, panel.getColumnConstraints().size());
                assertTrue(message.getWidth() > 0);
                assertTrue(message.getBoundsInParent().getMaxX() <= actions
                        .getLayoutX());
                assertEquals(message.getLayoutY(), actions.getLayoutY(), 1);
                if (messageX != null) {
                    assertEquals(messageX, message.getLayoutX(), 1);
                    assertEquals(actionsX, actions.getLayoutX(), 1);
                }
                messageX = message.getLayoutX();
                actionsX = actions.getLayoutX();
                for (javafx.scene.Node action : actions.getChildren()) {
                    assertTrue(
                            action.getBoundsInParent()
                                    .getMaxX() <= actions.getWidth() + 1,
                            "Navigation must fit its column");
                }
            }
        });
    }

    private Button getOpenEuropeButton() {
        return getNodeFinder().lookup("#turnEventOpenEurope")
                .queryAs(Button.class);
    }

    private Button getOpenColonyButton(final int colonyId) {
        return getNodeFinder().lookup("#turnEventOpenColony-" + colonyId)
                .queryAs(Button.class);
    }

    private List<TurnEventPanel> getEventPanels() {
        final String cssClass = ".turn-event";
        final Set<TurnEventPanel> panels = getNodeFinder().lookup(cssClass)
                .queryAll();
        return new ArrayList<TurnEventPanel>(panels);
    }

    public void verifyUnitMessage(final int unitId,
            final org.akropia.model.UnitType profession,
            final String expectedOutcome) {
        final org.akropia.i18n.I18n i18n = getContext()
                .getClassFromGuice(org.akropia.i18n.I18n.class);
        verifyThatAtLeastOneEventMessageContains(expectedUnitLabel(unitId,
                i18n.get(org.akropia.gui.UnitTypes.getUnitName(profession)))
                + " " + expectedOutcome);
    }

    public void verifyUnitIdentity(final int unitId,
            final boolean development) {
        final org.akropia.model.Unit unit = getModel().getUnitById(unitId);
        final String identity = org.akropia.gui.UnitTypes.label(
                getContext().getClassFromGuice(org.akropia.i18n.I18n.class),
                unit);
        final List<String> messages = getEventPanels().stream()
                .map(panel -> ((Label) panel.getChildren().get(1)).getText())
                .filter(text -> text.contains(identity))
                .collect(java.util.stream.Collectors.toList());
        assertFalse(messages.isEmpty(), "Missing worker identity: " + identity);
        for (final String message : messages) {
            assertEquals(development,
                    message.contains(identity + " #" + unitId), message);
            if (!development) {
                assertFalse(message.matches("(?s).*#[0-9]+.*"), message);
            }
        }
    }

    public void verifyThatAtLeastOneEventMessageContains(
            final String expectedMessagePart) {
        final List<String> messages = new ArrayList<>();
        for (final TurnEventPanel eventPane : getEventPanels()) {
            final Label label = (Label) eventPane.getChildren().get(1);
            final String strLabel = label.getText();
            messages.add(strLabel);
            if (strLabel.contains(expectedMessagePart)) {
                return;
            }
        }
        final StringBuilder out = new StringBuilder();
        messages.forEach(msg -> {
            out.append(msg);
            out.append(", ");
        });
        fail(String.format("No turn event contains text '%s'. Messages was: %s",
                expectedMessagePart, out.toString()));
    }

}
