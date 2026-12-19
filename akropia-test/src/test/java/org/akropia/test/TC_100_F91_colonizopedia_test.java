package org.akropia.test;

import java.io.File;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.akropia.page.ColonizopediaPage;
import org.akropia.page.MainScreenLayoutPage;
import org.akropia.page.DeveloperModePage;
import org.akropia.page.FramedSettingsPage;
import org.akropia.page.FreePlayAuditPage;
import org.akropia.page.MapAdvicePage;
import org.akropia.page.SettingPage;
import org.akropia.page.WelcomePage;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.stage.Stage;

/**
 * R-0206, UC-114: the Colonizopedia opens from the map help button and from H,
 * lists every current rule topic in English and Czech, searches localized title
 * and body text, reports a search without results, scrolls long text and closes
 * with OK or Escape. Opening and closing change no turn, gold, unit or cargo.
 * Fixture purpose: F19 is the Dutch free-play reference game at turn 18 with
 * 1000 gold; the help must leave that state untouched.
 */
@ExtendWith(ApplicationExtension.class)
public class TC_100_F91_colonizopedia_test extends AbstractAkropiaTest {
    private static final File FIXTURE = new File(
            "src/test/scenarios/F19-europe-equipment.akropia");
    private static final int TURN = 18;
    private static final int GOLD = 1000;
    private static final String MOVEMENT = "Movement";
    private static final String CARGO = "Cargo and passengers";
    private static final String COLONIES = "Colonies and work";
    private static final String PRODUCTION = "Production and construction";
    private static final String TRADE = "Trade, taxes and boycotts";
    private static final String DIPLOMACY = "Diplomacy";
    private static final String COMBAT = "Combat";
    private static final String INDEPENDENCE = "Independence";
    private static final String SCORING = "Statistics and score";
    private static final String IDENTITIES = "City states and local peoples";
    private static final String[] TOPICS = { IDENTITIES, MOVEMENT, CARGO,
            COLONIES, PRODUCTION, TRADE, DIPLOMACY, COMBAT, INDEPENDENCE,
            SCORING, "Terrain", "Terrain bonuses", "Units", "Buildings",
            "Knowledge and historical references" };
    private static final String MOVEMENT_PART = "movement points";
    private static final String COLONIES_PART = "Colony names must be unique";
    private static final String DIPLOMACY_PART = "tribute";
    private static final String SCORING_PART = "not your final result";
    private static final String SCORING_NOT_AVAILABLE = "Not available yet";
    private static final String SCORING_HALL_OF_FAME = "Hall of Fame";
    private static final String SCORING_FORMULA = "Wealth plus Military plus Gold";
    private static final String SCORING_END = "are also not complete yet";
    private static final String CARGO_ABOARD = "passengers remain aboard";
    private static final String CARGO_LIMIT = "at most 100 units";
    private static final String NO_RESULTS = "No topic matches this search. Clear the search to see all topics.";

    private static final String MOVEMENT_CZ = "Pohyb";
    private static final String CARGO_CZ = "Náklad a cestující";
    private static final String DIPLOMACY_CZ = "Diplomacie";
    private static final String PRODUCTION_CZ = "Výroba a stavba";
    private static final String MOVEMENT_PART_CZ = "pohybové body";
    private static final String CARGO_ABOARD_CZ = "zůstávají cestující na palubě";
    private static final String SCORING_NOT_AVAILABLE_CZ = "Zatím není dostupné";
    private static final String IDENTITIES_CZ = "Městské státy a místní národy";
    private static final String[] TOPICS_CZ = { IDENTITIES_CZ, MOVEMENT_CZ,
            CARGO_CZ, "Kolonie a práce", PRODUCTION_CZ, "Obchod, daně a bojkot",
            DIPLOMACY_CZ, "Boj", "Nezávislost", "Statistiky a skóre", "Terén",
            "Bonusy terénu", "Jednotky", "Budovy",
            "Poznání a historické předlohy" };
    private static final String NO_RESULTS_CZ = "Žádné téma neodpovídá hledání. Vymažte hledaný text a zobrazíte všechna témata.";

