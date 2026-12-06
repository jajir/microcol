package org.akropia.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.akropia.model.game.GameModel;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.store.CargoPo;
import org.akropia.model.store.CargoSlotPo;
import org.akropia.model.store.ModelPo;
import org.akropia.model.store.PlaceMapPo;
import org.akropia.model.store.UnitPo;
import org.akropia.model.unit.Ship;
import org.akropia.model.unit.UnitActionNoAction;

import com.google.gson.Gson;

/** SeaRaiders permit naval fighting without changing European relations. */
class SeaRaiderExceptionTest {
    private static final Location TARGET = Location.of(44, 15);

    private Model game(final UnitType attackerType, final UnitType targetType,
            final String targetOwner) {
        final ModelPo data = new GameModelPoDao()
                .loadFromClassPath("/maps/free-play.akropia").getModel();
        data.setCombatRandomState(3L);
        final UnitPo attacker = data.getUnits().stream()
                .filter(unit -> unit.getId() == 3).findFirst().orElseThrow();
        attacker.setType(attackerType);
        attacker.setName(org.akropia.model.UnitNames
                .initialName(attacker.getType(), attacker.getId()));
        attacker.setAvailableMoves(attackerType.getSpeed());
        attacker.getCargo().getSlots().clear();
        data.getUnits().removeIf(unit -> unit.getId() <= 2);
        for (int i = 0; i < attackerType.getCargoCapacity(); i++) {
            attacker.getCargo().getSlots().add(new CargoSlotPo());
        }
        final UnitPo target = new UnitPo();
        target.setId(100);
        target.setType(targetType);
        target.setName(org.akropia.model.UnitNames.initialName(target.getType(),
                target.getId()));
        target.setOwnerId(targetOwner);
        target.setAvailableMoves(targetType.getSpeed());
        target.setAction(new UnitActionNoAction().save());
        final PlaceMapPo place = new PlaceMapPo();
        place.setLocation(TARGET);
        place.setOrientation(Direction.east);
        target.setPlaceMap(place);
        final CargoPo cargo = new CargoPo();
        for (int i = 0; i < targetType.getCargoCapacity(); i++) {
            cargo.getSlots().add(new CargoSlotPo());
        }
        target.setCargo(cargo);
        data.getUnits().add(target);
        final Model model = Model.make(data, GameModel.gameOverEvaluators());
        model.startGame();
        for (int i = 0; i < 8
                && !model.getCurrentPlayer().getName().equals("Dutch"); i++) {
            model.endTurn();
        }
        assertEquals("Dutch", model.getCurrentPlayer().getName());
        model.getUnitById(3).getOwner().revealMapForUnit(model.getUnitById(3));
        return model;
    }

    @Test
    void seaRaiderAttackKeepsPeaceAndSurvivesReload() {
        final Model model = game(UnitType.SEA_RAIDER, UnitType.FRIGATE,
                "France");
        final Ship attacker = (Ship) model.getUnitById(3);
        final Ship target = (Ship) model.getUnitById(100);
        final Player dutch = attacker.getOwner();
        final Player french = target.getOwner();
        assertFalse(model.areHostile(dutch, french));
        assertTrue(model.isSeaRaiderNavalException(attacker, target));
        assertTrue(attacker.isPossibleToAttackAt(TARGET));
        final String before = new Gson().toJson(model.save());
        final AttackOrder order = attacker.prepareAttack(TARGET, false)
                .orElseThrow();
        assertTrue(order.isSeaRaiderException());
        assertFalse(order.isDeclarationRequired());
        assertEquals(before, new Gson().toJson(model.save()));
        order.execute();
        assertEquals(EuropeanRelationState.PEACE,
                model.getEuropeanRelation(dutch, french));
        final Model restored = Model.make(model.save(),
                GameModel.gameOverEvaluators());
        assertEquals(EuropeanRelationState.PEACE,
                restored.getEuropeanRelation(restored.getUnitById(3).getOwner(),
                        restored.getUnitById(100).getOwner()));
        assertEquals(model.save().getCombatRandomState(),
                restored.save().getCombatRandomState());
    }

