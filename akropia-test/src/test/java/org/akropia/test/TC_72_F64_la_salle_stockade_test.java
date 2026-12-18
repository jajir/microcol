package org.akropia.test;

import java.io.File;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.ConstructionType;
import org.akropia.model.Founder;
import org.akropia.model.Location;
import org.akropia.page.*;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.stage.Stage;

/**
 * UC-108: La Salle gives a stockade to eligible colonies once, without cost,
 * and subsequent departures preserve the completed defense.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_72_F64_la_salle_stockade_test extends AbstractAkropiaTest {
    private static final Location COLONY = Location.of(24, 16);
    private static final String COLONY_NAME = "New Amsterdam";
    private static final String BLOCKED = "A fortified colony must keep at least 3 residents.";

    @Start
    private void start(Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F64-la-salle-stockade.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_join_with_two_residents_then_third_resident_grants_stockade()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        CongressPage congress = new CongressPage(getContext());
        LaSalleStockadePage defense = new LaSalleStockadePage(getContext());
        ConstructionPage work = new ConstructionPage(getContext());
        FortifiedPopulationPage people = new FortifiedPopulationPage(
                getContext());
        defense.verifyPopulation(2);
        defense.verifyStockadeBuilt(0);
        people.verifyOutside(4);
        // Canceling the founder dialog changes no building or resident.
        congress.rememberWorld();
        congress.open();
        congress.select(Founder.SIEUR_DE_LA_SALLE);
        congress.close();
        congress.verifyWorldUnchanged();
        // Buying the discovery applies the population gate immediately.
        congress.open();
        congress.select(Founder.SIEUR_DE_LA_SALLE);
        congress.choose();
        congress.close();
        defense.verifyStockadeBuilt(0);
        game.nextTurnAndCloseDialogs();
        // Two residents are below the stockade threshold: nothing is granted.
        defense.verifyMembers(
                List.of(Founder.PAUL_REVERE, Founder.SIEUR_DE_LA_SALLE));
        defense.verifyPopulation(2);
        defense.verifyStockadeBuilt(0);
        ColonyScreen colony = game.openColonyAt(COLONY, COLONY_NAME);
        defense.verifyStockadeShown(false);
        // The third resident arrives through the normal drag and gets the
        // free stockade without hammers, tools or gold.
        work.assignCarpenter(4);
        defense.verifyPopulation(3);
        defense.verifyStockadeBuilt(1);
        defense.verifyStockadeShown(true);
        defense.verifyStock(58, 19, 10000);
        people.verifyWorker(4, ConstructionType.CARPENTERS_STAND);
        // The completed defense stays even when a resident leaves.
        people.dragIndoorOutside("id_carpenter", 1);
        defense.verifyPopulation(2);
        people.verifyOutside(4);
        defense.verifyStockadeBuilt(1);
        // Return the worker before saving, without rebuilding the stockade.
        work.assignCarpenter(4);
        defense.verifyPopulation(3);
        // Continue keeps the exact defense, residents and resources.
        game = colony.close();
        game.exitToMenu();
        new FreePlayAuditPage(getContext()).continueGame().openColonyAt(COLONY,
                COLONY_NAME);
        defense.verifyMembers(
                List.of(Founder.PAUL_REVERE, Founder.SIEUR_DE_LA_SALLE));
        defense.verifyStockadeBuilt(1);
        defense.verifyStockadeShown(true);
        defense.verifyPopulation(3);
        defense.verifyStock(58, 19, 10000);
        people.verifyWorker(4, ConstructionType.CARPENTERS_STAND);
    }

    @Test
    @Tag("local")
    void TC_02_existing_eligible_colony_is_granted_when_he_joins()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        CongressPage congress = new CongressPage(getContext());
        LaSalleStockadePage defense = new LaSalleStockadePage(getContext());
        ConstructionPage work = new ConstructionPage(getContext());
        FortifiedPopulationPage people = new FortifiedPopulationPage(
                getContext());
        // Without the father, three residents get no stockade.
        ColonyScreen colony = game.openColonyAt(COLONY, COLONY_NAME);
        work.assignCarpenter(4);
        defense.verifyPopulation(3);
        defense.verifyStockadeBuilt(0);
        defense.verifyStockadeShown(false);
        game = colony.close();
        // Choosing him is not yet membership and builds nothing.
        congress.open();
        congress.select(Founder.SIEUR_DE_LA_SALLE);
        congress.choose();
        congress.close();
        defense.verifyStockadeBuilt(1);
        defense.verifyStock(58, 19, 10000);
        // Joining grants the already eligible colony without spending.
        game.nextTurnAndCloseDialogs();
        defense.verifyMembers(
                List.of(Founder.PAUL_REVERE, Founder.SIEUR_DE_LA_SALLE));
        defense.verifyStockadeBuilt(1);
        defense.verifyStock(58, 19, 10000);
        colony = game.openColonyAt(COLONY, COLONY_NAME);
        defense.verifyStockadeShown(true);
        people.dragIndoorOutside("id_carpenter", 1);
        people.verifyOutside(4);
        defense.verifyPopulation(2);
        defense.verifyStockadeBuilt(1);
        work.assignCarpenter(4);
        defense.verifyPopulation(3);
        // A further turn and Continue never add a second stockade.
        game = colony.close();
        game.nextTurnAndCloseDialogs();
        game.exitToMenu();
        new FreePlayAuditPage(getContext()).continueGame().openColonyAt(COLONY,
                COLONY_NAME);
        defense.verifyStockadeBuilt(1);
        defense.verifyStockadeShown(true);
        defense.verifyPopulation(3);
        defense.verifyStock(58, 19, 10000);
    }
}
