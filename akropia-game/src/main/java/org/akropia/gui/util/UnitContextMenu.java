package org.akropia.gui.util;

import org.akropia.gui.LocalizationHelper;
import org.akropia.model.Unit;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.layout.VBox;

/**
 * Shared non-interactive heading for orders on the map, in a colony and in
 * Europe.
 */
public final class UnitContextMenu extends ContextMenu {

    private final Label heading = new Label();
    private final SeparatorMenuItem separator = new SeparatorMenuItem();

    public UnitContextMenu() {
        getStyleClass().add("unit-actions-menu");
        // JavaFX includes disabled menu items in arrow navigation. Keep the
        // name together with the separator so the first stop is a command.
        final VBox header = new VBox(heading, separator.getContent());
        header.setId("unitContextTitle");
        header.setMouseTransparent(true);
        separator.setContent(header);
        clearCommands();
    }

    public void setUnit(final LocalizationHelper labels, final Unit unit) {
        labels.bindUnitName(heading.textProperty(), unit);
    }

    public void clearCommands() {
        getItems().setAll(separator);
    }
}
