package fr.utbm.ap4b.view;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JPanel;

// Regroupe tous les boutons des actions que peuevent faire les joueurs
public class GameControlsPanel extends JPanel {

    private final JButton drawCourseCardButton;
    private final JButton drawCurriculumCardsButton;
    private final JButton endTurnButton;

    // actions lors de l'appui du bouton
    private Runnable drawCourseCardListener;
    private Runnable drawCurriculumCardsListener;
    private Runnable endTurnListener;

    // Crée les boutons, les place et leur ajoute les actions qui leur sont attribués
    public GameControlsPanel() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 8));

        this.drawCourseCardButton = new JButton("Piocher une carte UE");
        this.drawCurriculumCardsButton = new JButton("Piocher des cursus");
        this.endTurnButton = new JButton("Fin du tour");

        this.drawCourseCardButton.addActionListener(e -> {
            if (this.drawCourseCardListener != null) {
                this.drawCourseCardListener.run();
            }
        });

        this.drawCurriculumCardsButton.addActionListener(e -> {
            if (this.drawCurriculumCardsListener != null) {
                this.drawCurriculumCardsListener.run();
            }
        });

        this.endTurnButton.addActionListener(e -> {
            if (this.endTurnListener != null) {
                this.endTurnListener.run();
            }
        });

        add(this.drawCourseCardButton);
        add(this.drawCurriculumCardsButton);
        add(this.endTurnButton);
    }

    // pour definir dans le controlleur ce que doit faire chaque action
    public void setDrawCourseCardListener(Runnable listener) {
        this.drawCourseCardListener = listener;
    }

    public void setDrawCurriculumCardsListener(Runnable listener) {
        this.drawCurriculumCardsListener = listener;
    }

    public void setEndTurnListener(Runnable listener) {
        this.endTurnListener = listener;
    }

    public void setEndTurnEnabled(boolean enabled) {
        this.endTurnButton.setEnabled(enabled);
    }
}
