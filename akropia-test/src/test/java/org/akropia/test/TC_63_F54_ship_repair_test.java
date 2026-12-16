package org.akropia.test;

import java.io.File;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.page.*;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.stage.Stage;

/** Saved damage advances only through real owner turns, including Continue. */
@ExtendWith(ApplicationExtension.class)
public class TC_63_F54_ship_repair_test extends AbstractAkropiaTest {
    @Start
    private void start(Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F54-ship-repair.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_europe_transfer_repair_continue_and_cargo() throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ShipRepairPage repairs = new ShipRepairPage(getContext());
        final org.akropia.page.EuropeHarborPage harbor = new org.akropia.page.EuropeHarborPage(
                getContext());
        EuropePortScreen europe = game.openEuroperPort();
        europe.verifyNumberOfShipsInPort(0);
        harbor.verifyServices(1, false);
        new org.akropia.page.InGameLayoutPage(getContext())
                .saveEvidence("home-port-repairs.png");
        repairs.open();
        // The modal content uses the shared paper surface.
        final DialogSurfacesPage surfaces = new DialogSurfacesPage(
                getContext());
        surfaces.verifyScrollSurface("shipRepairRows");
        surfaces.captureDialog("shipRepairRows", "paper-shipRepairRows.png");
        repairs.verifyProgress("TRANSFER", 3,
                "Galleon #3 — Home port\nTransfer; your turns until operational: 3");
        repairs.captureDialog("shipRepairRows", "ship-repairs-english.png");
        repairs.escape();
        // Opening and cancelling a report never advances the saved transfer.
        game = europe.close();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        europe = game.openEuroperPort();
        harbor.verifyServices(1, false);
        repairs.open();
        repairs.verifyProgress("TRANSFER", 3,
                "Galleon #3 — Home port\nTransfer; your turns until operational: 3");
        repairs.close();
        game = europe.close();
        ScreenTurnReport arrival = game.nextTurn().orElseThrow();
        arrival.verifyThatAtLeastOneEventMessageContains(
                "arrived for repair at Home port");
        arrival.close();
        // Arrival leaves two whole repair updates; the cargo remains
        // inaccessible.
        europe = game.openEuroperPort();
        europe.verifyNumberOfShipsInPort(0);
        harbor.verifyServices(1, false);
        repairs.open();
        repairs.verifyProgress("REPAIR", 2,
                "Galleon #3 — Home port\nRepair; your turns until operational: 2");
        repairs.close();
        game = europe.close();
        game.nextTurnAndCloseDialogs();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        europe = game.openEuroperPort();
        harbor.verifyServices(1, false);
        repairs.open();
        repairs.verifyProgress("REPAIR", 1,
                "Galleon #3 — Home port\nRepair; your turns until operational: 1");
        repairs.close();
        game = europe.close();
        ScreenTurnReport completed = game.nextTurn().orElseThrow();
        completed.verifyThatAtLeastOneEventMessageContains(
                "at Home port are complete");
        completed.close();
        europe = game.openEuroperPort();
        europe.verifyNumberOfShipsInPort(1);
        // No remaining repair means the service disappears.
        harbor.verifyServices(0, false);
        repairs.verifyComplete(true);
        // Repaired cargo is accessible again through the ordinary port
        // controls.
        europe.selectUnitFromPort(0);
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        passengers.disembarkInPort(4, 1, true);
        passengers.verifyOnPier(4, 1, 80);
    }

    @Test
    @Tag("local")
    void TC_02_czech_drydock_full_three_updates() throws Exception {
        SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        ShipRepairPage repairs = new ShipRepairPage(getContext());
        final org.akropia.page.EuropeHarborPage harbor = new org.akropia.page.EuropeHarborPage(
                getContext());
        repairs.loadDrydockFixture();
        GamePage game = GamePage.of(getContext());
        EuropePortScreen europe = game.openEuroperPort("Domovský přístav");
        harbor.verifyServices(1, false);
        repairs.open();
        repairs.verifyProgress("TRANSFER", 4,
                "galeona #3 — New Amsterdam\nPřeprava; do zprovoznění zbývá tahů vlastníka: 4");
        repairs.captureDialog("shipRepairRows", "ship-repairs-czech.png");
        repairs.close();
        game = europe.close();
        // One transfer update precedes all three drydock updates.
        game.nextTurnAndCloseDialogs();
        for (int remaining = 3; remaining > 0; remaining--) {
            europe = game.openEuroperPort("Domovský přístav");
            harbor.verifyServices(1, false);
            repairs.open();
            repairs.verifyProgress("REPAIR", remaining,
                    "galeona #3 — New Amsterdam\nOprava; do zprovoznění zbývá tahů vlastníka: "
                            + remaining);
            repairs.close();
            game = europe.close();
            game.nextTurnAndCloseDialogs();
        }
        game.openEuroperPort("Domovský přístav");
        // No remaining repair means the service disappears.
        harbor.verifyServices(0, false);
        repairs.verifyComplete(false);
    }

    @Test
    @Tag("local")
    void TC_03_lost_destination_reroutes_without_free_repair()
            throws Exception {
        WelcomePage.of(getContext()).loadGame();
        ShipRepairPage repairs = new ShipRepairPage(getContext());
        final org.akropia.page.EuropeHarborPage harbor = new org.akropia.page.EuropeHarborPage(
                getContext());
        repairs.loadLostDestinationFixture(true);
        GamePage game = GamePage.of(getContext());
        // A saved lost destination remains valid data until the next owner
        // update.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        ScreenTurnReport rerouted = game.nextTurn().orElseThrow();
        rerouted.verifyThatAtLeastOneEventMessageContains(
                "was rerouted for repair to Home port");
        rerouted.close();
        game.openEuroperPort();
        harbor.verifyServices(1, false);
        repairs.open();
        repairs.verifyProgress("TRANSFER", 3,
                "Galleon #3 — Home port\nTransfer; your turns until operational: 3");
        repairs.close();
    }

    @Test
    @Tag("local")
    void TC_04_no_destination_reports_ship_and_payload_loss() throws Exception {
        WelcomePage.of(getContext()).loadGame();
        ShipRepairPage repairs = new ShipRepairPage(getContext());
        repairs.loadLostDestinationFixture(false);
        // With Europe closed and no eligible yard, the real turn reports
        // losses.
        ScreenTurnReport loss = GamePage.of(getContext()).nextTurn()
                .orElseThrow();
        loss.verifyThatAtLeastOneEventMessageContains(
                "Galleon #3 sank: no repair destination.");
        loss.verifyThatAtLeastOneEventMessageContains(
                "Lost passengers: 1. Lost goods: 7");
        loss.close();
        repairs.verifySunk();
        GamePage.of(getContext()).exitToMenu();
        new FreePlayAuditPage(getContext()).continueGame();
        repairs.verifySunk();
    }
}
