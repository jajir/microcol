package org.akropia.gui.screen.game.components;

import static org.akropia.gui.screen.game.components.AdviceText.*;

import java.util.List;
import java.util.Optional;

import org.akropia.gui.preferences.ContextualHelpMode;
import java.util.function.Predicate;
import org.akropia.gui.screen.colonizopedia.ColonizopediaTopic;
import org.akropia.model.ColonyAdvisorReport.ColonyStatus;
import org.akropia.model.GoodsType;
import org.akropia.model.Player;
import org.akropia.model.game.GameModel;

/**
 * One currently useful suggestion. Never queue notifications about past
 * actions.
 */
record MapAdvice(Kind kind, String place) {
    enum Kind {
        SAIL(sailing, sailingBody, ColonizopediaTopic.MOVEMENT),
        LAND(landing, landingBody, ColonizopediaTopic.CARGO),
        FOUND(founding, foundingBody, ColonizopediaTopic.COLONIES),
        COLONY(colony, colonyBody, ColonizopediaTopic.COLONIES),
        WORK(work, workBody, ColonizopediaTopic.PRODUCTION),
        OWLS(owls, owlsBody, ColonizopediaTopic.KNOWLEDGE),
        DISCOVERY(discovery, discoveryBody, ColonizopediaTopic.KNOWLEDGE),
        BUILDING(building, buildingBody, ColonizopediaTopic.BUILDINGS),
        ROUTES(routes, routesBody, ColonizopediaTopic.TRADE),
        CONTACT(contact, contactBody, ColonizopediaTopic.DIPLOMACY),
        FOOD(food, foodBody, ColonizopediaTopic.COLONIES),
        OVERFLOW(overflow, overflowBody, ColonizopediaTopic.CARGO);

        final AdviceText title;
        final AdviceText body;
        final ColonizopediaTopic topic;

        Kind(AdviceText title, AdviceText body, ColonizopediaTopic topic) {
            this.title = title;
            this.body = body;
            this.topic = topic;
        }

        void dismiss(GameModel game) {
            game.revealFeature("advice.done." + name());
        }

        boolean available(GameModel game,
                Predicate<ColonizopediaTopic> visible) {
            return !game.hasRevealedFeature("advice.done." + name())
                    && visible.test(topic);
        }
    }

    private static final String FIRST_COLONY = "advice.firstColony";
    private static final String FIRST_TURN = "advice.firstTurn";
    private static final String FIRST_BUILDING = "advice.firstBuilding";

    static void founded(GameModel game) {
        game.revealFeature(FIRST_COLONY);
    }

    static void built(GameModel game) {
        game.revealFeature(FIRST_BUILDING);
    }

    // Only a genuinely new human turn expires these suggestions. Loading a
    // position or returning from the encyclopedia must not advance them.
    static void nextTurn(GameModel game) {
        if (game.hasRevealedFeature(FIRST_TURN)) {
            Kind.WORK.dismiss(game);
        }
        if (game.hasRevealedFeature(FIRST_COLONY)) {
            Kind.COLONY.dismiss(game);
            game.revealFeature(FIRST_TURN);
        }
    }

    static void turnEnded(GameModel game) {
        if (game.hasRevealedFeature(FIRST_BUILDING)) {
            Kind.BUILDING.dismiss(game);
        }
    }

