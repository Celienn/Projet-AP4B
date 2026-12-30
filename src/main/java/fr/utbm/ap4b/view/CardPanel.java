package fr.utbm.ap4b.view;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class CardPanel<T extends CardViewData> extends JPanel {

    private T card;
    private final CardRenderer<T> cardRenderer;

    public CardPanel(T card, CardRenderer<T> cardRenderer) {
        this.card = card;
        this.cardRenderer = cardRenderer;

        setPreferredSize(new java.awt.Dimension(
            CardRenderer.CARD_BASE_WIDTH,
            CardRenderer.CARD_BASE_HEIGHT
        ));
    }

    public void setCard(T card) {
        this.card = card;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D graphics2D = (Graphics2D) graphics.create();

        try {
            Rectangle bounds = new Rectangle(
                0,
                0,
                getWidth(),
                getHeight()
            );

            cardRenderer.render(card, graphics2D, bounds);

        } finally {
            graphics2D.dispose();
        }
    }
}