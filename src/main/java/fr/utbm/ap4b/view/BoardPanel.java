package fr.utbm.ap4b.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Line2D;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.swing.JPanel;

public class BoardPanel extends JPanel {

    // Distance maximale entre le clic et la route
    private static final double CLICK_TOLERANCE = 10.0;
    private BoardViewData board;
    private final BoardRenderer boardRenderer;
    private Consumer<Integer> courseSelectionListener;

    public BoardPanel() {
        this.boardRenderer = new BoardRenderer();
        setPreferredSize(new Dimension(900, 550));

        // Détermine qu'elle route a été cliquée
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleMouseClick(e.getX(), e.getY());
            }
        });
    }

    public void setBoard(BoardViewData board) {
        this.board = board;
        repaint();
    }

    public void setCourseSelectionListener(Consumer<Integer> listener) {
        this.courseSelectionListener = listener;
    }

    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g2d = (Graphics2D) graphics;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Rectangle bounds = new Rectangle(0, 0, getWidth(), getHeight());
        this.boardRenderer.render(this.board, g2d, bounds);
    }

    // Cherche la route la plus proche du point cliqué
    private void handleMouseClick(int mouseX, int mouseY) {
        if (this.board == null || this.courseSelectionListener == null) {
            return;
        }

        Map<Integer, SpecializationViewData> nodesById = new HashMap<>();
        for (SpecializationViewData spec : this.board.getSpecializations()) {
            nodesById.put(spec.getUid(), spec);
        }

        CourseViewData closestCourse = null;
        double closestDistance = CLICK_TOLERANCE;

        // Parcourt la route et calcule la distance entre le clic et la route
        for (CourseViewData course : this.board.getCourses()) {
            SpecializationViewData source = nodesById.get(course.getSourceUid());
            SpecializationViewData target = nodesById.get(course.getTargetUid());
            if (source == null || target == null) {
                continue;
            }

            double distance = Line2D.ptSegDist(
                    source.getX(), source.getY(),
                    target.getX(), target.getY(),
                    mouseX, mouseY
            );

            if (distance < closestDistance) {
                closestDistance = distance;
                closestCourse = course;
            }
        }

        if (closestCourse != null) {
            this.courseSelectionListener.accept(closestCourse.getUid());
        }
    }
}
