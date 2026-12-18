package org.akropia.test;

import java.io.File;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.page.EuropeHarborPage;
import org.akropia.page.EuropePortScreen;
import org.akropia.page.GameBarWidthPage;
import org.akropia.page.InGameLayoutPage;
import org.akropia.page.SettingPage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class TC_194_F226_europe_harbor_test extends AbstractAkropiaTest {
    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F226-europe-harbor.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_independent_scrolls_and_last_ship_trade() throws Exception {
        // All four independent rows remain reachable in a crowded port.
        final EuropePortScreen port = WelcomePage.of(getContext()).loadGame()
                .openEuroperPort();
        final EuropeHarborPage harbor = new EuropeHarborPage(getContext());
        harbor.resize(1280, 900);
        harbor.verifyGroups(43);
        harbor.verifyHorizontalScrollbars(true);
        harbor.verifyImmigrationAppearance();
        harbor.verifyLayoutAndNativeImages();
        harbor.verifyScrollPositions(0, 0, 0, 0);

        // Check both directions between the colonies and Home port.
        harbor.verifyVoyageHeadingSpacing();

        // The settlement explains the destination, then restores the port
        // context.
        final String coloniesHint = "New colonies. Ships from your home port bring people and goods here.";
        harbor.moveAboveCoast("colonies");
        harbor.showContextMessage("Port context");
        harbor.hoverCoast("colonies");
        port.verifyStatusMessage(coloniesHint);
        harbor.moveAboveCoast("colonies");
        port.verifyStatusMessage("Port context");

        // The painted ship belongs to the same destination as the houses.
        harbor.hoverColonySail();
        port.verifyStatusMessage(coloniesHint);

        // The other end of the voyage explains trade and recruitment.
        harbor.hoverCoast("harbor");
        port.verifyStatusMessage(
                "Home port. Trade goods, buy units and recruit new colonists here.");
        new InGameLayoutPage(getContext()).saveEvidence("home-port-hint.png");
        harbor.verifyScrollPositions(0, 0, 0, 0);

        // Every sell/buy price shares the center of its goods icon.
        harbor.verifyGoodsPricesCentered();
        harbor.verifyContentAlignment();

        // Reach the last docked ship and select it with the keyboard.
        harbor.dragGroupToEnd("dock");
        harbor.verifyLastItemVisible("dock");
        harbor.verifyScrollPositions(0, 0, 1, 0);
        harbor.selectShip(3142, true);
        harbor.verifySelectedCargo(3142, 0, Goods.of(GoodsType.ORE, 43));
        port.verifyAvailableHoldCount(4);

        // Quick-buy into this ship, keeping its selection and existing cargo.
        port.quickBuyGoods(0, 1);
        harbor.verifySelectedCargo(3142, 1, Goods.of(GoodsType.GRAIN, 100));
        harbor.verifySelectedCargo(3142, 0, Goods.of(GoodsType.ORE, 43));
        port.verifyAvailableHoldCount(4);
        port.verifyCargoSlotEmpty(0, 1);
        harbor.verifyScrollPositions(0, 0, 1, 0);

        // Every other last item is reachable independently.
        harbor.scrollGroup("incoming", 1);
        harbor.verifyLastItemVisible("incoming");
        final org.akropia.page.ContextMenuPage menu = new org.akropia.page.ContextMenuPage(
                getContext());
        harbor.openVoyageOrders(1142, true);
        menu.verifyUnitMenu(1142);
        menu.captureMenu("voyage-unit-orders.png");
        harbor.verifyVoyageActions(1142);
        harbor.verifyVoyageOrdersShowing(1142, true);
        harbor.closeVoyageOrders();
        harbor.verifyVoyageOrdersShowing(1142, false);
        harbor.verifyScrollPositions(1, 0, 1, 0);
        harbor.scrollGroup("outgoing", 1);
        harbor.verifyLastItemVisible("outgoing");
        harbor.openVoyageOrders(2142, false);
        menu.verifyUnitMenu(2142);
        harbor.verifyVoyageActions(2142);
        harbor.verifyVoyageOrdersShowing(2142, true);
        harbor.closeVoyageOrders();
        harbor.verifyVoyageOrdersShowing(2142, false);
        harbor.scrollGroup("pier", 1);
        harbor.verifyLastItemVisible("pier");
        harbor.verifyScrollPositions(1, 1, 1, 1);
        new InGameLayoutPage(getContext())
                .saveEvidence("r0390-harbor-full.png");

        // Resizing keeps cargo, all prices and the original image size usable.
        harbor.resize(1000, 760);
        harbor.verifyImmigrationAppearance();
        harbor.showGoods();
        harbor.verifyHorizontalScrollbars(true);
        harbor.verifyPageVerticalScrollbar();
        harbor.verifyLayoutAndNativeImages();
        harbor.verifyVoyageHeadingSpacing();
        harbor.verifyAllGoodsVisible();
        harbor.verifySelectedCargo(3142, 0, Goods.of(GoodsType.ORE, 43));
        harbor.verifyGoodsPricesCentered();
        harbor.verifyContentAlignment();
        port.verifyAvailableHoldCount(4);
        new InGameLayoutPage(getContext())
                .saveEvidence("r0390-harbor-small.png");
        port.close();
        new InGameLayoutPage(getContext()).verifyMapReturned();
    }

    @Test
    @Tag("local")
    void TC_03_goods_follow_shared_bar_width() throws Exception {
        // Open Europe and compare all three content bands in a wide window.
        WelcomePage.of(getContext()).loadGame().openEuroperPort();
        final EuropeHarborPage harbor = new EuropeHarborPage(getContext());
        final GameBarWidthPage bars = new GameBarWidthPage(getContext());
        bars.resizeContent(2560, 1000);
        bars.verifyContents(2560, 1440);
        harbor.verifyGoodsContentWidth(1440);
        harbor.verifyGoodsPricesCentered();
        harbor.verifyContentAlignment();
        harbor.verifyVoyageHeadingSpacing();
        new InGameLayoutPage(getContext())
                .saveEvidence("r0390-harbor-wide.png");

        // The same 16px insets take over at and below the shared width cap.
        bars.resizeContent(1472, 1000);
        bars.verifyContents(1472, 1440);
        harbor.verifyGoodsContentWidth(1440);
        bars.resizeContent(1470, 1000);
        bars.verifyContents(1470, 1438);
        harbor.verifyGoodsContentWidth(1438);
        harbor.verifyContentAlignment();
        bars.resizeContent(1000, 1000);
        bars.verifyContents(1000, 968);
        harbor.verifyGoodsContentWidth(968);
        harbor.verifyGoodsPricesCentered();
        harbor.verifyContentAlignment();
        harbor.verifyAllGoodsVisible();
        harbor.verifyVoyageHeadingSpacing();
        new InGameLayoutPage(getContext())
                .saveEvidence("r0390-harbor-narrow.png");
    }

    @Test
    @Tag("local")
    void TC_04_depart_loaded_ship_with_shared_button() throws Exception {
        // Check the selected ship and the order below its cargo.
        WelcomePage.of(getContext()).loadGame().openEuroperPort();
        final EuropeHarborPage harbor = new EuropeHarborPage(getContext());
        harbor.resize(1280, 900);
        harbor.verifyDepartureDesign();
        harbor.verifyLayoutAndNativeImages();

        // Select the last loaded ship and depart using the keyboard.
        harbor.dragGroupToEnd("dock");
        harbor.selectShip(3142, true);
        harbor.verifySelectedCargo(3142, 0, Goods.of(GoodsType.ORE, 43));
        harbor.departSelectedShip(true);
        harbor.verifyDepartedShip(3142, 0, Goods.of(GoodsType.ORE, 43), 42, 44);

        // The remaining docked ships still have an independent departure
        // action.
        harbor.scrollGroup("dock", 0);
        harbor.selectShip(3100, false);
        harbor.verifySelectedCargo(3100, 0, Goods.of(GoodsType.ORE, 1));
        harbor.departSelectedShip(false);
        harbor.verifyDepartedShip(3100, 0, Goods.of(GoodsType.ORE, 1), 41, 45);
    }

    @Test
    @Tag("local")
    void TC_02_czech_crowded_harbor() throws Exception {
        // Select Czech through the existing settings screen before loading.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.verifyLanguageOptionsShown();
        settings.setCzechLanguage();
        final EuropePortScreen port = settings.goBack().loadGame()
                .openEuroperPort("Domovský přístav");
        final EuropeHarborPage harbor = new EuropeHarborPage(getContext());
        harbor.resize(1280, 900);
        harbor.verifyGroups(43);
        harbor.verifyHorizontalScrollbars(true);
        harbor.verifyImmigrationAppearance();
        harbor.verifyLayoutAndNativeImages();
        harbor.verifyVoyageHeadingSpacing();

        // Both destinations explain their purpose in the selected language.
        harbor.hoverCoast("colonies");
        port.verifyStatusMessage(
                "Nové kolonie. Sem připlouvají lodě z domovského přístavu s lidmi a zbožím.");
        new InGameLayoutPage(getContext()).saveEvidence("colonies-hint-cs.png");
        harbor.hoverCoast("harbor");
        port.verifyStatusMessage(
                "Domovský přístav. Zde můžeš obchodovat, nakupovat jednotky a verbovat nové kolonisty.");

        // Leaving the drawing reveals the latest message, even if it arrived
        // while the player was reading the hint.
        harbor.showContextMessage("Nová zpráva");
        harbor.moveAboveCoast("harbor");
        port.verifyStatusMessage("Nová zpráva");

        harbor.dragGroupToEnd("dock");
        harbor.selectShip(3142, false);
        harbor.verifySelectedCargo(3142, 0, Goods.of(GoodsType.ORE, 43));
        port.verifyAvailableHoldCount(4);
        harbor.showGoods();
        harbor.verifyAllGoodsVisible();
        harbor.verifyGoodsPricesCentered();
        harbor.verifyContentAlignment();
        new InGameLayoutPage(getContext())
                .saveEvidence("r0390-harbor-czech.png");

        // Czech voyage headings keep the same compact spacing when narrow.
        harbor.resize(1000, 760);
        harbor.verifyImmigrationAppearance();
        harbor.verifyVoyageHeadingSpacing();
        new InGameLayoutPage(getContext())
                .saveEvidence("r0390-harbor-czech-narrow.png");
    }
}
