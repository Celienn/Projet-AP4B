package fr.utbm.ap4b.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JButton;

// Affichage les cartes Cursus (celles du joueur ou celles à choisir lors d'une pioche).
public class CurriculumPanel extends CardCollectionPanel<CurriculumCardViewData> {

    // Ensemble des indices actuellement sélectionnés
    private final Set<Integer> selectedIndices = new HashSet<>();
    private final JButton confirmButton;
    private Runnable confirmSelectionListener;
    private boolean selectionMode = false;

    public CurriculumPanel() {
        this(new CurriculumCardRenderer());
    }

    // Initialise le visuel et prépare le bouton de validation (caché si pas besoin)
    public CurriculumPanel(CurriculumCardRenderer renderer) {
        super(renderer);

        this.confirmButton = new JButton("Valider les cursus");
        this.confirmButton.setVisible(false);
        this.confirmButton.addActionListener(e -> {
            if (this.confirmSelectionListener != null) {
                this.confirmSelectionListener.run();
            }
        });

        add(this.confirmButton);
    }

    public void setSelectionMode(boolean enabled) {
        this.selectionMode = enabled;
        this.selectedIndices.clear();
        this.confirmButton.setVisible(enabled);
        revalidate();
        repaint();
    }

    public void setConfirmSelectionListener(Runnable listener) {
        this.confirmSelectionListener = listener;
    }

    public List<Integer> getSelectedIndices() {
        List<Integer> sorted = new ArrayList<>(this.selectedIndices);
        sorted.sort(Integer::compareTo);
        return sorted;
    }

    @Override
    public void setCards(List<CurriculumCardViewData> newCards) {
        this.selectedIndices.clear();
        super.setCards(newCards);
        if (this.confirmButton != null) {
            this.confirmButton.setVisible(this.selectionMode);
            add(this.confirmButton);
        }
        revalidate();
        repaint();
    }

    // Rend les cartes Cursus cliquable en mode sélection et indique si elle est validée
    @Override
    public void configureCardPanel(CardPanel<CurriculumCardViewData> panel, CurriculumCardViewData card, int index) {
        updateCardBorder(panel, card, index);

        if (this.selectionMode) {
            panel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            panel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    toggleSelection(index);
                }
            });
        }
    }

    // Ajoute ou retire une element cliqué de la sélection puis met à jour la bordure de la carte
    private void toggleSelection(int index) {
        if (this.selectedIndices.contains(index)) {
            this.selectedIndices.remove(index);
        } else {
            this.selectedIndices.add(index);
        }
        updateCardBorder(this.cardPanels.get(index), this.cards.get(index), index);
    }

    // Bordure bleue si sélectionnée, verte si déjà complétée, grise sinon
    private void updateCardBorder(CardPanel<CurriculumCardViewData> panel, CurriculumCardViewData card, int index) {
        if (this.selectionMode && this.selectedIndices.contains(index)) {
            panel.setBorder(BorderFactory.createLineBorder(new Color(30, 100, 200), 3));
        } else if (card.isCompleted()) {
            panel.setBorder(BorderFactory.createLineBorder(new Color(40, 150, 60), 2));
        } else {
            panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        }
    }
}
