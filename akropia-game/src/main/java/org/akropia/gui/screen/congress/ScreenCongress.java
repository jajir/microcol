package org.akropia.gui.screen.congress;

import org.akropia.gui.Loc;

import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.image.ButtonIcon;
import com.google.inject.Inject;
import org.akropia.gui.event.model.GameModelController;
import com.google.common.eventbus.EventBus;
import org.akropia.gui.screen.GameScreen;
import org.akropia.gui.screen.Screen;
import org.akropia.gui.screen.ShowScreenEvent;
import org.akropia.gui.util.InGamePage;
import org.akropia.i18n.I18n;
import org.akropia.model.*;
import javafx.geometry.Pos;
import javafx.beans.binding.Bindings;
import javafx.scene.image.ImageView;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.util.stream.Collectors;
import java.util.List;

/** Inspecting discoveries and national statistics does not spend owls. */
public final class ScreenCongress implements GameScreen {
    private final GameModelController game;
    private final I18n i18n;
    private final InGamePage page;
    private final Label support = label("congressSupport");
    private final Label progress = label("congressProgress");
    private final Label objective = label("congressObjective");
    private final Label members = label("congressMembers");
    private final Label reward = label("congressReward");
    private final Label royalInfantry = label("congressRoyalInfantry");
    private final Label royalCavalry = label("congressRoyalCavalry");
    private final Label royalArtillery = label("congressRoyalArtillery");
    private final Label royalWarGalleys = label("congressRoyalWarGalleys");
    private final Label royalOwls = label("congressRoyalOwls");
    private final Label royalStopped = label("congressRoyalStopped");
    private final Label intervention = label("congressIntervention");
    private final Label interventionForces = label(
            "congressInterventionForces");
    private final Label feedback = label("congressFeedback");
    private final Label detail = label("congressDetail");
    private final KnowledgeTree tree;
    private final ScrollPane treeScroll = new ScrollPane();
    private final ScrollPane reportScroll = new ScrollPane();
    private final ScrollPane descriptionScroll = new ScrollPane();
    private final Label count = label("knowledgeCount");
    private final Label state = label("knowledgeState");
    private final Label price = label("knowledgePrice");
    private final Label rules = label("knowledgeRules");
    private final VBox related = new VBox(4);
    private final StackPane illustration = new StackPane();
    private final ToggleButton reportButton = ActionButtons
            .toggle(ButtonIcon.REPORT);
    private Founder inspected;
    private final Label founderName = label("congressFounderName");
    private final ProgressBar owlProgress = new ProgressBar();
    private final Label royalSummary = label("congressRoyalSummary");
    private final TitledPane royalDetails = new TitledPane();
    private final Button choose = ActionButtons.button(ButtonIcon.CONFIRM);
    private final Button close = ActionButtons.button(ButtonIcon.BACK);
    private Model boundModel;
    private Player player;

