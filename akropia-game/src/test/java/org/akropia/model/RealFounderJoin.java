package org.akropia.model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.akropia.model.game.po.GameModelPo;
import org.akropia.model.store.CongressPo;
import org.akropia.model.store.ModelPo;

/**
 * Joins a founder the way play does: the saved Congress holds more than the
 * first target, the owner chooses the offer, and the owner's own update joins
 * the founder. Tests use this helper instead of setting the final membership,
 * so the recruitment hook itself runs before the continuous effect is observed.
 */
final class RealFounderJoin {
    private RealFounderJoin() {
    }

    /** The Congress of the named nation in a saved game. */
    static CongressPo congressOf(final GameModelPo data, final String nation) {
        return congressOf(data.getModel(), nation);
    }

    /** The Congress of the named nation in a saved model. */
    static CongressPo congressOf(final ModelPo data, final String nation) {
        return data.getGameManager().getPlayers().stream()
                .filter(player -> player.getName().equals(nation)).findFirst()
                .orElseThrow().getCongress();
    }

    static List<Founder> withPrerequisites(List<Founder> discoveries) {
        final List<Founder> result = new ArrayList<>();
        for (Founder discovery : discoveries) {
            addPath(result, discovery);
        }
        return result;
    }

    private static void addPath(List<Founder> result, Founder discovery) {
        if (!result.contains(discovery)) {
            discovery.getPrerequisite()
                    .ifPresent(parent -> addPath(result, parent));
            result.add(discovery);
        }
    }

    /** Pay for the next available discovery on the next owner update. */
    static void readyFor(final CongressPo congress, final Founder founder) {
        congress.setActivated(true);
        congress.setGeneration(1);
        // Above any fixture target; a surplus carries over.
        congress.setOwls(1000);
        congress.setMembers(
                withPrerequisites(founder.getPrerequisite().stream().toList()));
        congress.setSelected(null);
        congress.setJonesDeliveryPending(false);
    }

    /**
     * The current owner chooses the founder and runs its ordinary update, which
     * credits the owls and joins the founder once.
     */
    static void joinThroughOwnerUpdate(final Model model,
            final Founder founder) {
        final Player owner = model.getCurrentPlayer();
        owner.chooseFounder(owner.getFounderOffers().stream()
                .filter(offer -> offer.getFounder() == founder).findFirst()
                .orElseThrow());
        assertTrue(owner.startTurn());
        assertTrue(owner.getCongressMembers().contains(founder));
    }
}
