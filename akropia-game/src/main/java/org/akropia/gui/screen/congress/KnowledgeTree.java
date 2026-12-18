package org.akropia.gui.screen.congress;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import org.akropia.gui.image.ButtonIcon;
import org.akropia.gui.util.ActionButtons;
import org.akropia.gui.util.InGamePage;
import org.akropia.i18n.I18n;
import org.akropia.model.Founder;
import org.akropia.model.FounderOffer;
import org.akropia.model.Player;

import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;

/** Two branches per tier. A subtree keeps its space even when locked. */
final class KnowledgeTree extends Pane {
    private static final double STEP = 146;
    private static final double ICON = 70;
    private static final double ROOT_HEIGHT = 60;
    private final Canvas lines = new Canvas();
    private final Map<Founder, ToggleButton> nodes = new EnumMap<>(
            Founder.class);
    private final Map<Founder, FounderOffer> offers = new EnumMap<>(
            Founder.class);
    private final List<Founder> branches = Founder.firstDiscoveries();
    private final InGamePage page;
    private final I18n texts;
    private final Consumer<Founder> onSelect;
    private final ToggleButton root;
    private Founder selected;

    KnowledgeTree(InGamePage page, I18n texts, Consumer<Founder> onSelect) {
        this.page = page;
        this.texts = texts;
        this.onSelect = onSelect;
        setId("congressCandidates");
        lines.setMouseTransparent(true);
        getChildren().add(lines);
        root = addNode(null, "knowledgeRoot");
        for (Founder f : Founder.values())
            nodes.put(f, addNode(f, "founder-" + f.name()));
        setMinWidth(604);
        setMinHeight(USE_PREF_SIZE);
        setMaxWidth(780);
    }

    private ToggleButton addNode(Founder f, String id) {
        ToggleButton button = ActionButtons.toggle(ButtonIcon.CONGRESS);
        button.setId(id);
        button.setUserData(f);
        button.getStyleClass().add("knowledge-node");
        button.setOnAction(event -> onSelect.accept(f));
        page.bindStatusHint(button);
        getChildren().add(button);
        return button;
    }

    static ImageView image(String path, double width) {
        ImageView view = new ImageView(KnowledgeTree.class
                .getResource("/images/knowledge-tree/" + path + ".png")
                .toExternalForm());
        view.setFitWidth(width);
        view.setPreserveRatio(true);
        return view;
    }

    void update(Player player) {
        offers.clear();
        player.getFounderOffers().forEach(o -> offers.put(o.getFounder(), o));
        setGraphic(root, null,
                player.hasFoundedFirstColony() ? CongressText.acquired
                        : CongressText.locked);
        for (Founder f : Founder.values()) {
            CongressText state;
            if (player.getCongressMembers().contains(f))
                state = CongressText.acquired;
            else if (!offers.containsKey(f))
                state = CongressText.locked;
            else
                state = player.getCongressOwls() < player.getCongressTarget()
                        ? CongressText.tooFew
                        : CongressText.available;
            setGraphic(nodes.get(f), f, state);
        }
    }

    FounderOffer offer(Founder founder) {
        return founder == null ? null : offers.get(founder);
    }

    private void setGraphic(ToggleButton button, Founder f,
            CongressText state) {
        boolean first = f == null;
        String name = first ? texts.get(CongressText.milestone)
                : CongressText.name(texts, f);
        String description = first ? texts.get(CongressText.milestoneEffect)
                : CongressText.effect(texts, f);
        String hint = name + " · " + CongressText.hint(texts, f);
        if (!first && state == CongressText.locked)
            hint += " " + texts.get(CongressText.requiresName,
                    f.getPrerequisite().map(p -> CongressText.name(texts, p))
                            .orElse(texts.get(CongressText.milestone)));
        button.setAccessibleText(hint);
        button.setAccessibleHelp(texts.get(state));
        String icon = first ? "colony" : KnowledgeReference.of(f).artwork();
        ImageView picture = image("discoveries/" + icon, 64);
        Region disk = new Region();
        disk.getStyleClass().add("knowledge-disk");
        if (first)
            disk.setVisible(false);
        StackPane medallion = new StackPane(disk, picture);
        medallion.setMaxSize(ICON, first ? 52 : ICON);
        medallion.setPrefSize(ICON, first ? 52 : ICON);
        medallion.setMinSize(USE_PREF_SIZE, USE_PREF_SIZE);
        Label label = new Label(name);
        label.setWrapText(true);
        label.setMinHeight(USE_PREF_SIZE);
        label.getStyleClass().add("knowledge-caption");
        Pane content;
        if (first) {
            HBox title = new HBox(7, medallion, label);
            title.setAlignment(Pos.CENTER);
            content = title;
        } else {
            VBox box = new VBox(4, medallion, label);
            box.setAlignment(Pos.TOP_CENTER);
            box.prefWidthProperty().bind(button.widthProperty());
            label.setMaxWidth(Double.MAX_VALUE);
            content = box;
        }
        content.setMouseTransparent(true);
        content.getStyleClass().add(state.name());
        if (state != CongressText.available) {
            String badge = state == CongressText.acquired ? "done"
                    : state == CongressText.tooFew ? "short" : "locked";
            ImageView mark = image("states/" + badge, 20);
            if (first)
                content.getChildren().add(mark);
            else {
                medallion.getChildren().add(mark);
                StackPane.setAlignment(mark, Pos.TOP_RIGHT);
            }
            if (state == CongressText.locked)
                picture.setOpacity(.56);
        }
        button.setGraphic(content);
    }

