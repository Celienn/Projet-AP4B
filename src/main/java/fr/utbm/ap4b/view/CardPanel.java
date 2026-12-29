package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.*;
import java.awt.Graphics;

public class CardPanel<T extends CardViewData> extends JPanel {

    private T card;
    private CardRenderer<T> cardRenderer;

    public CardPanel(T card, CardRenderer<T> cardRenderer) {
        this.card = card;
        this.cardRenderer = cardRenderer;
    }

    public void setCard(T card) {
        this.card = card;
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D graphics2D = (Graphics2D) graphics;

        // Optionnel : améliore la netteté du texte et des formes
        graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int xLocation = getWidth();
        int yLocation = getHeight();

        System.out.println(xLocation);
        System.out.println(yLocation);

        Rectangle bounds = new Rectangle(
            50, // À changer, je sais pas encore où le mettre
            50, // À changer, je sais pas encore où le mettre
            CardRenderer.CARD_BASE_WIDTH,
            CardRenderer.CARD_BASE_HEIGHT
        );

        cardRenderer.render(card, graphics2D, bounds);
    }

}