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

/** Review, postpone or confirm one saved tribute demand. */
final class TributeDialog extends AbstractMessageWindow {
    private final org.akropia.gui.LocalizationHelper unitLabels;

    private final GameModelController game;
    private final Model model;
    private final TributeDemand offer;
    private final I18n i18n;
    private final Label feedback = new Label();
    private final Button confirm = ActionButtons.button(ButtonIcon.GOLD);
    private boolean accepted;

    TributeDialog(ViewUtil viewUtil, I18n i18n, GameModelController game,
            Model model, TributeDemand offer,
            final org.akropia.gui.LocalizationHelper unitLabels) {
        super(viewUtil, i18n);
        this.unitLabels = unitLabels;
        this.game = game;
        this.model = model;
        this.offer = offer;
        this.i18n = i18n;
        setTitle(i18n.get(TributeText.title));
        Label detail = new Label(i18n.get(TributeText.offer,
                offer.getRival().getDisplayName(), offer.getAmount(),
                offer.getActorGold(), offer.getActorGoldAfter())
                + "\n"
                + i18n.get(!offer.isAccepted() ? TributeText.refusedPreview
                        : offer.getAmount() == 0 ? TributeText.emptyPreview
                                : TributeText.acceptedPreview));
        detail.setId("tributeDetail");
        detail.setWrapText(true);
        detail.setMinHeight(Region.USE_PREF_SIZE);
        Unit visitor = model.getAllUnits().stream()
                .filter(unit -> unit.getId() == offer.getVisitorId())
                .findFirst().orElse(null);
        Label contact = new Label();
        unitLabels.bindText(contact.textProperty(),
                () -> visitor != null && visitor.isAtPlaceLocation()
                        ? i18n.get(TributeText.visitor,
                                unitLabels.getUnitName(visitor),
                                visitor.getLocation().getX(),
                                visitor.getLocation().getY())
                        : i18n.get(TributeText.visitorUnavailable));
        contact.setWrapText(true);
        contact.setMinHeight(Region.USE_PREF_SIZE);
        confirm.setId("tributeConfirm");
        confirm.setText(i18n.get(TributeText.confirm));
        confirm.setDefaultButton(true);
        confirm.setOnAction(event -> accept());
        Button cancel = ActionButtons.button(ButtonIcon.CANCEL,
                i18n.get(TributeText.cancel));
        cancel.setId("tributeCancel");
        cancel.setCancelButton(true);
        cancel.setOnAction(event -> cancel());
        Button later = ActionButtons.button(ButtonIcon.WAIT,
                i18n.get(TributeText.later));
        later.setId("tributeLater");
        later.setOnAction(event -> close());
        feedback.setId("tributeFeedback");
        feedback.setWrapText(true);
        feedback.setMinHeight(Region.USE_PREF_SIZE);
        VBox root = new VBox(16, detail, contact, feedback,
                new ModalActions(confirm, cancel, later));
        root.setId("tributeDialog");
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
                throw new IllegalStateException("Tribute view changed");
            model.confirmTributeDemand(offer);
            accepted = true;
            close();
        } catch (IllegalArgumentException | IllegalStateException
                | ArithmeticException rejected) {
            confirm.setDisable(true);
            feedback.setText(i18n.get(TributeText.changed));
        }
    }

    private void cancel() {
        try {
            if (isCurrent())
                model.cancelTributeDemand(offer);
            close();
        } catch (IllegalArgumentException | IllegalStateException rejected) {
            confirm.setDisable(true);
            feedback.setText(i18n.get(TributeText.changed));
        }
    }
}