    private ToggleButton node(Founder f) {
        return f == null ? root : nodes.get(f);
    }

    void select(Founder f) {
        node(selected).setSelected(false);
        selected = f;
        node(f).setSelected(true);
        requestLayout();
    }

    void reveal(ScrollPane scroll, Founder f) {
        ToggleButton button = node(f);
        double port = scroll.getViewportBounds().getHeight();
        double range = getHeight() - port;
        if (range > 0) {
            double y = button.getLayoutY();
            double start = range * scroll.getVvalue();
            if (y < start || y + button.getHeight() > start + port)
                scroll.setVvalue(Math.clamp(
                        (y + button.getHeight() / 2 - port / 2) / range, 0, 1));
        }
    }

    private static int depth(Founder f) {
        return 1 + f.getSuccessors().stream().mapToInt(KnowledgeTree::depth)
                .max().orElse(0);
    }

    private static int leaves(Founder f) {
        return Math.max(1, f.getSuccessors().stream()
                .mapToInt(KnowledgeTree::leaves).sum());
    }

    private double tierHeight(int i) {
        int height = depth(branches.get(i));
        if (i + 1 < branches.size())
            height = Math.max(height, depth(branches.get(i + 1)));
        return STEP * height + 12;
    }

    @Override
    protected double computePrefHeight(double width) {
        double size = 110;
        for (int i = 0; i < branches.size(); i += 2)
            size += tierHeight(i);
        return size;
    }

    @Override
    protected void layoutChildren() {
        double mid = getWidth() / 2;
        root.resizeRelocate(mid - 150, 12, 300, ROOT_HEIGHT);
        lines.setWidth(getWidth());
        lines.setHeight(getHeight());
        GraphicsContext pen = lines.getGraphicsContext2D();
        pen.clearRect(0, 0, getWidth(), getHeight());
        pen.setLineCap(StrokeLineCap.ROUND);
        double y = 110, previous = 12 + ROOT_HEIGHT;
        for (int i = 0; i < branches.size(); i += 2) {
            double junction = y + ICON / 2;
            pen.setStroke(Color.BLACK);
            pen.setLineWidth(2);
            pen.setLineDashes();
            pen.beginPath();
            pen.moveTo(mid, previous);
            pen.quadraticCurveTo(mid + 1.4, (previous + junction) / 2, mid,
                    junction);
            pen.stroke();
            branch(pen, branches.get(i), 8, mid - 16, y, mid);
            if (i + 1 < branches.size())
                branch(pen, branches.get(i + 1), mid + 8, mid - 16, y, mid);
            previous = junction;
            y += tierHeight(i);
        }
    }

    private boolean onPath(Founder f) {
        for (Founder n = selected; n != null; n = n.getPrerequisite()
                .orElse(null))
            if (n == f)
                return true;
        return false;
    }

    private void branch(GraphicsContext pen, Founder f, double left,
            double width, double y, double parentX) {
        double x = left + width / 2;
        double w = Math.min(196, width - 4);
        ToggleButton button = nodes.get(f);
        double h = button.prefHeight(w);
        button.resizeRelocate(x - w / 2, y, w, h);
        boolean path = onPath(f);
        boolean locked = button.getGraphic().getStyleClass()
                .contains(CongressText.locked.name());
        pen.setStroke(path ? Color.web("#AA6326")
                : locked ? Color.web("#A59B83") : Color.BLACK);
        pen.setLineWidth(path ? 3 : 2);
        if (locked && !path)
            pen.setLineDashes(4, 5);
        else
            pen.setLineDashes();
        pen.beginPath();
        if (f.getPrerequisite().isEmpty()) {
            pen.moveTo(parentX, y + ICON / 2);
            pen.quadraticCurveTo((x + parentX) / 2, y + ICON / 2 + .9, x,
                    y + ICON / 2);
        } else {
            double fork = y - 14;
            pen.moveTo(parentX, y - STEP + ICON - 1);
            pen.lineTo(parentX, fork - 5);
            pen.quadraticCurveTo(parentX, fork,
                    parentX + Math.signum(x - parentX) * 5, fork);
            pen.lineTo(x - Math.signum(x - parentX) * 5, fork);
            pen.quadraticCurveTo(x, fork, x, fork + 5);
            pen.lineTo(x, y + 1);
        }
        pen.stroke();
        double next = left;
        for (Founder child : f.getSuccessors()) {
            double span = width * leaves(child) / leaves(f);
            branch(pen, child, next, span, y + STEP, x);
            next += span;
        }
    }
}
