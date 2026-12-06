package org.akropia.gui.event.model;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.akropia.diagnostics.DiagnosticLog;
import org.akropia.gui.FileSelectingService;
import org.akropia.gui.dialog.PersistingService;
import org.akropia.gui.preferences.GamePreferences;
import org.akropia.i18n.I18n;
import org.akropia.model.Location;
import org.akropia.model.Player;
import org.akropia.model.game.GameModel;
import org.akropia.model.game.GameModelDao;
import org.akropia.model.game.po.GameModelPoDao;
import org.akropia.model.game.po.PersistingTool;
import org.akropia.model.game.po.SavedGames;

import com.google.common.eventbus.EventBus;
import com.google.inject.Guice;
import com.google.inject.Injector;

/**
 * The shared leave rule knows when the live game is safely saved, and turn
 * snapshots establish that state only after a complete write (R-0387, R-0388).
 */
class SaveStatePolicyTest {
    private static final String THRIVE = "/maps/fixture-developed-world.akropia";

    @TempDir
    Path directory;

    private final GameModelController current = mock(GameModelController.class);

    private final GamePreferences preferences = mock(GamePreferences.class);

    private final FileSelectingService files = mock(FileSelectingService.class);

    private GameModelDao games;

    private PersistingTool paths;

    private SavedGames saves;

    private PersistingService service;

    private GameModel game;

    private boolean ready = true;

    private String continueFile;

    @BeforeEach
    void prepare() throws Exception {
        final Injector injector = Guice.createInjector();
        games = injector.getInstance(GameModelDao.class);
        final DiagnosticLog diagnostics = new DiagnosticLog(
                directory.resolve("logs"), "test-build");
        final GameController controller = new GameController(current, games,
                new EventBus(), diagnostics);
        final File root = Files.createDirectories(directory.resolve("home"))
                .toFile();
        paths = new PersistingTool() {
            @Override
            public File getRootSaveDirectory() {
                return root;
            }
        };
        saves = new SavedGames(paths, new GameModelPoDao());
        game = games.loadFromClassPath(THRIVE, new EventBus());
        when(current.getGameModel()).thenAnswer(invocation -> game);
        when(current.getModel()).thenAnswer(invocation -> game.getModel());
        when(current.isGameModelReady()).thenAnswer(invocation -> ready);
        when(current.isHumanTurnReady()).thenAnswer(invocation -> ready);
        doAnswer(invocation -> {
            game = invocation.getArgument(0);
            return null;
        }).when(current).setAndStartModel(any());
        doAnswer(invocation -> {
            continueFile = invocation.getArgument(0);
            return null;
        }).when(preferences).setGameInProgressSaveFile(anyString());
        when(preferences.getGameInProgressSaveFile())
                .thenAnswer(invocation -> Optional.ofNullable(continueFile));
        when(preferences.isAutosaveEnabled()).thenReturn(true);
        service = new PersistingService(controller, new EventBus(), paths,
                files, current, diagnostics, saves, null, mock(I18n.class),
                preferences, Runnable::run);
    }

    @Test
    void menuLoadAvailabilityTracksCatalogueFiles() throws Exception {
        assertFalse(service.hasSavedGames());
        final Path folder = paths.getSaveDirectory().toPath();
        Files.writeString(folder.resolve("notes.txt"), "not a save");
        Files.createDirectory(folder.resolve("folder.akropia"));
        assertFalse(service.hasSavedGames());
        final Path save = folder.resolve("broken.akropia");
        Files.writeString(save, "broken save remains visible for diagnosis");
        assertTrue(service.hasSavedGames());
        Files.delete(save);
        assertFalse(service.hasSavedGames());
    }

    @Test
    void unavailableSaveFolderKeepsLoadReachableWithoutOpeningADialog()
            throws Exception {
        final Path folder = paths.getSaveDirectory().toPath();
        Files.delete(folder);
        Files.writeString(folder, "obstruction");
        assertTrue(service.hasSavedGames());
        verify(current, never()).showSaveFolderUnavailable();
    }

    private void checkpoint() {
        service.checkpoint(game.getModel(), true);
    }

    private List<File> snapshots() {
        return saves.turnSnapshots();
    }

    private Player human() {
        return game.getModel().getPlayers().stream().filter(Player::isHuman)
                .findFirst().orElseThrow();
    }

