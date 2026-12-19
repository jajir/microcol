package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import org.akropia.gui.event.model.GameModelController;
import org.akropia.model.Difficulty;
import org.akropia.model.game.FreePlayMap;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.FlowPane;
import org.akropia.model.EuropeanNation;
import org.akropia.model.Location;
import org.akropia.model.Player;
import org.akropia.model.ResourceOverlay;
import org.akropia.model.RiverSize;
import org.akropia.model.TerrainType;
import org.akropia.model.WorldMap;
import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.generation.NorthAmericaWorld;
import org.akropia.model.store.ModelPo;
import org.testfx.util.WaitForAsyncUtils;

import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;

public final class FreePlaySetupPage extends AbstractScreen {
    public FreePlaySetupPage(final TestContext context) {
        super(context);
    }

    public int selectedMapIndex() {
        if (getNodeFinder().lookup("#freePlayRandomWorld")
                .queryAs(ToggleButton.class).isSelected())
            return 4;
        for (FreePlayMap map : FreePlayMap.values()) {
            if (getNodeFinder().lookup("#freePlayMap" + map.name())
                    .queryAs(ToggleButton.class).isSelected()) {
                return map == FreePlayMap.NORTH_AMERICA ? 5 : map.ordinal();
            }
        }
        throw new IllegalStateException("No prepared map selected");
    }

    public String playerNameText() {
        return getNodeFinder().lookup("#freePlayPlayerName")
                .queryAs(TextField.class).getText();
    }

    public void selectMap(final int index) {
        worldStep();
        if (index == 4) {
            clickOnButtonWithId("freePlayRandomWorld");
        } else {
            clickOnButtonWithId("freePlayPreparedWorlds");
            final FreePlayMap map = index == 5 ? FreePlayMap.NORTH_AMERICA
                    : FreePlayMap.values()[index];
            clickOnButtonWithId("freePlayMap" + map.name());
        }
        nextStep();
    }

    public void worldStep() {
        for (int step = 0; step < 2 && !getNodeFinder().lookup("#freePlayWorld")
                .query().isVisible(); step++) {
            clickOnButtonWithId("freePlayBack");
        }
    }

    public void nextStep() {
        if (getNodeFinder().lookup("#freePlayWorld").query().isVisible()) {
            clickOnButtonWithId("freePlayNext");
        }
    }

    public void selectSize(
            final org.akropia.model.generation.GeneratedMapSize value) {
        worldStep();
        select("freePlaySize", value.ordinal());
    }

    public void selectLayout(
            final org.akropia.model.generation.GeneratedLandLayout value) {
        worldStep();
        select("freePlayLayout", value.ordinal());
    }

    public void newSeed() {
        worldStep();
        clickOnButtonWithId("freePlayNewSeed");
    }

    public String seedText() {
        return getNodeFinder().lookup("#freePlaySeed").queryAs(TextField.class)
                .getText();
    }

    public void verifyWizardStep(final boolean playerStep) {
        final javafx.scene.control.Label title = getNodeFinder()
                .lookup(".main-title")
                .queryAs(javafx.scene.control.Label.class);
        final javafx.geometry.Bounds bounds = title
                .localToScene(title.getBoundsInLocal());
        assertFalse(title.getText().isBlank());
        assertTrue(bounds.getMinY() >= 0
                && bounds.getMaxY() <= title.getScene().getHeight());

        assertFalse(getButtonById("freePlayStart").isVisible());
        assertTrue(getButtonById("freePlayNext").isVisible());
        assertEquals(playerStep, getNodeFinder().lookup("#freePlayPlayerName")
                .queryAs(TextField.class).getParent().getParent().isVisible());
    }

    public void verifySeed(final String expected) {
        assertEquals(expected, seedText());
    }

    public void verifyFreshSeed(final String previous) {
        assertFalse(seedText().isBlank());
        assertNotEquals(previous, seedText());
    }

    public void verifyPlayerName(final String expected) {
        assertEquals(expected, getNodeFinder().lookup("#freePlayPlayerName")
                .queryAs(TextField.class).getText());
    }

    public void verifySuggestedPlayerName() {
        final String name = playerNameText();
        assertFalse(name.isBlank());
        assertEquals(name, Player.normalizeDisplayName(name));
        assertNotEquals("Player", name);
        assertNotEquals("Massalia", name);
    }