    static Optional<MapAdvice> select(GameModel game, Player player,
            Predicate<ColonizopediaTopic> visible, ContextualHelpMode mode) {
        if (mode == ContextualHelpMode.OFF) {
            return Optional.empty();
        }
        var colonies = player.getColonies();
        if (!colonies.isEmpty()) {
            var problem = problem(game, player, visible);
            if (problem.isPresent()) {
                return problem;
            }
        }
        if (mode == ContextualHelpMode.PROBLEMS_ONLY) {
            return Optional.empty();
        }
        if (!player.hasFoundedFirstColony() && colonies.isEmpty()) {
            var journey = journey(player);
            if (journey.isPresent()) {
                return journey.filter(kind -> kind.available(game, visible))
                        .map(kind -> new MapAdvice(kind, ""));
            }
        }
        if (!colonies.isEmpty()) {
            if (game.hasRevealedFeature(FIRST_COLONY)
                    && Kind.COLONY.available(game, visible)) {
                return Optional.of(new MapAdvice(Kind.COLONY,
                        colonies.getFirst().getName()));
            }
            if (game.hasRevealedFeature(FIRST_BUILDING)
                    && Kind.BUILDING.available(game, visible)) {
                return Optional.of(new MapAdvice(Kind.BUILDING, ""));
            }
            if (player.getCongressMembers().isEmpty()
                    && player.getCongressOwls() > 0) {
                Kind knowledge = player.getFounderOffers().stream()
                        .anyMatch(player::canAcquireKnowledge) ? Kind.DISCOVERY
                                : Kind.OWLS;
                if (knowledge.available(game, visible)) {
                    return Optional.of(new MapAdvice(knowledge, ""));
                }
            }
            if (game.hasRevealedFeature(FIRST_TURN)
                    && Kind.WORK.available(game, visible)) {
                return Optional.of(new MapAdvice(Kind.WORK, ""));
            }
            if (colonies.size() >= 2
                    && game.getModel().getTradeRoutes(player).isEmpty()
                    && Kind.ROUTES.available(game, visible)) {
                return Optional.of(new MapAdvice(Kind.ROUTES, ""));
            }
        }
        if (Kind.CONTACT.available(game, visible)
                && game.getModel().getPlayers().stream()
                        .anyMatch(other -> other != player
                                && other.isColonialNation()
                                && player.hasContactWith(other))) {
            return Optional.of(new MapAdvice(Kind.CONTACT, ""));
        }
        return Optional.empty();
    }

    private static Optional<Kind> journey(Player player) {
        var settlers = player.getAllUnits().stream()
                .filter(unit -> unit.getType().canBuildColony()).toList();
        if (settlers.stream().anyMatch(unit -> unit.isAtPlaceLocation())) {
            return Optional.of(Kind.FOUND);
        }
        boolean atSea = settlers.stream().filter(unit -> unit.isAtCargoSlot())
                .map(unit -> unit.getPlaceCargoSlot().getOwnerUnit())
                .anyMatch(carrier -> carrier.isShip()
                        && carrier.isAtPlaceLocation());
        return atSea
                ? Optional
                        .of(player.hasDiscoveredLand() ? Kind.LAND : Kind.SAIL)
                : Optional.empty();
    }

    private static Optional<MapAdvice> problem(GameModel game, Player player,
            Predicate<ColonizopediaTopic> visible) {
        boolean food = Kind.FOOD.available(game, visible);
        boolean storage = Kind.OVERFLOW.available(game, visible);
        if (!food && !storage) {
            return Optional.empty();
        }
        List<ColonyStatus> colonies = game.getModel()
                .getColonyAdvisorReport(player).getColonies();
        if (food) {
            var hungry = colonies.stream().filter(ColonyStatus::isFamine)
                    .findFirst()
                    .or(() -> colonies.stream().filter(
                            colony -> colony.getGoods().stream().anyMatch(
                                    line -> line.getType() == GoodsType.GRAIN
                                            && line.getProduced() < colony
                                                    .getColony()
                                                    .getRequiredFoodPerTurn()))
                            .findFirst());
            if (hungry.isPresent()) {
                return Optional
                        .of(new MapAdvice(Kind.FOOD, hungry.get().getName()));
            }
        }
        return storage ? colonies.stream()
                .filter(colony -> colony.getGoods().stream()
                        .anyMatch(line -> line.getLost() > 0))
                .findFirst()
                .map(colony -> new MapAdvice(Kind.OVERFLOW, colony.getName()))
                : Optional.empty();
    }
}