    @Test
    void armedShipCanCounterattackSeaRaiderWithoutWar() {
        final Model model = game(UnitType.FRIGATE, UnitType.SEA_RAIDER,
                "France");
        final Ship attacker = (Ship) model.getUnitById(3);
        final Ship target = (Ship) model.getUnitById(100);
        final AttackOrder order = attacker.prepareAttack(TARGET, false)
                .orElseThrow();
        assertTrue(order.isSeaRaiderException());
        assertFalse(order.isDeclarationRequired());
        order.execute();
        assertEquals(EuropeanRelationState.PEACE, model
                .getEuropeanRelation(attacker.getOwner(), target.getOwner()));
    }

    @Test
    void existingWarIsPreservedAndOrdinaryFrigateStillDeclares() {
        final Model atWar = game(UnitType.SEA_RAIDER, UnitType.FRIGATE,
                "France");
        final Ship seaRaider = (Ship) atWar.getUnitById(3);
        final Ship rival = (Ship) atWar.getUnitById(100);
        atWar.declareHostilities(seaRaider.getOwner(), rival.getOwner());
        final AttackOrder wartime = seaRaider.prepareAttack(TARGET, false)
                .orElseThrow();
        assertTrue(wartime.isSeaRaiderException());
        wartime.execute();
        assertEquals(EuropeanRelationState.WAR, atWar
                .getEuropeanRelation(seaRaider.getOwner(), rival.getOwner()));

        final Model ordinary = game(UnitType.FRIGATE, UnitType.GALLEON,
                "France");
        final Ship frigate = (Ship) ordinary.getUnitById(3);
        assertFalse(frigate.isPossibleToAttackAt(TARGET));
        final AttackOrder declaration = frigate.prepareAttack(TARGET, true)
                .orElseThrow();
        assertFalse(declaration.isSeaRaiderException());
        assertTrue(declaration.isDeclarationRequired());
        declaration.execute();
        assertEquals(EuropeanRelationState.WAR, ordinary.getEuropeanRelation(
                frigate.getOwner(), ordinary.getUnitById(100).getOwner()));
    }

    @Test
    void stalePeaceToWarRejectsBeforeDrawMovementOrCargoChange() {
        final Model model = game(UnitType.SEA_RAIDER, UnitType.FRIGATE,
                "France");
        final Ship attacker = (Ship) model.getUnitById(3);
        final Ship target = (Ship) model.getUnitById(100);
        final AttackOrder order = attacker.prepareAttack(TARGET, false)
                .orElseThrow();
        model.declareHostilities(attacker.getOwner(), target.getOwner());
        final String changed = new Gson().toJson(model.save());
        assertThrows(IllegalStateException.class, order::execute);
        assertEquals(changed, new Gson().toJson(model.save()));
    }

    @Test
    void staleWarToPeaceAlsoRejectsBeforeBattle() {
        final Model model = game(UnitType.FRIGATE, UnitType.SEA_RAIDER,
                "France");
        final Ship attacker = (Ship) model.getUnitById(3);
        final Ship target = (Ship) model.getUnitById(100);
        model.declareHostilities(attacker.getOwner(), target.getOwner());
        final AttackOrder order = attacker.prepareAttack(TARGET, false)
                .orElseThrow();
        model.acceptPeace(attacker.getOwner(), target.getOwner());
        final String changed = new Gson().toJson(model.save());
        assertThrows(IllegalStateException.class, order::execute);
        assertEquals(changed, new Gson().toJson(model.save()));
    }

    @Test
    void noncombatantCannotExploitExceptionAndCrownHostilityStillWorks() {
        final Model merchant = game(UnitType.MERCHANTMAN, UnitType.SEA_RAIDER,
                "France");
        assertFalse(merchant.isSeaRaiderNavalException(merchant.getUnitById(3),
                merchant.getUnitById(100)));
        assertTrue(
                merchant.getUnitById(3).prepareAttack(TARGET, true).isEmpty());

        final Model crown = game(UnitType.FRIGATE, UnitType.SEA_RAIDER,
                "France's King");
        assertFalse(crown.isSeaRaiderNavalException(crown.getUnitById(3),
                crown.getUnitById(100)));
        assertTrue(
                crown.getUnitById(3).prepareAttack(TARGET, false).isPresent());
    }
}