    @Inject
    public ScreenCongress(EventBus eventBus, I18n i18n,
            GameModelController game, InGamePage page) {
        this.i18n = i18n;
        this.game = game;
        this.page = page;
        tree = new KnowledgeTree(page, i18n, this::inspect);
        treeScroll.setContent(new StackPane(tree));
        treeScroll.setId("knowledgeScroll");
        treeScroll.setPannable(true);
        treeScroll.setFitToWidth(true);
        reportButton.setId("knowledgeReport");
        treeScroll.visibleProperty()
                .bind(reportButton.selectedProperty().not());
        reportScroll.visibleProperty().bind(reportButton.selectedProperty());
        reportScroll.setId("congressScroll");
        reportScroll.setFitToWidth(true);
        StackPane left = new StackPane(treeScroll, reportScroll);
        left.setMinSize(0, 0);
        HBox.setHgrow(left, Priority.ALWAYS);
        choose.setId("congressChoose");
        close.setId("congressClose");
        choose.setOnAction(event -> choose());
        close.setOnAction(
                event -> eventBus.post(new ShowScreenEvent(Screen.GAME)));
        close.setCancelButton(true);
        owlProgress.setId("congressOwlProgress");
        owlProgress.setMaxWidth(Double.MAX_VALUE);
        owlProgress.setMinHeight(Region.USE_PREF_SIZE);
        progress.setGraphic(ButtonIcon.CONGRESS.createView());
        founderName.getStyleClass().add("congress-founder-name");
        descriptionScroll.setContent(new VBox(8, illustration, state,
                founderName, detail, rules, related));
        descriptionScroll.setFitToWidth(true);
        descriptionScroll.setMinHeight(0);
        VBox.setVgrow(descriptionScroll, Priority.ALWAYS);
        choose.setMaxWidth(Double.MAX_VALUE);
        choose.setMinHeight(Region.USE_PREF_SIZE);
        VBox right = new VBox(9, progress, owlProgress, descriptionScroll,
                feedback, price, choose);
        right.setId("knowledgeDetail");
        right.setMinWidth(245);
        right.setMaxWidth(325);
        royalDetails.setId("congressRoyalDetails");
        royalDetails.setAnimated(false);
        royalDetails.setExpanded(false);
        royalDetails.setContent(new VBox(8, royalInfantry, royalCavalry,
                royalArtillery, royalWarGalleys));
        final VBox report = new VBox(14, support, members, objective, reward,
                royalSummary, royalDetails, royalOwls, royalStopped,
                intervention, interventionForces);
        report.getStyleClass().add("knowledge-report");
        reportScroll.setContent(report);
        final HBox root = new HBox(left, right);
        right.prefWidthProperty().bind(Bindings.max(245,
                Bindings.min(325, root.widthProperty().multiply(.29))));
        root.setId("congressDialog");
        root.setMinSize(0, 0);
        root.setPrefHeight(0);
        VBox.setVgrow(root, Priority.ALWAYS);
        final Label heading = new Label();
        heading.setId("congressHeading");
        heading.setGraphic(ButtonIcon.CONGRESS.createView());
        page.setTitle(heading);
        final Button help = ActionButtons.button(ButtonIcon.HELP);
        help.setId("knowledgeHelp");
        help.setOnAction(
                event -> eventBus.post(new org.akropia.gui.event.ShowHelpEvent(
                        org.akropia.gui.screen.colonizopedia.ColonizopediaTopic.KNOWLEDGE)));
        final Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        final HBox actions = new HBox(10, count, spacer, reportButton, help,
                close);
        actions.setAlignment(Pos.CENTER_LEFT);
        for (ButtonBase control : List.of(choose, reportButton, help, close)) {
            control.accessibleTextProperty().bind(control.textProperty());
            page.bindStatusHint(control);
        }
        progress.accessibleTextProperty().bind(progress.textProperty());
        page.bindStatusHint(progress);
        page.bindStatusHint(illustration);
        page.bindStatusHint(owlProgress);
        actions.setId("congressActions");
        page.getContent().addEventFilter(
                javafx.scene.input.KeyEvent.KEY_PRESSED, event -> {
                    if (event.getCode() == javafx.scene.input.KeyCode.ESCAPE) {
                        close.fire();
                        event.consume();
                    }
                });
        page.setToolbar(actions);
        page.setContent(root);
        page.getContent().setId("congressPage");
        page.getContent().getStylesheets().add(ScreenCongress.class
                .getResource("/gui/Congress.css").toExternalForm());
    }

    private void inspect(Founder f) {
        inspected = f;
        feedback.setText("");
        tree.select(f);
        descriptionScroll.setVvalue(0);
        related.getChildren().clear();
        boolean root = f == null;
        boolean obtained = root ? player.hasFoundedFirstColony()
                : player.getCongressMembers().contains(f);
        FounderOffer offer = tree.offer(f);
        founderName.setText(root ? i18n.get(CongressText.milestone)
                : CongressText.name(i18n, f));
        detail.setText(root ? i18n.get(CongressText.milestoneEffect)
                : CongressText.effect(i18n, f));
        rules.setText(root ? "" : CongressText.rules(i18n, f));
        ImageView view = root ? KnowledgeTree.image("discoveries/colony", 64)
                : KnowledgeReference.of(f).createHelpView();
        illustration.getChildren().setAll(view);
        illustration.setAccessibleText(
                founderName.getText() + " · " + detail.getText());
        boolean shortfall = offer != null
                && player.getCongressOwls() < player.getCongressTarget();
        state.setText(i18n.get(obtained ? CongressText.acquired
                : offer == null ? CongressText.locked
                        : shortfall ? CongressText.tooFew
                                : CongressText.available));
        if (!root) {
            related.getChildren().add(section(CongressText.prerequisite));
            jump(f.getPrerequisite().orElse(null));
        }
        List<Founder> next = root ? Founder.firstDiscoveries()
                : f.getSuccessors();
        if (!next.isEmpty()) {
            related.getChildren().add(section(CongressText.unlocks));
            next.forEach(this::jump);
        }
        price.setText(offer == null ? ""
                : shortfall
                        ? i18n.get(CongressText.missing,
                                player.getCongressTarget()
                                        - player.getCongressOwls())
                        : i18n.get(CongressText.cost,
                                player.getCongressTarget()));
        choose.setDisable(offer == null || !isCurrent()
                || !player.canAcquireKnowledge(offer));
    }

