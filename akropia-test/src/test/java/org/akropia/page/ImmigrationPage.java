package org.akropia.page;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.akropia.model.PlaceEuropePier;
import org.akropia.model.Player;
import org.akropia.model.Unit;
import org.akropia.model.store.RecruitmentPo;
import org.testfx.util.WaitForAsyncUtils;

/** Visible national progress and the resulting person on the European pier. */
public final class ImmigrationPage extends AbstractScreen {
    public ImmigrationPage(TestContext context) {
        super(context);
    }

    public void verifyPendingNotice(final String expected) {
        final var pending = getLabeledById("europe-pending");
        assertTrue(pending.isVisible());
        assertEquals(expected, pending.getText());
    }

    public void verifyProgress(String expected, int torches, int target,
            boolean pending) {
        Player player = getModel().getPlayerByName("Dutch");
        assertEquals(expected,
                getLabeledById("immigration-progress").getText());
        assertEquals(torches, player.getImmigrationTorches());
        assertEquals(target, player.getImmigrationTarget());
        assertEquals(pending, player.hasPendingImmigrant());
    }

    public void verifyArrival(int id, int expectedGold, int earned, int paid,
            int nextCandidateId) {
        Player player = getModel().getPlayerByName("Dutch");
        RecruitmentPo pool = player.save().getRecruitment();
        Unit unit = getModel().getUnitById(id);
        assertTrue(unit.getPlace() instanceof PlaceEuropePier);
        assertSame(player, unit.getOwner());
        assertEquals(expectedGold, player.getGold());
        assertEquals(earned, pool.getEarnedImmigrants());
        assertEquals(paid, pool.getPaidPassages());
        assertEquals(nextCandidateId, pool.getNextCandidateId());
        List<String> originals = List.of("COLONIST", "INDENTURED_SERVANT",
                "PETTY_CRIMINAL");
        int changed = 0;
        for (int slot = 0; slot < 3; slot++) {
            if (pool.getCandidates().get(slot).getId() != slot + 1) {
                changed++;
                assertEquals(4, pool.getCandidates().get(slot).getId());
                assertEquals(originals.get(slot), unit.getType().name());
            }
        }
        assertEquals(1, changed);
        assertEquals(1, getModel().getAllUnits().stream()
                .filter(value -> value.getId() == id).count());
    }

    public void verifyPendingWarning(String expected) {
        assertTrue(getNodeFinder().lookup(expected).queryLabeled().isVisible());
    }

    public void closePendingWarning(String text) {
        javafx.scene.Parent root = getNodeFinder().lookup(text).queryLabeled()
                .getScene().getRoot();
        getRobot().clickOn(
                getNodeFinder().from(root).lookup("#buttonOk").queryButton());
        WaitForAsyncUtils.waitForFxEvents();
    }
}
