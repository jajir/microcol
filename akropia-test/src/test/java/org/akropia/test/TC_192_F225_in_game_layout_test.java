package org.akropia.test;

import java.io.File;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.page.ColonyScreen;
import org.akropia.page.GamePage;
import org.akropia.page.GameBarWidthPage;
import org.akropia.page.HostedPanelPage;
import org.akropia.page.InGameLayoutPage;
import org.akropia.page.MainScreenLayoutPage;
import org.akropia.page.SavedGamesPage;
import org.akropia.page.SettingPage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

/** R-0307, UC-114/115/119: navigation has fixed controls and live status. */
@ExtendWith(ApplicationExtension.class)
public class TC_192_F225_in_game_layout_test extends AbstractAkropiaTest {
    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, this.getClass(),
                new File("src/test/scenarios/F221-game-toolbar.akropia"));
    }

    @Test
    @Tag("local")
    void TC_01_reports_colony_and_europe_keep_the_frame() throws Exception {
        // Open the agreed position and retain the same turn and balance.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        window.resize(1000, 925);
        // Goals and every statistics tab share the frame.
        page.open("goals");
        new HostedPanelPage(getContext()).verifyPanelFocusBackground();
        page.verifyFreePlayGoals(
                "Complete any enabled objective to win. Opponents share these objectives. No time limit.",
                "Independence");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.saveEvidence("r0307-goals.png");
        page.open("closeButtonId");
        page.open("statistics");
        new HostedPanelPage(getContext()).verifyPanelFocusBackground();
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("coloniesTab");
        page.verifySelectedTab("coloniesTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.saveEvidence("r0307-statistics.png");
        page.open("relationsTab");
        page.verifySelectedTab("relationsTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("tradeTab");
        page.verifySelectedTab("tradeTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("baseScoreTab");
        page.verifySelectedTab("baseScoreTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("hallOfFameTab");
        page.verifySelectedTab("hallOfFameTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("laborTab");
        page.verifySelectedTab("laborTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("religionTab");
        page.verifySelectedTab("religionTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("fleetTab");
        page.verifySelectedTab("fleetTab");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.open("closeButtonId");
        // Colony and port retain their actions above the illustrated content.
        game.openColonyWithKeyboard(0, "New Amsterdam");
        page.saveEvidence("r0307-colony-before-frame-check.png");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.verifyColonyNameVisible("New Amsterdam");
        page.saveEvidence("r0307-colony.png");
        // Escape also works when focus is in the shared toolbar.
        new org.akropia.page.PaperButtonsPage(getContext())
                .focus("closeButtonId");
        page.closeColonyWithEscape();
        page.verifyMapReturned();
        game.openEuroperPort();
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.saveEvidence("r0307-europe.png");
        page.open("closeButtonId");
        // A smaller window scrolls only the report body.
        game.openTurnReport();
        window.resize(900, 700);
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.scrollToBottom();
        page.verifyFrame(484, 1);
        page.verifyBackToGame("closeButtonId", "Back to game");
        page.saveEvidence("r0307-turn-report-small.png");
        page.closeWithEscape();
        page.verifyMapReturned();
        // Help and in-game Settings share the same visible return label.
        page.open("help");
        new HostedPanelPage(getContext()).verifyPanelFocusBackground();
        page.verifyBackToGame("buttonOk", "Back to game");
        page.open("buttonOk");
        page.verifyMapReturned();
        final SavedGamesPage saves = new SavedGamesPage(getContext());
        saves.openMenu();
        saves.chooseMenu("menuSettings");
        page.verifyBackToGame("buttonBack", "Back to game");
        page.open("buttonBack");
        page.verifyMapReturned();
        game.verifyGameInFront();
        page.verifyTurnUnchanged(41, 484);
    }

    @Test
    @Tag("local")
    void TC_03_atlas_charts_mouse_keyboard_resize_and_return()
            throws Exception {
        // The atlas starts with the real recorded treasury, not a mock value.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        window.resize(1280, 850);
        page.open("statistics");
        page.verifyAtlasLayout("Gold");
        page.verifyAtlasHistory(198, 484, 3,
                "Last recorded value: 484 · Year 3");
        page.verifyFrame(484, 1);
        page.saveEvidence("r0323-atlas-gold-en.png");

        // Repeated selection keeps its cue; arrows select the next report.
        page.open("goldTab");
        page.verifySelectedTab("goldTab");
        page.selectNextReportWithKeyboard();
        page.verifySelectedTab("militaryTab");
        page.verifyAtlasHistory(198, 27, 3, "Last recorded value: 27 · Year 3");
        page.open("wealthTab");
        page.verifyAtlasHistory(198, 1551, 3,
                "Last recorded value: 1551 · Year 3");
        page.open("scoreTab");
        page.verifyAtlasHistory(198, 2062, 3,
                "Last recorded value: 2062 · Year 3");

        // A small window keeps the last index entry and the report reachable.
        window.resize(900, 700);
        page.open("fleetTab");
        page.verifyAtlasLayout("Fleet");
        page.verifyFrame(484, 1);
        page.saveEvidence("r0323-atlas-fleet-small.png");
        page.closeWithEscape();
        page.verifyMapReturned();
        page.verifyTurnUnchanged(41, 484);
        game.verifyGameInFront();
    }

    @Test
    @Tag("local")
    void TC_04_czech_atlas_empty_and_single_record_refresh_on_reopen()
            throws Exception {
        // Czech labels and an empty saved history have an explicit explanation.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        new MainScreenLayoutPage(getContext()).resize(1000, 800);
        page.loadAtlasHistoryFixture(0);
        page.open("statistics");
        page.verifyAtlasLayout("Zlato");
        page.verifyAtlasHistory(0, 0, 0,
                "Historie je zatím prázdná. Záznamy přibudou po dokončení tahu.");
        page.saveEvidence("r0323-atlas-empty-cs.png");
        page.closeWithEscape();

        // Reopening the same selected tab reads the replacement game's record.
        page.loadAtlasHistoryFixture(1);
        page.open("statistics");
        page.verifyAtlasLayout("Zlato");
        page.verifyAtlasHistory(1, 2108, 1,
                "Poslední zaznamenaná hodnota: 2108 · Rok 1");
        page.verifyFrame(484, 1);
        page.saveEvidence("r0323-atlas-single-cs.png");
        page.open("closeButtonId");
        page.verifyMapReturned();
        page.verifyTurnUnchanged(41, 484);
    }

    @Test
    @Tag("local")
    void TC_02_czech_settings_congress_and_help_keep_the_frame()
            throws Exception {
        // Choose Czech through the existing startup settings.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        final GamePage game = settings.goBack().loadGame();
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        new MainScreenLayoutPage(getContext()).resize(1000, 925);
        // Shared return controls retain their Czech text after changing
        // language.
        page.open("goals");
        page.verifyFreePlayGoals(
                "Pro vítězství splňte kterýkoli zapnutý cíl. Stejné cíle mají soupeři. Bez časového limitu.",
                "Nezávislost");
        page.saveEvidence("goals-empty-cs.png");
        page.verifyBackToGame("closeButtonId", "Zpět do hry");
        page.open("closeButtonId");
        page.open("statistics");
        page.verifyBackToGame("closeButtonId", "Zpět do hry");
        page.open("closeButtonId");
        game.openColonyWithKeyboard(0, "New Amsterdam");
        page.verifyBackToGame("closeButtonId", "Zpět do hry");
        page.closeColonyWithEscape();
        game.openEuroperPort("Domovský přístav");
        page.verifyBackToGame("closeButtonId", "Zpět do hry");
        page.open("closeButtonId");
        game.openTurnReport();
        page.verifyBackToGame("closeButtonId", "Zpět do hry");
        page.closeWithEscape();
        page.verifyMapReturned();

        // In-game Settings returns to the same game through its header.
        final SavedGamesPage saves = new SavedGamesPage(getContext());
        saves.openMenu();
        saves.chooseMenu("menuSettings");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("buttonBack", "Zpět do hry");
        page.saveEvidence("r0307-settings-czech.png");
        page.open("buttonBack");
        // Congress and help retain their keyboard cancellation.
        final org.akropia.page.CongressPage congress = new org.akropia.page.CongressPage(
                getContext());
        congress.open();
        congress.verifyFillsGameWindow("Zpět do hry");
        congress.verifyHeading("Poznání");
        page.verifyBackToGame("congressClose", "Zpět do hry");
        page.verifyFrame(484, 1);
        page.scrollToBottom();
        page.verifyFrame(484, 1);
        page.saveEvidence("r0307-congress-czech.png");
        page.closeWithEscape();
        page.verifyMapReturned();
        page.open("help");
        org.akropia.page.ColonizopediaPage.of(getContext())
                .verifyFillsGameWindow("Colonizopedia");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("buttonOk", "Zpět do hry");
        page.saveEvidence("r0325-help-czech.png");
        page.closeWithEscape();
        page.verifyMapReturned();
        game.verifyGameInFront();
        page.verifyTurnUnchanged(41, 484);
    }

    @Test
    @Tag("local")
    void TC_05_wide_bars_keep_shared_limit_and_shrink_back() throws Exception {
        // Open the agreed position and exercise both sides of the width limit.
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        final GameBarWidthPage bars = new GameBarWidthPage(getContext());
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        bars.resizeContent(1472, 900);
        bars.verifyContents(1472, 1440);
        bars.resizeContent(1470, 900);
        bars.verifyContents(1470, 1438);
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);

        // Reports and work screens retain the same centered frame.
        page.open("goals");
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        bars.resizeContent(1000, 900);
        page.open("closeButtonId");
        page.open("statistics");
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        page.saveEvidence("r0340-wide-statistics.png");
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);
        page.closeWithEscape();
        final ColonyScreen colony = game.openColonyWithKeyboard(0,
                "New Amsterdam");
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);

        // A resize can place the name under the pointer. Measure the letters
        // separately from the underline that signals renaming.
        colony.hoverColonyName(true);
        colony.verifyColonyNameUnderline(true);
        page.saveEvidence("colony-wide-heading-hover.png");
        colony.hoverColonyName(false);
        colony.verifyColonyNameUnderline(false);
        page.verifyFrame(484, 1);
        page.saveEvidence("colony-wide-heading.png");
        bars.resizeContent(1000, 900);
        page.closeColonyWithEscape();
        game.openEuroperPort();
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        page.saveEvidence("r0340-wide-europe.png");
        // Quay actions and Back fit their own sections at both widths.
        new org.akropia.page.EuropeHarborPage(getContext()).verifyServices(0,
                false);
        page.verifyEuropeActionLabels("Recruit", "Buy units", "Back to game");
        page.saveEvidence("r0347-europe-labels-en.png");
        bars.resizeContent(1000, 900);
        page.verifyEuropeActionLabels("Recruit", "Buy units", "Back to game");
        page.saveEvidence("r0347-europe-narrow-en.png");
        bars.resizeContent(1280, 900);
        page.verifyEuropeActionLabels("Recruit", "Buy units", "Back to game");
        bars.resizeContent(1000, 900);
        page.open("closeButtonId");
        game.openTurnReport();
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);
        page.closeWithEscape();

        // Shrinking remains possible after navigating through capped toolbars.
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);
        page.verifyMapReturned();
        page.verifyTurnUnchanged(41, 484);
    }

    @Test
    @Tag("local")
    void TC_06_czech_wide_readers_and_settings_keep_navigation()
            throws Exception {
        // Longer Czech labels use the same limit and existing controls.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final GameBarWidthPage bars = new GameBarWidthPage(getContext());
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        final SavedGamesPage saves = new SavedGamesPage(getContext());
        saves.openMenu();
        saves.chooseMenu("menuSettings");
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        bars.resizeContent(1000, 900);
        page.open("buttonBack");
        new org.akropia.page.CongressPage(getContext()).open();
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);
        page.closeWithEscape();
        page.open("help");
        bars.resizeContent(2560, 900);
        bars.verifyContents(2560, 1440);
        page.verifyFrame(484, 1);
        page.saveEvidence("r0340-wide-help-czech.png");
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);
        page.verifyFrame(484, 1);
        bars.resizeContent(1000, 900);
        bars.verifyContents(1000, 968);
        page.closeWithEscape();
        page.verifyMapReturned();
        // Czech action names also survive narrowing and reopening the port.
        page.open("europe");
        bars.resizeContent(1280, 900);
        page.verifyEuropeActionLabels("Nábor", "Koupit jednotky",
                "Zpět do hry");
        page.saveEvidence("r0347-europe-labels-cs.png");
        bars.resizeContent(1000, 900);
        page.verifyEuropeActionLabels("Nábor", "Koupit jednotky",
                "Zpět do hry");
        bars.resizeContent(1280, 900);
        page.open("closeButtonId");
        page.open("europe");
        page.verifyEuropeActionLabels("Nábor", "Koupit jednotky",
                "Zpět do hry");
        page.open("closeButtonId");
        page.verifyMapReturned();
        page.verifyTurnUnchanged(41, 484);
    }

    @Test
    @Tag("local")
    void TC_07_settings_and_load_fit_both_hosts_languages_and_sizes()
            throws Exception {
        // English Settings and Load stay inside the menu sea, wide and narrow.
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        final HostedPanelPage hosted = new HostedPanelPage(getContext());
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        final SavedGamesPage saves = new SavedGamesPage(getContext());
        window.resize(1280, 850);
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        hosted.verifyMenuHosted("Settings", "buttonBack", "Back");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.rememberFonts();
        hosted.captureDialog("buttonBack", "r0377-settings-menu-wide-en.png");
        window.resize(900, 700);
        hosted.verifyMenuHosted("Settings", "buttonBack", "Back");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.verifyFontsUnchanged();
        hosted.scrollContentToEnd();
        hosted.verifyTitleAndBackVisible("buttonBack");
        hosted.captureDialog("buttonBack", "r0377-settings-menu-narrow-en.png");
        hosted.pressShortcut(KeyCode.O);
        hosted.verifyMenuHosted("Load game", "savedGamesCancel", "Back");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.captureDialog("savedGamesList", "r0377-load-menu-narrow-en.png");
        hosted.press(KeyCode.ESCAPE);
        hosted.verifyMenuHosted("Settings", "buttonBack", "Back");

        // English in-game Settings and Load share the frame in both sizes.
        final GamePage game = settings.goBack().loadGame();
        saves.openMenu();
        saves.chooseMenu("menuSettings");
        hosted.verifyInGameHosted("Settings");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("buttonBack", "Back to game");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.pressShortcut(KeyCode.O);
        hosted.verifyInGameHosted("Load game");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("savedGamesCancel", "Back to game");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        page.saveEvidence("r0377-load-game-narrow-en.png");
        window.resize(1280, 850);
        page.verifyBackToGame("savedGamesCancel", "Back to game");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        page.saveEvidence("r0377-load-game-wide-en.png");
        hosted.press(KeyCode.ESCAPE);

        // Czech in-game Settings keeps the frame, order and full labels.
        settings.setCzechLanguage();
        hosted.verifyInGameHosted("Nastavení");
        page.verifyBackToGame("buttonBack", "Zpět do hry");
        hosted.verifySettingsOrder(java.util.List.of("rbCzech", "rbEnglish",
                "settingGrid", "settingFightAdvisor", "autosaveEnabled",
                "settingTurnSummary", "settingOpenEuropeOnArrival",
                "settingVolume", "settingEffectsVolume",
                "settingAnimationSpeed", "settingMapScrollSpeed",
                "settingDeveloperMode"));
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.rememberFonts();
        page.saveEvidence("r0377-settings-game-wide-cs.png");
        window.resize(900, 700);
        page.verifyFrame(484, 1);
        page.verifyBackToGame("buttonBack", "Zpět do hry");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.verifyFontsUnchanged();
        hosted.scrollContentToEnd();
        hosted.verifyTitleAndBackVisible("buttonBack");
        page.saveEvidence("r0377-settings-game-narrow-cs.png");
        hosted.pressShortcut(KeyCode.O);
        hosted.verifyInGameHosted("Načíst hru");
        page.verifyBackToGame("savedGamesCancel", "Zpět do hry");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        page.saveEvidence("r0377-load-game-narrow-cs.png");
        hosted.press(KeyCode.ESCAPE);
        page.open("buttonBack");
        page.verifyMapReturned();
        page.verifyTurnUnchanged(41, 484);

        // Czech menu hosts use the same sea geometry after leaving the game.
        game.exitToMenu();
        window.resize(1280, 850);
        WelcomePage.of(getContext()).openSetting();
        hosted.verifyMenuHosted("Nastavení", "buttonBack", "Zpět");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.captureDialog("buttonBack", "r0377-settings-menu-wide-cs.png");
        window.resize(900, 700);
        hosted.pressShortcut(KeyCode.O);
        hosted.verifyMenuHosted("Načíst hru", "savedGamesCancel", "Zpět");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.captureDialog("savedGamesList", "r0377-load-menu-narrow-cs.png");
        hosted.click("savedGamesCancel");
        hosted.verifyMenuHosted("Nastavení", "buttonBack", "Zpět");
    }

    @Test
    @Tag("local")
    void TC_08_load_list_and_detail_fit_small_windows_in_both_languages()
            throws Exception {
        // Open the agreed position and keep one named save.
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        final HostedPanelPage hosted = new HostedPanelPage(getContext());
        final InGameLayoutPage page = new InGameLayoutPage(getContext());
        final SavedGamesPage saves = new SavedGamesPage(getContext());
        window.resize(1280, 850);
        final GamePage game = WelcomePage.of(getContext()).loadGame();
        saves.rememberGame();
        saves.openSave();
        saves.verifyFullScreenPaper("Save game");
        page.verifyFrame(484, 1);
        page.verifyBackToGame("savedGamesCancel", "Back to game");
        page.saveEvidence("r0444-save-screen.png");
        hosted.press(KeyCode.ESCAPE);
        page.verifyMapReturned();
        saves.verifyGameUnchanged();

        // Reopen Save and retain the existing save/load assertions.
        saves.openSave();
        saves.saveName("Small window harbour");
        saves.verifySavedName("Small window harbour", 1);

        // English in-game Load keeps both panels and the actions reachable.
        window.resize(900, 700);
        hosted.pressShortcut(KeyCode.O);
        hosted.verifyInGameHosted("Load game");
        saves.verifyFullScreenPaper("Load game");
        page.verifyFrame(484, 1);
        saves.select("Small window harbour");
        saves.verifyLoadLayout("Small window harbour");
        saves.verifyPreview(true);
        saves.verifySummaryLines("Year: ", "Gold: ", "People: ");
        page.verifyBackToGame("savedGamesCancel", "Back to game");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.scrollContentToEnd();
        saves.verifyLoadEnabled(true);
        page.saveEvidence("r0383-load-detail-narrow-en.png");
        hosted.press(KeyCode.ESCAPE);

        // Czech menu Load shows the same detail with full labels.
        game.exitToMenu();
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().verifyMainScreen();
        hosted.pressShortcut(KeyCode.O);
        hosted.verifyMenuHosted("Načíst hru", "savedGamesCancel", "Zpět");
        saves.select("Small window harbour");
        saves.verifyLoadLayout("Small window harbour");
        saves.verifyPreview(true);
        saves.verifySummaryLines("Rok: ", "Zlato: ", "Podpora nezávislosti: ",
                "Osoby: ", "Kolonie: ", "Lodě: ");
        hosted.verifyScrollBarFollowsOverflow();
        hosted.verifyCompleteTexts();
        hosted.captureDialog("savedGamesList",
                "r0383-load-detail-narrow-cs.png");
        hosted.press(KeyCode.ESCAPE);
        WelcomePage.of(getContext()).verifyMainScreen();
    }

}