    @Test
    @Tag("local")
    void TC_10_knowledge_rows_show_bonuses_art_and_reading_links()
            throws Exception {
        // A historical artifact is searchable without knowing its gameplay
        // name.
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        new MainScreenLayoutPage(getContext()).resize(1440, 900);
        help.openFromButton();
        help.typeSearch("antikythera");
        help.verifyTopicTitles("Knowledge and historical references");
        help.verifyReferenceRows(25);
        help.verifyKnowledgeReferences();
        help.verifyKnowledgeIntroduction("How to acquire knowledge",
                "Shared rules", "the first costs 100 owls");
        help.captureDialog("colonizopediaPage", "knowledge-help-en.png");
        // The new instructions remain searchable and readable in a smaller
        // window.
        help.typeSearch("difficulty factor");
        help.verifyTopicTitles("Knowledge and historical references");
        new MainScreenLayoutPage(getContext()).resize(1024, 768);
        help.verifyKnowledgeReferences();
        help.captureDialog("colonizopediaPage", "knowledge-help-small-en.png");
        help.scrollReferenceToEnd();
        help.verifyBodyScrolledToEnd();
        help.captureDialog("colonizopediaPage", "knowledge-help-end-en.png");
        help.closeWithOk();
        help.verifyGameStateUnchanged(before);
    }

    @Start
    private void start(final Stage stage) throws Exception {
        initialize(stage, getClass(), FIXTURE);
    }

    /**
     * The help dialog is modal. A scenario that fails while it is open must not
     * leave it in front of the next scenario.
     */
    @AfterEach
    void closeHelpLeftOpen() {
        ColonizopediaPage.of(getContext()).closeIfOpen();
    }

    @Test
    @Tag("local")
    void TC_01_help_button_lists_all_topics_and_keyboard_selection()
            throws Exception {
        // Open the map help button on the reference game.
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        help.openFromButton();
        help.verifyDialogOpen();
        help.verifyTopicListHasFocus();
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        window.resize(1280, 850);
        help.verifyFillsGameWindow("Colonizopedia");
        help.captureDialog("colonizopediaPage", "r0329-help-full-en.png");
        help.verifyHandDrawnFramesWithoutStripes();
        help.verifyCompactIdentityRows();
        window.resize(900, 700);
        help.verifyFillsGameWindow("Colonizopedia");
        // Snapshot flushes the native controls' layout after resizing.
        help.captureDialog("colonizopediaPage", "r0329-help-small-en.png");
        help.verifyHandDrawnFramesWithoutStripes();

        // Every rule family is listed; the first topic is shown at once.
        help.verifyTopicTitles(TOPICS);
        help.verifySelectedTopic(IDENTITIES, "1000 BC");
        help.pressDownArrow(1);
        help.verifySelectedTopic(MOVEMENT, MOVEMENT_PART);

        // Down arrow moves the selection without the mouse.
        help.pressDownArrow(2);
        help.verifySelectedTopic(COLONIES, COLONIES_PART);
        help.pressDownArrow(6);
        help.verifySelectedTopic(SCORING, SCORING_PART);

        // A mouse click selects a topic and shows its own text.
        help.selectTopicWithMouse(DIPLOMACY);
        help.verifySelectedTopic(DIPLOMACY, DIPLOMACY_PART);
        // Independence separates prerequisites, confirmation, consequences and
        // cancellation.
        help.selectTopicWithMouse(INDEPENDENCE);
        help.verifyBodyContains("Requirements\n");
        help.verifyBodyContains("How to declare\n");
        help.verifyBodyContains("Consequences\n");
        help.verifyBodyContains("Canceling the confirmation\n");
        help.captureDialog("colonizopediaPage", "visual-independence-help.png");
        help.closeWithOk();
        help.verifyDialogClosed();
    }

