package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;

public class CurriculumCardRenderer extends CardRenderer<CurriculumCardViewData> {

    public CurriculumCardRenderer() {
    }

    @Override
    public void render(CurriculumCardViewData element, Graphics2D graphics, Rectangle bounds) {

        graphics.setFont(new Font("TimesRoman", Font.PLAIN, bounds.x * 2));

        graphics.setColor(Color.lightGray);
        graphics.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 17, 17);

        graphics.setColor(Color.BLACK);
        graphics.drawRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 17, 17);

        Font originalFont = graphics.getFont();
        Font currentFont = originalFont;
        FontMetrics fm = graphics.getFontMetrics(currentFont);

        // Shrink font size until it fits
        while (fm.stringWidth(element.getCourseAName()) > bounds.width && currentFont.getSize() > 1) {
            currentFont = currentFont.deriveFont((float) currentFont.getSize() - 1);
            fm = graphics.getFontMetrics(currentFont);
        }

        graphics.setFont(currentFont);
        graphics.drawString(element.getCourseAName(), bounds.x, bounds.y + fm.getAscent());
        graphics.setFont(originalFont); // Restore original font

        currentFont = originalFont;
        fm = graphics.getFontMetrics(currentFont);
        // Shrink font size until it fits
        while (fm.stringWidth(element.getCourseBName()) > bounds.width && currentFont.getSize() > 1) {
            currentFont = currentFont.deriveFont((float) currentFont.getSize() - 1);
            fm = graphics.getFontMetrics(currentFont);
        }
        graphics.setFont(currentFont);
        graphics.drawString(element.getCourseBName(), bounds.x, bounds.y + bounds.height - fm.getDescent());
    }

}