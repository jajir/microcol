package org.akropia.gui.screen.menu;

import static org.akropia.gui.screen.AbstractScreenMenu.STYLE_SHEET_GAME_MENU;
import java.util.List;
import java.util.EnumMap;
import java.util.Locale;
import java.util.UUID;
import org.akropia.gui.Loc;
import org.akropia.gui.LocalizationHelper;
import org.akropia.gui.dialog.ApplicationController;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.preferences.DeveloperMode;
import org.akropia.gui.screen.AbstractScreenMenu;
import org.akropia.gui.screen.GameScreen;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.util.ActionButtons;
import org.akropia.i18n.I18n;
import org.akropia.model.Difficulty;
import org.akropia.model.EuropeanNation;
import org.akropia.model.Player;
import org.akropia.model.game.FreePlayMap;
import org.akropia.model.generation.GeneratedLandLayout;
import org.akropia.model.generation.GeneratedMapSize;
import org.akropia.model.generation.GeneratedWorld;
import org.akropia.model.generation.GeneratedWorldSettings;
import org.akropia.model.store.ModelPo;
import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.CheckBox;
import org.akropia.model.FreePlayGoal;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.util.StringConverter;

/**
 * Three-step setup; only a completed, validated world replaces the active game.
 */
@Singleton
public final class ScreenFreePlay extends AbstractScreenMenu
        implements GameScreen {
    static final String ID_MAP = "freePlayMap";
    private final MenuHolderPanel holder;
    private final ApplicationController applicationController;
    private final EventBus eventBus;
    private final I18n i18n;
    private final LocalizationHelper localizationHelper;
    private final DeveloperMode developerMode;
    private final VBox form = new VBox(12);
    private final VBox world = new VBox(12);
    private final VBox player = new VBox(12);
    private final VBox generated = new VBox(12);
    private final ToggleButton preparedWorlds = ActionButtons
            .toggle(ButtonIcon.FOLDER);
    private final ToggleButton randomWorld = ActionButtons
            .toggle(ButtonIcon.REPLACE);
    private final FlowPane maps = new FlowPane(16, 16);
    private final EnumMap<FreePlayMap, ToggleButton> mapChoices = new EnumMap<>(
            FreePlayMap.class);
    private FreePlayMap selectedMap = FreePlayMap.ORIGINAL;
    private final ChoiceBox<GeneratedMapSize> sizes = new ChoiceBox<>();
    private final ChoiceBox<GeneratedLandLayout> layouts = new ChoiceBox<>();
    private final ChoiceBox<Difficulty> difficulties = new ChoiceBox<>();
    private final ChoiceBox<String> nations = new ChoiceBox<>();
    private final TextField seed = new TextField();
    private final TextField name = new TextField();
    private final Label steps = new Label();
    private final Label calendarIntro = new Label();
    private final Label summary = new Label();
    private final Label error = new Label();
    private final HBox nationRow;
    private final Button next = ActionButtons.button(ButtonIcon.PLAY);
    private final Button start = ActionButtons.button(ButtonIcon.PLAY);
    private final Button back = ActionButtons.button(ButtonIcon.BACK);
    private final Button newSeed = ActionButtons.button(ButtonIcon.REPLACE);
    private final ProgressIndicator progress = new ProgressIndicator();
    private final Label sizeLabel = new Label();
    private final Label layoutLabel = new Label();
    private final Label seedLabel = new Label();
    private final Label difficultyLabel = new Label();
    private final Label nationLabel = new Label();
    private final Label nameLabel = new Label();
    private int step;
    private final VBox objectives = new VBox(10);
    private final CheckBox independence = new CheckBox();
    private final CheckBox congress = new CheckBox();
    private final CheckBox domination = new CheckBox();
    private final Label goalNote = new Label();
    private final Label finalSummary = new Label();
    private boolean starting;
    private Task<ModelPo> generation;

    @Inject
    public ScreenFreePlay(MenuHolderPanel holder,
            ApplicationController applicationController, EventBus eventBus,
            I18n i18n, LocalizationHelper localizationHelper,
            DeveloperMode developerMode) {
        this.holder = holder;
        this.applicationController = applicationController;
        this.eventBus = eventBus;
        this.i18n = i18n;
        this.localizationHelper = localizationHelper;
        this.developerMode = developerMode;
        form.setId("freePlaySetup");
        form.getStyleClass().add("game-menu-inner");
        maps.setId(ID_MAP);
        maps.setMaxWidth(832);
        maps.setPrefWrapLength(832);
        final ToggleGroup sources = new ToggleGroup();
        preparedWorlds.setId("freePlayPreparedWorlds");
        randomWorld.setId("freePlayRandomWorld");
        for (ToggleButton source : List.of(preparedWorlds, randomWorld)) {
            source.setToggleGroup(sources);
            source.setOnAction(e -> {
                source.setSelected(true);
                updateNation();
                refresh();
            });
        }
        randomWorld.setSelected(true);
        final ToggleGroup worlds = new ToggleGroup();
        for (FreePlayMap map : FreePlayMap.values()) {
            final ImageView preview = new ImageView(getClass().getResource(
                    "/images/free-play/" + map.name().toLowerCase(Locale.ROOT)
                            .replace('_', '-') + ".png")
                    .toExternalForm());
            preview.setFitWidth(240);
            preview.setFitHeight(144);
            preview.setId("freePlayPreview" + map.name());
            final Label caption = new Label();
            caption.setId("freePlayMapTitle" + map.name());
            caption.setWrapText(true);
            caption.setPrefWidth(200);
            caption.setMinHeight(Region.USE_PREF_SIZE);
            final Label size = new Label(
                    map == FreePlayMap.NORTH_AMERICA ? "100 × 80" : "50 × 30");
            size.getStyleClass().add("free-play-map-size");
            final ToggleButton choice = ActionButtons
                    .toggle(ButtonIcon.CONFIRM);
            choice.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
            caption.textProperty().bind(choice.textProperty());
            choice.setId("freePlayMap" + map.name());
            choice.setUserData(map);
            choice.setToggleGroup(worlds);
            choice.getStyleClass().add("free-play-map-card");
            final javafx.scene.Node selected = choice.getGraphic();
            selected.visibleProperty().bind(choice.selectedProperty());
            final VBox labels = new VBox(caption, size);
            labels.setPrefWidth(200);
            labels.setMaxWidth(200);
            final HBox description = new HBox(8, labels, selected);
            description.setAlignment(Pos.CENTER_LEFT);
            choice.setGraphic(new VBox(8, preview, description));
            choice.setOnAction(e -> {
                choice.setSelected(true);
                selectedMap = map;
                updateNation();
                refresh();
            });
            mapChoices.put(map, choice);
            maps.getChildren().add(choice);
        }
        mapChoices.get(selectedMap).setSelected(true);
        sizes.setId("freePlaySize");
        sizes.getItems().setAll(GeneratedMapSize.values());
        sizes.setValue(GeneratedMapSize.SMALL);
        layouts.setId("freePlayLayout");
        layouts.getItems().setAll(GeneratedLandLayout.values());
        layouts.setValue(GeneratedLandLayout.BIG_ISLANDS);
        seed.setId("freePlaySeed");
        newSeed.setId("freePlayNewSeed");
        newSeed.setOnAction(e -> seed.setText(randomSeed()));
        generated.setId("freePlayGenerated");
        generated.getChildren().addAll(row(sizeLabel, sizes),
                row(layoutLabel, layouts),
                row(seedLabel, new HBox(8, seed, newSeed)));
        calendarIntro.setId("expeditionCalendarIntro");
        calendarIntro.setWrapText(true);
        calendarIntro.setMinHeight(Region.USE_PREF_SIZE);
        world.setId("freePlayWorld");
        world.getChildren().addAll(calendarIntro,
                new HBox(preparedWorlds, randomWorld), maps, generated);
        difficulties.setId("freePlayDifficulty");
        difficulties.getItems().setAll(Difficulty.values());
        difficulties.setValue(Difficulty.CONQUISTADOR);
        nations.setId("freePlayNation");
        nations.getItems().setAll(nationNames());
        nations.getSelectionModel().selectFirst();
        nationRow = row(nationLabel, nations);
        nationRow.setId("freePlayNationRow");
        name.setId("freePlayPlayerName");
        summary.setId("freePlayGeneratedPreview");
        summary.setWrapText(true);
        player.getChildren().addAll(summary, row(difficultyLabel, difficulties),
                nationRow, row(nameLabel, name));
        error.setId("freePlayNameError");
        error.setWrapText(true);
        next.setId("freePlayNext");
        next.setOnAction(e -> {
            if (validWorld() && (step == 0 || validName())) {
                step++;
                refresh();
                if (step == 1)
                    name.requestFocus();
                else
                    start.requestFocus();
            }
        });
        start.setId("freePlayStart");
        start.setOnAction(e -> startGame());
        back.setId("freePlayBack");
        back.setCancelButton(true);
        back.setOnAction(e -> goBack());
        progress.setMaxSize(28, 28);
        independence.setId("freePlayGoalIndependence");
        congress.setId("freePlayGoalCongress");
        domination.setId("freePlayGoalDomination");
        independence.setSelected(true);
        for (CheckBox goal : List.of(independence, congress, domination)) {
            goal.setWrapText(true);
            goal.selectedProperty().addListener((o, a, b) -> refresh());
        }
        goalNote.setId("freePlayGoalNote");
        goalNote.setWrapText(true);
        finalSummary.setWrapText(true);
        objectives.getChildren().addAll(finalSummary, independence, congress,
                domination, goalNote);
        final HBox actions = new HBox(12, back, next, start);
        actions.setId("freePlayActions");
        actions.setAlignment(Pos.CENTER_RIGHT);
        form.getChildren().addAll(steps, world, player, objectives, error,
                progress);
        sizes.valueProperty().addListener((o, a, b) -> refresh());
        layouts.valueProperty().addListener((o, a, b) -> refresh());
        seed.textProperty().addListener((o, a, b) -> refresh());
        name.textProperty().addListener((o, a, b) -> refresh());
        form.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                goBack();
                e.consume();
            }
        });
        developerMode.enabledProperty()
                .addListener((o, a, b) -> updateNation());
        updateLanguage(i18n);
        updateNation();
        holder.showOnCoast(form, actions);
        holder.getContent().getStyleClass().add("free-play-screen");
        holder.getContent().getStylesheets().add(STYLE_SHEET_GAME_MENU);
    }

    private static HBox row(Label label, Region control) {
        label.setMinWidth(170);
        label.setLabelFor(control);
        final HBox row = new HBox(12, label, control);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private static void show(Region node, boolean visible) {
        node.setVisible(visible);
        node.setManaged(visible);
    }

    private static String randomSeed() {
        return UUID.randomUUID().toString().substring(0, 18);
    }

    @Override
    public Region getContent() {
        return holder.getContent();
    }

    @Override
    public void beforeShow() {
        starting = false;
        step = 0;
        seed.setText(randomSeed());
        name.setText(Player.suggestDisplayName());
        updateNation();
        refresh();
        holder.beforeShow();
    }

    @Override
    public void beforeHide() {
        if (generation != null && generation.isRunning()) {
            generation.cancel();
        }
        holder.beforeHide();
    }

    private boolean isGenerated() {
        return randomWorld.isSelected();
    }

    private void updateNation() {
        final boolean selectable = isGenerated()
                || selectedMap.isNationSelectable();
        show(nationRow, developerMode.isEnabled());
        nations.setDisable(!selectable);
        if (!selectable || !developerMode.isEnabled()) {
            nations.getSelectionModel().selectFirst();
        }
    }

    private GeneratedWorldSettings settings() {
        return new GeneratedWorldSettings(seed.getText(), sizes.getValue(),
                layouts.getValue());
    }

    private boolean validWorld() {
        try {
            if (isGenerated()) {
                settings();
            }
            return true;
        } catch (IllegalArgumentException invalid) {
            return false;
        }
    }

    private boolean validName() {
        try {
            Player.normalizeDisplayName(name.getText());
            return true;
        } catch (IllegalArgumentException invalid) {
            return false;
        }
    }

    private void refresh() {
        show(world, step == 0);
        show(player, step == 1);
        show(objectives, step == 2);
        show(generated, isGenerated());
        show(maps, !isGenerated());
        show(next, step < 2);
        show(start, step == 2);
        show(progress, starting);
        steps.setText(i18n.get(step == 0 ? GameMenu.setupWorldStep
                : step == 1 ? GameMenu.setupPlayerStep
                        : GameMenu.setupGoalsStep));
        summary.setText(isGenerated() ? i18n.get(GameMenu.setupSummary,
                sizeName(sizes.getValue()), layoutName(layouts.getValue()))
                : mapName(selectedMap));
        world.setDisable(starting);
        player.setDisable(starting);
        objectives.setDisable(starting);
        goalNote.setText(
                i18n.get(selectedGoals().isEmpty() ? GameMenu.setupSandbox
                        : GameMenu.setupGoalRule));
        finalSummary.setText(summary.getText() + " · "
                + localizationHelper.getDifficultyName(difficulties.getValue())
                + " · " + name.getText());
        back.setDisable(starting);
        next.setDefaultButton(step < 2);
        start.setDefaultButton(step == 2);
        next.setDisable(starting || !validWorld() || step == 1 && !validName());
        start.setDisable(starting || !validWorld() || !validName());
        error.setText(starting ? i18n.get(GameMenu.setupGenerating)
                : !validWorld() ? i18n.get(GameMenu.setupGeneratedSeedError)
                        : step == 1 && !validName()
                                ? i18n.get(GameMenu.setupNameError)
                                : "");
    }

    private void goBack() {
        if (starting) {
            return;
        }
        if (step > 0) {
            step--;
            refresh();
        } else {
            eventBus.post(new ShowScreenEvent(Screen.MENU));
        }
    }

    private void startGame() {
        if (starting || step != 2 || !validWorld() || !validName()) {
            return;
        }
        final String playerName = Player.normalizeDisplayName(name.getText());
        final EuropeanNation nation = EuropeanNation.values()[nations
                .getSelectionModel().getSelectedIndex()];
        final Difficulty difficulty = difficulties.getValue();
        if (!isGenerated()) {
            applicationController.startNewFreeGame(selectedMap, playerName,
                    difficulty, nation, selectedGoals());
            return;
        }
        final GeneratedWorldSettings settings = settings();
        starting = true;
        refresh();
        final List<FreePlayGoal> chosenGoals = selectedGoals();
        generation = new Task<ModelPo>() {
            @Override
            protected ModelPo call() {
                ModelPo world = GeneratedWorld.create(settings, nation,
                        difficulty);
                world.setFreePlayGoals(chosenGoals);
                return world;
            }
        };
        generation.setOnSucceeded(e -> {
            try {
                applicationController.startNewGeneratedGame(
                        generation.getValue(), playerName);
            } catch (IllegalArgumentException | IllegalStateException failure) {
                generationFailed();
            }
        });
        generation.setOnFailed(e -> generationFailed());
        final Thread thread = new Thread(generation, "world-generation");
        thread.setDaemon(true);
        thread.start();
    }

    private List<FreePlayGoal> selectedGoals() {
        java.util.ArrayList<FreePlayGoal> goals = new java.util.ArrayList<>();
        if (independence.isSelected())
            goals.add(FreePlayGoal.INDEPENDENCE);
        if (congress.isSelected())
            goals.add(FreePlayGoal.CONGRESS);
        if (domination.isSelected())
            goals.add(FreePlayGoal.DOMINATION);
        return List.copyOf(goals);
    }

    private void generationFailed() {
        starting = false;
        refresh();
        error.setText(i18n.get(GameMenu.setupGeneratedFailed));
    }

    private String mapName(FreePlayMap map) {
        return i18n.get(new GameMenu[] { GameMenu.setupMapOriginal,
                GameMenu.setupMapTwoIslands, GameMenu.setupMapRivalExpedition,
                GameMenu.setupMapReference, GameMenu.setupMapNorthAmerica }[map
                        .ordinal()]);
    }

    private List<String> nationNames() {
        return List.of(i18n.get(GameMenu.setupNationDutch),
                i18n.get(GameMenu.setupNationFrench),
                i18n.get(GameMenu.setupNationEnglish),
                i18n.get(GameMenu.setupNationSpanish));
    }

    private String sizeName(GeneratedMapSize size) {
        if (size == null) {
            return "";
        }
        return i18n
                .get(new GameMenu[] { GameMenu.setupSmall, GameMenu.setupMedium,
                        GameMenu.setupLarge, GameMenu.setupHuge }[size
                                .ordinal()])
                + " · " + size.getWidth() + " × " + size.getHeight();
    }

    private String layoutName(GeneratedLandLayout layout) {
        return layout == null ? ""
                : i18n.get(new GameMenu[] { GameMenu.setupOneLand,
                        GameMenu.setupBigIslands,
                        GameMenu.setupArchipelago }[layout.ordinal()]);
    }

    private static <T> StringConverter<T> converter(
            java.util.function.Function<T, String> label) {
        return new StringConverter<T>() {
            @Override
            public String toString(T value) {
                return value == null ? "" : label.apply(value);
            }

            @Override
            public T fromString(String value) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override
    public void updateLanguage(I18n language) {
        calendarIntro.setText(i18n.get(Loc.expeditionCalendarIntro));
        final int nationIndex = nations.getSelectionModel().getSelectedIndex();
        preparedWorlds.setText(language.get(GameMenu.setupPreparedWorlds));
        randomWorld.setText(language.get(GameMenu.setupRandomWorld));
        mapChoices.forEach((map, choice) -> {
            choice.setText(mapName(map));
            choice.setAccessibleText(mapName(map));
        });
        nations.getItems().setAll(nationNames());
        nations.getSelectionModel().select(Math.max(0, nationIndex));
        independence.setText(language.get(GameMenu.setupGoalIndependence));
        congress.setText(language.get(GameMenu.setupGoalCongress));
        domination.setText(language.get(GameMenu.setupGoalDomination));
        holder.setTitle(language.get(GameMenu.setupTitle));
        sizeLabel.setText(language.get(GameMenu.setupSize));
        layoutLabel.setText(language.get(GameMenu.setupLayout));
        seedLabel.setText(language.get(GameMenu.setupGeneratedSeed));
        difficultyLabel.setText(language.get(Loc.difficulty));
        nationLabel.setText(language.get(GameMenu.setupNation));
        nameLabel.setText(language.get(GameMenu.setupPlayerName));
        name.setPromptText(language.get(GameMenu.setupNamePrompt));
        next.setText(language.get(GameMenu.setupNext));
        start.setText(language.get(GameMenu.setupStart));
        back.setText(language.get(GameMenu.buttonBack));
        newSeed.setText(language.get(GameMenu.setupNewSeed));
        sizes.setConverter(converter(this::sizeName));
        layouts.setConverter(converter(this::layoutName));
        difficulties
                .setConverter(converter(localizationHelper::getDifficultyName));
        updateNation();
        refresh();
    }
}