    @Test
    @Tag("local")
    void TC_02_search_finds_title_and_body_and_reports_no_results()
            throws Exception {
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        help.openWithHKey();
        help.verifyDialogOpen();

        // A word found only in the body text finds its topic. Surrounding
        // spaces are trimmed before the search.
        help.typeSearch("  tribute  ");
        help.verifyTopicTitles(IDENTITIES, TRADE, DIPLOMACY,
                "Knowledge and historical references");
        help.verifyNoResultsHidden();

        // Another body-only word finds the cargo topic and its passenger text.
        help.typeSearch("ashore");
        help.verifyTopicTitles(CARGO);
        help.verifyBodyContains(CARGO_ABOARD);
        help.verifyBodyContains("drag that passenger from its hold");
        help.verifyBodyContains(
                "Unloading goods into the warehouse does not disembark passengers.");
        help.verifyBodyContains(CARGO_LIMIT);

        // The title matches regardless of letter case.
        help.typeSearch("diplomacy");
        help.verifyTopicTitles(DIPLOMACY);

        // A search without a match explains itself and shows no topic.
        help.typeSearch("zzzz");
        help.verifyTopicTitles();
        help.verifyNoResults(NO_RESULTS);

        // Clearing the search shows every topic again.
        help.typeSearch("");
        help.verifyTopicTitles(TOPICS);
        help.verifyNoResultsHidden();
        help.closeWithEscape();
        help.verifyDialogClosed();
    }

    @Test
    @Tag("local")
    void TC_03_scoring_states_missing_parts_and_scrolls_to_end()
            throws Exception {
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        help.openFromButton();

        // The scoring topic states the recorded formula and what is missing.
        help.selectTopicWithMouse(SCORING);
        help.verifySelectedTopic(SCORING, SCORING_PART);
        help.verifyBodyContains(SCORING_FORMULA);
        help.verifyBodyContains(SCORING_NOT_AVAILABLE);
        help.verifyBodyContains(SCORING_HALL_OF_FAME);

        // The final sentence remains visible after scrolling, even when the
        // prose fits.
        help.scrollBodyDown();
        help.verifyBodyEndVisible();
        help.verifyBodyContains(SCORING_END);
        help.closeWithOk();
        help.verifyDialogClosed();
    }

    @Test
    @Tag("local")
    void TC_04_h_escape_and_ok_keep_the_game_unchanged() throws Exception {
        // Record the reference turn, gold, units and cargo before any help
        // action.
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.verifyTurnAndGold(TURN, GOLD);

        // H opens the same encyclopedia; Escape closes it and changes nothing.
        help.openWithHKey();
        help.verifyDialogOpen();
        help.typeSearch("attack");
        help.selectTopicWithMouse(COMBAT);
        help.verifySelectedTopic(COMBAT, "attack");
        help.closeWithEscape();
        help.verifyDialogClosed();
        help.verifyGameStateUnchanged(before);
        help.verifyTurnAndGold(TURN, GOLD);
        help.verifyNextTurnEnabled();

        // Focus returns to the game: H opens help again and clears the search.
        help.openWithHKey();
        help.verifyDialogOpen();
        help.verifyFillsGameWindow("Colonizopedia");
        help.verifyTopicTitles(TOPICS);
        help.verifyTopicListHasFocus();
        help.closeWithOk();
        help.verifyDialogClosed();
        help.verifyGameStateUnchanged(before);
        help.verifyTurnAndGold(TURN, GOLD);
        help.verifyNextTurnEnabled();
    }

    @Test
    @Tag("local")
    void TC_05_czech_topics_search_and_escape() throws Exception {
        // Use the Czech language preference before the game opens.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.verifyLanguageOptionsShown();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        help.openFromButton();
        help.verifyDialogOpen();

        // The Czech headings and the first Czech text are shown.
        help.verifyTopicTitles(TOPICS_CZ);
        help.pressDownArrow(1);
        help.verifySelectedTopic(MOVEMENT_CZ, MOVEMENT_PART_CZ);

        // Czech body text is searched; accents are ignored when typing.
        help.typeSearch("tribut");
        help.verifyTopicTitles(DIPLOMACY_CZ, "Poznání a historické předlohy");
        help.typeSearch("breh");
        help.verifyTopicTitles(CARGO_CZ);
        help.verifyBodyContains(CARGO_ABOARD_CZ);
        help.verifyBodyContains("přetáhněte ho z nákladového prostoru");
        help.verifyBodyContains("Vyložení zboží do skladu cestující nevylodí.");
        help.typeSearch("vyroba");
        help.verifyTopicTitles(PRODUCTION_CZ);

        // Artifact names find the same complete reference in Czech.
        new MainScreenLayoutPage(getContext()).resize(1440, 900);
        help.typeSearch("miltiad");
        help.verifyTopicTitles("Poznání a historické předlohy");
        help.verifyKnowledgeReferences();
        help.verifyKnowledgeIntroduction("Jak získat poznání",
                "Společná pravidla", "první poznání 100 sov");
        help.captureDialog("colonizopediaPage", "knowledge-help-cs.png");
        help.typeSearch("koeficientu obtiznosti");
        help.verifyTopicTitles("Poznání a historické předlohy");
        new MainScreenLayoutPage(getContext()).resize(1024, 768);
        help.verifyKnowledgeReferences();
        help.captureDialog("colonizopediaPage", "knowledge-help-small-cs.png");

        // The no-results message and the scoring text are in Czech too.
        help.typeSearch("zzzz");
        help.verifyNoResults(NO_RESULTS_CZ);
        help.typeSearch("");
        help.verifyTopicTitles(TOPICS_CZ);
        help.selectTopicWithMouse("Statistiky a skóre");
        help.verifyBodyContains(SCORING_NOT_AVAILABLE_CZ);
        help.closeWithEscape();
        help.verifyDialogClosed();
    }

