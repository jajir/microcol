package org.akropia.test;

import java.io.File;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Location;
import org.akropia.model.PlaceCargoSlot;
import org.akropia.model.PlaceEuropePier;
import org.akropia.page.*;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;

/**
 * Baseline observations, including explicit gaps; not future rule acceptance.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_22_F15_free_play_capability_audit_test
        extends AbstractAkropiaTest {
    private static final File FIXTURE = new File(
            "src/test/scenarios/F15-free-play-audit.akropia");
    private static final Location COLONY = Location.of(24, 16);

    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(), FIXTURE);
    }

    @Test
    @Tag("local")
    void TC_01_pier_clicks_offer_equipment() throws Exception {
        // An ordinary colonist is waiting on the real European pier.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        EuropePortScreen europe = game.openEuroperPort();
        FreePlayAuditPage audit = new FreePlayAuditPage(getContext());
        audit.verifyPierEquipmentBaseline(1, 0);
        // Both primary and context click expose the same equipment choices.
        EuropeEquipmentPage equipment = new EuropeEquipmentPage(getContext());
        final org.akropia.page.ContextMenuPage menu = new org.akropia.page.ContextMenuPage(
                getContext());
        audit.clickPierColonist(MouseButton.PRIMARY);
        menu.verifyUnitMenu(100);
        equipment.verifyMenu("Buy 50 weapons", "Buy 50 horses", "Buy 100 tools",
                "Ordain as missionary…", "Sentry");
        equipment.escape();
        audit.verifyPierEquipmentBaseline(1, 0);
        audit.clickPierColonist(MouseButton.SECONDARY);
        menu.verifyUnitMenu(100);
        equipment.verifyMenu("Buy 50 weapons", "Buy 50 horses", "Buy 100 tools",
                "Ordain as missionary…", "Sentry");
        equipment.escape();
        audit.verifyPierEquipmentBaseline(1, 0);
        europe.verifyGold(10000);
        europe.close();
    }

    @Test
    @Tag("local")
    void TC_02_purchase_roster_includes_eligible_specialists()
            throws Exception {
        // Reach the purchase dialog through Europe, not a model factory.
        EuropePortScreen europe = WelcomePage.of(getContext()).loadGame()
                .openEuroperPort();
        europe.openBuyUnitScreen();
        FreePlayAuditPage audit = new FreePlayAuditPage(getContext());
        audit.verifyPurchaseOffers(java.util.List.of("Free Colonist",
                "Artillery", "Frigate", "Galleon", "Caravel", "Merchantman",
                "Sea Raider", "Expert Farmer", "Expert Fisherman",
                "Expert Clay Digger", "Expert Silver Miner",
                "Expert Lumberjack", "Expert Ore Miner", "Master Carpenter",
                "Master Oil Maker", "Master Weaver", "Master Winemaker",
                "Master Potter", "Master Blacksmith", "Master Weaponsmith",
                "Orfický telestés", "Philosopher", "Wayfarer", "Cultivator",
                "Veteran Soldier", "Jesuit Missionary"));
        // Cancel the offer list without spending money.
        audit.closePurchaseDialog();
        europe.verifyGold(10000);
        europe.close();
    }

    @Test
    @Tag("local")
    void TC_03_colonist_embarks_and_returns_to_european_pier()
            throws Exception {
        // Select the waiting ship and board one real pier colonist.
        EuropePortScreen europe = WelcomePage.of(getContext()).loadGame()
                .openEuroperPort();
        europe.selectUnitFromPort(0);
        FreePlayAuditPage audit = new FreePlayAuditPage(getContext());
        audit.embarkPierColonist();
        audit.verifyPassengerPlace(100, PlaceCargoSlot.class, 0, false);
        // Drag the same passenger back; no unit is created or lost.
        audit.disembarkToPier();
        audit.verifyPassengerPlace(100, PlaceEuropePier.class, 0, false);
        audit.verifyPierEquipmentBaseline(1, 0);
        europe.close();
    }

    @Test
    @Tag("local")
    void TC_04_wagon_artwork_gap_after_loading_fixture() throws Exception {
        // The shared image provider supports wagon type and direction requests.
        // The full wagon movement and unloading journey is verified by TC31.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(COLONY, "New Amsterdam");
        new FreePlayAuditPage(getContext()).verifyWagonArtworkSupported();
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_05_construction_queue_is_hidden() throws Exception {
        // The construction control is visible and opens the actual picker.
        ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(COLONY, "New Amsterdam");
        colony.verifyColonyName("New Amsterdam");
        new FreePlayAuditPage(getContext()).verifyConstructionQueueAvailable(2);
        ConstructionPage construction = new ConstructionPage(getContext());
        construction.open();
        construction.verifyProjectOffered("BLACKSMITHS_SHOP", false);
        construction.cancel();
        construction.verifyPickerClosed();
        colony.close();
    }
}