    public void verifyNationVisible(final boolean visible) {
        final javafx.scene.Node row = getNodeFinder()
                .lookup("#freePlayNationRow").query();
        assertEquals(visible, row.isVisible());
        assertEquals(visible, row.isManaged());
        verifyNationNoteRemoved();
    }

    public void verifyNavigationPair(final String forwardId) {
        final javafx.scene.Node back = getNodeFinder().lookup("#freePlayBack")
                .query();
        final javafx.scene.Node forward = getNodeFinder()
                .lookup("#" + forwardId).query();
        final javafx.geometry.Bounds left = back
                .localToScene(back.getBoundsInLocal());
        final javafx.geometry.Bounds right = forward
                .localToScene(forward.getBoundsInLocal());
        assertSame(back.getParent(), forward.getParent());
        assertEquals("freePlayActions", back.getParent().getId());
        assertTrue(left.getMaxX() < right.getMinX());
        assertEquals(left.getMinY(), right.getMinY(), 2);
        assertTrue(right.getMaxX() <= forward.getScene().getWidth());
        assertTrue(right.getMinY() >= 0);
    }

    public void verifyGallery(final FreePlayMap selected) {
        final FlowPane gallery = getNodeFinder().lookup("#freePlayMap")
                .queryAs(FlowPane.class);
        assertTrue(gallery.isVisible());
        assertTrue(gallery.isManaged());
        assertEquals(5, gallery.getChildren().size());
        for (FreePlayMap map : FreePlayMap.values()) {
            final ToggleButton button = getNodeFinder()
                    .lookup("#freePlayMap" + map.name())
                    .queryAs(ToggleButton.class);
            final javafx.scene.image.ImageView preview = getNodeFinder()
                    .lookup("#freePlayPreview" + map.name())
                    .queryAs(javafx.scene.image.ImageView.class);
            assertEquals(map == selected, button.isSelected());
            assertFalse(preview.getImage().isError());
            assertEquals(480, preview.getImage().getWidth());
            assertEquals(288, preview.getImage().getHeight());
            assertEquals(240, preview.getFitWidth());
            assertEquals(144, preview.getFitHeight());
            assertFalse(button.getAccessibleText().isBlank());
            final javafx.scene.control.Label title = getNodeFinder()
                    .lookup("#freePlayMapTitle" + map.name())
                    .queryAs(javafx.scene.control.Label.class);
            assertEquals(button.getText(),
                    ((javafx.scene.text.Text) title.lookup(".text")).getText());
            final javafx.geometry.Bounds bounds = button
                    .localToScene(button.getBoundsInLocal());
            assertTrue(bounds.getMinX() >= 0);
            assertTrue(bounds.getMaxX() <= button.getScene().getWidth());
        }
        final javafx.scene.control.Label intro = getNodeFinder()
                .lookup("#expeditionCalendarIntro")
                .queryAs(javafx.scene.control.Label.class);
        assertEquals(intro.getText(),
                ((javafx.scene.text.Text) intro.lookup(".text")).getText());
        verifyGeneratedControlsHidden();
    }

    public void verifyWorldDraft(
            final org.akropia.model.generation.GeneratedMapSize size,
            final org.akropia.model.generation.GeneratedLandLayout layout,
            final String seed) {
        assertEquals(size, getNodeFinder().lookup("#freePlaySize")
                .queryAs(ChoiceBox.class).getValue());
        assertEquals(layout, getNodeFinder().lookup("#freePlayLayout")
                .queryAs(ChoiceBox.class).getValue());
        verifySeed(seed);
    }

    public void verifyWizardChoices() {
        assertEquals(4, getNodeFinder().lookup("#freePlaySize")
                .queryAs(ChoiceBox.class).getItems().size());
        assertEquals(3, getNodeFinder().lookup("#freePlayLayout")
                .queryAs(ChoiceBox.class).getItems().size());
        assertFalse(seedText().isBlank());
        verifySelectedMap(4, "Random world");
    }

