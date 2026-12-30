package fr.utbm.ap4b.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PlayerPanel extends JPanel {

    private PlayerViewData player;

    private final JPanel colorSwatch; // pastille de la même couleur que les routes du joueur
    private final JLabel nameLabel;
    private final JLabel scoreLabel;
    private final JLabel pawnsLabel;

    public PlayerPanel() {
        // BoxLayout en Y_AXIS sert a ce que les infos soit les une sous les autres
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY, 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        setBackground(Color.WHITE);

        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        headerPanel.setOpaque(false);
        headerPanel.setAlignmentX(LEFT_ALIGNMENT);

        this.colorSwatch = new JPanel();
        this.colorSwatch.setPreferredSize(new Dimension(12, 12));
        this.colorSwatch.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        this.colorSwatch.setBackground(Color.LIGHT_GRAY);

        this.nameLabel = new JLabel("-");
        this.nameLabel.setFont(this.nameLabel.getFont().deriveFont(Font.BOLD, 14f)); //agrandit le nom pour qu'on le voit
        headerPanel.add(this.colorSwatch);
        headerPanel.add(this.nameLabel);

        this.scoreLabel = new JLabel("Score : 0");
        this.scoreLabel.setAlignmentX(LEFT_ALIGNMENT);
        this.pawnsLabel = new JLabel("Pions : 0");
        this.pawnsLabel.setAlignmentX(LEFT_ALIGNMENT);

        add(headerPanel);
        add(this.scoreLabel);
        add(this.pawnsLabel);
    }

    // Met à jour les textes affichés à partir de ceux du joueur et si il n'y a rien remet tout en etat par defaut
    public void setPlayer(PlayerViewData player) {
        this.player = player;
        if (player == null) {
            this.colorSwatch.setBackground(Color.LIGHT_GRAY);
            this.nameLabel.setText("-");
            this.scoreLabel.setText("Score : 0");
            this.pawnsLabel.setText("Pions : 0");
            return;
        }

        this.colorSwatch.setBackground(BoardRenderer.getPlayerColor(player.getId()));
        this.nameLabel.setText(player.getName());
        this.scoreLabel.setText("Score : " + player.getScore());
        this.pawnsLabel.setText("Pions : " + player.getPawnsRemaining());
    }

    // Change la couleur de fond et la bordure selon le joueur qui joue (ca sera plus simple a comprendre c'est a qui de jouer)
    public void setCurrentPlayer(boolean isCurrent) {
        if (isCurrent) {
            setBackground(new Color(220, 238, 255));
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(45, 110, 190), 2),
                    BorderFactory.createEmptyBorder(7, 11, 7, 11)
            ));
        } else {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.GRAY, 1),
                    BorderFactory.createEmptyBorder(8, 12, 8, 12)
            ));
        }
    }

    public PlayerViewData getPlayer() {
        return this.player;
    }
}
