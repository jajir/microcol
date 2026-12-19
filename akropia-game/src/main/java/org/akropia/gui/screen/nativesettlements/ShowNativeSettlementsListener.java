package org.akropia.gui.screen.nativesettlements;

import org.akropia.gui.screen.GameFeatureVisibility;
import org.akropia.gui.screen.GameFeatureVisibility.Feature;
import org.akropia.gui.event.ShowNativeSettlementsEvent;
import org.akropia.gui.util.Listener;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.Subscribe;
import com.google.inject.Inject;
import com.google.inject.Provider;

/**
 * Opens the native settlement details for the N shortcut.
 */
@Listener
public final class ShowNativeSettlementsListener {

    private final Provider<NativeSettlementsDialog> dialog;
    private final GameFeatureVisibility visibility;

    @Inject
    public ShowNativeSettlementsListener(
            final Provider<NativeSettlementsDialog> dialog,
            final GameFeatureVisibility visibility) {
        this.visibility = visibility;
        this.dialog = Preconditions.checkNotNull(dialog);
    }

    @Subscribe
    private void onShowNativeSettlements(
            final ShowNativeSettlementsEvent event) {
        if (visibility.isVisible(Feature.NATIVE_SETTLEMENTS)) {
            dialog.get().showAndWait();
        }
    }

}
