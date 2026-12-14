package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import org.akropia.gui.screen.game.gamepanel.MoveModeSupport;
import org.akropia.model.Location;
import org.testfx.util.WaitForAsyncUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import javafx.scene.input.MouseButton;

/** Exercise attack selection through the player's map gesture. */
public final class AttackPage extends AbstractScreen {
    private final Gson gson = new Gson();
    private JsonElement before;
    private org.akropia.model.Model original;
    private javafx.stage.Stage review;
    private final FogPage map;

    public AttackPage(final TestContext context) {
        super(context);
        map = new FogPage(context);
    }

    private JsonElement gameplay(final org.akropia.model.Model model) {
        final com.google.gson.JsonObject state = gson.toJsonTree(model.save())
                .getAsJsonObject();
        // Selecting a map unit legitimately changes the persisted camera focus.
        state.remove("focusedField");
        return state;
    }

    public void rememberWorld() {
        original = getModel();
        before = gameplay(original);
    }

    public void preview(final Location from, final Location target)
            throws Exception {
        map.preview(from, target);
    }

    public void cancelPreview() {
        map.cancelPreview();
    }

    public void release() {
        getRobot().release(MouseButton.PRIMARY);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void verifyAttackPreview(final Location target) {
        final MoveModeSupport preview = getContext()
                .getClassFromGuice(MoveModeSupport.class);
        assertEquals("FIGHT", String.valueOf(preview.getMoveMode()));
        assertEquals(java.util.List.of(target), preview.getMoveLocations());
    }

    public void verifyGameplayUnchanged() {
        assertEquals(before, gameplay(getModel()));
    }

    public void chooseAttack(final Location from, final Location target)
            throws Exception {
        preview(from, target);
        release();
        review = (javafx.stage.Stage) getButtonById("fightConfirm").getScene()
                .getWindow();
    }

    public void configureHiddenAdvisor() {
        getRobot().interact(() -> getContext()
                .getClassFromGuice(
                        org.akropia.gui.preferences.PreferencesProperties.class)
                .getShowFightAdvisorProperty().set(false));
    }

    public void cancel() {
        clickOnButtonWithId("fightCancel");
    }

    public void escape() {
        getRobot().push(javafx.scene.input.KeyCode.ESCAPE);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void closeWindow() {
        getRobot().interact(review::close);
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void confirm() {
        clickOnButtonWithId("fightConfirm");
    }

    public void closeMessage() {
        clickOnButtonWithId("buttonOk");
    }

    public void establishExistingWar() {
        getRobot().interact(() -> getModel().declareHostilities(
                getModel().getPlayerByName("Dutch"),
                getModel().getPlayerByName("France")));
    }

    public void simulateDisarm(final int unit) {
        getRobot().interact(
                () -> ((org.akropia.model.unit.UnitFreeColonist) getModel()
                        .getUnitById(unit)).setHoldingWeapons(false));
    }

    public void simulateMovedDefender(final Location to) {
        getRobot()
                .interact(() -> getModel().getUnitById(6).placeToLocation(to));
    }

    public void replaceGame(final java.io.File fixture) {
        // A player load accepts only player saves; convert outside the FX
        // thread so an invalid fixture fails here with its path.
        final java.io.File save = PlayerSaveFixture.toPlayerSave(fixture);
        getRobot().interact(() -> getContext()
                .getClassFromGuice(
                        org.akropia.gui.event.model.GameController.class)
                .loadModelFromFile(save));
        WaitForAsyncUtils.waitForFxEvents();
    }

    public void chooseExistingOutcome(final int attacker, final boolean wins)
            throws Exception {
        final java.lang.reflect.Field random = org.akropia.model.Model.class
                .getDeclaredField("combatRandomState");
        random.setAccessible(true);
        random.setLong(getModel(), wins ? 3L : 0L);
    }

    public void loadFortifiedForestFixture(final java.io.File source)
            throws Exception {
        final com.google.gson.JsonObject game = gson.fromJson(
                java.nio.file.Files.readString(source.toPath()),
                com.google.gson.JsonObject.class);
        final com.google.gson.JsonObject model = game.getAsJsonObject("model");
        for (final JsonElement element : model.getAsJsonArray("units")) {
            final com.google.gson.JsonObject unit = element.getAsJsonObject();
            if (unit.get("id").getAsInt() == 6) {
                final com.google.gson.JsonObject action = new com.google.gson.JsonObject();
                action.addProperty("type", "fortify");
                action.addProperty("fortified", true);
                unit.add("action", action);
            }
        }
        final com.google.gson.JsonArray trees = model.getAsJsonObject("map")
                .getAsJsonArray("trees");
        final String row = trees.get(11).getAsString();
        final String[] cells = row.substring(row.indexOf(':') + 1).split(",");
        cells[16] = "t";
        trees.set(11, new com.google.gson.JsonPrimitive(
                "row-0011:" + String.join(",", cells)));
        final java.nio.file.Path fixture = java.nio.file.Files
                .createTempFile("combat-forest-", ".akropia");
        try {
            java.nio.file.Files.writeString(fixture, gson.toJson(game));
            replaceGame(fixture.toFile());
        } finally {
            java.nio.file.Files.deleteIfExists(fixture);
        }
    }

    /**
     * Load the same position with the French defender as an unarmed colonist
     * standing in the open, before the game starts (R-0211).
     */
    public void loadUnarmedDefenderFixture(final java.io.File source)
            throws Exception {
        final com.google.gson.JsonObject game = gson.fromJson(
                java.nio.file.Files.readString(source.toPath()),
                com.google.gson.JsonObject.class);
        for (final JsonElement element : game.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            final com.google.gson.JsonObject unit = element.getAsJsonObject();
            if (unit.get("id").getAsInt() == 6) {
                unit.addProperty("holdingWeapons", false);
            }
        }
        final java.nio.file.Path fixture = java.nio.file.Files
                .createTempFile("combat-civilian-", ".akropia");
        try {
            java.nio.file.Files.writeString(fixture, gson.toJson(game));
            replaceGame(fixture.toFile());
        } finally {
            java.nio.file.Files.deleteIfExists(fixture);
        }
    }

    public void simulateMountedDefender() {
        getRobot().interact(
                () -> ((org.akropia.model.unit.UnitFreeColonist) getModel()
                        .getUnitById(6)).setMounted(true));
    }

    public void verifyStrengths(final String attacker, final String defender,
            final String chance) {
        assertEquals(attacker,
                getLabeledById("fightAttackerStrength").getText());
        assertEquals(defender,
                getLabeledById("fightDefenderStrength").getText());
        assertTrue(getLabeledById("fightChance").getText().startsWith(chance));
    }

    public void verifyEquipmentOutcome(final int attackerId,
            final int defeatedId, final boolean guns, final boolean mounted,
            final Location attackerAt, final String feedback) throws Exception {
        WaitForAsyncUtils.waitFor(10, java.util.concurrent.TimeUnit.SECONDS,
                () -> getModel().getUnitById(attackerId)
                        .getActionPoints() == 0);
        GamePage.of(getContext()).waitWhileMoving();
        final org.akropia.model.unit.UnitFreeColonist defeated = (org.akropia.model.unit.UnitFreeColonist) getModel()
                .getUnitById(defeatedId);
        assertEquals(guns, defeated.isHoldingWeapons());
        assertEquals(mounted, defeated.isMounted());
        assertEquals(attackerAt,
                getModel().getUnitById(attackerId).getLocation());
        assertEquals(org.akropia.model.Location.of(17, 11),
                getModel().getUnitById(6).getLocation());
        assertEquals(0, getModel().getUnitById(attackerId).getActionPoints());
        assertEquals(0, getModel().getUnitById(6).getActionPoints());
        assertEquals(org.akropia.model.EuropeanRelationState.WAR,
                getModel().getEuropeanRelation(
                        getModel().getPlayerByName("Dutch"),
                        getModel().getPlayerByName("France")));
        if (feedback != null) {
            WaitForAsyncUtils.waitFor(5, java.util.concurrent.TimeUnit.SECONDS,
                    () -> WaitForAsyncUtils.asyncFx(() -> getListOfNodes(
                            ".label").stream()
                            .filter(javafx.scene.control.Label.class::isInstance)
                            .map(node -> ((javafx.scene.control.Label) node)
                                    .getText())
                            .anyMatch(text -> text.contains(feedback))).get());
            assertTrue(getListOfNodes(".label").stream()
                    .filter(javafx.scene.control.Label.class::isInstance)
                    .map(node -> ((javafx.scene.control.Label) node).getText())
                    .anyMatch(text -> text.contains(feedback)));
        }
    }

    /**
     * The defeated defender no longer exists; the armed winner keeps its
     * weapons, spent its movement and was not promoted.
     */
    public void verifyDefenderDestroyed(final int attackerId,
            final int defenderId) throws Exception {
        WaitForAsyncUtils.waitFor(10, java.util.concurrent.TimeUnit.SECONDS,
                () -> getModel().getUnitById(attackerId)
                        .getActionPoints() == 0);
        GamePage.of(getContext()).waitWhileMoving();
        assertTrue(getModel().getAllUnits().stream()
                .noneMatch(unit -> unit.getId() == defenderId));
        final org.akropia.model.unit.UnitFreeColonist attacker = (org.akropia.model.unit.UnitFreeColonist) getModel()
                .getUnitById(attackerId);
        assertTrue(attacker.isHoldingWeapons());
        assertFalse(attacker.isMounted());
        assertFalse(attacker.isVeteran());
        assertEquals(0, attacker.getActionPoints());
        assertEquals(org.akropia.model.EuropeanRelationState.WAR,
                getModel().getEuropeanRelation(
                        getModel().getPlayerByName("Dutch"),
                        getModel().getPlayerByName("France")));
    }

    public void verifyPerson(final int unitId,
            final org.akropia.model.UnitType type, final String owner) {
        final org.akropia.model.Unit unit = getModel().getUnitById(unitId);
        assertEquals(type, unit.getType());
        assertEquals(owner, unit.getOwner().getName());
    }

    public void verifyReview(final String attacker, final String defender,
            final String declaration, final int attackerId,
            final int defenderId) {
        verifyReviewLabels(expectedUnitLabel(attackerId, attacker),
                expectedUnitLabel(defenderId, defender), declaration,
                attackerId, defenderId);
    }

    public void verifyColonyAttackReview(final String attacker,
            final String defenders, final String declaration,
            final int attackerId, final int defenderId) {
        verifyReviewLabels(expectedUnitLabel(attackerId, attacker), defenders,
                declaration, attackerId, defenderId);
    }

    private void verifyReviewLabels(final String attacker,
            final String defender, final String declaration,
            final int attackerId, final int defenderId) {
        assertTrue(review.isShowing());
        assertEquals(attacker, getLabeledById("fightAttacker").getText());
        assertEquals(defender, getLabeledById("fightDefender").getText());
        assertTrue(getLabeledById("fightDeclaration").getText()
                .contains(declaration));
        final org.akropia.gui.image.ImageProvider images = getContext()
                .getClassFromGuice(org.akropia.gui.image.ImageProvider.class);
        assertSame(images.getUnitImage(getModel().getUnitById(attackerId)),
                getNodeFinder().lookup("#fightAttackerImage")
                        .queryAs(javafx.scene.image.ImageView.class)
                        .getImage());
        assertSame(images.getUnitImage(getModel().getUnitById(defenderId)),
                getNodeFinder().lookup("#fightDefenderImage")
                        .queryAs(javafx.scene.image.ImageView.class)
                        .getImage());
        assertFalse(getLabeledById("fightHideAdvisor").isVisible());
    }

    /**
     * The open review is an ordinary attack between hostile players: it names
     * the participants and carries no declaration of war.
     */
    public void verifyOrdinaryAttackReview(final String attacker,
            final String defender, final int attackerId, final int defenderId) {
        assertTrue(review.isShowing());
        assertEquals(expectedUnitLabel(attackerId, attacker),
                getLabeledById("fightAttacker").getText());
        assertEquals(expectedUnitLabel(defenderId, defender),
                getLabeledById("fightDefender").getText());
        assertFalse(getLabeledById("fightDeclaration").isVisible());
    }

    public void verifyReviewClosed() {
        assertFalse(review.isShowing());
    }

    public void verifyPreviewUnavailable() {
        map.verifyPreviewEmpty();
    }

    public void verifyRejection(final String expected) throws Exception {
        WaitForAsyncUtils.waitFor(5, java.util.concurrent.TimeUnit.SECONDS,
                () -> getListOfNodes(".label").stream()
                        .filter(javafx.scene.control.Label.class::isInstance)
                        .map(node -> ((javafx.scene.control.Label) node)
                                .getText())
                        .anyMatch(text -> text.contains(expected)));
        assertTrue(
                getButtonById("buttonOk").getScene().getWindow().isShowing());
    }

    public void verifyOriginalGameplayUnchanged() {
        assertEquals(before, gameplay(original));
    }

}
