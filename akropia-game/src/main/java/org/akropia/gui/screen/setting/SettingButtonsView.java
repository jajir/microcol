package org.akropia.gui.screen.setting;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.shortcut.ShortcutText;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.screen.menu.GameMenu;
import org.akropia.gui.preferences.ContextualHelpMode;
import org.akropia.gui.preferences.GamePreferences;
import org.akropia.gui.util.InGamePage;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.UpdatableLanguage;
import org.akropia.i18n.I18n;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

@Singleton
public class SettingButtonsView implements JavaFxComponent, UpdatableLanguage {

    public static final String BUTTON_BACK_ID = "buttonBack";

    public static final String BUTTON_SHORTCUTS_ID = "settingKeyboardShortcuts";

    private final Logger logger = LoggerFactory
            .getLogger(SettingButtonsView.class);

    private final Button buttonBack;

    private final VBox buttonsBox;

    private final SettingLanguageView settingLanguageView;
    private final SettingShowGridView settingShowGridView;
    private final SettingShowFightAdvisorView settingShowFightAdvisorView;
    private final SettingVolumeView settingVolumeView;
    private final SettingAnimationSpeedView settingAnimationSpeedView;
    private final SettingMapScrollSpeedView settingMapScrollSpeedView;
    private final SettingMapScrollSensitivityView settingMapScrollSensitivityView;
    private final SettingVersionView settingVersionView;
    private final CheckBox autosaveCheckBox;
    private final CheckBox turnSummaryCheckBox;
    private final CheckBox openEuropeCheckBox;
    private final Label helpCaption = new Label();
    private final ToggleGroup helpModes = new ToggleGroup();
    private final RadioButton helpGuide = helpChoice("settingHelpGuide",
            ContextualHelpMode.GUIDE);
    private final RadioButton helpAll = helpChoice("settingHelpAll",
            ContextualHelpMode.ALL);
    private final RadioButton helpProblems = helpChoice("settingHelpProblems",
            ContextualHelpMode.PROBLEMS_ONLY);
    private final RadioButton helpOff = helpChoice("settingHelpOff",
            ContextualHelpMode.OFF);
    private final CheckBox developerCheckBox;
    private final Button shortcutsButton;

    @Inject
    SettingButtonsView(final SettingLanguageView settingLanguageView,
            final SettingShowGridView settingShowGridView,
            final SettingShowFightAdvisorView settingShowFightAdvisorView,
            final SettingVolumeView settingVolumeView,
            final SettingAnimationSpeedView settingAnimationSpeedView,
            final SettingMapScrollSpeedView settingMapScrollSpeedView,
            final SettingMapScrollSensitivityView settingMapScrollSensitivityView,
            final SettingVersionView settingVersionView,
            final GamePreferences gamePreferences, final I18n i18n,
            final org.akropia.gui.preferences.DeveloperMode developerMode) {
        shortcutsButton = ActionButtons.button(ButtonIcon.SETTINGS);
        shortcutsButton.setId(BUTTON_SHORTCUTS_ID);
        this.settingMapScrollSensitivityView = settingMapScrollSensitivityView;
        this.settingMapScrollSpeedView = settingMapScrollSpeedView;
        this.settingLanguageView = Preconditions
                .checkNotNull(settingLanguageView);
        this.settingShowGridView = Preconditions
                .checkNotNull(settingShowGridView);
        this.settingShowFightAdvisorView = Preconditions
                .checkNotNull(settingShowFightAdvisorView);
        this.settingVolumeView = Preconditions.checkNotNull(settingVolumeView);
        this.settingAnimationSpeedView = Preconditions
                .checkNotNull(settingAnimationSpeedView);
        this.settingVersionView = Preconditions
                .checkNotNull(settingVersionView);
        autosaveCheckBox = new CheckBox();
        autosaveCheckBox.setId("autosaveEnabled");
        autosaveCheckBox.setSelected(gamePreferences.isAutosaveEnabled());
        autosaveCheckBox.setOnAction(event -> gamePreferences
                .setAutosaveEnabled(autosaveCheckBox.isSelected()));
        turnSummaryCheckBox = new CheckBox();
        turnSummaryCheckBox.setId("settingTurnSummary");
        turnSummaryCheckBox.setSelected(gamePreferences.isShowTurnSummary());
        turnSummaryCheckBox.setOnAction(event -> gamePreferences
                .setShowTurnSummary(turnSummaryCheckBox.isSelected()));
        openEuropeCheckBox = new CheckBox();
        openEuropeCheckBox.setId("settingOpenEuropeOnArrival");
        openEuropeCheckBox.setSelected(gamePreferences.isOpenEuropeOnArrival());
        openEuropeCheckBox.setOnAction(event -> gamePreferences
                .setOpenEuropeOnArrival(openEuropeCheckBox.isSelected()));

        helpCaption.setId("settingContextualHelpCaption");
        final HBox helpRow = new HBox(helpCaption, helpGuide, helpAll,
                helpProblems, helpOff);
        SettingRow.align(helpRow, helpCaption);
        final ContextualHelpMode mode = gamePreferences.getContextualHelpMode();
        helpModes.getToggles().stream().filter(t -> t.getUserData() == mode)
                .findFirst().ifPresent(helpModes::selectToggle);
        helpModes.selectedToggleProperty()
                .addListener((property, before, after) -> {
                    if (after != null) {
                        gamePreferences.setContextualHelpMode(
                                (ContextualHelpMode) after.getUserData());
                    }
                });

        developerCheckBox = new CheckBox();
        developerCheckBox.setId("settingDeveloperMode");
        developerCheckBox.setSelected(developerMode.isEnabled());
        developerCheckBox.setOnAction(event -> {
            try {
                developerMode.setEnabled(developerCheckBox.isSelected());
            } finally {
                developerCheckBox.setSelected(developerMode.isEnabled());
            }
        });
        developerMode.enabledProperty().addListener((property, before,
                after) -> developerCheckBox.setSelected(after));
        final VBox developerSection = new VBox(4,
                SettingRow.check(developerCheckBox));
        developerSection.setId("developerSettings");
        buttonBack = ActionButtons.button(ButtonIcon.BACK);
        buttonBack.setId(BUTTON_BACK_ID);

        buttonsBox = new VBox();
        buttonsBox.getStyleClass().add("game-menu-inner");
        buttonsBox.getStyleClass().add("settings-controls");
        buttonsBox.getChildren().add(settingLanguageView.getContent());
        buttonsBox.getChildren().add(settingShowGridView.getContent());
        buttonsBox.getChildren().add(settingShowFightAdvisorView.getContent());
        buttonsBox.getChildren().add(SettingRow.check(autosaveCheckBox));
        buttonsBox.getChildren().add(SettingRow.check(turnSummaryCheckBox));
        buttonsBox.getChildren().add(SettingRow.check(openEuropeCheckBox));
        buttonsBox.getChildren().add(helpRow);
        buttonsBox.getChildren().add(settingVolumeView.getContent());
        buttonsBox.getChildren().add(settingAnimationSpeedView.getContent());
        buttonsBox.getChildren().add(settingMapScrollSpeedView.getContent());
        buttonsBox.getChildren()
                .add(settingMapScrollSensitivityView.getContent());
        final javafx.scene.layout.HBox shortcutsRow = new javafx.scene.layout.HBox(
                new javafx.scene.control.Label(), shortcutsButton);
        SettingRow.align(shortcutsRow,
                (javafx.scene.control.Label) shortcutsRow.getChildren().get(0));
        buttonsBox.getChildren().add(shortcutsRow);
        buttonsBox.getChildren().add(developerSection);
        buttonsBox.getChildren().add(settingVersionView.getContent());

        updateLanguage(i18n);
    }

