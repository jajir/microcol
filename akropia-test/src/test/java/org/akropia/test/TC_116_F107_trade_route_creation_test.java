package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.model.Location;
import org.akropia.model.TradeRouteKind;
import org.akropia.model.TradeRouteStop;
import org.akropia.page.ColonyScreen;
import org.akropia.page.ColonizopediaPage;
import org.akropia.page.FreePlayAuditPage;
import org.akropia.page.GamePage;
import org.akropia.page.GameToolbarPage;
import org.akropia.page.FogPage;
import org.akropia.page.SettingPage;
import org.akropia.page.TradeRouteDialog;
import org.akropia.page.TradeRoutePlanningPage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

/**
 * Trade route creation from the colony screen. New Amsterdam is inland; Delft
 * stands on the coast and is the only sea port. Each test starts from the same
 * saved position.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_116_F107_trade_route_creation_test extends AbstractAkropiaTest {

    private static final TradeRouteStop NEW_AMSTERDAM = TradeRouteStop
            .ofColony(0);
    private static final TradeRouteStop DELFT = TradeRouteStop.ofColony(1);
    private static final TradeRouteStop EUROPE = TradeRouteStop.europe();

    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(), new File(
                "src/test/scenarios/F107-trade-route-creation.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_land_route_is_created_cancel_keeps_it_and_continue_restores_it()
            throws Exception {
        // Wagons reach only colonies; Delft is the one other colony.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        final TradeRouteDialog route = new TradeRouteDialog(getContext());
        route.captureDialog("colonyName", "trade-route-colony.png");
        route.open();
        route.verifyOpenedFor("New Amsterdam");
        route.verifyKind(TradeRouteKind.LAND);
        route.verifyStopOptions(0, "Delft");
        route.verifyCreateEnabled(false);

        // Name and stops are only staged until Create is pressed.
        route.enterName("Wagon Road");
        route.verifyNameAppearance(true);
        route.chooseStop(0, DELFT);
        route.verifyStopOptions(1, "New Amsterdam");
        route.verifyCreateEnabled(true);
        route.verifyNameAppearance(false);
        route.captureDialog("tradeRouteDialog", "trade-route-editor.png");
        route.verifyStoredRoutes(0);
        route.create();
        route.verifyDialogClosed();
        route.verifyStoredRoute("Wagon Road", TradeRouteKind.LAND,
                "New Amsterdam", "Delft");
        colony.verifyWarehouseGoods(Goods.of(GoodsType.GRAIN, 100));

        // Cancel after staging changes nothing.
        route.open();
        route.enterName("Unused Road");
        route.chooseStop(0, DELFT);
        route.cancel();
        route.verifyDialogClosed();
        route.verifyStoredRoutes(1);
        game = colony.close();

        // Save and Continue restore the route with its name and stop order.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        colony = game.openColonyAt(Location.of(24, 16), "New Amsterdam");
        route.open();
        route.verifyExistingRoutes("Your routes: Wagon Road");
        route.verifyStoredRoute("Wagon Road", TradeRouteKind.LAND,
                "New Amsterdam", "Delft");
        route.cancel();
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_02_invalid_text_and_transport_choices_are_explained()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        final TradeRouteDialog route = new TradeRouteDialog(getContext());
        route.open();

        // With a valid name, inland New Amsterdam cannot start a sea route.
        route.enterName("Sea Trial");
        route.chooseKind(TradeRouteKind.SEA);
        route.verifyDraftCleared("Sea Trial");
        route.verifyStartColony(null, "Delft");
        route.verifyCreateEnabled(false);

        // Back on land the route is only unfinished; Europe is never offered
        // to a wagon. A blank name is then the first problem.
        route.chooseKind(TradeRouteKind.LAND);
        route.verifyDraftCleared("Sea Trial");
        route.chooseStartColony("New Amsterdam");
        route.verifyMessage("");
        route.verifyStopOptions(0, "Delft");
        route.enterName("");
        route.verifyMessage("Enter a route name.");
        route.verifyCreateEnabled(false);
        route.enterName("a".repeat(65));
        route.verifyMessage("The route name can have at most 64 characters.");
        route.enterName("   Wagon   Road  ");
        route.verifyMessage("");
        route.verifyCreateEnabled(false);
        route.chooseStop(0, DELFT);
        route.verifyCreateEnabled(true);
        route.cancel();
        route.verifyDialogClosed();
        route.verifyStoredRoutes(0);
        game = colony.close();

        // Delft is the port: a sea route offers Europe first, then only the
        // legal stops after it.
        colony = game.openColonyAt(Location.of(28, 16), "Delft");
        route.open();
        route.verifyOpenedFor("Delft");
        route.chooseKind(TradeRouteKind.SEA);
        route.chooseStartColony("Delft");
        route.verifyStopOptions(0, "Home port");
        route.enterName("Ocean Run");
        route.chooseStop(0, EUROPE);
        route.verifyStopOptions(1, "Delft");
        route.chooseStop(1, DELFT);
        route.verifyStopOptions(2, "Home port");
        route.chooseStop(2, EUROPE);
        route.verifyCreateEnabled(true);
        route.create();
        route.verifyDialogClosed();
        route.verifyStoredRoute("Ocean Run", TradeRouteKind.SEA, "Delft",
                "Home port", "Delft", "Home port");
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_03_duplicate_names_are_refused_and_stops_use_the_keyboard()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        final TradeRouteDialog route = new TradeRouteDialog(getContext());
        route.open();
        route.enterName("Silver Road");
        route.chooseStop(0, DELFT);
        route.create();
        route.verifyStoredRoutes(1);

        // Trimming and case folding make this a duplicate for the same owner.
        route.open();
        route.verifyNoStopsChosen();
        route.enterName("  silver ROAD ");
        route.verifyMessage("You already have a route with this name.");
        route.verifyCreateEnabled(false);
        route.enterName("Silver Lane");
        route.verifyMessage("");
        route.chooseStop(0, DELFT);
        route.verifyCreateEnabled(true);
        route.cancel();
        route.verifyDialogClosed();
        route.verifyStoredRoutes(1);

        // Player text keeps its accents and symbols; only the edges are
        // trimmed. The canceled draft leaves no stops behind.
        route.open();
        route.verifyNoStopsChosen();
        route.enterName("  Přístav svobody 🌊  ");
        route.chooseStop(0, DELFT);
        route.verifyCreateEnabled(true);
        route.create();
        route.verifyDialogClosed();
        route.verifyStoredRoutes(2);
        route.verifyStoredRoute("Přístav svobody 🌊", TradeRouteKind.LAND,
                "New Amsterdam", "Delft");
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_04_czech_editor_explains_choices_and_closes_with_the_mouse()
            throws Exception {
        // The editor and its refusals follow the chosen language.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        final GamePage game = settings.goBack().loadGame();
        final ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        final TradeRouteDialog route = new TradeRouteDialog(getContext());
        route.captureDialog("colonyName", "trade-route-colony-czech.png");
        route.open();
        route.verifyTitle("Nová obchodní trasa");
        route.verifyMessage("Zadejte název trasy.");
        route.enterName("Mořská cesta");
        route.chooseKind(TradeRouteKind.SEA);
        route.verifyDraftCleared("Mořská cesta");
        route.verifyStartColony(null, "Delft");
        route.chooseKind(TradeRouteKind.LAND);
        route.chooseStartColony("New Amsterdam");
        route.chooseStop(0, DELFT);
        route.verifyCreateEnabled(true);
        route.captureDialog("tradeRouteDialog", "trade-route-editor-czech.png");

        // Cancel leaves no route, and the colony still closes by its button.
        route.cancel();
        route.verifyDialogClosed();
        route.verifyStoredRoutes(0);
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_05_map_planner_creates_a_route_from_the_bar_and_returns_to_the_map()
            throws Exception {
        GamePage game = WelcomePage.of(getContext()).loadGame();
        final TradeRoutePlanningPage planner = new TradeRoutePlanningPage(
                getContext());
        final TradeRouteDialog route = new TradeRouteDialog(getContext());

        final GameToolbarPage toolbar = new GameToolbarPage(getContext());

        // The normal map shows the planner switch in its upper-left corner;
        // New trade route belongs to the planner only.
        planner.verifyPlannerShown(false);
        toolbar.verifyMapHeading("Mappa mundi", false);
        planner.verifyToggleText("Trade routes");
        planner.verifyToggleInMapCorner();
        planner.hoverToggle();
        planner.verifyToggleHint(
                "Shows all your trade routes on the darkened map. Viewing routes gives no orders and changes nothing in the game.");
        planner.verifyNewRouteButton(null);

        // Bring the fixture's unexplored question marks into the viewport.
        final FogPage fog = new FogPage(getContext());
        fog.centerOn(Location.of(20, 16));
        // Switching maps preserves the unknown tiles and their question marks.
        planner.rememberMapFog();
        // The planner replaces the right panel and explains the empty list.
        planner.open();
        toolbar.hover("mapHeading");
        toolbar.verifyMapHeading("Mappa mercatoria", false);
        toolbar.verifyExplanation(
                "Mappa mercatoria is Latin for “trade map”. This map shows your trade routes.",
                null);
        toolbar.leaveMapHeading();
        planner.verifyPlannerFog();
        planner.captureScreen("trade-route-planner-fog.png");
        // Return to the towns before the existing route-creation journey.
        planner.close();
        fog.centerOn(Location.of(24, 16));
        planner.open();
        planner.verifyPlannerShown(true);
        planner.verifyToggleText("Back to map");
        planner.verifyToggleInMapCorner();
        game.hoverTile(Location.of(24, 16));
        planner.hoverToggle();
        planner.verifyToggleHint(
                "Returns to the normal map. Viewing routes gives no orders and changes nothing in the game.");
        planner.verifyNewRouteButton("New trade route");
        planner.verifyEmpty(
                "You have no trade routes yet. Use New trade route in the bar above to create one.");
        planner.captureScreen("trade-route-planner-empty.png");

        // New trade route opens the shared editor without a colony screen;
        // the player chooses the start. Canceling stores nothing.
        planner.newRoute();
        route.verifyTitle("New trade route");
        route.verifyStartColony("New Amsterdam", "New Amsterdam", "Delft");
        route.enterName("Unused Road");
        route.chooseStop(0, DELFT);
        route.cancel();
        route.verifyDialogClosed();
        route.verifyStoredRoutes(0);
        planner.verifyPlannerShown(true);
        planner.verifyPlannedRoutes();

        // A created route is drawn; its details appear after a map selection.
        planner.newRoute();
        route.verifyNoStopsChosen();
        route.enterName("Wagon Road");
        route.chooseStop(0, DELFT);
        route.create();
        route.verifyDialogClosed();
        route.verifyStoredRoute("Wagon Road", TradeRouteKind.LAND,
                "New Amsterdam", "Delft");
        planner.verifyMessage("Route Wagon Road was created.");
        planner.verifyPlannedRoutes("Wagon Road");
        planner.chooseRoute("Wagon Road");
        planner.verifySelectedRoute("Wagon Road");
        planner.verifyKind("Land route");
        planner.verifyCarriers("No carrier assigned");
        planner.verifyPreviewNote(
                "No carrier yet: the grey lines show where a wagon (solid) or a ship (dashed) could travel. The route kind does not change: Land route.");
        planner.verifyStops(
                "1. New Amsterdam — unload: nothing; load: nothing\n"
                        + "2. Delft — unload: nothing; load: nothing");
        planner.verifyLegsContain("New Amsterdam → Delft: by land");
        planner.verifyRouteDrawnOver("Wagon Road", Location.of(24, 16));
        planner.verifyRouteDrawnOver("Wagon Road", Location.of(28, 16));

        // The original town has the same reorder controls as every stop.
        final org.akropia.page.TradeRouteCargoDialog cargo = new org.akropia.page.TradeRouteCargoDialog(
                getContext());
        planner.editSelected();
        cargo.verifyStopChoices("1. New Amsterdam", "2. Delft");
        cargo.moveStationDown(0);
        cargo.verifyStoredStops("Wagon Road", "Delft", "New Amsterdam");
        cargo.moveStationUp(1);
        cargo.verifyStoredStops("Wagon Road", "New Amsterdam", "Delft");
        cargo.close();

        // Hovering the stroke names it; a map click does not open a colony.
        planner.hoverRoute("Wagon Road");
        planner.verifyStatusBar(
                "Wagon Road: Land route, stops: 2, No carrier assigned.");
        planner.captureScreen("trade-route-planner-route.png");
        game.clickTile(Location.of(28, 16));
        planner.verifyPlannerShown(true);
        planner.verifySelectedRoute("Wagon Road");

        // The corner switch returns to the normal map and right panel.
        planner.close();
        planner.verifyPlannerShown(false);
        toolbar.verifyMapHeading("Mappa mundi", false);
        planner.verifyToggleText("Trade routes");
        planner.verifyNewRouteButton(null);

        // Save and Continue keep the route; the game reopens on the normal
        // map, where a click selects the route.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        planner.verifyPlannerShown(false);
        toolbar.verifyMapHeading("Mappa mundi", false);
        planner.open();
        planner.verifyPlannedRoutes("Wagon Road");
        planner.verifyNoSelection(
                "Select a trade route on the map to see its details.");
        planner.verifyDetailsOnlyPanel();
        planner.chooseRoute("Wagon Road");
        planner.verifySelectedRoute("Wagon Road");
        planner.verifyPathStatus("Paths: all stops are reachable.");
        route.verifyStoredRoute("Wagon Road", TradeRouteKind.LAND,
                "New Amsterdam", "Delft");

        // Escape leaves the planner as well.
        planner.pressEscape();
        planner.verifyPlannerShown(false);
        toolbar.verifyMapHeading("Mappa mundi", false);
    }

    @Test
    @Tag("local")
    void TC_06_czech_planner_stays_readable_in_a_small_window()
            throws Exception {
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final TradeRoutePlanningPage planner = new TradeRoutePlanningPage(
                getContext());
        final TradeRouteDialog route = new TradeRouteDialog(getContext());

        final GameToolbarPage toolbar = new GameToolbarPage(getContext());

        // The advice destination also explains the newly available planner.
        final var help = ColonizopediaPage.of(getContext());
        help.openWithHKey();
        help.typeSearch("obchodní trasy");
        help.verifySelectedTopic("Obchod, daně a bojkot", "zastávky");
        help.closeWithEscape();

        // Czech texts on the switch, the bar button and the empty list.
        planner.verifyToggleText("Obchodní trasy");
        planner.open();
        toolbar.hover("mapHeading");
        toolbar.verifyMapHeading("Mappa mercatoria", false);
        toolbar.verifyExplanation(
                "Mappa mercatoria je latinsky „obchodní mapa“. Tato mapa zobrazuje vaše obchodní trasy.",
                null);
        toolbar.leaveMapHeading();
        planner.verifyToggleText("Zpět na mapu");
        planner.verifyNewRouteButton("Nová obchodní trasa");
        planner.verifyEmpty(
                "Zatím nemáte žádné obchodní trasy. Založte je tlačítkem Nová obchodní trasa v liště nahoře.");

        // A route started from Delft in the Czech editor.
        planner.newRoute();
        route.verifyTitle("Nová obchodní trasa");
        route.chooseStartColony("Delft");
        route.verifyStartColony("Delft", "New Amsterdam", "Delft");
        route.enterName("Povozová cesta");
        route.chooseStop(0, NEW_AMSTERDAM);
        route.create();
        route.verifyStoredRoute("Povozová cesta", TradeRouteKind.LAND, "Delft",
                "New Amsterdam");
        planner.chooseRoute("Povozová cesta");
        planner.verifySelectedRoute("Povozová cesta");
        planner.verifyKind("Pozemní trasa");
        planner.verifyCarriers("Bez přiřazeného dopravce");
        planner.verifyStops("1. Delft — vyložit: nic; naložit: nic\n"
                + "2. New Amsterdam — vyložit: nic; naložit: nic");
        planner.verifyLegsContain("Delft → New Amsterdam: po souši");
        planner.captureScreen("trade-route-planner-czech.png");

        // In a small window the detail panel stays within the window.
        planner.resizeWindow(1024, 640);
        planner.verifyPanelFitsWindow();
        toolbar.verifyMapHeading("Mappa mercatoria", false);
        planner.captureScreen("trade-route-planner-narrow-czech.png");
        planner.close();
        planner.verifyPlannerShown(false);
        toolbar.hover("mapHeading");
        toolbar.verifyMapHeading("Mappa mundi", false);
        toolbar.verifyExplanation(
                "Mappa mundi je latinsky „mapa světa“. Latina se tehdy běžně používala.",
                null);
    }

    @Test
    @Tag("local")
    void TC_07_a_route_may_have_more_than_four_stops() throws Exception {
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final ColonyScreen colony = game.openColonyAt(Location.of(28, 16),
                "Delft");
        final TradeRouteDialog route = new TradeRouteDialog(getContext());
        route.open();
        route.verifyOpenedFor("Delft");
        route.enterName("Long Ocean Run");
        route.chooseKind(TradeRouteKind.SEA);
        route.chooseStartColony("Delft");

        // After four chosen stops a fifth row appears with the legal next
        // stop; the former four-stop limit is gone.
        route.chooseStop(0, EUROPE);
        route.chooseStop(1, DELFT);
        route.chooseStop(2, EUROPE);
        route.chooseStop(3, DELFT);
        route.verifyStopOptions(4, "Home port");
        route.chooseStop(4, EUROPE);
        route.verifyStopOptions(5, "Delft");
        route.verifyCreateEnabled(true);
        route.create();
        route.verifyDialogClosed();
        route.verifyStoredRoute("Long Ocean Run", TradeRouteKind.SEA, "Delft",
                "Home port", "Delft", "Home port", "Delft", "Home port");
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_08_map_mode_switch_follows_content_edge_after_resizing()
            throws Exception {
        WelcomePage.of(getContext()).loadGame();
        final TradeRoutePlanningPage planner = new TradeRoutePlanningPage(
                getContext());
        // Both map modes keep their switch aligned with the centered header and
        // footer.
        planner.resizeWindow(1800, 1000);
        planner.verifyToggleSharesContentEdge(true);
        planner.open();
        planner.verifyPlannerShown(true);
        planner.verifyToggleSharesContentEdge(true);
        planner.captureScreen("planner-wide-content-edge.png");
        // Resize while the planner is active, then return to the normal map.
        planner.resizeWindow(1024, 700);
        planner.verifyToggleSharesContentEdge(false);
        planner.close();
        planner.verifyToggleSharesContentEdge(false);
        planner.resizeWindow(1800, 1000);
        planner.verifyToggleSharesContentEdge(true);
        planner.captureScreen("map-wide-content-edge.png");
    }

    @Test
    @Tag("local")
    void TC_09_transport_change_clears_all_stations_but_keeps_the_name()
            throws Exception {
        WelcomePage.of(getContext()).loadGame();
        final TradeRoutePlanningPage planner = new TradeRoutePlanningPage(
                getContext());
        final TradeRouteDialog route = new TradeRouteDialog(getContext());
        // Transport comes first, then name, then the single ordered station
        // list.
        planner.open();
        planner.newRoute();
        route.verifyFormOrder();
        route.enterName("Home lane");
        route.chooseStop(0, DELFT);
        route.chooseKind(TradeRouteKind.SEA);
        route.verifyDraftCleared("Home lane");
        route.verifyStartColony(null, "Delft");
        route.chooseStartColony("Delft");
        route.chooseStop(0, EUROPE);
        route.verifyCreateEnabled(true);
        // Re-selecting the same transport preserves the draft.
        route.chooseKind(TradeRouteKind.SEA);
        route.verifyStartColony("Delft", "Delft");
        route.verifyStopChosen(0, EUROPE);
        // Switching back also clears the first colony and Home port.
        route.chooseKind(TradeRouteKind.LAND);
        route.verifyDraftCleared("Home lane");
        route.verifyStartColony(null, "New Amsterdam", "Delft");
        route.chooseKind(TradeRouteKind.SEA);
        route.chooseStartColony("Delft");
        route.chooseStop(0, EUROPE);
        route.captureDialog("tradeRouteDialog", "trade-route-new-sea.png");
        route.create();
        route.verifyDialogClosed();
        route.verifyStoredRoute("Home lane", TradeRouteKind.SEA, "Delft",
                "Home port");
        planner.chooseRoute("Home lane");
        planner.verifyPathStatus("Paths: all stops are reachable.");
    }

}
