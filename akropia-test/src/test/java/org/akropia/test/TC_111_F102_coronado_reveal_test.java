package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Founder;
import org.akropia.model.Location;
import org.akropia.page.CongressPage;
import org.akropia.page.FogPage;
import org.akropia.page.FreePlayAuditPage;
import org.akropia.page.GamePage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

/**
 * Coronado's arrival remembers the foreign Crown Post with its terrain once,
 * while its hidden residents stay hidden.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_111_F102_coronado_reveal_test extends AbstractAkropiaTest {
    private static final Location CROWN_POST = Location.of(32, 16);
    private static final Location WEST_NEIGHBOR = Location.of(31, 16);
    private static final Location NORTH_EAST_NEIGHBOR = Location.of(33, 15);
    /** Two tiles beyond the colony: outside its neighborhood. */
    private static final Location BEYOND = Location.of(34, 16);

    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F102-coronado-reveal.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_arrival_remembers_foreign_colony_and_keeps_it_after_continue()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        FogPage fog = new FogPage(getContext());
        CongressPage congress = new CongressPage(getContext());
        // Before Coronado, the Crown's colony and its terrain are unknown.
        fog.centerFrontier();
        fog.verifyExplored(CROWN_POST, false);
        fog.verifyExplored(WEST_NEIGHBOR, false);
        fog.verifyNoKnownColony(CROWN_POST);
        fog.verifyFogPixels(CROWN_POST);

        // Selecting Coronado and canceling Congress reveals nothing.
        congress.open();
        congress.select(Founder.FRANCISCO_DE_CORONADO);
        congress.close();
        fog.verifyExplored(CROWN_POST, false);
        fog.verifyNoKnownColony(CROWN_POST);

        // Buying reveals the cities immediately; Continue keeps the knowledge.
        congress.open();
        congress.select(Founder.FRANCISCO_DE_CORONADO);
        congress.choose();
        congress.close();
        fog.verifyExplored(CROWN_POST, true);
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        fog.verifyExplored(CROWN_POST, true);
        fog.verifyKnownColony(CROWN_POST, "Crown Post", "Dutch's King", false);

        // The notice is available now; an ordinary turn keeps the same explored
        // area.
        var report = java.util.Optional.of(game.openTurnReport());
        game.verifyTurnReportPresent(report);
        report.orElseThrow().verifyThatAtLeastOneEventMessageContains(
                "Knowledge acquired: Register of cities.");
        report.orElseThrow().close();
        game.nextTurnAndCloseDialogs();
        fog.centerFrontier();
        fog.verifyExplored(CROWN_POST, true);
        fog.verifyExplored(WEST_NEIGHBOR, true);
        fog.verifyExplored(NORTH_EAST_NEIGHBOR, true);
        fog.verifyExplored(BEYOND, false);
        // Remembered, not currently seen; the Crown's colonist stays hidden.
        fog.verifyKnownColony(CROWN_POST, "Crown Post", "Dutch's King", false);
        fog.verifyCurrentSight(CROWN_POST, false);
        fog.verifyObservedUnits(CROWN_POST, 0);
        fog.verifyRevealedPixels(CROWN_POST);
        fog.verifyRevealedPixels(WEST_NEIGHBOR);

        // Continue from disk keeps the discovery without replaying the arrival.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        fog.centerFrontier();
        fog.verifyExplored(CROWN_POST, true);
        fog.verifyExplored(BEYOND, false);
        fog.verifyKnownColony(CROWN_POST, "Crown Post", "Dutch's King", false);
        fog.verifyObservedUnits(CROWN_POST, 0);
        fog.verifyRevealedPixels(WEST_NEIGHBOR);
        congress.open();
        congress.verifyProgress(1, 300,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Register of cities");
        congress.close();
    }
}