    private Label section(CongressText key) {
        Label label = new Label(i18n.get(key));
        label.getStyleClass().add("knowledge-section");
        return label;
    }

    private void jump(Founder target) {
        boolean acquired = target == null ? player.hasFoundedFirstColony()
                : player.getCongressMembers().contains(target);
        String name = target == null ? i18n.get(CongressText.milestone)
                : CongressText.name(i18n, target);
        Hyperlink link = new Hyperlink(name);
        link.setId(
                "knowledgeLink-" + (target == null ? "root" : target.name()));
        link.setWrapText(true);
        link.setMinHeight(Region.USE_PREF_SIZE);
        link.setAccessibleText(i18n.get(CongressText.showDiscovery, name));
        page.bindStatusHint(link);
        if (acquired)
            link.setGraphic(KnowledgeTree.image("states/done", 17));
        link.setOnAction(event -> {
            reportButton.setSelected(false);
            inspect(target);
            tree.reveal(treeScroll, target);
        });
        related.getChildren().add(link);
    }

    private static Label label(String id) {
        Label label = new Label();
        label.setId(id);
        label.setWrapText(true);
        label.setMinHeight(Region.USE_PREF_SIZE);
        label.managedProperty().bind(label.textProperty().isNotEmpty());
        label.visibleProperty().bind(label.managedProperty());
        return label;
    }

    @Override
    public void beforeShow() {
        if (!game.isGameModelReady())
            return;
        boundModel = game.getModel();
        player = game.getHumanPlayer();
        royalDetails.setExpanded(false);
        reportScroll.setVvalue(0);
        reportButton.setSelected(false);
        treeScroll.setVvalue(0);
        inspected = player.getSelectedFounder().orElse(null);
        feedback.setText("");
        page.beforeShow();
        updateLanguage(i18n);
    }

    @Override
    public void beforeHide() {
        boundModel = null;
        player = null;
    }

    @Override
    public Region getContent() {
        return page.getContent();
    }

    @Override
    public void updateLanguage(final I18n texts) {
        ((Label) page.getContent().lookup("#congressHeading"))
                .setText(texts.get(CongressText.title));
        ((Button) page.getContent().lookup("#knowledgeHelp"))
                .setText(texts.get(CongressText.help));
        royalDetails.setText(texts.get(CongressText.deployment));
        reportButton.setText(texts.get(CongressText.nation));
        choose.setText(texts.get(CongressText.choose));
        close.setText(texts.get(Loc.backToGame));
        page.updateLanguage(texts);
        if (boundModel != null)
            refresh();
    }

    private boolean isCurrent() {
        return player != null && game.isGameModelReady()
                && game.getModel() == boundModel
                && game.getHumanPlayer() == player && boundModel.isGameRunning()
                && boundModel.getCurrentPlayer() == player;
    }

    /** Reads one Congress report of the saved state; nothing is cached. */
    private void refresh() {
        final CongressReport report = boundModel.getCongressReport(player);
        refreshSupport(report);
        refreshRoyal(report);
        refreshIntervention();
        refreshInterventionForces();
        progress.setText(i18n.get(CongressText.progress, report.getOwls(),
                report.getTarget()));
        objective.setText(report.getSelectedFounder()
                .map(founder -> i18n.get(CongressText.objective,
                        CongressText.name(i18n, founder)))
                .orElseGet(() -> i18n.get(
                        report.getMembers().size() == Founder.values().length
                                ? CongressText.allMembers
                                : CongressText.chooseObjective)));
        count.setText(i18n.get(CongressText.acquiredCount,
                report.getMembers().size(), Founder.values().length));
        owlProgress.setAccessibleText(progress.getText());
        tree.update(player);
        inspect(inspected);
        owlProgress.setProgress(report.getTarget() == 0 ? 0
                : Math.min(1, (double) report.getOwls() / report.getTarget()));
        members.setText(i18n.get(CongressText.members,
                report.getMembers().isEmpty() ? i18n.get(CongressText.none)
                        : report.getMembers().stream().map(
                                founder -> CongressText.name(i18n, founder))
                                .collect(Collectors.joining(", "))));
        reward.setText(report.isJonesDeliveryPending()
                ? i18n.get(CongressText.jonesPending)
                : report.getMembers().contains(Founder.JOHN_PAUL_JONES)
                        ? i18n.get(CongressText.jonesDelivered)
                        : "");
        if (player.getFounderOffers().isEmpty()
                && report.getSelectedFounder().isEmpty()
                && report.getMembers().isEmpty())
            feedback.setText(i18n.get(CongressText.firstColony));
    }

