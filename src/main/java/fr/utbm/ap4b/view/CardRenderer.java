package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Toolkit;
import java.awt.Dimension;

public abstract class CardRenderer<T extends CardViewData> implements Renderer<T> {

    public abstract void render(T element, Graphics2D graphics, Rectangle bounds);

    // Je récup la taille de l'écran pour adapter les cartes en fonction de l'écran
    // Les tailles sont en double donc changement de int en double
    protected static Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    protected static double CARD_BASE_WIDTH = screenSize.getWidth() / 5;
    protected static double CARD_BASE_HEIGHT = screenSize.getHeight() / 5;

    protected  void renderBackground(Graphics2D graphics, Rectangle bounds) {
        throw new UnsupportedOperationException("Not implemented");
    }

}