    @Test
    @Tag("local")
    void TC_06_illustrated_terrain_and_bonus_reference() throws Exception {
        // Open help without changing the running game's state.
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.openWithHKey();

        // Find terrain by a table entry and inspect all open/forest
        // illustrations.
        help.typeSearch("tundra");
        help.verifyTopicTitles("Terrain");
        help.verifySelectedTopic("Terrain", "base output per worker");
        help.verifyReferenceRows(
                14 + (int) org.akropia.model.TerrainType.TERRAINS.stream()
                        .filter(org.akropia.model.TerrainType::isCanHaveTree)
                        .count());
        help.verifyTerrainIllustrations();
        help.verifySelectedTerrainArtwork();
        help.verifyReferenceProperties(
                "colonizopediaTerrainProperties_GRASSLAND",
                "Move cost: 1; defense: +0%", "Food 4", "Fields: yes");
        help.verifyReferenceProperties(
                "colonizopediaTerrainForestProperties_GRASSLAND",
                "Move cost: 2; defense: +50%", "Lumber 6");
        help.verifyReferenceProperties(
                "colonizopediaTerrainProperties_MOUNTAIN",
                "Move cost: 3; defense: +150%", "Silver 1", "Fields: no");
        help.verifyReferenceProperties("colonizopediaTerrainProperties_ARCTIC",
                "Base production: none");
        help.captureDialog("colonizopediaReference", "r0274-terrain-en.png");
        help.scrollReferenceToEnd();
        help.verifyBodyScrolledToEnd();
        help.captureDialog("colonizopediaReference",
                "r0274-terrain-end-en.png");

        // Resource names are searchable; the legend uses selected map pictures
        // and actual
        // reserves.
        help.typeSearch("silver deposit");
        help.verifyTopicTitles("Terrain bonuses");
        help.verifyReferenceRows(12);
        help.verifyResourceIllustrations();
        help.verifyReferenceProperties("colonizopediaResourceProperties_SILVER",
                "Silver +2", "Silver 100", "Grass land", "Mountains");
        help.verifyReferenceProperties(
                "colonizopediaResourceProperties_MIXED_MINERALS",
                "Ore +2, Silver +2", "Ore 200, Silver 200");
        help.verifyReferenceProperties(
                "colonizopediaResourceProperties_FISHERY",
                "Allowed terrain: Ocean, Lake", "Food +2", "Does not deplete.");
        help.captureDialog("colonizopediaReference", "r0274-bonuses-en.png");
        help.scrollReferenceToEnd();
        help.verifyBodyScrolledToEnd();
        help.captureDialog("colonizopediaReference",
                "r0274-bonuses-end-en.png");
        help.closeWithOk();
        help.verifyGameStateUnchanged(before);
    }

