package org.akropia.gui.preferences;

import java.awt.Rectangle;
import java.util.Locale;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.gson.JsonElement;

/**
 * Object representing Akropia setting.
 */
public class Setting {

    /**
     * Current setting file version.
     */
    final static String CURRENT_VERSION = "1.0";

    private Rectangle mainFramePosition;

    private int mainFrameState;

    private Locale locale;

    /**
     * Music volume; the JSON name predates the effects volume.
     */
    private Integer volume;

    private Integer effectsVolume;

    private Integer animationSpeed;

    private Integer mapScrollSpeed;
    private Integer mapScrollSensitivity;

    private boolean showGrid;

    private boolean developerMode;

    private boolean showFightAdvisor;

    private Boolean autosaveEnabled;

    private Boolean turnSummaryEnabled;

    private Boolean openEuropeOnArrival;

    private ContextualHelpMode contextualHelpMode;

    private String version;

    private String gameInProgressSaveFile;

    /**
     * Player's keyboard shortcut deviations by platform and action. Kept as raw
     * JSON, so an unreadable entry never discards the other settings; see
     * {@link GamePreferences#getShortcutOverrides(String)}.
     */
    private JsonElement keyboardShortcuts;

    /**
     * Independent copy, so a remembered setting cannot be changed by callers.
     *
     * @return copy with the same values
     */
    Setting copy() {
        final Setting out = new Setting();
        out.mainFramePosition = mainFramePosition == null ? null
                : new Rectangle(mainFramePosition);
        out.mainFrameState = mainFrameState;
        out.locale = locale;
        out.volume = volume;
        out.effectsVolume = effectsVolume;
        out.animationSpeed = animationSpeed;
        out.mapScrollSpeed = mapScrollSpeed;
        out.mapScrollSensitivity = mapScrollSensitivity;
        out.showGrid = showGrid;
        out.developerMode = developerMode;
        out.showFightAdvisor = showFightAdvisor;
        out.autosaveEnabled = autosaveEnabled;
        out.turnSummaryEnabled = turnSummaryEnabled;
        out.openEuropeOnArrival = openEuropeOnArrival;
        out.contextualHelpMode = contextualHelpMode;
        out.version = version;
        out.gameInProgressSaveFile = gameInProgressSaveFile;
        out.keyboardShortcuts = keyboardShortcuts == null ? null
                : keyboardShortcuts.deepCopy();
        return out;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(mainFramePosition, mainFrameState, locale,
                volume, effectsVolume, animationSpeed, mapScrollSpeed,
                mapScrollSensitivity, showGrid, developerMode, showFightAdvisor,
                version, gameInProgressSaveFile, autosaveEnabled,
                turnSummaryEnabled, openEuropeOnArrival, contextualHelpMode,
                keyboardShortcuts);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Setting other = (Setting) obj;
        return Objects.equal(this.mainFramePosition, other.mainFramePosition)
                && Objects.equal(this.mainFrameState, other.mainFrameState)
                && Objects.equal(this.locale, other.locale)
                && Objects.equal(this.volume, other.volume)
                && Objects.equal(this.effectsVolume, other.effectsVolume)
                && Objects.equal(this.animationSpeed, other.animationSpeed)
                && Objects.equal(this.mapScrollSpeed, other.mapScrollSpeed)
                && Objects.equal(this.mapScrollSensitivity,
                        other.mapScrollSensitivity)
                && Objects.equal(this.showGrid, other.showGrid)
                && this.developerMode == other.developerMode
                && Objects.equal(this.showFightAdvisor, other.showFightAdvisor)
                && Objects.equal(this.autosaveEnabled, other.autosaveEnabled)
                && Objects.equal(this.turnSummaryEnabled,
                        other.turnSummaryEnabled)
                && Objects.equal(this.openEuropeOnArrival,
                        other.openEuropeOnArrival)
                && this.contextualHelpMode == other.contextualHelpMode
                && Objects.equal(this.version, other.version)
                && Objects.equal(this.gameInProgressSaveFile,
                        other.gameInProgressSaveFile)
                && Objects.equal(this.keyboardShortcuts,
                        other.keyboardShortcuts);

    }

