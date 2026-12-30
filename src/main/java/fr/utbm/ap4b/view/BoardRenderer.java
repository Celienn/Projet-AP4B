package fr.utbm.ap4b.view;

import fr.utbm.ap4b.model.CourseType;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.HashMap;
import java.util.Map;

public class BoardRenderer implements Renderer<BoardViewData> {

    private static final int NODE_RADIUS = 10;

    public BoardRenderer() {
    }

    // Dessine l'ensemble du plateau
    @Override
    public void render(BoardViewData board, Graphics2D graphics, Rectangle bounds) {
        // Fond blanc
        graphics.setColor(new Color(255, 255, 255));
        graphics.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);

        if (board == null) {
            return;
        }

        Map<Integer, SpecializationViewData> nodesById = new HashMap<>();
        for (SpecializationViewData spec : board.getSpecializations()) {
            nodesById.put(spec.getUid(), spec);
        }

        // On dessine d'abord les routes
        for (CourseViewData course : board.getCourses()) {
            SpecializationViewData source = nodesById.get(course.getSourceUid());
            SpecializationViewData target = nodesById.get(course.getTargetUid());
            if (source == null || target == null) {
                continue;
            }
            drawCourse(graphics, course, source, target);
        }

        // On dessine ensuite les spécialisation
        for (SpecializationViewData spec : board.getSpecializations()) {
            drawSpecialization(graphics, spec);
        }
    }

    // Dessine une route composée du nombre de rectangles entres les 2 spécialités
    private void drawCourse(Graphics2D graphics, CourseViewData course,
            SpecializationViewData source, SpecializationViewData target) {
        int x1 = source.getX();
        int y1 = source.getY();
        int x2 = target.getX();
        int y2 = target.getY();

        double dx = x2 - x1;
        double dy = y2 - y1;
        double totalDistance = Math.hypot(dx, dy);
        double angle = Math.atan2(dy, dx);

        int segmentCount = course.getLength();
        if (segmentCount <= 0 || totalDistance <= NODE_RADIUS * 2) {
            return;
        }

        double startMargin = NODE_RADIUS + 4;
        double usableLength = totalDistance - 2 * startMargin;
        // Espace entre 2 rectangles
        double gap = 4.0;
        double segmentLength = (usableLength - gap * (segmentCount - 1)) / segmentCount;
        // Hauteur de chaque rectangle
        double segmentHeight = 10.0;

        boolean isClaimed = course.getOwnerPlayerId() != null;

        Graphics2D g2d = (Graphics2D) graphics.create();
        g2d.translate(x1, y1);
        g2d.rotate(angle);

        for (int i = 0; i < segmentCount; i++) {
            int rectX = (int) Math.round(startMargin + i * (segmentLength + gap));
            int rectY = (int) Math.round(-segmentHeight / 2);
            int rectW = Math.max(4, (int) Math.round(segmentLength));
            int rectH = (int) Math.round(segmentHeight);

            if (isClaimed) {
                // Route prise : rectangle plein dans la couleur du joueur + contour noir
                g2d.setColor(getPlayerColor(course.getOwnerPlayerId()));
                g2d.fillRoundRect(rectX, rectY, rectW, rectH, 3, 3);
                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke(1.5f));
                g2d.drawRoundRect(rectX, rectY, rectW, rectH, 3, 3);
            } else {
                // Route libre : fond blanc + contour épais dans la couleur du type d'UE
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(rectX, rectY, rectW, rectH, 3, 3);
                g2d.setColor(getCourseColor(course.getType()));
                g2d.setStroke(new BasicStroke(2.6f));
                g2d.drawRoundRect(rectX, rectY, rectW, rectH, 3, 3);
            }
        }

        g2d.dispose();
    }

    private void drawSpecialization(Graphics2D graphics, SpecializationViewData spec) {
        int x = spec.getX();
        int y = spec.getY();

        graphics.setColor(Color.WHITE);
        graphics.fillOval(x - NODE_RADIUS, y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);
        graphics.setColor(Color.BLACK);
        graphics.setStroke(new BasicStroke(2f));
        graphics.drawOval(x - NODE_RADIUS, y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);

        graphics.setFont(new Font("SansSerif", Font.BOLD, 11));
        FontMetrics metrics = graphics.getFontMetrics();
        int textX = x - metrics.stringWidth(spec.getName()) / 2;
        int textY = y - NODE_RADIUS - 4;
        graphics.drawString(spec.getName(), textX, textY);
    }

    // Associe une couleur d'affichage à chaque type d'UE
    private Color getCourseColor(CourseType type) {
        return switch (type) {
            case CREDITS_LIBRES -> new Color(128,128,128);
            case CS -> new Color(127,127,127);
            case TM -> new Color(55, 110, 210);
            case ST -> new Color(240, 210, 50);
            case EC -> new Color(240, 145, 45);
            case OM -> new Color(235, 130, 180);
            case QC -> new Color(210, 60, 60);
            case ETRANGER -> new Color(60, 175, 85);
        };
    }

    // Associe une couleur distincte à chaque joueur selon son id
    public static Color getPlayerColor(int playerId) {
        return switch (playerId % 7) {
            case 1 -> new Color(220, 50, 50);
            case 2 -> new Color(40, 120, 220);
            case 3 -> new Color(40, 170, 80);
            case 4 -> new Color(230, 160, 20);
            case 5 -> new Color(255,255,255);
            case 6 -> new Color(120,71,15);
            default -> new Color(150, 60, 200);
        };
    }
}
