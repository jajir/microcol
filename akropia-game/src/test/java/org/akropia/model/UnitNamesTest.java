package org.akropia.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.akropia.model.game.GameModel;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.store.ModelPo;
import org.akropia.model.store.UnitPo;
import org.akropia.model.unit.UnitFreeColonist;
import org.junit.jupiter.api.Test;

class UnitNamesTest {
    private ModelPo scenario() {
        return new GameModelPoDao()
                .loadFromClassPath("/maps/fixture-developed-world.akropia")
                .getModel();
    }

    private Model load(final ModelPo data) {
        return Model.make(data, GameModel.gameOverEvaluators());
    }

    @Test
    void catalogsHaveAgreedSizesAndNoSharedNames() {
        final Set<String> names = new HashSet<>();
        for (int id = 0; id < 1000; id++) {
            assertTrue(names.add(UnitNames.initialName(UnitType.COLONIST, id)));
        }
        for (int id = 0; id < 200; id++) {
            assertTrue(names.add(UnitNames.initialName(UnitType.CARAVEL, id)));
        }
        assertEquals(1200, names.size());
        assertEquals(UnitNames.initialName(UnitType.COLONIST, 0) + " 2",
                UnitNames.initialName(UnitType.COLONIST, 1000));
        assertEquals(UnitNames.initialName(UnitType.CARAVEL, 0) + " 2",
                UnitNames.initialName(UnitType.CARAVEL, 200));
    }

    @Test
    void suggestionsExhaustBothPoolsBeforeNumberingAndIgnoreCaseAndSpaces() {
        for (final UnitType type : List.of(UnitType.COLONIST,
                UnitType.CARAVEL)) {
            final Set<String> used = new HashSet<>();
            final int size = type.isShip() ? 200 : 1000;
            for (int count = 0; count < size; count++) {
                final String name = UnitNames.suggest(type, 17, used);
                assertFalse(name.matches(".*\\d.*"));
                assertTrue(used.add("\u2003"
                        + name.toUpperCase(java.util.Locale.ROOT) + "\u00a0"));
            }
            final String next = UnitNames.suggest(type, 17, used);
            assertEquals(next, UnitNames.suggest(type, 17, used));
            assertTrue(next.endsWith(" 2"));
            assertEquals(size, used.size());
        }
    }

    @Test
    void namesAreRequiredNormalizedAndBounded() {
        assertEquals("Démétrios", UnitNames.validate(UnitType.COLONIST,
                "\u2003De\u0301me\u0301trios\u00a0"));
        assertEquals("a".repeat(64),
                UnitNames.validate(UnitType.CARAVEL, "a".repeat(64)));
        for (final String invalid : new String[] { null, "\u2003", "a\nb",
                "a".repeat(65), "\uD800" }) {
            assertThrows(IllegalArgumentException.class,
                    () -> UnitNames.validate(UnitType.COLONIST, invalid));
        }
        for (final UnitType unnamed : List.of(UnitType.WAGON,
                UnitType.ARTILLERY, UnitType.TREASURE_TRAIN, UnitType.BRAVE)) {
            assertNull(UnitNames.suggest(unnamed, 17, Set.of()));
            assertNull(UnitNames.validate(unnamed, null));
            assertThrows(IllegalArgumentException.class,
                    () -> UnitNames.validate(unnamed, "Philon"));
        }
    }

    @Test
    void malformedSavedNamesAreRejectedWithoutRepairingTheInput() {
        final ModelPo data = scenario();
        final List<UnitPo> named = data.getUnits().stream().filter(
                unit -> unit.getType().isShip() || unit.getType().isColonist())
                .collect(Collectors.toList());
        named.get(0).setName(null);
        assertThrows(IllegalArgumentException.class, () -> load(data));
        assertNull(named.get(0).getName());
        named.get(0).setName("Philon");
        named.get(1).setName("\u2003pHILON\u00a0");
        assertThrows(IllegalArgumentException.class, () -> load(data));
        assertEquals("\u2003pHILON\u00a0", named.get(1).getName());
    }

    @Test
    void purchasesEducationCaptureAndReloadKeepDistinctIdentities() {
        final Model model = load(scenario());
        final Player owner = model.getPlayerByName("Dutch");
        owner.setGold(20_000);
        final int firstId = model.getAllUnits().stream().mapToInt(Unit::getId)
                .max().orElseThrow() + 1;
        owner.buy(UnitType.CARAVEL,
                owner.getUnitPurchasePrice(UnitType.CARAVEL));
        owner.buy(UnitType.COLONIST,
                owner.getUnitPurchasePrice(UnitType.COLONIST));
        final Unit ship = model.getUnitById(firstId);
        final UnitFreeColonist worker = (UnitFreeColonist) model
                .getUnitById(firstId + 1);
        final String shipName = ship.getName().orElseThrow();
        final String workerName = worker.getName().orElseThrow();
        assertNotEquals(shipName, workerName);
        worker.completeEducation(UnitType.EXPERT_LUMBERJACK);
        ship.takeOver(model.getPlayerByName("Dutch's King"));
        assertEquals(workerName, worker.getName().orElseThrow());
        assertEquals(shipName, ship.getName().orElseThrow());
        assertThrows(IllegalStateException.class,
                () -> worker.initializeName("Replacement"));
        final Model restored = load(model.save());
        assertEquals(ship.getName(), restored.getUnitById(firstId).getName());
        assertEquals(worker.getName(),
                restored.getUnitById(firstId + 1).getName());
        assertEquals(UnitType.EXPERT_LUMBERJACK,
                restored.getUnitById(firstId + 1).getType());
        final List<String> allNames = restored.getAllUnits().stream()
                .flatMap(unit -> unit.getName().stream())
                .collect(Collectors.toList());
        assertEquals(allNames.size(), new HashSet<>(allNames).size());
    }
}
