package org.akropia.gui.screen;

import java.util.EnumMap;

import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.util.Listener;
import org.akropia.model.Model;
import org.akropia.model.Player;
import org.akropia.model.Unit;
import org.akropia.model.event.ColonyWasCapturedEvent;
import org.akropia.model.event.ColonyWasFoundEvent;
import org.akropia.model.event.GameStartedEvent;
import org.akropia.model.event.TurnStartedEvent;
import org.akropia.model.event.UnitMoveFinishedEvent;
import org.akropia.model.game.GameModel;

import com.google.common.eventbus.Subscribe;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.application.Platform;
import javafx.beans.property.ReadOnlyBooleanWrapper;
import javafx.scene.Node;
import javafx.scene.control.ToggleButton;

/**
 * One disclosure policy for controls, keyboard navigation and searchable help.
 */
@Listener
@Singleton
public final class GameFeatureVisibility {

    public enum Feature {
        FOUNDING, COLONIES(true), KNOWLEDGE, COLONY_OVERVIEW(true),
        TRADE_ROUTES(true), DIPLOMACY(true), NATIVE_SETTLEMENTS, MILITARY(true),
        INDEPENDENCE(true);

        // Only transient conditions need memory once the feature has appeared.
        private final boolean remember;

        Feature() {
            this(false);
        }

        Feature(final boolean remember) {
            this.remember = remember;
        }
    }

    private final GameModelController controller;
    private final EnumMap<Feature, ReadOnlyBooleanWrapper> visible = new EnumMap<>(
            Feature.class);

    @Inject
    GameFeatureVisibility(final GameModelController controller) {
        this.controller = controller;
        for (final Feature feature : Feature.values()) {
            visible.put(feature, new ReadOnlyBooleanWrapper());
        }
    }

    public void bind(final Node control, final Feature feature) {
        control.visibleProperty().bind(visible.get(feature));
        control.managedProperty().bind(control.visibleProperty());
    }

    /** The JavaFX arrow-key traversal of a toggle group skips disabled tabs. */
    public void bind(final ToggleButton tab, final Feature feature) {
        bind((Node) tab, feature);
        tab.disableProperty().bind(tab.visibleProperty().not());
    }

    boolean canShow(final Screen screen) {
        return screen != Screen.CONGRESS || isVisible(Feature.KNOWLEDGE);
    }

    public boolean isVisible(final Feature feature) {
        return visible.get(feature).get();
    }

    @Subscribe
    private void onGameStarted(final GameStartedEvent event) {
        refresh();
    }

    @Subscribe
    private void onColonyFounded(final ColonyWasFoundEvent event) {
        refresh();
    }

    @Subscribe
    private void onColonyCaptured(final ColonyWasCapturedEvent event) {
        refresh();
    }

    @Subscribe
    private void onTurnStarted(final TurnStartedEvent event) {
        if (event.getPlayer().isHuman()) {
            refresh();
        }
    }

    @Subscribe
    private void onMoveFinished(final UnitMoveFinishedEvent event) {
        if (event.getUnit().getOwner().isHuman()) {
            refresh();
        }
    }

    /**
     * Also refresh at the navigation boundary after actions such as equipping a
     * unit.
     */
    void refresh() {
        if (!Platform.isFxApplicationThread()) {
            Platform.runLater(this::refresh);
            return;
        }
        final GameModel game = controller.getGameModel();
        if (game == null) {
            visible.values().forEach(value -> value.set(false));
            return;
        }
        final Player player = controller.getHumanPlayer();
        for (final Feature feature : Feature.values()) {
            final boolean known = feature.remember
                    && game.hasRevealedFeature(feature.name());
            final boolean show = known
                    || available(game.getModel(), player, feature);
            if (feature.remember && show && !known) {
                game.revealFeature(feature.name());
            }
            visible.get(feature).set(show);
        }
    }

    static boolean available(final Model model, final Player player,
            final Feature feature) {
        return switch (feature) {
        case KNOWLEDGE -> player.hasFoundedFirstColony();
        case FOUNDING ->
            player.hasFoundedFirstColony() || player.hasDiscoveredLand();
        case NATIVE_SETTLEMENTS ->
            !model.getNativeSettlementsKnownTo(player).isEmpty();
        case COLONIES ->
            player.hasFoundedFirstColony() || !player.getColonies().isEmpty();
        case COLONY_OVERVIEW -> player.getColonies().size() >= 2;
        case TRADE_ROUTES -> !model.getTradeRoutes(player).isEmpty()
                || player.getColonies().size() >= 2
                || player.getColonies().stream().anyMatch(colony -> model
                        .isOwnedCoastalPort(player, colony.getLocation()));
        case DIPLOMACY -> model.getPlayers().stream()
                .filter(other -> other != player && other.isColonialNation())
                .anyMatch(player::hasContactWith);
        case MILITARY ->
            player.getAllUnits().stream().anyMatch(Unit::canAttack);
        case INDEPENDENCE -> player.isDeclaredIndependence()
                || player.getNationalRebelSupport().isAtLeastPercent(1);
        };
    }
}
