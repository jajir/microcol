package org.akropia.test;

import java.io.File;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Founder;
import org.akropia.page.*;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.stage.Stage;

/**
 * Banked owls purchase a permanent discovery and its ship without advancing the
 * turn.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_56_F47_congress_test extends AbstractAkropiaTest {
    @Start
    private void start(Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F47-congress.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_cancel_choose_jones_produce_arrive_and_continue_once()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        CongressPage congress = new CongressPage(getContext());
        congress.rememberWorld();
        // Capture the simplified owl at its real toolbar size.
        new MainScreenLayoutPage(getContext())
                .saveEvidence("knowledge-owl-soft-toolbar.png");
        // Discover the shortcut, open Knowledge and return without a purchase.
        congress.hoverOpenButton();
        game.verifyThatStatusBarContains(
                "Open Knowledge and acquire a bonus with owls.");
        congress.openWithShortcut();
        congress.verifyFillsGameWindow("Back to game");
        congress.verifyWorldUnchanged();
        congress.closeWithEscape();
        congress.verifyReturnedToGame();
        congress.verifyWorldUnchanged();
        congress.open();
        congress.verifyFillsGameWindow("Back to game");
        congress.verifyWorldUnchanged();
        congress.verifyAvailableDiscoveries(Founder.FRANCIS_DRAKE,
                Founder.JOHN_PAUL_JONES, Founder.FRANCISCO_DE_CORONADO,
                Founder.PAUL_REVERE, Founder.HENRY_HUDSON,
                Founder.PETER_STUYVESANT, Founder.BENJAMIN_FRANKLIN,
                Founder.WILLIAM_PENN);
        congress.verifyProgress(299, 300,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Astronomical calculations");
        congress.captureDialog("congressDialog", "r104-congress-offer.png");
        congress.verifySelectionRequired();
        congress.verifyTreeLayout();
        // A node explains the benefit before the separate confirmation.
        congress.select(Founder.FERDINAND_MAGELLAN);
        congress.verifyFounderSelection(Founder.FERDINAND_MAGELLAN,
                "Ships gain +1 movement. New voyages to Home port from the western edge take half as long, rounded up.",
                false);
        congress.select(Founder.JOHN_PAUL_JONES);
        congress.verifyFounderSelection(Founder.JOHN_PAUL_JONES,
                "Grants one free frigate once.", false);
        congress.verifyWorldUnchanged();
        congress.hoverDiscovery(Founder.JOHN_PAUL_JONES);
        game.verifyThatStatusBarContains("Grants one free frigate once.");
        congress.captureDialog("congressDialog",
                "r0332-congress-screen-small.png");
        congress.close();
        congress.verifyReturnedToGame();
        congress.verifyWorldUnchanged();
        // The same tree keeps its detail on the right in a wider window.
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        window.resize(1280, 850);
        congress.open();
        congress.verifyFillsGameWindow("Back to game");
        congress.verifyTreeLayout();
        congress.verifySelectionRequired();
        congress.captureDialog("congressDialog",
                "r0332-congress-screen-wide.png");
        // Escape also returns to the same map without buying a discovery.
        congress.select(Founder.THOMAS_JEFFERSON);
        congress.closeWithEscape();
        congress.verifyReturnedToGame();
        congress.verifyWorldUnchanged();
        window.resize(900, 750);
        // Produce the missing owl before buying; no discovery is selected in
        // advance.
        game.nextTurnAndCloseDialogs();
        congress.open();
        congress.verifyProgress(300, 300,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Astronomical calculations");
        congress.select(Founder.JOHN_PAUL_JONES);
        congress.verifyFounderSelection(Founder.JOHN_PAUL_JONES,
                "Grants one free frigate once.");
        congress.verifyKnowledgeArtwork(Founder.JOHN_PAUL_JONES);
        // Explicit confirmation charges the account and grants the reward
        // immediately.
        congress.choose();
        congress.verifyProgress(0, 400,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Astronomical calculations, Master shipbuilding");
        congress.verifyReward(1, 10000, 1);
        congress.captureDialog("congressDialog", "r104-congress-member.png");
        congress.close();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        congress.open();
        congress.verifyReward(1, 10000, 1);
        congress.verifyProgress(0, 400,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Astronomical calculations, Master shipbuilding");
        congress.close();
        // The next discovery banks new owls and never repeats the acquisition
        // effect.
        game.nextTurnAndCloseDialogs();
        congress.open();
        congress.verifyProgress(1, 400,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Astronomical calculations, Master shipbuilding");
        congress.verifyReward(1, 10000, 2);
        congress.close();
    }

    @Test
    @Tag("local")
    void TC_03_knowledge_help_opens_its_topic_without_spending_owls()
            throws Exception {
        WelcomePage.of(getContext()).loadGame();
        final CongressPage congress = new CongressPage(getContext());
        congress.rememberWorld();
        congress.open();
        congress.openKnowledgeHelp();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        help.verifyDialogOpen();
        help.verifySelectedTopic("Knowledge and historical references", "owls");
        help.verifyReferenceRows(25);
        help.closeWithOk();
        congress.verifyWorldUnchanged();
        congress.verifyReturnedToGame();
    }

    @Test
    @Tag("local")
    void TC_02_changed_objective_rejects_old_confirmation() throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        game.nextTurnAndCloseDialogs();
        CongressPage congress = new CongressPage(getContext());
        congress.open();
        congress.select(Founder.JOHN_PAUL_JONES);
        congress.chooseElsewhere(Founder.HENRY_HUDSON);
        congress.rememberWorld();
        congress.choose();
        congress.verifyChanged();
        congress.verifyWorldUnchanged();
        congress.close();
        congress.open();
        congress.verifyProgress(300, 300, "Planned discovery: Clay extraction",
                "Prudent exploration, Astronomical calculations");
        congress.close();
    }

    @Test
    @Tag("local")
    void TC_04_follow_a_locked_discovery_and_open_its_siblings()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        game.nextTurnAndCloseDialogs();
        CongressPage congress = new CongressPage(getContext());
        congress.rememberWorld();
        congress.open();

        // Inspect a future discovery without spending the national balance.
        congress.select(Founder.POCAHONTAS);
        congress.verifyFounderSelection(Founder.POCAHONTAS,
                "Calms existing native anger and alarm, then halves new local alarm.",
                false);
        congress.verifyDiscoveryState(Founder.POCAHONTAS, "locked", "Locked",
                false);
        congress.verifyKnowledgeArtwork(Founder.POCAHONTAS);
        congress.hoverDiscovery(Founder.POCAHONTAS);
        game.verifyThatStatusBarContains(
                "Calm local anger and slow the rise of alarm. Requires Diplomatic protocol");
        congress.captureDialog("congressDialog", "knowledge-locked.png");

        // Follow its prerequisite in the detail and confirm just that purchase.
        congress.followDiscovery(Founder.BENJAMIN_FRANKLIN);
        congress.verifyDiscoveryState(Founder.BENJAMIN_FRANKLIN, "available",
                "Available", true);
        congress.verifyWorldUnchanged();
        congress.choose();
        congress.verifyDiscoveryState(Founder.BENJAMIN_FRANKLIN, "acquired",
                "Acquired", false);
        congress.verifyProgress(0, 400,
                "Choose a discovery. Acquiring it costs the displayed number of owls.",
                "Prudent exploration, Astronomical calculations, Diplomatic protocol");
        congress.verifyAvailableDiscoveries(Founder.FRANCIS_DRAKE,
                Founder.JOHN_PAUL_JONES, Founder.FRANCISCO_DE_CORONADO,
                Founder.PAUL_REVERE, Founder.HENRY_HUDSON,
                Founder.PETER_STUYVESANT, Founder.PETER_MINUIT,
                Founder.POCAHONTAS, Founder.THOMAS_JEFFERSON,
                Founder.WILLIAM_PENN);

        // Newly available choices wait for the next price in owls.
        congress.followDiscovery(Founder.PETER_MINUIT);
        congress.verifyDiscoveryState(Founder.PETER_MINUIT, "tooFew",
                "Not enough owls", false);
        congress.verifyKnowledgeArtwork(Founder.PETER_MINUIT);
        congress.select(Founder.JUAN_DE_SEPULVEDA);
        congress.verifyDiscoveryState(Founder.JUAN_DE_SEPULVEDA, "locked",
                "Locked", false);
        congress.verifyKnowledgeArtwork(Founder.JUAN_DE_SEPULVEDA);
        congress.closeWithEscape();
        congress.verifyReturnedToGame();
    }
}