    public void verifyWizardWorld(final String seed,
            final org.akropia.model.generation.GeneratedMapSize size,
            final org.akropia.model.generation.GeneratedLandLayout layout,
            final String playerName) throws Exception {
        WaitForAsyncUtils.waitFor(60, java.util.concurrent.TimeUnit.SECONDS,
                () -> getModel().isGameStarted());
        final ModelPo saved = getModel().save();
        assertEquals(seed, saved.getGeneratedWorld().getTextSeed());
        assertEquals(size, saved.getGeneratedWorld().getSize());
        assertEquals(layout, saved.getGeneratedWorld().getLayout());
        assertEquals(size.getWidth(), saved.getMap().getMaxX());
        assertEquals(size.getHeight(), saved.getMap().getMaxY());
        assertEquals(playerName,
                getModel().getPlayers().stream().filter(Player::isHuman)
                        .findFirst().orElseThrow().getDisplayName());
        assertFalse(saved.getMap().getRiverMap().isEmpty());
        assertFalse(saved.getMap().getResourceMap().isEmpty());
        assertTrue(saved.getNativeSettlements().size() >= 3);
    }

    public void verifySavedWizardSeed(final String expected) {
        final GameModelPo data = new GameModelPoDao()
                .loadPlayerGame(continueFile());
        assertEquals(expected,
                data.getModel().getGeneratedWorld().getTextSeed());
        assertArrayEquals(getModel().save().getMap().getTiles(),
                data.getModel().getMap().getTiles());
    }

    public void verifyOriginalWorldLandscape() {
        final WorldMap map = getModel().getMap();
        assertTrue(map.getTerrainAt(Location.of(24, 14)).isHasTrees());
        assertEquals(ResourceOverlay.GAME,
                map.getResourceOverlayAt(Location.of(24, 14)));
        assertEquals(ResourceOverlay.PRIME_FOOD,
                map.getResourceOverlayAt(Location.of(25, 14)));
        assertEquals(ResourceOverlay.FISHERY,
                map.getResourceOverlayAt(Location.of(19, 8)));
        assertEquals(TerrainType.LAKE,
                map.getTerrainTypeAt(Location.of(19, 8)));
        assertEquals(TerrainType.LAKE,
                map.getTerrainTypeAt(Location.of(15, 12)));
        assertEquals(TerrainType.GRASSLAND,
                map.getTerrainTypeAt(Location.of(20, 8)));
        assertEquals(RiverSize.LARGE, map.getRiverSizeAt(Location.of(22, 13)));
        assertTrue(
                map.hasRiverSegment(Location.of(22, 13), Location.of(23, 13)));
        assertTrue(
                map.hasRiverSegment(Location.of(23, 13), Location.of(24, 13)));
        assertEquals(RiverSize.LARGE, map.getRiverSizeAt(Location.of(25, 13)));
        assertTrue(
                map.hasRiverSegment(Location.of(24, 13), Location.of(25, 13)));
        assertTrue(map.hasLostCityRumorAt(Location.of(18, 25)));
    }

    public void verifyShipOnWater(final int shipId,
            final Location expectedLocation,
            final TerrainType expectedTerrain) {
        assertEquals(expectedLocation,
                getModel().getUnitById(shipId).getLocation());
        assertEquals(expectedTerrain,
                getModel().getMap().getTerrainTypeAt(expectedLocation));
        assertTrue(getModel().getPlayerByName("Dutch")
                .isCurrentlyVisible(expectedLocation));
    }

    public void verifyLakeSeparatedFromSea(final Location lake) {
        final WorldMap map = getModel().getMap();
        assertEquals(TerrainType.LAKE, map.getTerrainTypeAt(lake));
        assertTrue(lake.getNeighbors().stream().filter(map::isValid)
                .allMatch(at -> !map.getTerrainTypeAt(at).isSea()
                        || map.getTerrainTypeAt(at) == TerrainType.LAKE));
    }

    public void selectNation(final EuropeanNation nation) {
        nextStep();
        select("freePlayNation", nation.ordinal());
    }