    private RadioButton helpChoice(final String id,
            final ContextualHelpMode mode) {
        final RadioButton choice = new RadioButton();
        choice.setId(id);
        choice.setUserData(mode);
        choice.setToggleGroup(helpModes);
        return choice;
    }

    void bindStatusHints(final InGamePage page) {
        page.bindStatusHint(helpCaption);
        page.bindStatusHint(helpGuide);
        page.bindStatusHint(helpAll);
        page.bindStatusHint(helpProblems);
        page.bindStatusHint(helpOff);
    }

    void onOpenShortcuts(final Runnable open) {
        shortcutsButton.setOnAction(event -> open.run());
    }

    @Override
    public Region getContent() {
        return buttonsBox;
    }

    @Override
    public void updateLanguage(final I18n i18n) {
        logger.debug("Current language is: {}", i18n);
        shortcutsButton.setText(i18n.get(ShortcutText.open));
        buttonBack.setText(i18n.get(GameMenu.buttonBack));
        developerCheckBox.setText(i18n.get(GameMenu.settingDeveloperMode));
        this.settingLanguageView.updateLanguage(i18n);
        this.settingShowGridView.updateLanguage(i18n);
        this.settingShowFightAdvisorView.updateLanguage(i18n);
        autosaveCheckBox.setText(i18n.get(GameMenu.settingAutosave));
        turnSummaryCheckBox.setText(i18n.get(GameMenu.settingTurnSummary));
        openEuropeCheckBox
                .setText(i18n.get(GameMenu.settingOpenEuropeOnArrival));
        helpCaption.setText(i18n.get(GameMenu.settingContextualHelp));
        helpCaption.setAccessibleText(
                i18n.get(GameMenu.settingContextualHelpHint));
        helpGuide.setText(i18n.get(GameMenu.settingHelpGuide));
        helpGuide.setAccessibleText(i18n.get(GameMenu.settingHelpGuideHint));
        helpAll.setText(i18n.get(GameMenu.settingHelpAll));
        helpAll.setAccessibleText(i18n.get(GameMenu.settingHelpAllHint));
        helpProblems.setText(i18n.get(GameMenu.settingHelpProblems));
        helpProblems
                .setAccessibleText(i18n.get(GameMenu.settingHelpProblemsHint));
        helpOff.setText(i18n.get(GameMenu.settingHelpOff));
        helpOff.setAccessibleText(i18n.get(GameMenu.settingHelpOffHint));
        this.settingVolumeView.updateLanguage(i18n);
        this.settingAnimationSpeedView.updateLanguage(i18n);
        this.settingMapScrollSpeedView.updateLanguage(i18n);
        this.settingMapScrollSensitivityView.updateLanguage(i18n);
        this.settingVersionView.updateLanguage(i18n);
    }

    /**
     * @return the buttonBack
     */
    public Button getButtonBack() {
        return buttonBack;
    }

}
