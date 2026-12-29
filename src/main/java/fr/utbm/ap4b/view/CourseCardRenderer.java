package fr.utbm.ap4b.view;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;

public class CourseCardRenderer extends CardRenderer<CourseCardViewData> {

    public CourseCardRenderer() {
    }

    @Override
    public void render(CourseCardViewData element, Graphics2D graphics, Rectangle bounds) {

        graphics.setFont(new Font("TimesRoman", Font.PLAIN, bounds.x));

        Color courseCardFillColor = switch (element.getColor()) {
            case CREDITS_LIBRES -> Color.GRAY;
            case CS -> Color.WHITE;
            case TM -> Color.BLUE;
            case ST -> Color.YELLOW;
            case EC -> Color.ORANGE;
            case OM -> Color.pink;
            case QC -> Color.RED;
            case ETRANGER -> Color.GREEN;
        };

        if (courseCardFillColor == Color.GRAY) {
            graphics.setFont(new Font("TimesRoman", Font.PLAIN, bounds.x / 3));
        }

        if (courseCardFillColor == Color.GREEN) {
            graphics.setFont(new Font("TimesRoman", Font.PLAIN, bounds.x / 2));
        }

        graphics.setColor(courseCardFillColor);

        graphics.fillRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 17, 17);

        graphics.setColor(Color.BLACK);

        graphics.drawRoundRect(bounds.x, bounds.y, bounds.width, bounds.height, 17, 17);

        FontMetrics metrics = graphics.getFontMetrics(graphics.getFont());
        int xCenter = bounds.x + (bounds.width - metrics.stringWidth(element.getColor().toString())) / 2;
        int yCenter = bounds.y + ((bounds.height - metrics.getHeight()) / 2) + metrics.getAscent();

        graphics.drawString(element.getColor().toString(), xCenter, yCenter);
    }
}