    @Test
    @Tag("local")
    void TC_07_czech_terrain_and_bonus_reference() throws Exception {
        // Use the same player path in Czech, including accent-insensitive
        // search.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.openFromButton();
        help.typeSearch("teren");
        help.verifyTopicTitles(MOVEMENT_CZ, PRODUCTION_CZ, "Terén",
                "Bonusy terénu");
        help.selectTopicWithMouse("Terén");
        help.verifyReferenceRows(
                14 + (int) org.akropia.model.TerrainType.TERRAINS.stream()
                        .filter(org.akropia.model.TerrainType::isCanHaveTree)
                        .count());
        help.verifyTerrainIllustrations();
        help.verifySelectedTerrainArtwork();
        help.verifyReferenceProperties(
                "colonizopediaTerrainProperties_GRASSLAND",
                "Cena pohybu: 1; obrana: +0%", "Jídlo 4", "Pole: ano");
        help.verifyReferenceProperties(
                "colonizopediaTerrainForestProperties_GRASSLAND",
                "Cena pohybu: 2; obrana: +50%", "Dříví 6");
        help.captureDialog("colonizopediaReference", "r0274-terrain-cs.png");

        // Search a localized bonus name without accents and inspect the
        // translated legend.
        help.typeSearch("stribrne");
        help.verifyTopicTitles("Bonusy terénu");
        help.verifyReferenceRows(12);
        help.verifyResourceIllustrations();
        help.verifyReferenceProperties("colonizopediaResourceProperties_SILVER",
                "Stříbro +2", "Počáteční zásoba bonusu: Stříbro 100");
        help.verifyReferenceProperties(
                "colonizopediaResourceProperties_FISHERY",
                "Povolený terén: Oceán, Jezero", "Jídlo +2", "Nevyčerpává se.");
        help.captureDialog("colonizopediaReference", "r0274-bonuses-cs.png");
        help.closeWithEscape();
        help.verifyGameStateUnchanged(before);
        help.verifyNextTurnEnabled();
    }

    @Test
    @Tag("local")
    void TC_08_units_reference_lists_types_and_base_properties()
            throws Exception {
        // Open the same help from the running reference game.
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.openWithHKey();
        help.selectTopicWithMouse("Units");
        help.verifySelectedTopic("Units",
                "Equipment can change movement and combat");
        help.verifyReferenceRows(35);
        help.verifyUnitIllustrations();
        help.verifyUnitName("ORPHIC_TELESTES", "Orfický telestés");
        help.verifyUnitName("PHILOSOPHER", "Philosopher");
        help.verifyUnitName("WAYFARER", "Wayfarer");
        help.verifyUnitName("CULTIVATOR", "Cultivator");
        help.verifyUnitName("SEA_RAIDER", "Sea Raider");
        help.verifyUnitName("WAR_GALLEY", "War Galley");

        // Check ships, civilians, native fighters, treasure and specialists.
        help.verifyReferenceProperties("colonizopediaUnitProperties_FRIGATE",
                "base points per turn: 6", "Cargo holds: 4", "4000 gold",
                "combat: yes");
        help.verifyReferenceProperties("colonizopediaUnitProperties_CARAVEL",
                "base points per turn: 4", "Cargo holds: 2", "combat: no");
        help.verifyReferenceProperties("colonizopediaUnitProperties_WAR_GALLEY",
                "Cargo holds: 6", "Home port purchase: unavailable");
        help.verifyReferenceProperties("colonizopediaUnitProperties_COLONIST",
                "Transport by ship: 1 hold(s)", "with weapons",
                "plow: yes; roads: yes; clear forest: yes");
        help.verifyReferenceProperties("colonizopediaUnitProperties_BRAVE",
                "Local combatant", "Transport by ship: unavailable");
        help.verifyReferenceProperties(
                "colonizopediaUnitProperties_TREASURE_TRAIN",
                "Transport by ship: 6 hold(s)",
                "cannot work or found a colony");
        help.verifyReferenceProperties(
                "colonizopediaUnitProperties_EXPERT_ORE_MINER", "Ore ×2.0");
        help.verifyReferenceProperties(
                "colonizopediaUnitProperties_EXPERT_FARMER",
                "land fields only");
        help.verifyReferenceProperties(
                "colonizopediaUnitProperties_EXPERT_FISHERMAN",
                "water fields only");
        help.verifyReferenceProperties("colonizopediaUnitProperties_WAYFARER",
                "sees two tiles away even without a horse",
                "better chances of gold or a new colonist and lower risks",
                "Scouting alone does not allow entry into native settlements");
        help.verifyReferenceProperties("colonizopediaUnitProperties_CULTIVATOR",
                "completes improvements faster");
        help.verifyHandDrawnFramesWithoutStripes();
        help.captureDialog("colonizopediaPage", "r0329-help-units-en.png");
        help.captureDialog("colonizopediaReference", "r0284-units-en.png");
        // Unit names are searchable; the full reference remains accessible.
        help.typeSearch("ore miner");
        help.verifyTopicTitles("Units");
        help.verifyReferenceRows(35);
        // The sketched native thumb remains draggable to the last unit.
        help.verifyFillsGameWindow("Colonizopedia");
        help.verifyHandDrawnBodyScrollbar();
        help.captureDialog("colonizopediaPage", "r0325-help-units-en.png");
        help.dragBodyThumbToEnd();
        help.verifyBodyScrolledToEnd();
        help.scrollReferenceToEnd();
        help.scrollReferenceToEnd();
        help.scrollReferenceToEnd();
        help.verifyBodyScrolledToEnd();
        help.verifyReferenceProperties(
                "colonizopediaUnitProperties_MASTER_GRAPE_GROWER",
                "Home port purchase: unavailable", "Grapes ×2.0");
        help.captureDialog("colonizopediaReference", "r0284-units-end-en.png");
        help.closeWithOk();
        help.verifyDialogClosed();
        help.verifyGameStateUnchanged(before);
    }

