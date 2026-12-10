package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.model.Location;
import org.akropia.model.ConstructionType;
import org.akropia.model.Goods;
import org.akropia.model.GoodsType;
import org.akropia.page.ColonyJobPage;
import org.akropia.page.DialogMessagePage;
import org.akropia.page.FreePlayAuditPage;
import org.akropia.page.ColonyScreen;
import org.akropia.page.EuropePortScreen;
import org.akropia.page.GamePage;
import org.akropia.page.PassengerTransferPage;
import org.akropia.page.SettingPage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import org.testfx.util.WaitForAsyncUtils;

import javafx.stage.Stage;

@ExtendWith(ApplicationExtension.class)
public class TC_29_F21_passenger_transfer_test extends AbstractAkropiaTest {
    private static final Location WATER = Location.of(25, 15);
    private static final Location SHORE = Location.of(24, 15);

    @Start
    private void start(Stage stage) throws Exception {
        initialize(stage, getClass(),
                new File("src/test/scenarios/F21-passenger-transfer.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_select_passengers_cancel_and_continue() throws Exception {
        // Open the landing choice; both passengers start checked.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.verifyChoiceCount(2);
        passengers.verifyChoice(4, true);
        passengers.verifyChoice(5, true);
        passengers.verifyConfirmEnabled(true);
        passengers.verifyDialogText("Select passengers to disembark",
                "Disembark selected", "Cancel");
        passengers.captureDialog("passenger-confirm",
                "passenger-selection.png");

        // Clearing every check disables confirmation; checking one enables it.
        passengers.choose(4);
        passengers.verifyChoice(4, false);
        passengers.verifyConfirmEnabled(true);
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.choose(5);
        passengers.verifyChoice(5, false);
        passengers.verifyConfirmEnabled(false);
        // Cancel lands nobody even after a passenger was checked.
        passengers.choose(5);
        passengers.verifyConfirmEnabled(true);
        passengers.cancel();
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(WATER, 6);

        // Escape also cancels a changed choice, and reopening resets selection.
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.choose(5);
        passengers.escape();
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.verifyChoice(4, true);
        passengers.verifyChoice(5, true);
        passengers.choose(4);
        passengers.confirm();
        game.waitForNumberOfUnitsAt(SHORE, 1);
        passengers.verifyAshore(5, SHORE, 4, 0);
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyShip(WATER, 6);

        // Continue preserves the separate places; the selected rider boards
        // again.
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyAshore(5, SHORE, 4, 0);
        passengers.verifyAboard(4, 1, 1, 80);
        game.moveMouseAtLocation(SHORE);
        game.dragMouseAtLocation(WATER);
        game.waitForNumberOfUnitsAt(SHORE, 0);
        passengers.verifyAboard(5, 2, 3, 0);
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyShip(WATER, 6);

        // Land the equipped pioneer separately and retain tools after Continue.
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.choose(5);
        passengers.confirm();
        game.waitForNumberOfUnitsAt(SHORE, 1);
        passengers.verifyAshore(4, SHORE, 0, 80);
        passengers.verifyAboard(5, 2, 3, 0);
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyAshore(4, SHORE, 0, 80);
        passengers.verifyAboard(5, 2, 3, 0);

        // The sole remaining passenger lands directly without a dialog.
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        game.waitForNumberOfUnitsAt(SHORE, 2);
        passengers.verifyNoChoiceDialog();
        passengers.verifyAshore(4, SHORE, 0, 80);
        passengers.verifyAshore(5, SHORE, 2, 0);
        passengers.verifyShip(WATER, 6);
    }

    @Test
    @Tag("local")
    void TC_02_changed_shore_rejects_confirmation_without_unloading()
            throws Exception {
        // Both passengers are checked when another unit occupies the shore.
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        WaitForAsyncUtils.asyncFx(
                () -> getModel().getUnitById(1000).placeToLocation(SHORE))
                .get();
        passengers.confirm();

        // The model rejects the stale choice and the player sees the reason.
        passengers.verifyRejection();
        passengers.closeRejection();
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(WATER, 6);
    }

    @Test
    @Tag("local")
    void TC_03_zero_move_passenger_uses_owned_colony_port_and_keeps_equipment()
            throws Exception {
        // Load a coastal port with an exhausted pioneer still aboard.
        loadPortFixture(false);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        Location port = Location.of(24, 16);
        ColonyScreen colony = game.openColonyAt(port, "New Amsterdam");
        colony.selectUnitFromPort(0);
        passengers.disembarkInPort(4, 1, false);
        passengers.verifyAshore(4, port, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(port, 6);

        // Occupied goods and passenger holds reject the drop without losing
        // gear.
        passengers.dragPassengerToSlot(4, 0, false);
        passengers.verifyAshore(4, port, 0, 80);
        passengers.dragPassengerToSlot(4, 2, false);
        passengers.verifyAshore(4, port, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.embarkInPort(4, 1, false);
        passengers.verifyAboard(4, 1, 0, 80);

        // Continue preserves the local transfer and permits unloading again at
        // zero.
        game = colony.close();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyAboard(4, 1, 0, 80);
        colony = game.openColonyAt(port, "New Amsterdam");
        colony.selectUnitFromPort(0);
        passengers.disembarkInPort(4, 1, false);
        passengers.verifyAshore(4, port, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_04_zero_move_passenger_uses_european_pier_and_free_hold()
            throws Exception {
        // The same exhausted pioneer can use the pier without spending
        // movement.
        loadPortFixture(true);
        EuropePortScreen europe = WelcomePage.of(getContext()).loadGame()
                .openEuroperPort();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        europe.selectUnitFromPort(0);
        passengers.disembarkInPort(4, 1, true);
        passengers.verifyOnPier(4, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);

        // An occupied hold rejects boarding; an empty hold retains the same
        // person.
        passengers.dragPassengerToSlot(4, 2, true);
        passengers.verifyOnPier(4, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.embarkInPort(4, 1, true);
        passengers.verifyAboard(4, 1, 0, 80);
        GamePage game = europe.close();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyAboard(4, 1, 0, 80);
        europe = game.openEuroperPort();
        europe.selectUnitFromPort(0);
        passengers.disembarkInPort(4, 1, true);
        passengers.verifyOnPier(4, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        europe.close();
    }

    @Test
    @Tag("local")
    void TC_05_foreign_ship_does_not_offer_passenger_boarding()
            throws Exception {
        // Prepare an owned pioneer on shore next to a foreign empty ship.
        com.google.gson.JsonObject saved = readFixture();
        for (com.google.gson.JsonElement entry : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            com.google.gson.JsonObject unit = entry.getAsJsonObject();
            int id = unit.get("id").getAsInt();
            if (id == 3) {
                unit.remove("placeMap");
                com.google.gson.JsonObject port = new com.google.gson.JsonObject();
                port.addProperty("isOnPier", false);
                unit.add("placeEuropePort", port);
                unit.getAsJsonObject("cargo").getAsJsonArray("slots").set(1,
                        new com.google.gson.JsonObject());
            } else if (id == 4) {
                unit.remove("placeCargoSlot");
                com.google.gson.JsonObject place = new com.google.gson.JsonObject();
                com.google.gson.JsonObject location = new com.google.gson.JsonObject();
                location.addProperty("x", SHORE.getX());
                location.addProperty("y", SHORE.getY());
                place.add("location", location);
                place.addProperty("orientation", "east");
                unit.add("placeMap", place);
            } else if (id == 1000) {
                unit.addProperty("type", "GALLEON");
                org.akropia.test.UnitNameFixture.assign(unit);
                unit.remove("workUpdates");
                unit.remove("missionary");
                unit.remove("workSkill");
                unit.addProperty("holdingWeapons", false);
                unit.getAsJsonObject("placeMap").getAsJsonObject("location")
                        .addProperty("x", WATER.getX());
                unit.getAsJsonObject("placeMap").getAsJsonObject("location")
                        .addProperty("y", WATER.getY());
                com.google.gson.JsonArray slots = new com.google.gson.JsonArray();
                for (int n = 0; n < 5; n++)
                    slots.add(new com.google.gson.JsonObject());
                unit.getAsJsonObject("cargo").add("slots", slots);
            }
        }
        useFixture(saved);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        passengers.verifyAshore(4, SHORE, 1, 80);
        passengers.verifyForeignShip(1000, "Dutch's King", WATER);

        // Attempt the normal boarding gesture; it must not move either unit.
        game.moveMouseAtLocation(SHORE);
        game.dragMouseAtLocation(WATER);
        passengers.verifyMovementRejected();
        passengers.closeRejection();
        passengers.verifyAshore(4, SHORE, 1, 80);
        passengers.verifyForeignShip(1000, "Dutch's King", WATER);
        passengers.verifyAboard(5, 2, 5, 0);
    }

    @Test
    @Tag("local")
    void TC_06_full_ship_rejects_boarding_without_changing_any_hold()
            throws Exception {
        // Put the equipped pioneer on shore and fill every hold of the own
        // ship.
        com.google.gson.JsonObject saved = readFixture();
        for (com.google.gson.JsonElement entry : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            com.google.gson.JsonObject unit = entry.getAsJsonObject();
            if (unit.get("id").getAsInt() == 4) {
                unit.remove("placeCargoSlot");
                com.google.gson.JsonObject place = new com.google.gson.JsonObject();
                com.google.gson.JsonObject location = new com.google.gson.JsonObject();
                location.addProperty("x", SHORE.getX());
                location.addProperty("y", SHORE.getY());
                place.add("location", location);
                place.addProperty("orientation", "east");
                unit.add("placeMap", place);
            } else if (unit.get("id").getAsInt() == 3) {
                com.google.gson.JsonArray slots = unit.getAsJsonObject("cargo")
                        .getAsJsonArray("slots");
                slots.add(new com.google.gson.JsonObject());
                for (int index : new int[] { 1, 3, 4, 5 }) {
                    com.google.gson.JsonObject goods = new com.google.gson.JsonObject();
                    goods.addProperty("goodsType", "TOOLS");
                    goods.addProperty("amount", 100);
                    slots.set(index, goods);
                }
            }
        }
        useFixture(saved);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        passengers.verifyFullShip(3);
        game.moveMouseAtLocation(SHORE);
        game.dragMouseAtLocation(WATER);
        passengers.verifyMovementRejected();
        passengers.closeRejection();
        passengers.verifyAshore(4, SHORE, 1, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(WATER, 6);
        passengers.verifyFullShip(3);
        passengers.verifyCargoGoods(3, 1, org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 100));
        passengers.verifyCargoGoods(3, 3, org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 100));
        passengers.verifyCargoGoods(3, 4, org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 100));
        passengers.verifyCargoGoods(3, 5, org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 100));
    }

    @Test
    @Tag("local")
    void TC_07_keyboard_lands_first_and_third_of_three_passengers()
            throws Exception {
        // A third colonist rides in hold four; all three may land.
        loadThirdPassengerFixture();
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.verifyChoiceCount(3);
        passengers.verifyChoice(4, true);
        passengers.verifyChoice(5, true);
        passengers.verifyChoice(6, true);
        passengers.verifyConfirmEnabled(true);

        // Uncheck the second with Tab and Space, then confirm.
        passengers.chooseWithKeyboard(5);
        passengers.verifyChoice(4, true);
        passengers.verifyChoice(5, false);
        passengers.verifyChoice(6, true);
        passengers.verifyConfirmEnabled(true);
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyAboard(6, 3, 1, 0);
        passengers.confirmWithKeyboard();

        // Only the checked passengers land; the second stays aboard.
        game.waitForNumberOfUnitsAt(SHORE, 2);
        passengers.verifyAshore(4, SHORE, 0, 80);
        passengers.verifyAshore(6, SHORE, 0, 0);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(WATER, 6);

        // Continue preserves both completed landings.
        game.exitToMenu();
        new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyAshore(4, SHORE, 0, 80);
        passengers.verifyAshore(6, SHORE, 0, 0);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(WATER, 6);
    }

    @Test
    @Tag("local")
    void TC_08_czech_dialog_lands_all_selected_passengers() throws Exception {
        // Use the player's Czech language preference before loading.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        GamePage game = settings.goBack().loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());

        // The plural Czech heading and action describe the choice.
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.verifyDialogText("Vyberte pasažéry k vylodění",
                "Vylodit vybrané", "Zrušit");
        passengers.verifyChoice(4, true);
        passengers.verifyChoice(5, true);
        passengers.verifyConfirmEnabled(true);
        passengers.captureDialog("passenger-confirm",
                "passenger-selection-cs.png");

        // Confirming the default selection lands both and keeps the goods hold.
        passengers.confirm();
        game.waitForNumberOfUnitsAt(SHORE, 2);
        passengers.verifyAshore(4, SHORE, 0, 80);
        passengers.verifyAshore(5, SHORE, 4, 0);
        passengers.verifyCargoSlotEmpty(3, 1);
        passengers.verifyCargoSlotEmpty(3, 2);
        passengers.verifyCargoGoods(3, 0,
                org.akropia.model.Goods.of(org.akropia.model.GoodsType.ORE, 7));
        passengers.verifyShip(WATER, 6);
    }

    @Test
    @Tag("local")
    void TC_09_sole_eligible_passenger_lands_directly_and_none_is_rejected()
            throws Exception {
        // The exhausted pioneer cannot land; only the rider is eligible.
        loadExhaustedPioneerFixture();
        GamePage game = WelcomePage.of(getContext()).loadGame();
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);

        // The rider lands without a dialog; the pioneer stays aboard.
        game.waitForNumberOfUnitsAt(SHORE, 1);
        passengers.verifyNoChoiceDialog();
        passengers.verifyAshore(5, SHORE, 4, 0);
        passengers.verifyAboard(4, 1, 0, 80);
        passengers.verifyShip(WATER, 6);

        // With nobody eligible the ordinary rejection appears instead.
        game.moveMouseAtLocation(WATER);
        game.dragMouseAtLocation(SHORE);
        passengers.verifyMovementRejected();
        passengers.closeRejection();
        passengers.verifyNoChoiceDialog();
        passengers.verifyAboard(4, 1, 0, 80);
        passengers.verifyAshore(5, SHORE, 4, 0);
        passengers.verifyShip(WATER, 6);
    }

    private void loadThirdPassengerFixture() throws Exception {
        com.google.gson.JsonObject saved = readFixture();
        com.google.gson.JsonArray units = saved.getAsJsonObject("model")
                .getAsJsonArray("units");
        com.google.gson.JsonObject third = null;
        for (com.google.gson.JsonElement entry : units) {
            com.google.gson.JsonObject unit = entry.getAsJsonObject();
            if (unit.get("id").getAsInt() == 3) {
                com.google.gson.JsonObject slot = new com.google.gson.JsonObject();
                slot.addProperty("unitId", 6);
                unit.getAsJsonObject("cargo").getAsJsonArray("slots").set(3,
                        slot);
            } else if (unit.get("id").getAsInt() == 4) {
                // An unequipped copy of the one-move colonist.
                third = unit.deepCopy();
                third.addProperty("id", 6);
                org.akropia.test.UnitNameFixture.assign(third);
                third.addProperty("tools", 0);
            }
        }
        units.add(third);
        useFixture(saved);
    }

    private void loadExhaustedPioneerFixture() throws Exception {
        com.google.gson.JsonObject saved = readFixture();
        for (com.google.gson.JsonElement entry : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            com.google.gson.JsonObject unit = entry.getAsJsonObject();
            if (unit.get("id").getAsInt() == 4) {
                unit.addProperty("movementThirds", 0);
            }
        }
        useFixture(saved);
    }

    private com.google.gson.JsonObject readFixture() throws Exception {
        return new com.google.gson.Gson().fromJson(
                java.nio.file.Files.readString(java.nio.file.Path.of(
                        "src/test/scenarios/F21-passenger-transfer.akropia")),
                com.google.gson.JsonObject.class);
    }

    @Test
    @Tag("local")
    void TC_10_passenger_moves_directly_from_port_to_field() throws Exception {
        // A pioneer aboard a ship in this colony has one movement point.
        loadColonyWorkFixture(3);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        colony.selectShipInPort(3);

        // Drop directly onto the empty northern field and return equipment
        // once.
        colony.dragPassengerToField(1, org.akropia.model.Direction.north);
        passengers.verifyWorkingPassenger(4, SHORE, 0, 80);
        passengers.verifyCargoSlotEmpty(3, 1);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(Location.of(24, 16), 6);
        colony.verifyWarehouseGoods(org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 80));

        // Continue retains the job and the freed hold without returning gear
        // twice.
        game = colony.close();
        game.exitToMenu();
        game = new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyWorkingPassenger(4, SHORE, 0, 80);
        passengers.verifyCargoSlotEmpty(3, 1);
    }

    @Test
    @Tag("local")
    void TC_11_exhausted_passenger_stays_aboard_after_field_drop()
            throws Exception {
        // An exhausted pioneer may unload in port, but cannot move to its
        // fields.
        loadColonyWorkFixture(0);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        colony.selectShipInPort(3);
        colony.dragPassengerToField(1, org.akropia.model.Direction.north);

        // Rejection explains the failed action and preserves passenger and
        // cargo.
        colony.verifyRejectedWorkerDrop("Cannot move worker here");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        passengers.verifyAboard(4, 1, 0, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(Location.of(24, 16), 6);
        colony.verifyWarehouseGoods(org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 0));
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_12_occupied_field_keeps_passenger_aboard() throws Exception {
        // The northwestern field already has a worker; this passenger can move.
        loadColonyWorkFixture(3);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        colony.selectShipInPort(3);
        colony.dragPassengerToField(1, org.akropia.model.Direction.northWest);

        // No unloading, equipment return or movement occurs on an occupied
        // drop.
        colony.verifyRejectedWorkerDrop("This workplace is occupied");
        org.akropia.page.DialogMessagePage.of(getContext()).close();
        passengers.verifyAboard(4, 1, 1, 80);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(Location.of(24, 16), 6);
        colony.verifyWarehouseGoods(org.akropia.model.Goods
                .of(org.akropia.model.GoodsType.TOOLS, 0));
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_13_passenger_takes_third_carpenter_job_without_movement_and_survives_continue()
            throws Exception {
        // Two carpenters leave one free job; the exhausted passenger still has
        // tools.
        final com.google.gson.JsonObject saved = colonyWorkFixture(0);
        final com.google.gson.JsonObject town = saved.getAsJsonObject("model")
                .getAsJsonArray("colonies").get(0).getAsJsonObject();
        town.getAsJsonObject("colonyWarehouse").addProperty("LUMBER", 60);
        for (com.google.gson.JsonElement item : town
                .getAsJsonArray("colonyFields")) {
            item.getAsJsonObject().remove("workerId");
            item.getAsJsonObject().remove("producedGoodsType");
        }
        for (com.google.gson.JsonElement item : town
                .getAsJsonArray("constructions")) {
            final com.google.gson.JsonObject building = item.getAsJsonObject();
            if (building.get("type").getAsString().equals("CARPENTERS_STAND")) {
                building.getAsJsonArray("slots").get(0).getAsJsonObject()
                        .addProperty("workerId", 0);
                building.getAsJsonArray("slots").get(1).getAsJsonObject()
                        .addProperty("workerId", 1);
            }
        }
        for (com.google.gson.JsonElement item : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            final com.google.gson.JsonObject unit = item.getAsJsonObject();
            if (unit.get("id").getAsInt() == 0
                    || unit.get("id").getAsInt() == 1) {
                unit.remove("placeColonyField");
                unit.add("placeConstructionSlot",
                        new com.google.gson.JsonObject());
            }
        }
        useFixture(saved);
        GamePage game = WelcomePage.of(getContext()).loadGame();
        final ColonyScreen colony = game.openColonyAt(Location.of(24, 16),
                "New Amsterdam");
        final PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        colony.selectShipInPort(3);

        // Drop from the hold onto the carpenter building, without a separate
        // landing.
        colony.dragPassengerToBuilding(1, "id_carpenter");
        passengers.verifyIndoorPassenger(4, ConstructionType.CARPENTERS_STAND,
                2, 0, 80);
        passengers.verifyCargoSlotEmpty(3, 1);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(Location.of(24, 16), 6);
        colony.verifyWarehouseGoods(Goods.of(GoodsType.LUMBER, 60));
        colony.verifyThatProductionIs(GoodsType.HAMMERS, 9);

        // The now full building explains refusal and leaves the other passenger
        // aboard.
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();
        colony.dragPassengerToBuilding(2, "id_carpenter");
        colony.verifyRejectedWorkerDrop("This workplace is occupied");
        DialogMessagePage.of(getContext()).close();
        jobs.verifyWorldUnchanged();
        passengers.verifyAboard(5, 2, 5, 0);

        // Continue preserves the third worker and returns the equipment only
        // once.
        game = colony.close();
        game.exitToMenu();
        new FreePlayAuditPage(getContext()).continueGame();
        passengers.verifyIndoorPassenger(4, ConstructionType.CARPENTERS_STAND,
                2, 0, 80);
        passengers.verifyCargoSlotEmpty(3, 1);
    }

    @Test
    @Tag("local")
    void TC_14_full_equipment_storage_explains_rejection_and_preserves_everything()
            throws Exception {
        final com.google.gson.JsonObject saved = colonyWorkFixture(3);
        saved.getAsJsonObject("model").getAsJsonArray("colonies").get(0)
                .getAsJsonObject().getAsJsonObject("colonyWarehouse")
                .addProperty("TOOLS", 100);
        useFixture(saved);
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.selectShipInPort(3);
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();

        // Returning the passenger's tools would overflow the warehouse.
        colony.dragPassengerToBuilding(1, "id_carpenter");
        colony.verifyRejectedWorkerDrop(
                "equipment will not fit in the warehouse");
        DialogMessagePage.of(getContext()).close();
        jobs.verifyWorldUnchanged();
        new PassengerTransferPage(getContext()).verifyAboard(4, 1, 1, 80);
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_15_convert_passenger_gets_a_manufacturing_reason_and_can_join_chapel()
            throws Exception {
        final com.google.gson.JsonObject saved = colonyWorkFixture(3);
        for (com.google.gson.JsonElement item : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            final com.google.gson.JsonObject unit = item.getAsJsonObject();
            if (unit.get("id").getAsInt() == 4) {
                unit.addProperty("nativeConvert", true);
                unit.addProperty("nativeConvertNation", "ARAWAK");
                unit.addProperty("nativeConvertUnassignedUpdates", 0);
            }
        }
        useFixture(saved);
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.selectShipInPort(3);
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();

        // A convert cannot manufacture, but the rejected gesture returns no
        // equipment.
        colony.dragPassengerToBuilding(1, "id_carpenter");
        colony.verifyRejectedWorkerDrop(
                "A native convert cannot work in manufacturing");
        DialogMessagePage.of(getContext()).close();
        jobs.verifyWorldUnchanged();

        // The same passenger can take a permitted job directly from the hold.
        colony.dragPassengerToBuilding(1, "id_church");
        new PassengerTransferPage(getContext()).verifyIndoorPassenger(4,
                ConstructionType.CHAPEL, 0, 3, 80);
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_16_unqualified_passenger_gets_a_school_reason_without_leaving_ship()
            throws Exception {
        final com.google.gson.JsonObject saved = colonyWorkFixture(3);
        saved.getAsJsonObject("model").getAsJsonArray("colonies").get(0)
                .getAsJsonObject().getAsJsonArray("constructions")
                .add(com.google.gson.JsonParser.parseString(
                        "{\"type\":\"SCHOOLHOUSE\",\"slots\":[{},{},{}]}"));
        useFixture(saved);
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.selectShipInPort(3);
        final ColonyJobPage jobs = new ColonyJobPage(getContext());
        jobs.rememberWorld();

        // An ordinary colonist has no eligible teaching skill.
        colony.dragPassengerToBuilding(1, "id_school");
        colony.verifyRejectedWorkerDrop(
                "This worker cannot teach at this school");
        DialogMessagePage.of(getContext()).close();
        jobs.verifyWorldUnchanged();
        colony.close();
    }

    @Test
    @Tag("local")
    void TC_17_qualified_passenger_can_teach_directly_from_the_hold()
            throws Exception {
        final com.google.gson.JsonObject saved = colonyWorkFixture(0);
        saved.getAsJsonObject("model").getAsJsonArray("colonies").get(0)
                .getAsJsonObject().getAsJsonArray("constructions")
                .add(com.google.gson.JsonParser.parseString(
                        "{\"type\":\"SCHOOLHOUSE\",\"slots\":[{},{},{}]}"));
        for (com.google.gson.JsonElement item : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            final com.google.gson.JsonObject unit = item.getAsJsonObject();
            if (unit.get("id").getAsInt() == 4) {
                unit.addProperty("type", "EXPERT_FARMER");
            }
        }
        useFixture(saved);
        final ColonyScreen colony = WelcomePage.of(getContext()).loadGame()
                .openColonyAt(Location.of(24, 16), "New Amsterdam");
        colony.selectShipInPort(3);

        // The farmer's skill qualifies while still aboard; no landing or
        // movement is needed.
        colony.dragPassengerToBuilding(1, "id_school");
        final PassengerTransferPage passengers = new PassengerTransferPage(
                getContext());
        passengers.verifyIndoorPassenger(4, ConstructionType.SCHOOLHOUSE, 0, 0,
                80);
        passengers.verifyCargoSlotEmpty(3, 1);
        passengers.verifyAboard(5, 2, 5, 0);
        passengers.verifyShip(Location.of(24, 16), 6);
        colony.close();
    }

    private void loadColonyWorkFixture(final int movementThirds)
            throws Exception {
        useFixture(colonyWorkFixture(movementThirds));
    }

    private com.google.gson.JsonObject colonyWorkFixture(
            final int movementThirds) throws Exception {
        final com.google.gson.JsonObject saved = readFixture();
        for (com.google.gson.JsonElement entry : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            final com.google.gson.JsonObject unit = entry.getAsJsonObject();
            if (unit.get("id").getAsInt() == 4) {
                unit.addProperty("movementThirds", movementThirds);
            }
            if (unit.get("id").getAsInt() == 3) {
                final com.google.gson.JsonObject location = unit
                        .getAsJsonObject("placeMap")
                        .getAsJsonObject("location");
                location.addProperty("x", 24);
                location.addProperty("y", 16);
            }
        }
        return saved;
    }

    private void loadPortFixture(boolean europe) throws Exception {
        com.google.gson.JsonObject saved = readFixture();
        for (com.google.gson.JsonElement entry : saved.getAsJsonObject("model")
                .getAsJsonArray("units")) {
            com.google.gson.JsonObject unit = entry.getAsJsonObject();
            if (unit.get("id").getAsInt() == 4) {
                unit.addProperty("movementThirds", 0);
            }
            if (unit.get("id").getAsInt() == 3) {
                if (europe) {
                    unit.remove("placeMap");
                    com.google.gson.JsonObject port = new com.google.gson.JsonObject();
                    port.addProperty("isOnPier", false);
                    unit.add("placeEuropePort", port);
                } else {
                    com.google.gson.JsonObject location = unit
                            .getAsJsonObject("placeMap")
                            .getAsJsonObject("location");
                    location.addProperty("x", 24);
                    location.addProperty("y", 16);
                }
            }
        }
        useFixture(saved);
    }

    private void useFixture(com.google.gson.JsonObject saved) throws Exception {
        File fixture = new File(System.getProperty("user.home"),
                "passenger-port.akropia");
        java.nio.file.Files.writeString(fixture.toPath(), saved.toString());
        org.mockito.Mockito
                .when(getContext()
                        .getClassFromGuice(
                                org.akropia.gui.FileSelectingService.class)
                        .loadFile(org.mockito.ArgumentMatchers.any(File.class)))
                .thenReturn(fixture);
    }

}
