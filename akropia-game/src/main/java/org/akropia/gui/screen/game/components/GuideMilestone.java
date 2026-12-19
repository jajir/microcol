package org.akropia.gui.screen.game.components;

import static org.akropia.gui.screen.game.components.MapAdvice.Kind.*;

import java.util.Map;
import org.akropia.gui.screen.game.components.MapAdvice.Kind;
import org.akropia.model.game.GameModel;

/**
 * Only these map tips also invite a conversation. Dismissing a tip and hearing
 * its dialogue are separate decisions in the same playthrough.
 */
final class GuideMilestone {
    private static final Map<Kind, AdviceText> QUOTES = Map.of(SAIL,
            AdviceText.sailQuote, COAST, AdviceText.coastQuote, LAND,
            AdviceText.landingQuote, SITE, AdviceText.siteQuote, FOUND,
            AdviceText.foundingQuote, COLONY, AdviceText.colonyQuote, BUILDING,
            AdviceText.buildingQuote, OWLS, AdviceText.owlsQuote, DISCOVERY,
            AdviceText.discoveryQuote, ROUTES, AdviceText.routesQuote);

    private GuideMilestone() {
    }

    static boolean isNew(GameModel game, Kind kind) {
        return QUOTES.containsKey(kind)
                && !game.hasRevealedFeature("guide.seen." + kind);
    }

    static AdviceText quote(Kind kind) {
        return QUOTES.get(kind);
    }

    static void heard(GameModel game, Kind kind) {
        game.revealFeature("guide.seen." + kind);
        // A single move can both reveal the shore and put it within reach.
        // Never announce earlier steps if the ship backs away or points run
        // out.
        switch (kind) {
        case COAST -> heard(game, SAIL);
        case LAND -> heard(game, COAST);
        case SITE -> heard(game, LAND);
        case FOUND -> heard(game, SITE);
        case DISCOVERY -> heard(game, OWLS);
        default -> {
        }
        }
    }
}
