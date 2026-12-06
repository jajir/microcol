package org.akropia.gui.screen.statistics;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.UnitTypes;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.util.AbstractMessageWindow;
import org.akropia.gui.util.ModalActions;
import org.akropia.gui.util.ViewUtil;
import org.akropia.i18n.I18n;
import org.akropia.model.*;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/** Review, postpone or explicitly settle one saved peace proposal. */
final class PeaceDialog extends AbstractMessageWindow {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    private final GameModelController game;
    private final Model model;
    private final PeaceOffer offer;
    private final I18n i18n;
    private final Label feedback = new Label();
    private final Button confirm = ActionButtons.button(ButtonIcon.CONFIRM);
    private boolean accepted;

    PeaceDialog(ViewUtil viewUtil, I18n i18n, GameModelController game,
            Model model, PeaceOffer offer,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(viewUtil, i18n);
        this.unitLabels = unitLabels;
        this.game = game;
        this.model = model;
        this.offer = offer;
        this.i18n = i18n;
        setTitle(i18n.get(PeaceText.title));
        Label detail = new Label(offer.getActorGoldAfter() >= 0
                ? i18n.get(PeaceText.offer, offer.getRival().getDisplayName(),
                        offer.getPrice(), offer.getActorGold(),
                        offer.getActorGoldAfter())
                : i18n.get(PeaceText.offerUnaffordable,
                        offer.getRival().getDisplayName(), offer.getPrice(),
                        offer.getActorGold()));
        detail.setId("peaceDetail");
        detail.setWrapText(true);
        detail.setMinHeight(Region.USE_PREF_SIZE);
        Unit visitor = model.getAllUnits().stream()
                .filter(unit -> unit.getId() == offer.getVisitorId())
                .findFirst().orElse(null);
        Label contact = new Label();
        unitLabels.bindText(contact.textProperty(),
                () -> visitor != null && visitor.isAtPlaceLocation()
                        ? i18n.get(PeaceText.visitor,
                                unitLabels.getUnitName(visitor),
                                visitor.getLocation().getX(),
                                visitor.getLocation().getY())
                        : i18n.get(PeaceText.visitorUnavailable));
        contact.setWrapText(true);
        contact.setMinHeight(Region.USE_PREF_SIZE);
        confirm.setId("peaceConfirm");
        confirm.setText(i18n.get(PeaceText.confirm));
        confirm.setDisable(offer.getActor().getGold() < offer.getPrice());
        confirm.setDefaultButton(true);
        confirm.setOnAction(event -> accept());
        Button cancel = ActionButtons.button(ButtonIcon.CANCEL,
                i18n.get(PeaceText.cancel));
        cancel.setId("peaceCancel");
        cancel.setCancelButton(true);
        cancel.setOnAction(event -> cancel());
        Button later = ActionButtons.button(ButtonIcon.WAIT,
                i18n.get(PeaceText.later));
        later.setId("peaceLater");
        later.setOnAction(event -> close());
        feedback.setId("peaceFeedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(Region.USE_PREF_SIZE);
        if (confirm.isDisabled())
            feedback.setText(i18n.get(PeaceText.insufficient));
        VBox root = new VBox(16, detail, contact, feedback,
                new ModalActions(confirm, cancel, later));
        root.setId("peaceDialog");
        root.setPadding(new Insets(20));
        root.setPrefWidth(620);
        init(root);
    }

    boolean review() {
        showAndWait();
        return accepted;
    }

    private boolean isCurrent() {
        return game.isGameModelReady() && game.getModel() == model
                && model.isGameRunning()
                && model.getCurrentPlayer() == offer.getActor();
    }

    private void accept() {
        try {
            if (!isCurrent())
                throw new IllegalStateException("Peace view changed");
            model.acceptPeaceOffer(offer);
            accepted = true;
            close();
        } catch (IllegalArgumentException | IllegalStateException
                | ArithmeticException rejected) {
            confirm.setDisable(true);
            feedback.setText(i18n.get(PeaceText.changed));
        }
    }

    private void cancel() {
        try {
            if (isCurrent())
                model.cancelPeaceOffer(offer);
            close();
        } catch (IllegalArgumentException | IllegalStateException rejected) {
            confirm.setDisable(true);
            feedback.setText(i18n.get(PeaceText.changed));
        }
    }
}