    @Test
    void turnSnapshotSavesTheGameOnceAndBecomesContinue() {
        assertFalse(service.isProgressSaved());

        checkpoint();

        assertEquals(1, snapshots().size());
        assertEquals(snapshots().get(0).getAbsolutePath(), continueFile);
        assertTrue(service.isProgressSaved());
        // A repeated notice of the same boundary writes nothing new.
        checkpoint();
        assertEquals(1, snapshots().size());
    }

    @Test
    void viewChangesAndRejectedActionsKeepTheGameSaved() {
        checkpoint();

        game.getModel().setFocusedField(Location.of(3, 4));
        assertTrue(service.isProgressSaved());
        assertThrows(IllegalArgumentException.class,
                () -> human().setDisplayName(""));
        assertTrue(service.isProgressSaved());

        // A successful change without movement is unsaved progress.
        human().setDisplayName("Governor");
        assertFalse(service.isProgressSaved());
    }

    @Test
    void removedSnapshotNoLongerProtectsTheGame() throws Exception {
        checkpoint();

        Files.delete(snapshots().get(0).toPath());

        assertFalse(service.isProgressSaved());
    }

    @Test
    void incompleteTurnIsNeverSafelySaved() {
        checkpoint();
        ready = false;

        assertFalse(service.isProgressSaved());
    }

    @Test
    void newGameIsSavedOnlyByASuccessfulInitialSnapshot() {
        when(preferences.isAutosaveEnabled()).thenReturn(false);
        service.checkpointNewGame();
        assertEquals(List.of(), snapshots());
        assertFalse(service.isProgressSaved());

        when(preferences.isAutosaveEnabled()).thenReturn(true);
        service.checkpointNewGame();
        assertEquals(1, snapshots().size());
        assertTrue(service.isProgressSaved());
    }

    @Test
    void failedAutosaveKeepsContinueAndTheUnsavedStatus() throws Exception {
        final File loaded = directory.resolve("loaded.akropia").toFile();
        games.saveGame(loaded, game, SavedGames.Kind.MANUAL, null, null);
        continueFile = loaded.getAbsolutePath();
        ready = false;
        service.continueGame();
        ready = true;
        assertTrue(service.isProgressSaved());
        human().setDisplayName("Governor");
        Files.writeString(
                paths.getRootSaveDirectory().toPath().resolve("saves"),
                "not a folder");

        checkpoint();

        verify(current).showRecoverySaveFailure();
        assertEquals(loaded.getAbsolutePath(), continueFile);
        assertFalse(paths.getRootSaveDirectory().toPath()
                .resolve("latest-turn.akropia").toFile().exists());
        assertFalse(service.isProgressSaved());
    }

    @Test
    void loadedGameIsSavedWithoutRewritingItsFile() throws Exception {
        final File loaded = directory.resolve("loaded.akropia").toFile();
        games.saveGame(loaded, game, SavedGames.Kind.MANUAL, null, null);
        final byte[] bytes = Files.readAllBytes(loaded.toPath());
        final GameModel before = game;
        continueFile = loaded.getAbsolutePath();
        ready = false;

        service.continueGame();
        ready = true;

        assertNotSame(before, game);
        assertTrue(service.isProgressSaved());
        assertArrayEquals(bytes, Files.readAllBytes(loaded.toPath()));
        assertEquals(List.of(), snapshots());
        human().setDisplayName("Governor");
        assertFalse(service.isProgressSaved());
    }

    @Test
    void exportReportsSuccessOnlyForAWrittenFile() throws Exception {
        assertFalse(service.saveModel(game.getModel()),
                "A closed file chooser is no save");
        assertFalse(service.isProgressSaved());

        final File exported = directory.resolve("exported.akropia").toFile();
        when(files.saveFile(any(File.class), anyString())).thenReturn(exported);

        assertTrue(service.saveModel(game.getModel()));
        assertTrue(service.isProgressSaved());
        assertFalse(
                paths.getRootSaveDirectory().toPath()
                        .resolve("autosave.akropia").toFile().exists(),
                "No recovery file replaces the chosen destination");
    }

    @Test
    void failedLoadKeepsTheGameAndItsSavedState() throws Exception {
        checkpoint();
        final GameModel before = game;
        final Path broken = directory.resolve("broken.akropia");
        Files.writeString(broken, "{");
        continueFile = broken.toString();

        service.continueGame();

        verify(current).showInvalidSavedGame();
        assertSame(before, game);
        assertTrue(service.isProgressSaved());
        assertEquals("{", Files.readString(broken));
    }
}
