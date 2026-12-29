package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;


public abstract class CardRenderer <T extends CardViewData> implements Renderer<T> {

    public abstract void render(T element, Graphics2D graphics, Rectangle bounds);

    protected static int CARD_BASE_WIDTH;
    protected static int CARD_BASE_HEIGHT;

    protected  void renderBackground(Graphics2D graphics, Rectangle bounds) {
        throw new UnsupportedOperationException("Not implemented");
    }

}