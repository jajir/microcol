package org.akropia.model;

import java.util.List;
import java.util.Map;

/**
 * Real model values with package-local constructors for the disclosure rules.
 */
public final class FeatureVisibilityFixture {

    private FeatureVisibilityFixture() {
    }

    public static TradeRoute route(final Player owner) {
        return new TradeRoute(0, owner, "Coast", TradeRouteKind.SEA,
                List.of(TradeRouteStop.ofColony(0), TradeRouteStop.europe()),
                TradeRouteMode.TOUCH_AND_GO);
    }

    public static NativeSettlement settlement() {
        return new NativeSettlement(0, NativeNation.ARAWAK, false,
                Location.of(3, 5), 1000, null, Map.of(), List.of());
    }

    public static RebelSupport support(final int points) {
        return new RebelSupport(points, RebelSupport.POINTS_PER_RESIDENT);
    }
}
