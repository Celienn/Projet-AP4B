package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class CardRenderer<T extends CardViewData> implements Renderer<T> {

    protected static final int CARD_BASE_WIDTH = 100;
    protected static final int CARD_BASE_HEIGHT = 150;

    @Override
    public abstract void render(T card, Graphics2D graphics, Rectangle bounds);

    protected void renderBackground(Graphics2D graphics, Rectangle bounds) {

        graphics.setColor(java.awt.Color.WHITE);

        graphics.fillRoundRect(
                bounds.x,
                bounds.y,
                bounds.width,
                bounds.height,
                10,
                10);

        graphics.setColor(java.awt.Color.BLACK);

        graphics.drawRoundRect(
                bounds.x,
                bounds.y,
                bounds.width,
                bounds.height,
                10,
                10);
    }

}