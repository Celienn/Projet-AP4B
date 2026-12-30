package fr.utbm.ap4b.view;

import fr.utbm.ap4b.model.CourseType;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;
import javax.swing.BorderFactory;

public class HandPanel extends CardCollectionPanel<CourseCardViewData> {
    // Listener de la couleur utiliser par le joueur
    private Consumer<CourseType> colorSelectionListener;
    // Couleur actuellement sélectionnée par le joueur
    private CourseType selectedColor;

    public HandPanel() {
        super(new CourseCardRenderer());
    }

    public HandPanel(CourseCardRenderer renderer) {
        super(renderer);
    }

    public void setColorSelectionListener(Consumer<CourseType> listener) {
        this.colorSelectionListener = listener;
    }

    public CourseType getSelectedColor() {
        return this.selectedColor;
    }

    @Override
    public void configureCardPanel(CardPanel<CourseCardViewData> panel, CourseCardViewData card, int index) {
        // Change le curseur en petite main quand on survol la carte
        panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        updateBorder(panel, card.getColor() == this.selectedColor);

        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onCardSelected(card);
            }

            // Met une bordure autour de la carte si survolé
            @Override
            public void mouseEntered(MouseEvent e) {
                if (card.getColor() != selectedColor) {
                    panel.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));
                }
            }

            // Remet la bordure normal apres le survol
            @Override
            public void mouseExited(MouseEvent e) {
                updateBorder(panel, card.getColor() == selectedColor);
            }
        });
    }

    private void onCardSelected(CourseCardViewData card) {
        this.selectedColor = card.getColor();

        // Met à jour la bordure de chaque carte pour surligner toutes celles de la couleur choisie
        for (int i = 0; i < this.cardPanels.size(); i++) {
            CourseCardViewData current = this.cards.get(i);
            updateBorder(this.cardPanels.get(i), current.getColor() == this.selectedColor);
        }

        if (this.colorSelectionListener != null) {
            this.colorSelectionListener.accept(this.selectedColor);
        }
    }

    // Applique une bordure bleue épaisse si la carte est sélectionnée, grise sinon
    private void updateBorder(CardPanel<CourseCardViewData> panel, boolean selected) {
        if (selected) {
            panel.setBorder(BorderFactory.createLineBorder(new Color(30, 100, 200), 3));
        } else {
            panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        }
    }
}
