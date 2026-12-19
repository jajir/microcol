package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.page.GamePage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

/**
 * When user finish all missions than should be able to start free game. Test
 * verify that it's possible.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_12_F11_start_free_game extends AbstractAkropiaTest {

    private final static File testFileName = new File(
            "src/test/scenarios/F11-ship_to_next_unit.akropia");

    TC_12_F11_start_free_game() {
        super("src/test/scenarios-finished/");
    }

    @Start
    private void start(final Stage primaryStage) throws Exception {
        initialize(primaryStage, this.getClass(), testFileName);
    }

    @Test
    @Tag("local")
    void TC_01_start_free_game() throws Exception {
        // A profile with no saved help preference starts with the guide.
        final var setup = WelcomePage.of(getContext()).openFreePlaySetup();
        setup.selectMap(0);
        setup.enterName("Player");
        final var guide = setup.startWithGuide();
        guide.verifyPage(1, "Player", "The House of the Leontids", "Ariston",
                "Continue");
        guide.skip();
        guide.verifyConversation("Philon of Paros, son of Damon",
                "Where do we sail?", "Drag your ship");
        guide.accept();

        // The new expedition is ready to advance through its first turn.
        final GamePage gamePage = GamePage.of(getContext());
        gamePage.nextTurnAndCloseDialogs();

    }

}
