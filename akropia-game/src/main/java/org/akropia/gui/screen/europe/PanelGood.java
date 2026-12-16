package org.akropia.gui.screen.europe;

import org.akropia.gui.GoodsTypeName;
import org.akropia.gui.event.model.GameModelController;
import org.akropia.gui.image.ImageProvider;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent;
import org.akropia.gui.screen.game.components.StatusBarMessageEvent.Source;
import org.akropia.gui.screen.market.Market;
import org.akropia.gui.screen.market.MarketPurchaseText;
import org.akropia.gui.util.JavaFxComponent;
import org.akropia.gui.util.Repaintable;
import org.akropia.i18n.I18n;
import org.akropia.model.GoodsTrade;
import org.akropia.model.GoodsType;

import com.google.common.base.Preconditions;
import com.google.common.eventbus.EventBus;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.scene.shape.SVGPath;

/**
 * Contains image of of type of good.
 */
public final class PanelGood implements JavaFxComponent, Repaintable {

    private final VBox mainPanel;

    private final ImageView imageView;

    private final GoodsType goodsType;

    private final GameModelController gameModelController;

    private final Label labelPrice;
    private final SVGPath strike = new SVGPath();

    private final QuickBuyShortcut quickBuyShortcut;

    private final EventBus eventBus;

    private final I18n i18n;

    public PanelGood(final GoodsType goodsType,
            final ImageProvider imageProvider,
            final GameModelController gameModelController,
            final QuickBuyShortcut quickBuyShortcut, final EventBus eventBus,
            final I18n i18n) {
        this.goodsType = Preconditions.checkNotNull(goodsType);
        this.gameModelController = Preconditions
                .checkNotNull(gameModelController);
        this.quickBuyShortcut = Preconditions.checkNotNull(quickBuyShortcut);
        this.eventBus = Preconditions.checkNotNull(eventBus);
        this.i18n = Preconditions.checkNotNull(i18n);
        imageView = new ImageView(imageProvider.getGoodsTypeImage(goodsType));
        strike.setContent("M 4 41 Q 24 22 41 4");
        strike.setMouseTransparent(true);
        strike.getStyleClass().add("boycott-strike");
        final Pane paneImage = new Pane(imageView, strike);
        paneImage.setMinWidth(Region.USE_PREF_SIZE);
        paneImage.setOnDragDetected(this::onDragDetected);
        labelPrice = new Label();
        labelPrice.setId("europePrice" + goodsType.name());
        labelPrice.setMinWidth(Region.USE_PREF_SIZE);
        labelPrice.setAlignment(Pos.CENTER);
        labelPrice.setTextAlignment(TextAlignment.CENTER);
        mainPanel = new VBox();
        mainPanel.setFillWidth(false);
        mainPanel.setUserData(this);
        mainPanel.getStyleClass().add("panelGoods");
        mainPanel.setId("europeGood" + goodsType.name());
        mainPanel.getChildren().addAll(paneImage, labelPrice);
        mainPanel.setOnMouseEntered(this::onMouseEntered);
        mainPanel.setOnMouseExited(this::onMouseExited);
    }

    private void onMouseEntered(
            @SuppressWarnings("unused") final MouseEvent event) {
        final GoodsTrade goodsTrade = getGoodsTrade();
        eventBus.post(new StatusBarMessageEvent(
                gameModelController.getHumanPlayer().isBoycotted(goodsType)
                        ? i18n.get(Europe.goodsBoycotted,
                                i18n.get(GoodsTypeName
                                        .getNameForGoodsType(goodsType)))
                        : i18n.get(Europe.goodsToSell,
                                i18n.get(GoodsTypeName
                                        .getNameForGoodsType(goodsType)),
                                goodsTrade.getSellPrice(),
                                goodsTrade.getBuyPrice()),
                Source.EUROPE));
    }

    private void onMouseExited(
            @SuppressWarnings("unused") final MouseEvent event) {
        eventBus.post(new StatusBarMessageEvent(Source.EUROPE));
    }

    private void onDragDetected(final MouseEvent event) {
        if (gameModelController.getHumanPlayer().isBoycotted(goodsType)) {
            eventBus.post(new StatusBarMessageEvent(
                    i18n.get(Europe.goodsBoycotted,
                            i18n.get(GoodsTypeName
                                    .getNameForGoodsType(goodsType))),
                    Source.EUROPE));
            event.consume();
            return;
        }
        // The drop on a hold explains a missing budget with the model limit.
        mainPanel.startFullDrag();
        eventBus.post(
                new StatusBarMessageEvent(
                        i18n.get(Market.dragToBuy,
                                MarketPurchaseText.quickBuyKey(i18n,
                                        quickBuyShortcut.isMac())),
                        Source.EUROPE));
        event.consume();
    }

    @Override
    public void repaint() {
        final GoodsTrade goodsTrade = getGoodsTrade();
        final boolean boycotted = gameModelController.getHumanPlayer()
                .isBoycotted(goodsType);
        labelPrice.setText(
                goodsTrade.getSellPrice() + "/" + goodsTrade.getBuyPrice());
        strike.setVisible(boycotted);
        mainPanel.getStyleClass().remove("boycotted");
        if (boycotted) {
            mainPanel.getStyleClass().add("boycotted");
        }
    }

    GoodsType getGoodsType() {
        return goodsType;
    }

    private GoodsTrade getGoodsTrade() {
        return gameModelController.getEuropeGoodsTradeForType(goodsType);
    }

    @Override
    public Region getContent() {
        return mainPanel;
    }

}
