package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;

interface Renderer<T> {
    public void render(T element, Graphics2D graphics, Rectangle bounds);
}