package org.akropia.gui.util;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

/** Shared heading and actions for every in-game screen. */
public final class GameScreenHeader extends StackPane {

    // A toolbar button is 57 px high, with its bottom stroke 2 px inside.
    private static final double BUTTON_BOTTOM_FROM_CENTER = 57.0 / 2 - 2;

    private Label title;
    private final HBox content = new HBox();

    public GameScreenHeader() {
        getStyleClass().add("screen-toolbar");
        content.getStyleClass().add("game-bar-content");
        // The toolbar owns its height; FlowPane's minimum at a narrow width
        // must not expand an invisible input surface over the map.
        content.setMinHeight(0);
        getChildren().add(content);
        setTitle(new Label());
    }

    public Label getTitle() {
        return title;
    }

    public void setTitle(final Label heading) {
        if (title != null) {
            title.translateYProperty().unbind();
            content.getChildren().remove(title);
        }
        title = heading;
        title.getStyleClass().add("screen-title");
        title.setWrapText(false);
        title.setMinWidth(0);
        title.translateYProperty().bind(TitledPage.titleBottomFromCenter(title)
                .negate().add(BUTTON_BOTTOM_FROM_CENTER));
        title.visibleProperty().bind(title.textProperty().isNotEmpty());
        title.managedProperty().bind(title.visibleProperty());
        content.getChildren().add(0, title);
    }

    public void setActions(final Node actions) {
        content.getChildren().setAll(title, actions);
        actions.getStyleClass().add("screen-actions");
        HBox.setHgrow(actions, Priority.ALWAYS);
        if (actions instanceof Region) {
            ((Region) actions).setMinWidth(0);
            ((Region) actions).setMinHeight(0);
            ((Region) actions).setMaxWidth(Double.MAX_VALUE);
        }
    }

    public double getHeadingWidth() {
        return title.isManaged()
                ? Math.min(title.prefWidth(-1), title.maxWidth(-1))
                        + content.getSpacing()
                : 0;
    }
}
