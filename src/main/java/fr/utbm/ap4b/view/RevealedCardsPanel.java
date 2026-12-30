package fr.utbm.ap4b.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;
import javax.swing.BorderFactory;

public class RevealedCardsPanel extends CardCollectionPanel<CourseCardViewData> {

    private Consumer<Integer> cardSelectionListener;

    public RevealedCardsPanel() {
        super(new CourseCardRenderer());
    }

    public RevealedCardsPanel(CourseCardRenderer renderer) {
        super(renderer);
    }

    public void setCardSelectionListener(Consumer<Integer> listener) {
        this.cardSelectionListener = listener;
    }

    // Chaque carte visible devient cliquable et transmet son index au listener
    @Override
    public void configureCardPanel(CardPanel<CourseCardViewData> panel, CourseCardViewData card, int index) {
        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (cardSelectionListener != null) {
                    cardSelectionListener.accept(index);
                }
            }
        });
    }
}
