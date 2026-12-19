package org.akropia.gui.screen.menu;

import java.util.List;

import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.screen.GameScreen;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.util.ActionButtons;
import org.akropia.i18n.I18n;
import com.google.common.eventbus.EventBus;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

/** A new expedition's opening pages occupy the existing window. */
@Singleton
public final class ScreenPrologue implements GameScreen {

    private record Page(PrologueText title, PrologueText story) {
    }

    private static final List<Page> PAGES = List.of(
            new Page(PrologueText.home, PrologueText.homeStory),
            new Page(PrologueText.king, PrologueText.kingStory),
            new Page(PrologueText.voyage, PrologueText.voyageStory));

    private final GameModelController controller;
    private final EventBus events;
    private final I18n i18n;
    private final Label heir = new Label();
    private final Label progress = new Label();
    private final Label title = new Label();
    private final ImageView illustration = new ImageView();
    private final Label story = new Label();
    private final Button back = ActionButtons.button(ButtonIcon.BACK);
    private final Button skip = ActionButtons.button(ButtonIcon.CANCEL);
    private final Button next = ActionButtons.button(ButtonIcon.NEXT);
    private final VBox root = new VBox(12);
    private int index;

    @Inject
    ScreenPrologue(GameModelController controller, EventBus events, I18n i18n) {
        this.controller = controller;
        this.events = events;
        this.i18n = i18n;
        root.setId("prologue");
        root.setAlignment(Pos.CENTER);
        heir.setId("prologueHeir");
        heir.setMaxWidth(Double.MAX_VALUE);
        heir.setMinWidth(0);
        HBox.setHgrow(heir, Priority.ALWAYS);
        progress.setId("prologueProgress");
        progress.setMinWidth(Region.USE_PREF_SIZE);
        HBox heading = new HBox(12, heir, progress);
        heading.setMaxWidth(1200);
        heading.setAlignment(Pos.CENTER_LEFT);
        title.setId("prologueTitle");
        StackPane picture = new StackPane(illustration);
        picture.setMinSize(0, 0);
        picture.setPrefSize(1200, 520);
        VBox.setVgrow(picture, Priority.ALWAYS);
        illustration.setId("prologueArt");
        illustration.setPreserveRatio(true);
        illustration.fitWidthProperty().bind(picture.widthProperty());
        illustration.fitHeightProperty().bind(picture.heightProperty());
        story.setId("prologueStory");
        story.setWrapText(true);
        story.setMaxWidth(950);
        story.setMinHeight(Region.USE_PREF_SIZE);
        skip.setId("prologueSkip");
        skip.setOnAction(event -> finish());
        back.setId("prologueBack");
        back.setOnAction(event -> display(index - 1));
        next.setId("prologueNext");
        next.setDefaultButton(true);
        next.setOnAction(event -> {
            if (index + 1 == PAGES.size()) {
                finish();
            } else {
                display(index + 1);
            }
        });
        Region space = new Region();
        HBox.setHgrow(space, Priority.ALWAYS);
        HBox actions = new HBox(12, skip, space, back, next);
        actions.setMaxWidth(1200);
        actions.setAlignment(Pos.CENTER);
        root.getChildren().addAll(heading, title, picture, story, actions);
        root.sceneProperty().addListener((observable, old, scene) -> {
            if (scene != null) {
                next.requestFocus();
            }
        });
        root.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                event.consume();
                skip.fire();
            }
        });
    }

    private void display(int page) {
        index = page;
        Page current = PAGES.get(index);
        progress.setText((index + 1) + " / " + PAGES.size());
        title.setText(i18n.get(current.title()));
        story.setText(i18n.get(current.story()));
        illustration.setImage(new Image(ScreenPrologue.class
                .getResource("/images/guide/" + current.title().name() + ".png")
                .toExternalForm()));
        back.setDisable(index == 0);
        next.setText(i18n.get(index + 1 == PAGES.size() ? PrologueText.sail
                : PrologueText.next));
    }

    private void finish() {
        events.post(new ShowScreenEvent(Screen.GAME));
    }

    @Override
    public void beforeShow() {
        heir.setText(i18n.get(PrologueText.heir,
                controller.getHumanPlayer().getDisplayName()));
        display(0);
    }

    @Override
    public void beforeHide() {
        illustration.setImage(null);
    }

    @Override
    public void updateLanguage(I18n i18n) {
        back.setText(i18n.get(PrologueText.back));
        skip.setText(i18n.get(PrologueText.skip));
    }

    @Override
    public Region getContent() {
        return root;
    }
}