    public void selectDifficulty(final Difficulty difficulty) {
        nextStep();
        final String name = getContext()
                .getClassFromGuice(org.akropia.gui.LocalizationHelper.class)
                .getDifficultyName(difficulty);
        getRobot().clickOn("#freePlayDifficulty");
        WaitForAsyncUtils.waitForFxEvents();
        final javafx.scene.Node item = getListOfNodes(".context-menu .label")
                .stream()
                .filter(node -> name.equals(
                        ((javafx.scene.control.Labeled) node).getText()))
                .findFirst().orElseThrow();
        getRobot().clickOn(item);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyDifficultySelection(final Difficulty expected,
            final String expectedLabel) {
        final ChoiceBox<?> choice = getNodeFinder()
                .lookup("#freePlayDifficulty").queryAs(ChoiceBox.class);
        assertTrue(choice.isVisible());
        assertEquals(5, choice.getItems().size());
        assertEquals(expected.ordinal(),
                choice.getSelectionModel().getSelectedIndex());
        final String selected = choice.getConverter() == null
                ? String.valueOf(choice.getSelectionModel().getSelectedItem())
                : difficultyLabel(choice);
        assertEquals(expectedLabel, selected);
    }

    private <T> String difficultyLabel(final ChoiceBox<T> choice) {
        return choice.getConverter()
                .toString(choice.getSelectionModel().getSelectedItem());
    }

    public void verifyGameDifficulty(final Difficulty expected,
            final String expectedLabel) {
        assertEquals(expected, getModel().getDifficulty());
        assertEquals(expected, getModel().save().getDifficulty());
        assertTrue(
                getNodeFinder().lookup("#gameDifficulty").queryAll().isEmpty(),
                "The map has no difficulty label");
    }

    /**
     * @return the recovery save Continue opens: the initial turn snapshot, or
     *         the latest position when leaving saved the game (R-0387)
     */
    private java.io.File continueFile() {
        return getContext()
                .getClassFromGuice(
                        org.akropia.gui.dialog.PersistingService.class)
                .continueFile();
    }

    public void verifySavedDifficulty(final Difficulty expected) {
        final java.io.File file = continueFile();
        final org.akropia.model.game.po.GameModelPo data = new org.akropia.model.game.po.GameModelPoDao()
                .loadPlayerGame(file);
        assertEquals(expected, data.getModel().getDifficulty());
    }

    public void enterSeed(final String value) {
        worldStep();
        final TextField input = getNodeFinder().lookup("#freePlaySeed")
                .queryAs(TextField.class);
        getRobot().clickOn(input).push(KeyCode.END)
                .eraseText(input.getText().length()).write(value);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyPreview(final String expectedPreview) {
        assertEquals(expectedPreview,
                getLabeledById("freePlayGeneratedPreview").getText());
    }

    public void verifyGeneratedControlsHidden() {
        assertFalse(getNodeFinder().lookup("#freePlayGenerated")
                .queryAs(javafx.scene.Node.class).isVisible());
    }

    public void verifySeedRejected(final String expectedError) {
        assertEquals(expectedError,
                getLabeledById("freePlayNameError").getText());
        assertTrue(getButtonById("freePlayNext").isDisabled());
    }

    public void verifyGeneratedLakes() {
        final WorldMap map = getModel().getMap();
        int lakes = 0;
        for (int y = 1; y <= map.getMaxLocationY(); y++) {
            for (int x = 1; x <= map.getMaxLocationX(); x++) {
                final Location at = Location.of(x, y);
                if (map.getTerrainTypeAt(at) == TerrainType.LAKE) {
                    lakes++;
                    for (final Location next : at.getNeighbors()) {
                        if (map.isValid(next)) {
                            final TerrainType type = map.getTerrainTypeAt(next);
                            assertFalse(type == TerrainType.OCEAN
                                    || type == TerrainType.HIGH_SEA);
                        }
                    }
                }
            }
        }
        assertTrue(lakes > 0);
    }

    public void verifyGeneratedRiversAvoidCoastAndUplands() {
        final WorldMap map = getModel().getMap();
        final java.util.Set<Location> rivers = getModel().save().getMap()
                .getRiverMap().keySet();
        assertFalse(rivers.isEmpty());
        for (final Location at : rivers) {
            final TerrainType type = map.getTerrainTypeAt(at);
            assertFalse(type.isSea() || type == TerrainType.HILL
                    || type == TerrainType.MOUNTAIN, at.toString());
            for (final Location neighbour : at.getNeighbors()) {
                if (map.isValid(neighbour)) {
                    assertFalse(map.getTerrainTypeAt(neighbour).isSea(),
                            at.toString());
                }
            }
        }
    }

    private void select(final String id, final int index) {
        final ChoiceBox<?> choice = getNodeFinder().lookup("#" + id)
                .queryAs(ChoiceBox.class);
        final String label = labelOf(choice, choice.getItems().get(index));
        getRobot().clickOn(choice);
        WaitForAsyncUtils.waitForFxEvents();
        final javafx.scene.Node item = getListOfNodes(".context-menu .label")
                .stream()
                .filter(node -> label.equals(
                        ((javafx.scene.control.Labeled) node).getText()))
                .findFirst().orElseThrow();
        getRobot().clickOn(item);
        WaitForAsyncUtils.waitForFxEvents();
    }

    /** Localized text shown for an item; enum boxes have a converter. */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static String labelOf(final ChoiceBox<?> choice,
            final Object item) {
        if (choice.getConverter() == null) {
            return String.valueOf(item);
        }
        return ((javafx.util.StringConverter) choice.getConverter())
                .toString(item);
    }

    public void enterName(final String value) {
        nextStep();
        final TextField input = getNodeFinder().lookup("#freePlayPlayerName")
                .queryAs(TextField.class);
        getRobot().clickOn(input).push(KeyCode.END)
                .eraseText(input.getText().length()).write(value);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void objectivesStep() {
        nextStep();
        if (getButtonById("freePlayNext").isVisible())
            clickOnButtonWithId("freePlayNext");
    }

    public void selectObjective(org.akropia.model.FreePlayGoal goal,
            boolean selected) {
        objectivesStep();
        String suffix = goal == org.akropia.model.FreePlayGoal.INDEPENDENCE
                ? "Independence"
                : goal == org.akropia.model.FreePlayGoal.CONGRESS ? "Congress"
                        : "Domination";
        javafx.scene.control.CheckBox box = getNodeFinder()
                .lookup("#freePlayGoal" + suffix)
                .queryAs(javafx.scene.control.CheckBox.class);
        if (box.isSelected() != selected)
            getRobot().clickOn(box);
    }

    public void verifyObjectivesStep(boolean independenceSelected,
            boolean congressSelected, boolean dominationSelected) {
        assertTrue(getButtonById("freePlayStart").isVisible());
        assertEquals(independenceSelected,
                getNodeFinder().lookup("#freePlayGoalIndependence")
                        .queryAs(javafx.scene.control.CheckBox.class)
                        .isSelected());
        assertEquals(congressSelected,
                getNodeFinder().lookup("#freePlayGoalCongress")
                        .queryAs(javafx.scene.control.CheckBox.class)
                        .isSelected());
        assertEquals(dominationSelected,
                getNodeFinder().lookup("#freePlayGoalDomination")
                        .queryAs(javafx.scene.control.CheckBox.class)
                        .isSelected());
        assertFalse(getLabeledById("freePlayGoalNote").getText().isBlank());
    }

    public void verifyDefaultFormStyle() {
        TextField input = getNodeFinder().lookup("#freePlayPlayerName")
                .queryAs(TextField.class);
        ChoiceBox<?> choice = getNodeFinder().lookup("#freePlayDifficulty")
                .queryAs(ChoiceBox.class);
        assertFalse(input.getBorder().getImages().isEmpty());
        assertFalse(choice.getBorder().getImages().isEmpty());
        assertEquals(javafx.scene.paint.Color.web("#FFF9EC"),
                input.getBackground().getFills().get(0).getFill());
    }

    public void closeObjectives() {
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void openObjectives() {
        clickOnButtonWithId("goals");
    }

    public void verifyEnabledObjectives(
            java.util.List<org.akropia.model.FreePlayGoal> expected) {
        assertEquals(expected, getModel().getFreePlayObjectives().getEnabled());
        assertFalse(
                getLabeledById("freePlayObjectiveRule").getText().isBlank());
        for (org.akropia.model.FreePlayGoal goal : expected) {
            assertFalse(getLabeledById("objectiveProgress" + goal.name())
                    .getText().isBlank());
        }
    }

    public GamePage start() {
        startWorld();
        return GamePage.of(getContext());
    }

    public GuidePage startWithGuide() {
        startWorld();
        return new GuidePage(getContext());
    }

    private void startWorld() {
        objectivesStep();
        clickOnButtonWithId("freePlayStart");
        awaitStartedWorld();
    }

    public GamePage startWithEnter() {
        nextStep();
        getRobot().clickOn("#freePlayPlayerName").push(KeyCode.ENTER);
        WaitForAsyncUtils.waitForFxEvents();
        getRobot().push(KeyCode.ENTER);
        WaitForAsyncUtils.waitForFxEvents();
        awaitStartedWorld();
        return GamePage.of(getContext());
    }

    private void awaitStartedWorld() {
        try {
            WaitForAsyncUtils.waitFor(90, java.util.concurrent.TimeUnit.SECONDS,
                    () -> getNodeFinder().lookup("#freePlaySetup").queryAll()
                            .isEmpty());
        } catch (Exception failure) {
            throw new IllegalStateException("World did not start", failure);
        }
    }

    public WelcomePage back() {
        worldStep();
        clickOnButtonWithId("freePlayBack");
        return WelcomePage.of(getContext());
    }

    public WelcomePage escape() {
        worldStep();
        getRobot().push(KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
        return WelcomePage.of(getContext());
    }

    public void verifySetup(final int expectedMapIndex) {
        assertTrue(isCssIdVisible("freePlaySetup"));
        assertEquals(5, getNodeFinder().lookup("#freePlayMap")
                .queryAs(FlowPane.class).getChildren().size());
        verifyGeneratedControlsHidden();
        assertEquals(expectedMapIndex, selectedMapIndex());
        verifyNationNoteRemoved();
        verifyNationSelection(EuropeanNation.DUTCH, false);
    }

    public void verifyNationSelection(final EuropeanNation expected,
            final boolean enabled) {
        final ChoiceBox<?> nation = getNodeFinder().lookup("#freePlayNation")
                .queryAs(ChoiceBox.class);
        assertEquals(4, nation.getItems().size());
        assertEquals(expected.ordinal(),
                nation.getSelectionModel().getSelectedIndex());
        assertEquals(enabled, !nation.isDisabled());
    }

    public void verifySelectedMap(final int expectedIndex,
            final String expectedName) {
        assertEquals(expectedIndex, selectedMapIndex());
        final String id = expectedIndex == 4 ? "freePlayRandomWorld"
                : "freePlayMap"
                        + (expectedIndex == 5 ? FreePlayMap.NORTH_AMERICA
                                : FreePlayMap.values()[expectedIndex]).name();
        assertEquals(expectedName, getNodeFinder().lookup("#" + id)
                .queryAs(ToggleButton.class).getText());
    }

    public void verifySetupLanguage(final String expectedStart) {
        assertEquals(expectedStart, getButtonById("freePlayStart").getText());
        verifyNationNoteRemoved();
    }

    public void verifyNationNoteRemoved() {
        assertTrue(getNodeFinder().lookup("#freePlayNationNote").tryQuery()
                .isEmpty());
    }

    public void verifyNameAccepted(final boolean expected) {
        assertEquals(expected, !getButtonById("freePlayStart").isDisabled());
        assertEquals(expected,
                getLabeledById("freePlayNameError").getText().isEmpty());
    }

    public void verifyReferenceExpedition(final EuropeanNation selected,
            final String playerName, final int gold) throws Exception {
        final Player human = getModel()
                .getPlayerByName(selected.getPlayerName());
        WaitForAsyncUtils.waitFor(15, java.util.concurrent.TimeUnit.SECONDS,
                () -> getModel().isGameRunning()
                        && getModel().getCurrentPlayer() == human);
        assertEquals(playerName, human.getDisplayName());
        assertTrue(human.isHuman());
        assertEquals(gold, human.getGold());
        assertEquals(8, getModel().getPlayers().size());
        assertEquals(12, getModel().getAllUnits().size());
        assertEquals(1, getModel().getPlayers().stream().filter(Player::isHuman)
                .count());
        for (org.akropia.model.EuropeanNation nation : org.akropia.model.EuropeanNation
                .values()) {
            Player participant = getModel()
                    .getPlayerByName(nation.getPlayerName());
            assertEquals(3, participant.getAllUnits().size());
            assertEquals(gold, participant.getGold());
            assertEquals(participant != human, participant.isComputer());
            org.akropia.model.PlayerKing crown = (org.akropia.model.PlayerKing) getModel()
                    .getPlayerByName(nation.getPlayerName() + "'s King");
            assertSame(participant, crown.getWhosKingThisPlayerIs());
            for (org.akropia.model.EuropeanNation other : org.akropia.model.EuropeanNation
                    .values()) {
                if (other != nation) {
                    assertEquals(org.akropia.model.EuropeanRelationState.PEACE,
                            getModel().getEuropeanRelation(participant,
                                    getModel().getPlayerByName(
                                            other.getPlayerName())));
                }
            }
        }
        for (final EuropeanNation nation : EuropeanNation.values()) {
            final Player participant = getModel()
                    .getPlayerByName(nation.getPlayerName());
            if (nation != selected) {
                continue;
            }
            final org.akropia.model.unit.Ship ship = (org.akropia.model.unit.Ship) participant
                    .getAllUnits().stream()
                    .filter(org.akropia.model.Unit::isShip).findFirst()
                    .orElseThrow();
            assertSame(
                    nation == EuropeanNation.DUTCH
                            ? org.akropia.model.UnitType.MERCHANTMAN
                            : org.akropia.model.UnitType.CARAVEL,
                    ship.getType());
            assertEquals(ship.getType().getCargoCapacity(),
                    ship.getCargo().getSlots().size());
            assertEquals(TerrainType.HIGH_SEA,
                    getModel().getMap().getTerrainTypeAt(ship.getLocation()));
            final java.util.List<org.akropia.model.unit.UnitFreeColonist> passengers = ship
                    .getCargo().getSlots().stream()
                    .flatMap(slot -> slot.getUnit().stream())
                    .map(org.akropia.model.unit.UnitFreeColonist.class::cast)
                    .collect(java.util.stream.Collectors.toList());
            assertEquals(2, passengers.size());
            assertEquals(1, passengers.stream().filter(
                    org.akropia.model.unit.UnitFreeColonist::isHoldingWeapons)
                    .count());
            assertEquals(1, passengers.stream()
                    .filter(unit -> unit.getTools() == 100).count());
            for (final org.akropia.model.unit.UnitFreeColonist unit : passengers) {
                assertSame(participant, unit.getOwner());
                assertSame(org.akropia.model.UnitType.COLONIST, unit.getType());
                assertFalse(unit.isMounted());
            }
            assertTrue(ship.getCargo().getSlots().stream()
                    .noneMatch(slot -> slot.isLoadedGood()));
        }
    }

    public java.util.List<Integer> referenceUnitIds() {
        return getModel().getAllUnits().stream()
                .map(org.akropia.model.Unit::getId).sorted()
                .collect(java.util.stream.Collectors.toList());
    }

    public void verifyReferenceUnitIds(final java.util.List<Integer> expected) {
        assertEquals(expected, referenceUnitIds());
    }

    public void verifyNoActiveGame() {
        assertFalse(getContext().getClassFromGuice(GameModelController.class)
                .isGameModelReady());
    }

    /**
     * The running world is the authored North America map: size, seed and
     * landmarks that differ from every small bundled and generated map.
     */
    public void verifyNorthAmericaGeography() {
        final WorldMap map = getModel().getMap();
        assertEquals(NorthAmericaWorld.WIDTH, map.getMaxLocationX());
        assertEquals(NorthAmericaWorld.HEIGHT, map.getMaxLocationY());
        assertEquals(NorthAmericaWorld.SEED, map.getSeed().intValue());
        // Hudson Bay, the Gulf of Mexico and Lake Superior.
        assertEquals(TerrainType.OCEAN,
                map.getTerrainTypeAt(Location.of(63, 20)));
        assertEquals(TerrainType.OCEAN,
                map.getTerrainTypeAt(Location.of(60, 58)));
        assertEquals(TerrainType.LAKE,
                map.getTerrainTypeAt(Location.of(62, 31)));
        // Florida, Cuba and the Rocky Mountains.
        assertTrue(map.getTerrainTypeAt(Location.of(67, 56)).isLand());
        assertTrue(map.getTerrainTypeAt(Location.of(68, 61)).isLand());
        assertEquals(TerrainType.MOUNTAIN,
                map.getTerrainTypeAt(Location.of(42, 30)));
        // The Mississippi.
        assertEquals(RiverSize.LARGE, map.getRiverSizeAt(Location.of(57, 35)));
        assertTrue(
                map.hasRiverSegment(Location.of(57, 35), Location.of(57, 36)));
    }

    /**
     * Every European nation, its Crown and the six native nations of the North
     * America world take part; the selected nation is the player.
     */
    public void verifyNorthAmericaExpedition(final EuropeanNation selected,
            final String playerName, final int gold,
            final Location expectedShipStart) throws Exception {
        final Player human = getModel()
                .getPlayerByName(selected.getPlayerName());
        WaitForAsyncUtils.waitFor(15, java.util.concurrent.TimeUnit.SECONDS,
                () -> getModel().isGameRunning()
                        && getModel().getCurrentPlayer() == human);
        assertEquals(playerName, human.getDisplayName());
        assertTrue(human.isHuman());
        assertEquals(gold, human.getGold());
        assertEquals(1, getModel().getPlayers().stream().filter(Player::isHuman)
                .count());
        assertEquals(14, getModel().getPlayers().size());
        assertEquals(6, getModel().getPlayers().stream()
                .filter(Player::isNative).count());
        final org.akropia.model.Unit ship = human.getAllUnits().stream()
                .filter(org.akropia.model.Unit::isShip).findFirst()
                .orElseThrow();
        assertEquals(expectedShipStart, ship.getLocation());
        assertEquals(TerrainType.HIGH_SEA,
                getModel().getMap().getTerrainTypeAt(ship.getLocation()));
        final ModelPo saved = getModel().save();
        assertEquals(12, saved.getNativeSettlements().size());
        final java.util.Set<Integer> homes = saved.getNativeSettlements()
                .stream().map(settlement -> settlement.getId())
                .collect(java.util.stream.Collectors.toSet());
        assertEquals(24, saved.getUnits().stream()
                .filter(unit -> unit.getNativeHomeSettlementId() != null
                        && homes.contains(unit.getNativeHomeSettlementId()))
                .count());
    }

    /** The recovery save holds the same North America map as the game. */
    public void verifySavedNorthAmericaWorld() {
        final java.io.File file = continueFile();
        final GameModelPo data = new GameModelPoDao().loadPlayerGame(file);
        assertEquals(NorthAmericaWorld.WIDTH,
                data.getModel().getMap().getMaxX());
        assertEquals(NorthAmericaWorld.HEIGHT,
                data.getModel().getMap().getMaxY());
        assertArrayEquals(getModel().save().getMap().getTiles(),
                data.getModel().getMap().getTiles());
        assertEquals(getModel().save().getNativeSettlements().size(),
                data.getModel().getNativeSettlements().size());
    }

    public void verifyWorld(final int expectedSeed, final int expectedCityX,
            final String expectedPlayerName) {
        assertEquals(expectedSeed, getModel().getMap().getSeed());
        assertEquals(50, getModel().getMap().getMaxLocationX());
        assertEquals(30, getModel().getMap().getMaxLocationY());
        final Player human = getModel().getPlayerByName("Dutch");
        final Player france = getModel().getPlayerByName("France");
        assertTrue(human.isHuman());
        assertEquals(expectedPlayerName, human.getDisplayName());
        assertSame(human, getModel().getCurrentPlayer());
        assertTrue(france.isComputer());
        assertFalse(france.isKing());
        assertEquals(2, france.getColonies().size());
        assertEquals(3, france.getAllUnits().size());
        assertEquals(Location.of(expectedCityX, 10),
                getModel().getColonyById(0).orElseThrow().getLocation());
        assertEquals(Location.of(expectedCityX, expectedCityX == 17 ? 21 : 20),
                getModel().getColonyById(1).orElseThrow().getLocation());
        assertTrue(france.getColonies().stream()
                .allMatch(c -> c.getOwner() == france));
        assertSame(human, getModel().getUnitById(3).getOwner());
        assertEquals(Location.of(45, 15),
                getModel().getUnitById(3).getLocation());
        assertEquals(TerrainType.OCEAN,
                getModel().getMap().getTerrainTypeAt(Location.of(45, 15)));
    }
}
