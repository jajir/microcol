package org.akropia.gui.screen.europe;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

/** A paper section with a flexible rule and optional controls on its right. */
final class HarborHeading extends HBox {

    HarborHeading(final Label title, final Node... actions) {
        super(12);
        setAlignment(Pos.CENTER_LEFT);
        title.getStyleClass().add("harbor-heading");
        title.setMinWidth(Region.USE_PREF_SIZE);
        final Region rule = new Region();
        rule.getStyleClass().add("harbor-rule");
        setHgrow(rule, Priority.ALWAYS);
        getChildren().addAll(title, rule);
        getChildren().addAll(actions);
    }
}
