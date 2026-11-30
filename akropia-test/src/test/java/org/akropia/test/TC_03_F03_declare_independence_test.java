package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.page.DialogMessagePage;
import org.akropia.page.GamePage;
import org.akropia.page.IndependencePage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class TC_03_F03_declare_independence_test extends AbstractAkropiaTest {

    private final static File testFileName = new File(
            "src/test/scenarios/F03-independence.akropia");

    @Start
    private void start(final Stage primaryStage) throws Exception {
        initialize(primaryStage, getClass(), testFileName);
    }

    @Test
    @Tag("local")
    void TC_03_declare_independence() throws Exception {
        // open Akropia and load defined game; all four colonies are fully
        // supportive and the year is before 1800
        GamePage gamePage = WelcomePage.of(getContext()).loadGame();

        // the declare button opens the confirmation and changes nothing yet
        final IndependencePage independence = gamePage.declareIndependence();
        independence.verifyConfirmationShown(
                "National support for independence: 100%.",
                "No armed veteran will be mustered now. Only veterans standing in colonies with at least 50% local support are mustered.");
        independence.verifyDeclared(false);

        // confirm the declaration
        independence.confirm();
        independence.verifyConfirmationClosed();

        // The declaration shows one message.
        final DialogMessagePage dialogMessagePage = DialogMessagePage
                .of(getContext());
        dialogMessagePage.verifyReady();
        dialogMessagePage
                .verifyDialogTextContains("You declared an independent polis.");

        // Dismiss the declaration message.
        dialogMessagePage.close();

        independence.verifyDeclared(true);
        independence.verifyDeclareButtonVisible(false);

        gamePage = GamePage.of(getContext());
        gamePage.nextTurnAndCloseDialogs();
        gamePage.nextTurnAndCloseDialogs();
        gamePage.nextTurnAndCloseDialogs();
        gamePage.nextTurnAndCloseDialogs();
        gamePage.nextTurnAndCloseDialogs();
        gamePage.nextTurnAndCloseDialogs();
        gamePage.nextTurnAndCloseDialogs();

        // The royal expedition lands armed soldiers who can actually attack.
        gamePage.verifyMinimumArmedKingSoldiersOnMap(3);
    }

}
