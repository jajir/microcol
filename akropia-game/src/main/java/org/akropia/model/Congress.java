package org.akropia.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.akropia.model.store.CongressPo;

import com.google.common.base.Preconditions;

/**
 * Persistent national owl account, discoveries and optional planned discovery.
 */
public final class Congress {
    private final List<Founder> members;
    private boolean activated;
    private int owls;
    private Founder selected;
    private int generation;
    private boolean jonesDeliveryPending;

    Congress(final CongressPo po, final Difficulty difficulty) {
        Preconditions.checkArgument(po != null, "Missing colonial Congress");
        Preconditions.checkArgument(
                po.getActivated() != null && po.getOwls() != null
                        && po.getOwls() >= 0 && po.getMembers() != null
                        && po.getGeneration() != null && po.getGeneration() >= 0
                        && po.getJonesDeliveryPending() != null,
                "Incomplete Congress state");
        activated = po.getActivated();
        owls = po.getOwls();
        generation = po.getGeneration();
        jonesDeliveryPending = po.getJonesDeliveryPending();
        selected = po.getSelected();
        members = new ArrayList<>(po.getMembers());
        final Set<Founder> uniqueMembers = new HashSet<>(members);
        Preconditions.checkArgument(
                !members.contains(null)
                        && uniqueMembers.size() == members.size()
                        && members.size() <= Founder.values().length,
                "Invalid Congress membership");
        for (final Founder member : members) {
            Preconditions.checkArgument(hasPrerequisite(member),
                    "Missing prerequisite for %s", member);
        }
        Preconditions.checkArgument(selected == null || available(selected),
                "Planned discovery is not available");
        Preconditions.checkArgument(
                !jonesDeliveryPending
                        || members.contains(Founder.JOHN_PAUL_JONES),
                "Jones delivery has no member");
        Preconditions.checkArgument(
                activated
                        ? generation > 0 && (remainingFounders() == 0
                                || generation < Integer.MAX_VALUE)
                        : generation == 0 && owls == 0 && members.isEmpty()
                                && selected == null && !jonesDeliveryPending,
                "Invalid Congress activation");
        if (activated && !members.isEmpty() && remainingFounders() > 0) {
            target(difficulty);
        }
    }

    /**
     * Create the strict saved state for a nation before its first colony.
     *
     * @return inactive Congress with no owls or offers
     */
    public static CongressPo initial() {
        final CongressPo po = new CongressPo();
        po.setActivated(false);
        po.setOwls(0);
        po.setMembers(List.of());
        po.setSelected(null);
        po.setGeneration(0);
        po.setJonesDeliveryPending(false);
        return po;
    }

    CongressPo save() {
        final CongressPo po = new CongressPo();
        po.setActivated(activated);
        po.setOwls(owls);
        po.setMembers(List.copyOf(members));
        po.setSelected(selected);
        po.setGeneration(generation);
        po.setJonesDeliveryPending(jonesDeliveryPending);
        return po;
    }

    boolean isActivated() {
        return activated;
    }

    void activate() {
        if (!activated) {
            activated = true;
            generation = 1;
        }
    }

    private int remainingFounders() {
        return Founder.values().length - members.size();
    }

    private boolean hasPrerequisite(final Founder founder) {
        return founder.getPrerequisite().map(members::contains).orElse(true);
    }

    private boolean available(final Founder founder) {
        return activated && founder != null && !members.contains(founder)
                && hasPrerequisite(founder);
    }

    List<FounderOffer> offers(final Player owner) {
        if (!activated || selected != null)
            return List.of();
        return Arrays.stream(Founder.values()).filter(this::available)
                .map(f -> new FounderOffer(owner, f, generation)).toList();
    }

    List<Founder> members() {
        return List.copyOf(members);
    }

    Optional<Founder> selected() {
        return Optional.ofNullable(selected);
    }

    boolean canChoose(final Player owner, final FounderOffer offer) {
        return activated && selected == null && offer != null
                && offer.belongsTo(owner, generation)
                && available(offer.getFounder());
    }

    void choose(final Player owner, final FounderOffer offer) {
        Preconditions.checkState(canChoose(owner, offer),
                "Founder offer is stale or unavailable");
        selected = offer.getFounder();
    }

    int owls() {
        return owls;
    }

    int target(final Difficulty difficulty) {
        if (!activated || remainingFounders() == 0) {
            return 0;
        }
        final int factor = RecruitmentPool.factor(difficulty);
        return Math.toIntExact(Math.addExact(
                Math.multiplyExact(
                        Math.multiplyExact(100L, members.size() + 1L), factor),
                99L) / 100L);
    }

    void checkCredit(final int produced) {
        Preconditions.checkArgument(produced >= 0,
                "Produced owls must be nonnegative");
        Math.addExact(owls, produced);
    }

    void credit(final int produced) {
        checkCredit(produced);
        if (activated) {
            owls += produced;
        }
    }

    boolean canJoin(final Difficulty difficulty) {
        return selected != null && owls >= target(difficulty);
    }

    boolean willJoinAfter(final int produced, final Difficulty difficulty) {
        checkCredit(produced);
        return selected != null && (long) owls + produced >= target(difficulty);
    }

    void checkAcquisition(final Difficulty difficulty) {
        Preconditions.checkState(owls >= target(difficulty), "Not enough owls");
        Preconditions.checkState(generation < Integer.MAX_VALUE,
                "Knowledge generation exhausted");
        if (remainingFounders() > 1) {
            Math.toIntExact(Math.addExact(Math.multiplyExact(
                    Math.multiplyExact(100L, members.size() + 2L),
                    RecruitmentPool.factor(difficulty)), 99L) / 100L);
        }
    }

    Founder join(final Difficulty difficulty) {
        Preconditions.checkState(canJoin(difficulty),
                "Founder objective has not been reached");
        Preconditions.checkState(generation < Integer.MAX_VALUE,
                "Congress generation exhausted");
        if (remainingFounders() > 1) {
            Math.toIntExact(Math.addExact(Math.multiplyExact(
                    Math.multiplyExact(100L, members.size() + 2L),
                    RecruitmentPool.factor(difficulty)), 99L) / 100L);
        }
        final int cost = target(difficulty);
        final Founder joined = selected;
        owls -= cost;
        members.add(joined);
        selected = null;
        if (joined == Founder.JOHN_PAUL_JONES) {
            jonesDeliveryPending = true;
        }
        generation++;
        return joined;
    }

    boolean isJonesDeliveryPending() {
        return jonesDeliveryPending;
    }

    void markJonesDelivered() {
        Preconditions.checkState(jonesDeliveryPending);
        jonesDeliveryPending = false;
    }
}
