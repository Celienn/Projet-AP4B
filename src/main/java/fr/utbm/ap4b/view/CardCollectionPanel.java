package fr.utbm.ap4b.view;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public abstract class CardCollectionPanel<T extends CardViewData> extends JPanel {

    private final List<CardPanel<T>> cardPanels = new ArrayList<>();
    private final CardRenderer<T> cardRenderer;

    public CardCollectionPanel(CardRenderer<T> cardRenderer) {
        this.cardRenderer = cardRenderer;
    }

    public void setCards(List<T> cards) {

        removeAll();

        cardPanels.clear();

        for (T card : cards) {

            CardPanel<T> cardPanel = new CardPanel<>(card, cardRenderer);

            cardPanels.add(cardPanel);

            add(cardPanel);
        }

        revalidate();
        repaint();
    }
}
