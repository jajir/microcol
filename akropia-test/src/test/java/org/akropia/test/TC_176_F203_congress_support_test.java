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
 * F203: the Congress report shows the national support rounded down, the
 * recruited founders and the Crown's own roster. Cancelling changes nothing, a
 * turn and Continue refresh the figures, and the English and Czech dialogs fit
 * 900x750 with no clipped line.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_176_F203_congress_support_test extends AbstractAkropiaTest {
    /** The turn count of the shared scenario: the year is 1747. */
    private static final int YEAR_1747 = 700;

    private static final int END_YEAR = 1900;

    /**
     * Eight residents in each of the four colonies, so 6400 points in all. 799
     * per colony is 3196 points, 49.9 percent, which still shows 49.
     */
    private static final long BELOW_HALF = 799L;

    /** 800 per colony is 3200 of 6400 points: exactly half, which shows 50. */
    private static final long HALF = 800L;

    private static final File INDEPENDENCE = new File(
            "src/test/scenarios/F03-independence.akropia");

    @Start
    private void start(Stage stage) throws Exception {
        initialize(stage, getClass(), INDEPENDENCE);
    }

    @Test
    @Tag("local")
    void TC_01_cancel_changes_nothing_and_a_turn_refreshes_support_and_crown()
            throws Exception {
        // No colony has support yet; the Crown holds 499 owls toward its next
        // unit.
        IndependenceFixture.prepareWithCrownRemainder(getContext(),
                INDEPENDENCE, "congress-support-zero.akropia", YEAR_1747,
                END_YEAR, new long[] { 0L, 0L, 0L, 0L }, 499);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        CongressPage congress = new CongressPage(getContext());
        // Opening and cancelling the report neither recruits nor advances.
        congress.rememberWorld();
        congress.open();
        congress.showNation();
        congress.verifySupport("National rebel support: 0% (32 residents)", 0);
        congress.verifyRoyalForce(6, 4, 2, 2, 499);
        congress.verifyWindowFits(900, 750);
        congress.verifyFillsGameWindow("Back to game");
        congress.close();
        congress.verifyWorldUnchanged();
        // The turn produces owls, and the reopened report shows them.
        congress.rememberOwls();
        game.nextTurnAndCloseDialogs();
        congress.verifyOwlsProducedSinceRemembered();
        congress.open();
        congress.showNation();
        congress.verifyRoyalForceMatchesModel();
        congress.verifySupport("National rebel support: 0% (32 residents)", 0);
        congress.close();
        // Continue shows the same saved figures.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        congress.open();
        congress.showNation();
        congress.verifyRoyalForceMatchesModel();
        congress.verifySupport("National rebel support: 0% (32 residents)", 0);
        congress.close();
    }

    @Test
    @Tag("local")
    void TC_02_just_below_half_shows_49_and_exactly_half_shows_50()
            throws Exception {
        IndependenceFixture.prepareWithCrownRemainder(getContext(),
                INDEPENDENCE, "congress-support-below.akropia", YEAR_1747,
                END_YEAR,
                new long[] { BELOW_HALF, BELOW_HALF, BELOW_HALF, BELOW_HALF },
                499);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        CongressPage congress = new CongressPage(getContext());
        congress.open();
        congress.showNation();
        congress.verifySupport("National rebel support: 49% (32 residents)",
                49);
        congress.verifyWindowFits(900, 750);
        congress.verifyFillsGameWindow("Back to game");
        congress.showRoyalDetails();
        congress.verifyRoyalDetailsExpanded();
        congress.verifyTextNotClipped();
        congress.verifySupportVisible();
        congress.captureDialog("congressDialog", "r203-congress-below-en.png");
        // The end of the report shows the Crown roster.
        congress.scrollReportToEnd();
        congress.captureDialog("congressDialog", "r203-congress-roster-en.png");
        congress.verifyCloseAlwaysVisible();
        congress.showFounderDecision();
        congress.verifyFounderDecisionVisible();
        congress.verifyReportReachableByScrolling();
        congress.close();
        // Viewing the support does not offer or make a declaration.
        new IndependencePage(getContext()).verifyDeclareButtonVisible(false);
        // Exactly half is shown as 50 and meets the declaration threshold. The
        // second load reads the saved file, not the state of the first game.
        IndependenceFixture.prepareWithCrownRemainder(getContext(),
                INDEPENDENCE, "congress-support-half.akropia", YEAR_1747,
                END_YEAR, new long[] { HALF, HALF, HALF, HALF }, 499);
        game.exitToMenu().loadGame();
        congress.open();
        congress.showNation();
        congress.verifySupport("National rebel support: 50% (32 residents)",
                50);
        congress.verifyWindowFits(900, 750);
        congress.verifyFillsGameWindow("Back to game");
        congress.showRoyalDetails();
        congress.verifyRoyalDetailsExpanded();
        congress.verifyTextNotClipped();
        congress.verifyCloseAlwaysVisible();
        congress.showFounderDecision();
        congress.verifyFounderDecisionVisible();
        congress.verifyReportReachableByScrolling();
        congress.close();
        new IndependencePage(getContext()).verifyDeclareButtonVisible(true);
    }

    @Test
    @Tag("local")
    void TC_03_czech_support_label_shows_the_same_rounded_value()
            throws Exception {
        IndependenceFixture.prepareWithCrownRemainder(getContext(),
                INDEPENDENCE, "congress-support-czech.akropia", YEAR_1747,
                END_YEAR,
                new long[] { BELOW_HALF, BELOW_HALF, BELOW_HALF, BELOW_HALF },
                499);
        SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        GamePage game = settings.goBack().loadGame();
        CongressPage congress = new CongressPage(getContext());
        // Czech help advertises the same shortcut and opening changes no rules.
        congress.rememberWorld();
        congress.hoverOpenButton();
        game.verifyThatStatusBarContains(
                "Otevřít Poznání a získat bonus za sovy.");
        congress.openWithShortcut();
        congress.captureDialog("congressDialog", "knowledge-tree-cs.png");

        // A locked discovery explains its effect and prerequisite in Czech.
        congress.select(Founder.FERDINAND_MAGELLAN);
        congress.hoverDiscovery(Founder.FERDINAND_MAGELLAN);
        game.verifyThatStatusBarContains(
                "Lodě získají pohyb navíc a rychlejší návrat ze západu. Vyžaduje Obezřetný průzkum");
        congress.verifyDiscoveryState(Founder.FERDINAND_MAGELLAN, "locked",
                "Zamčeno", false);
        congress.captureDialog("congressDialog", "knowledge-detail-cs.png");

        // The city milestone is free and does not appear among acquired
        // discoveries.
        congress.showNation();
        congress.verifyAcquiredKnowledge("Získaná poznání: zatím žádná");
        congress.verifyWorldUnchanged();
        congress.verifySupport(
                "Celostátní podpora povstání: 49 % (32 obyvatel)", 49);
        congress.verifyWindowFits(900, 750);
        congress.verifyFillsGameWindow("Zpět do hry");
        congress.showRoyalDetails();
        congress.verifyRoyalDetailsExpanded();
        congress.verifyTextNotClipped();
        congress.verifySupportVisible();
        congress.captureDialog("congressDialog", "r203-congress-below-cs.png");
        // The end of the report shows the Crown roster.
        congress.scrollReportToEnd();
        congress.captureDialog("congressDialog", "r203-congress-roster-cs.png");
        congress.verifyCloseAlwaysVisible();
        congress.showFounderDecision();
        congress.verifyFounderDecisionVisible();
        congress.verifyReportReachableByScrolling();
        congress.close();
        congress.verifyReturnedToGame();
        congress.verifyWorldUnchanged();
    }
}