    /**
     * Shows the exact national support rounded down, with the Statistics label
     * (R-0100); zero residents read as zero percent.
     */
    private void refreshSupport(final CongressReport report) {
        support.setText(i18n.get(CongressText.support,
                report.getNationalSupport().getDisplayPercent(),
                report.getNationalSupport().getPopulation()));
    }

    /** Shows the Crown's real roster; blank when no Crown rules this nation. */
    private void refreshRoyal(final CongressReport report) {
        RoyalRoster crown = report.getCrownRoster().orElse(null);
        royalSummary.setText(crown == null ? ""
                : i18n.get(CongressText.royalSummary,
                        crown.getTotal(RoyalRoster.Family.INFANTRY),
                        crown.getTotal(RoyalRoster.Family.CAVALRY),
                        crown.getTotal(RoyalRoster.Family.ARTILLERY),
                        crown.getTotal(RoyalRoster.Family.WAR_GALLEY)));
        royalDetails.setManaged(crown != null);
        royalDetails.setVisible(crown != null);
        royalInfantry.setText(crown == null ? ""
                : familyLine(CongressText.royalInfantry, crown,
                        RoyalRoster.Family.INFANTRY));
        royalCavalry.setText(crown == null ? ""
                : familyLine(CongressText.royalCavalry, crown,
                        RoyalRoster.Family.CAVALRY));
        royalArtillery.setText(crown == null ? ""
                : familyLine(CongressText.royalArtillery, crown,
                        RoyalRoster.Family.ARTILLERY));
        royalWarGalleys.setText(crown == null ? ""
                : familyLine(CongressText.royalWarGalleys, crown,
                        RoyalRoster.Family.WAR_GALLEY));
        royalOwls.setText(crown == null ? ""
                : i18n.get(CongressText.royalOwls, crown.getOwlRemainder(),
                        crown.getOwlThreshold()));
        royalStopped.setText(player.isDeclaredIndependence()
                ? i18n.get(CongressText.royalStopped)
                : "");
    }

    /**
     * Shows the stored intervention target and its progress or earning. Only
     * reads the model; the target is set by the rebel's own update.
     */
    private void refreshIntervention() {
        intervention.setText(player.getIntervention()
                .map(state -> state.isEarned()
                        ? i18n.get(CongressText.interventionEarned,
                                state.getTarget())
                        : i18n.get(CongressText.interventionProgress,
                                state.getOwls(), state.getTarget()))
                .orElseGet(() -> player.isDeclaredIndependence()
                        ? i18n.get(CongressText.interventionAwaiting)
                        : ""));
    }

    /**
     * Shows whether the earned forces have arrived or still wait (R-0190). Only
     * reads the model.
     */
    private void refreshInterventionForces() {
        interventionForces.setText(
                player.getIntervention().filter(state -> state.isEarned())
                        .map(state -> i18n.get(state.isDelivered()
                                ? CongressText.interventionDelivered
                                : CongressText.interventionPending))
                        .orElse(""));
    }

    private String familyLine(CongressText label, RoyalRoster crown,
            RoyalRoster.Family family) {
        return i18n.get(CongressText.royalFamily, i18n.get(label),
                crown.getTotal(family),
                crown.getCount(family, RoyalRoster.State.RESERVE),
                crown.getCount(family, RoyalRoster.State.SHIPPED),
                crown.getCount(family, RoyalRoster.State.DESTROYED),
                crown.getCount(family, RoyalRoster.State.CAPTURED));
    }

    private void choose() {
        FounderOffer offer = tree.offer(inspected);
        if (offer == null)
            return;
        try {
            if (!isCurrent())
                throw new IllegalStateException("Congress view changed");
            player.acquireKnowledge(offer);
            refresh();
            feedback.setText(i18n.get(CongressText.chosen));
        } catch (IllegalArgumentException | IllegalStateException rejected) {
            choose.setDisable(true);
            feedback.setText(i18n.get(CongressText.changed));
        }
    }
}
