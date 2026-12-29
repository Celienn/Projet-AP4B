package fr.utbm.ap4b.view;

import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

public class PlayersPanel extends JPanel {

    private final List<PlayerPanel> playerPanels = new ArrayList<>();

    public PlayersPanel() {
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
    }

    // Met à jour la liste des joueurs
    public void setPlayers(List<PlayerViewData> players) {
        setPlayers(players, -1);
    }

    // Surligne celui dont l'id vaut currentPlayerId
    public void setPlayers(List<PlayerViewData> players, int currentPlayerId) {
        removeAll();
        this.playerPanels.clear();

        if (players != null) {
            for (PlayerViewData player : players) {
                PlayerPanel panel = new PlayerPanel();
                panel.setPlayer(player);
                panel.setCurrentPlayer(player.getId() == currentPlayerId);
                this.playerPanels.add(panel);
                add(panel);
            }
        }

        revalidate();
        repaint();
    }
}
