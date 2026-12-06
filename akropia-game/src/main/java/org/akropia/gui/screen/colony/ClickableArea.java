package org.akropia.gui.screen.colony;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.akropia.gui.Point;
import org.akropia.model.Direction;
import org.akropia.model.Location;

import com.google.common.base.MoreObjects;
import com.google.common.collect.Lists;

/**
 * Holds rectangular areas (fields) in on-screen coordinates. It convert
 * on-screen canvas coordinates to direction of field. Direction is
 * {@link Location}.
 */
final class ClickableArea {

    private final Map<ColonyFieldTile, Location> areas;

    ClickableArea() {
        areas = new HashMap<>();
        final List<Location> locs = Lists
                .newArrayList(Location.CENTER.getNeighbors());
        locs.forEach(this::addDirection);
    }

    private void addDirection(final Location loc) {
        final ColonyFieldTile colonyFieldTile = ColonyFieldTile.ofLocation(loc);
        areas.put(colonyFieldTile, loc);
    }

    boolean isColonyCenter(final Point point) {
        return ColonyFieldTile.ofLocation(Location.CENTER).isIn(point);
    }

    Optional<Direction> getDirection(final Point point) {
        return areas.entrySet().stream()
                .filter(entry -> entry.getKey().isIn(point))
                .map(entry -> entry.getValue())
                .map(location -> Direction.valueOf(location)).findAny();
    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(ClickableArea.class)
                .add("areas", areas).toString();
    }

}