    @Test
    @Tag("local")
    void TC_09_czech_units_search_and_escape() throws Exception {
        // Select Czech before opening the game, then search without accents.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.openFromButton();
        help.typeSearch("karavela");
        help.verifyTopicTitles("Jednotky");
        help.verifySelectedTopic("Jednotky", "Výstroj může měnit pohyb a boj");
        help.verifyReferenceRows(35);
        help.verifyUnitIllustrations();
        help.verifyUnitName("ORPHIC_TELESTES", "Orfický telestés");
        help.verifyUnitName("PHILOSOPHER", "filozof");
        help.verifyUnitName("WAYFARER", "poutník");
        help.verifyUnitName("CULTIVATOR", "kultivátor");
        help.verifyUnitName("SEA_RAIDER", "mořský nájezdník");
        help.verifyUnitName("WAR_GALLEY", "válečná galéra");

        help.verifyReferenceProperties("colonizopediaUnitProperties_CARAVEL",
                "základní body za tah: 4", "Nákladové oddíly: 2", "1000 zlata",
                "Může zahájit boj: ne");
        help.verifyReferenceProperties(
                "colonizopediaUnitProperties_MASTER_BLACKSMITH", "Nářadí ×2.0");
        help.verifyReferenceProperties("colonizopediaUnitProperties_WAYFARER",
                "vidí do vzdálenosti dvou polí i bez koně",
                "větší šanci na zlato či nového kolonistu a menší rizika",
                "Samotná průzkumnická role neumožňuje vstup do domorodých osad");
        help.captureDialog("colonizopediaReference", "r0284-units-cs.png");
        help.typeSearch("delostrelectvo");
        help.verifyTopicTitles("Jednotky");
        help.verifyReferenceProperties("colonizopediaUnitProperties_ARTILLERY",
                "Poškození je oslabuje");
        help.closeWithEscape();
        help.verifyDialogClosed();
        help.verifyGameStateUnchanged(before);
        help.verifyNextTurnEnabled();
    }

