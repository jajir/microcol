package org.akropia.gui.screen.game.components;

import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.util.AbstractMessageWindow;
import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.util.ModalActions;
import org.akropia.gui.util.ViewUtil;
import org.akropia.i18n.I18n;
import com.google.inject.Inject;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

/**
 * One encounter with Philon. Never performs a command on behalf of the player.
 */
final class DialogGuide extends AbstractMessageWindow {
    private final I18n i18n;
    private boolean readMore;

    @Inject
    DialogGuide(ViewUtil view, I18n i18n) {
        super(view, i18n);
        this.i18n = i18n;
    }

    boolean present(MapAdvice advice) {
        var kind = advice.kind();
        setTitle(i18n.get(AdviceText.captain));
        ImageView portrait = new ImageView(new Image(DialogGuide.class
                .getResource("/images/guide/philon.png").toExternalForm()));
        portrait.setId("guidePortrait");
        portrait.setFitWidth(200);
        portrait.setPreserveRatio(true);
        Label name = line("guideName", i18n.get(AdviceText.captain));
        Label title = line("guideTitle", i18n.get(kind.title));
        Label words = line("guideQuote", i18n.get(GuideMilestone.quote(kind)));
        Label action = line("guideAction",
                i18n.get(advice.instruction(), advice.place()));
        VBox speech = new VBox(10, name, title, words, action);
        speech.setPrefWidth(390);
        HBox content = new HBox(20, portrait, speech);
        content.setAlignment(Pos.CENTER_LEFT);
        Button more = ActionButtons.button(ButtonIcon.HELP,
                i18n.get(AdviceText.more));
        more.setId("guideHelp");
        more.setOnAction(event -> {
            readMore = true;
            close();
        });
        Button ok = ActionButtons.button(ButtonIcon.CONFIRM,
                i18n.get(AdviceText.understood));
        ok.setId("guideAccept");
        ok.setDefaultButton(true);
        ok.setCancelButton(true);
        ok.setOnAction(event -> close());
        VBox root = new VBox(content, new ModalActions(ok, more));
        root.setId("guideDialog");
        init(root);
        showAndWait();
        return readMore;
    }

    private Label line(String id, String text) {
        Label label = new Label(text);
        label.setId(id);
        label.setWrapText(true);
        label.setMinHeight(Region.USE_PREF_SIZE);
        return label;
    }
}
