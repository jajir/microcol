package org.akropia.model;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Random;
import java.util.stream.Collectors;

import org.akropia.model.store.UnitPo;

import com.google.common.base.Preconditions;

/** Names belong to unit identity, independently of occupation and owner. */
public final class UnitNames {
    private static final List<String> PEOPLE = read("people.txt", 1000);
    private static final List<String> SHIPS = read("ships.txt", 200);

    private UnitNames() {
    }

    private static List<String> read(final String file, final int count) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                UnitNames.class.getResourceAsStream("names/" + file),
                StandardCharsets.UTF_8))) {
            final List<String> names = reader.lines()
                    .collect(Collectors.toList());
            Preconditions.checkState(
                    names.size() == count
                            && new HashSet<>(names).size() == count,
                    "Invalid unit name catalog: %s", file);
            names.forEach(name -> Preconditions.checkState(
                    ColonyNames.getTextProblem(name).isEmpty(),
                    "Invalid catalog name: %s", name));
            return List.copyOf(names);
        } catch (java.io.IOException exception) {
            throw new IllegalStateException("Cannot read unit names",
                    exception);
        }
    }

    private static List<String> catalog(final UnitType type) {
        return type != null && type.isShip() ? SHIPS
                : type != null && type.isColonist() ? PEOPLE : List.of();
    }

    /** Stable names for authored starting units and scenario builders. */
    public static String initialName(final UnitType type, final Integer id) {
        final List<String> names = catalog(type);
        if (names.isEmpty() || id == null) {
            return null;
        }
        Preconditions.checkArgument(id >= 0, "Negative unit ID");
        final int cycle = id / names.size();
        return names.get(id % names.size())
                + (cycle == 0 ? "" : " " + (cycle + 1));
    }

    public static String suggest(final UnitType type, final int id,
            final Collection<String> occupied) {
        final List<String> names = catalog(type);
        if (names.isEmpty()) {
            return null;
        }
        final Set<String> used = occupied.stream().map(UnitNames::key)
                .collect(Collectors.toSet());
        // Replaying a saved turn must assign the same identity without drawing
        // combat randomness.
        final int start = new Random(id).nextInt(names.size());
        for (long cycle = 1; cycle < Long.MAX_VALUE; cycle++) {
            for (int offset = 0; offset < names.size(); offset++) {
                final String candidate = names
                        .get((start + offset) % names.size())
                        + (cycle == 1 ? "" : " " + cycle);
                if (!used.contains(key(candidate))) {
                    return candidate;
                }
            }
        }
        throw new IllegalStateException("No unit names available");
    }

    public static String validate(final UnitType type, final String name) {
        if (catalog(type).isEmpty()) {
            Preconditions.checkArgument(name == null,
                    "Only ships and colonists have personal names");
            return null;
        }
        Preconditions.checkArgument(
                name != null && ColonyNames.getTextProblem(name).isEmpty(),
                "Missing or invalid unit name");
        return ColonyNames.normalize(name);
    }

    static void validateSaved(final List<UnitPo> units) {
        final Set<String> used = new HashSet<>();
        for (final UnitPo unit : units) {
            final String name = validate(unit.getType(), unit.getName());
            Preconditions.checkArgument(name == null || used.add(key(name)),
                    "Duplicate unit name: %s", name);
        }
    }

    private static String key(final String name) {
        return ColonyNames.normalize(name).toLowerCase(Locale.ROOT);
    }
}