    @Override
    public String toString() {
        return MoreObjects.toStringHelper(Setting.class)
                .add("mainFramePosition", mainFramePosition)
                .add("mainFrameState", mainFrameState).add("locale", locale)
                .add("volume", volume).add("effectsVolume", effectsVolume)
                .add("animationSpeed", animationSpeed).add("showGrid", showGrid)
                .add("developerMode", developerMode)
                .add("showFightAdvisor", showFightAdvisor)
                .add("autosaveEnabled", autosaveEnabled)
                .add("turnSummaryEnabled", turnSummaryEnabled)
                .add("openEuropeOnArrival", openEuropeOnArrival)
                .add("contextualHelpMode", contextualHelpMode)
                .add("version", version)
                .add("gameInProgressSaveFile", gameInProgressSaveFile)
                .add("keyboardShortcuts", keyboardShortcuts).toString();
    }

    public Rectangle getMainFramePosition() {
        return mainFramePosition;
    }

    public void setMainFramePosition(Rectangle mainFramePosition) {
        this.mainFramePosition = mainFramePosition;
    }

    public int getMainFrameState() {
        return mainFrameState;
    }

    public void setMainFrameState(int mainFrameState) {
        this.mainFrameState = mainFrameState;
    }

    public Locale getLocale() {
        return locale;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public Integer getVolume() {
        return volume;
    }

    public void setVolume(Integer volume) {
        this.volume = volume;
    }

    /**
     * Missing value means a setting saved before the separate effects volume;
     * see {@link GamePreferences#getEffectsVolume()}.
     *
     * @return saved effects volume or <code>null</code>
     */
    public Integer getEffectsVolume() {
        return effectsVolume;
    }

    public void setEffectsVolume(Integer effectsVolume) {
        this.effectsVolume = effectsVolume;
    }

    public Integer getMapScrollSensitivity() {
        return mapScrollSensitivity;
    }

    public void setMapScrollSensitivity(final int sensitivity) {
        mapScrollSensitivity = sensitivity;
    }

    public Integer getMapScrollSpeed() {
        return mapScrollSpeed;
    }

    public void setMapScrollSpeed(final Integer speed) {
        mapScrollSpeed = speed;
    }

    public Integer getAnimationSpeed() {
        return animationSpeed;
    }

    public void setAnimationSpeed(Integer animationSpeed) {
        this.animationSpeed = animationSpeed;
    }

    public boolean isDeveloperMode() {
        return developerMode;
    }

    public void setDeveloperMode(final boolean enabled) {
        developerMode = enabled;
    }

    public boolean isShowGrid() {
        return showGrid;
    }

    public void setShowGrid(boolean showGrid) {
        this.showGrid = showGrid;
    }

    public boolean isShowFightAdvisor() {
        return showFightAdvisor;
    }

    public void setShowFightAdvisor(boolean showFightAdvisor) {
        this.showFightAdvisor = showFightAdvisor;
    }

    public boolean isAutosaveEnabled() {
        return autosaveEnabled == null || autosaveEnabled;
    }

    public void setAutosaveEnabled(final boolean enabled) {
        autosaveEnabled = enabled;
    }

    /**
     * Missing value means the routine summary is shown, as in a new game.
     *
     * @return <code>true</code> when the routine turn summary is shown
     */
    public boolean isTurnSummaryEnabled() {
        return turnSummaryEnabled == null || turnSummaryEnabled;
    }

    public void setTurnSummaryEnabled(final boolean enabled) {
        turnSummaryEnabled = enabled;
    }

    /**
     * Missing value means the report does not open Europe by itself.
     *
     * @return <code>true</code> when a Europe arrival opens Europe
     *         automatically
     */
    public boolean isOpenEuropeOnArrival() {
        return openEuropeOnArrival != null && openEuropeOnArrival;
    }

    public void setOpenEuropeOnArrival(final boolean enabled) {
        openEuropeOnArrival = enabled;
    }

    public ContextualHelpMode getContextualHelpMode() {
        return contextualHelpMode == null ? ContextualHelpMode.GUIDE
                : contextualHelpMode;
    }

    public void setContextualHelpMode(final ContextualHelpMode mode) {
        contextualHelpMode = java.util.Objects.requireNonNull(mode);
    }

    public String getGameInProgressSaveFile() {
        return gameInProgressSaveFile;
    }

    public void setGameInProgressSaveFile(String gameInProgressSaveFile) {
        this.gameInProgressSaveFile = gameInProgressSaveFile;
    }

    public JsonElement getKeyboardShortcuts() {
        return keyboardShortcuts;
    }

    public void setKeyboardShortcuts(final JsonElement keyboardShortcuts) {
        this.keyboardShortcuts = keyboardShortcuts;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

}
