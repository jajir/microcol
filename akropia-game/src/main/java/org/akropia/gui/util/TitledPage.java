package org.akropia.gui.util;

import com.google.common.base.Preconditions;
import com.google.inject.Inject;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;

/**
 * Provide centered content panel with title. Content panel is usually used for
 * menu. Content of title page will be encapsulated in panel with css
 * 'titled-content'.
 */
public final class TitledPage implements JavaFxComponent {

    public static final String MAIN_TITLE_STYLE_CLASS = "main-title";

    private final StackPane mainPanel;

    private final Label title;

    private final HBox box;

    @Inject
    TitledPage() {
        title = new Label("[not defined]");
        title.getStyleClass().add(MAIN_TITLE_STYLE_CLASS);

        box = new HBox();
        box.getStyleClass().add("titled-content");

        mainPanel = new StackPane();
        mainPanel.getChildren().add(title);
        mainPanel.getChildren().add(box);
    }

    public void setContent(final JavaFxComponent menuPanel) {
        Preconditions.checkNotNull(menuPanel);
        box.getChildren().clear();
        box.getChildren().add(menuPanel.getContent());
    }

    public void setTitle(final String menuTitle) {
        title.setText(menuTitle);
    }

    /**
     * Align the actual letters, including descenders, rather than the label.
     */
    public void alignTitleBottom(final Region viewport, final double bottom) {
        alignTitleBottom(title, viewport, bottom);
    }

    public static void alignTitleBottom(final Label title,
            final Region viewport, final double bottom) {
        title.translateYProperty().bind(viewport.heightProperty().divide(-2)
                .add(bottom).subtract(titleBottomFromCenter(title)));
    }

    static DoubleBinding titleBottomFromCenter(final Label title) {
        final Text letters = new Text();
        letters.setBoundsType(TextBoundsType.VISUAL);
        letters.textProperty().bind(title.textProperty());
        letters.fontProperty().bind(title.fontProperty());
        return Bindings.createDoubleBinding(
                () -> title.getBaselineOffset() - title.getHeight() / 2
                        + letters.getLayoutBounds().getMaxY(),
                title.heightProperty(), letters.layoutBoundsProperty());
    }

    @Override
    public Region getContent() {
        return mainPanel;
    }

}