    /**
     * Every building level has current artwork, rules and full upgrade costs.
     */
    @Test
    @Tag("local")
    void TC_10_buildings_reference_and_upgrade_costs() throws Exception {
        // Open the new topic through the existing in-game help.
        WelcomePage.of(getContext()).loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.openWithHKey();
        help.selectTopicWithMouse("Buildings");
        help.verifySelectedTopic("Buildings",
                "not the difference between levels");
        final MainScreenLayoutPage window = new MainScreenLayoutPage(
                getContext());
        window.resize(1280, 850);
        help.verifyFillsGameWindow("Colonizopedia");
        help.verifyReferenceRows(41);
        help.verifyBuildingReference("Cost: %s hammers, %s tools",
                "Minimum population: %s", "Present from colony founding.");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_LUMBER_MILL",
                "52 hammers, 0 tools", "Minimum population: 3",
                "Base output per worker per turn: Hammers 6",
                "Base input per worker per turn: Lumber 6", "Worker places: 3");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_IRON_WORKS",
                "240 hammers, 100 tools", "Large workshops", "Tools 9",
                "Ore 6");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_CATHEDRAL",
                "176 hammers, 100 tools", "Torches 6",
                "Additional output without workers per turn: Torches 3");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_ARSENAL",
                "half the tool input", "Weapons 6", "Tools 3");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_WAREHOUSE_EXPANSION", "300",
                "80 hammers, 20 tools");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_FORTRESS", "200%",
                "320 hammers, 200 tools");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_LARGE_STABLES",
                "no further breeding bonus", "149 hammers, 80 tools");
        help.captureDialog("colonizopediaPage", "r0361-buildings-en.png");

        // Name search keeps the whole upgrade chain available in a narrow
        // window.
        help.typeSearch("IRON WORKS");
        help.verifyTopicTitles("Buildings");
        window.resize(900, 700);
        help.verifyFillsGameWindow("Colonizopedia");
        help.verifyReferenceRows(41);
        help.verifyBuildingReference("Cost: %s hammers, %s tools",
                "Minimum population: %s", "Present from colony founding.");
        help.captureDialog("colonizopediaPage", "r0361-buildings-small-en.png");
        help.dragBodyThumbToEnd();
        help.verifyBodyScrolledToEnd();
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_CUSTOM_HOUSE",
                "160 hammers, 50 tools", "Trade stamps", "export settings");
        help.captureDialog("colonizopediaPage", "r0361-buildings-end-en.png");
        help.closeWithOk();
        help.verifyDialogClosed();
        help.verifyGameStateUnchanged(before);
        help.verifyNextTurnEnabled();
    }

    /**
     * Czech building names are searchable without accents; Escape is read-only.
     */
    @Test
    @Tag("local")
    void TC_11_czech_buildings_search_and_escape() throws Exception {
        // Read the localized reference from the same running game.
        final SettingPage settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().loadGame();
        final ColonizopediaPage help = ColonizopediaPage.of(getContext());
        final String before = help.snapshotGameState();
        help.openFromButton();
        help.selectTopicWithMouse("Budovy");
        help.verifySelectedTopic("Budovy", "nikoli rozdíl mezi úrovněmi");
        help.verifyReferenceRows(41);
        help.verifyBuildingReference("Cena: %s kladiv, %s nářadí",
                "Nejméně obyvatel: %s", "Součást kolonie od jejího založení.");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_LUMBER_MILL",
                "52 kladiv, 0 nářadí", "Vylepšení budovy: Truhlářství",
                "Nejméně obyvatel: 3", "Kladiva 6");
        help.captureDialog("colonizopediaPage", "r0361-buildings-cs.png");

        // Fold accents and case without changing the game or losing upgrades.
        help.typeSearch("KOVARSKA MANUFAKTURA");
        help.verifyTopicTitles("Budovy");
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_IRON_WORKS",
                "240 kladiv, 100 nářadí", "Velké řemeslné dílny", "Nářadí 9");
        help.scrollReferenceToEnd();
        help.verifyBodyScrolledToEnd();
        help.verifyReferenceProperties(
                "colonizopediaBuildingProperties_CUSTOM_HOUSE",
                "160 kladiv, 50 nářadí", "Obchodní pečetě", "nastavení vývozu");
        help.captureDialog("colonizopediaPage", "r0361-buildings-end-cs.png");
        help.closeWithEscape();
        help.verifyDialogClosed();
        help.verifyGameStateUnchanged(before);
        help.verifyNextTurnEnabled();
    }

    @Test
    @Tag("local")
    void TC_12_map_advice_preserves_orders_links_to_help_and_remembers_dismissal()
            throws Exception {
        // A new voyage begins with a single question, even in a small window.
        final var game = WelcomePage.of(getContext()).startFreeGame();
        final var advice = new MapAdvicePage(getContext());
        final var help = ColonizopediaPage.of(getContext());
        final var before = help.snapshotGameState();
        new MainScreenLayoutPage(getContext()).resize(900, 700);
        advice.verifyCard("Where do we sail?", false);
        advice.captureDialog("mapAdvice", "advice-collapsed.png");

        // Space on the question must not skip the ship or use its movement.
        advice.toggleByKeyboard();
        advice.verifyCard("Where do we sail?", true);
        advice.verifyText("Philon, your father’s friend", "The king",
                "Drag your ship");
        advice.toggle();
        advice.verifyCard("Where do we sail?", false);
        advice.toggle();
        advice.follow();
        help.verifySelectedTopic(MOVEMENT, MOVEMENT_PART);
        help.closeWithEscape();
        advice.verifyCard("Where do we sail?", true);
        help.verifyGameStateUnchanged(before);

        // Closing the card survives the save, but not a fresh playthrough.
        advice.dismiss();
        advice.verifyHidden();
        help.verifyGameStateUnchanged(before);
        game.nextTurnAndCloseDialogs();
        game.exitToMenu().verifyMainScreen();
        new FreePlayAuditPage(getContext()).continueGame();
        advice.verifyHidden();
        game.exitToMenu().startFreeGame();
        advice.verifyCard("Where do we sail?", false);
    }

    @Test
    @Tag("local")
    void TC_13_czech_advice_respects_preferences_and_keeps_manual_help()
            throws Exception {
        // Read the family story only after opening the question.
        final var settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        settings.goBack().startFreeGame();
        final var advice = new MapAdvicePage(getContext());
        final var menu = new DeveloperModePage(getContext());
        final var options = new FramedSettingsPage(getContext());
        final var help = ColonizopediaPage.of(getContext());
        final var before = help.snapshotGameState();
        new MainScreenLayoutPage(getContext()).resize(900, 700);
        advice.verifyCard("Kam vyplout?", false);
        advice.toggle();
        advice.verifyText("Filón, přítel tvého otce", "Král ho dal zavraždit",
                "bohatství tvého rodu", "Přetáhni loď");
        advice.captureDialog("mapAdvice", "advice-czech.png");

        // An ordinary introduction is not a problem. Manual help still works.
        menu.openGameSettings();
        options.click("settingHelpProblems");
        menu.backToGame();
        advice.verifyHidden();
        help.openWithHKey();
        help.verifyDialogOpen();
        help.closeWithEscape();
        menu.openGameSettings();
        options.click("settingHelpAll");
        menu.backToGame();
        advice.verifyCard("Kam vyplout?", false);
        help.verifyGameStateUnchanged(before);
    }

    @Test
    @Tag("local")
    void TC_14_czech_prologue_and_philon_preserve_the_expedition()
            throws Exception {
        // Enable the illustrated introduction and choose a personal name.
        final var settings = WelcomePage.of(getContext()).openSetting();
        settings.setCzechLanguage();
        new FramedSettingsPage(getContext()).click("settingHelpGuide");
        final var setup = settings.goBack().openFreePlaySetup();
        setup.selectMap(0);
        setup.enterName("Iásón");
        final var guide = setup.startWithGuide();
        final var help = ColonizopediaPage.of(getContext());
        final var before = help.snapshotGameState();
        guide.verifyPage(1, "Iásón", "Dům Leóntovců", "Aristón", "Pokračovat");
        guide.captureDialog("prologue", "guide-home-cs.png");

        // Back returns to the preceding page, even in a smaller window.
        guide.next();
        new MainScreenLayoutPage(getContext()).resize(900, 700);
        guide.verifyPage(2, "Iásón", "Králův dar", "král", "Pokračovat");
        guide.captureDialog("prologue", "guide-king-cs.png");
        guide.back();
        guide.verifyPage(1, "Iásón", "Dům Leóntovců", "Kallistratos",
                "Pokračovat");
        guide.next();
        guide.next();
        guide.verifyPage(3, "Iásón", "Poslední otcův přítel", "Filón z Paru",
                "Vyplout");
        guide.captureDialog("prologue", "guide-voyage-cs.png");

        // The first conversation leads to Movement and does not issue orders.
        guide.next();
        guide.verifyConversation("Filón z Paru, syn Dámónův", "Kam vyplout?",
                "Přetáhni loď");
        guide.captureDialog("guideDialog", "guide-sailing-cs.png");
        guide.help();
        help.verifySelectedTopic(MOVEMENT_CZ, MOVEMENT_PART_CZ);
        help.closeWithEscape();
        new MapAdvicePage(getContext()).verifyCard("Kam vyplout?", false);
        help.verifyGameStateUnchanged(before);
        guide.verifyMapUnobstructed();
    }
}
