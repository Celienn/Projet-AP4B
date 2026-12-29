package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class CardRenderer<T extends CardViewData> {

    public abstract void render(T element, Graphics2D graphics, Rectangle bounds);

    private static int CARD_BASE_WIDTH;
    private static int CARD_BASE_HEIGHT;

    public void renderBackground(Graphics2D graphics, Rectangle bounds) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public static int getCardBaseHeight() {
        return CARD_BASE_HEIGHT;
    }
    public static int getCardBaseWidth() {
        return CARD_BASE_WIDTH;
    }
}