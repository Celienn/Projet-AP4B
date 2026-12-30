package fr.utbm.ap4b.view;

import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public abstract class CardCollectionPanel<T extends CardViewData> extends JPanel {

    // Liste des cartes affichées par groupe
    public final List<CardPanel<T>> cardPanels = new ArrayList<>();
    // Liste des cartes afficchées unitairement
    public final List<T> cards = new ArrayList<>();
    // Le visuel de chaque carte
    public final CardRenderer<T> cardRenderer;

    public CardCollectionPanel(CardRenderer<T> cardRenderer) {
        this.cardRenderer = cardRenderer;
        setLayout(new FlowLayout(FlowLayout.LEFT, 8, 6));
    }

    // Remplace les cartes affichées par des nouvelles
    public void setCards(List<T> newCards) {
        // Vide les composants visuels et nos listes internes
        removeAll();
        this.cardPanels.clear();
        this.cards.clear();

        if (newCards != null) {
            for (int i = 0; i < newCards.size(); i++) {
                T card = newCards.get(i);
                CardPanel<T> panel = new CardPanel<>(card, this.cardRenderer);

                configureCardPanel(panel, card, i);

                this.cards.add(card);
                this.cardPanels.add(panel);
                add(panel);
            }
        }

        revalidate();
        repaint();
    }

    public void configureCardPanel(CardPanel<T> panel, T card, int index) {}
}
