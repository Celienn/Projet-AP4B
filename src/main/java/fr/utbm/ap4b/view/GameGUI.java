package fr.utbm.ap4b.view;

import fr.utbm.ap4b.model.CourseType;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

// Assemblage final de tous les composants visuels
public class GameGUI extends JFrame {

    private final BoardPanel boardPanel;
    private final PlayersPanel playersPanel;
    private final HandPanel handPanel;
    private final RevealedCardsPanel revealedCardsPanel;
    private final CurriculumPanel curriculumPanel;
    private final GameControlsPanel controlsPanel;
    private final CourseCardRenderer courseCardRenderer;
    private final CurriculumCardRenderer curriculumCardRenderer;
    private GameInputListener inputListener;
    private CourseType selectedCourseColor;

    public GameGUI() {
        setTitle("Projet AP4B - Parcours UTBM");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        this.courseCardRenderer = new CourseCardRenderer();
        this.curriculumCardRenderer = new CurriculumCardRenderer();

        this.boardPanel = new BoardPanel();
        this.playersPanel = new PlayersPanel();
        this.handPanel = new HandPanel(this.courseCardRenderer);
        this.revealedCardsPanel = new RevealedCardsPanel(this.courseCardRenderer);
        this.curriculumPanel = new CurriculumPanel(this.curriculumCardRenderer);
        this.controlsPanel = new GameControlsPanel();

        // Titres visuels autour de chaque type de cartes
        this.revealedCardsPanel.setBorder(BorderFactory.createTitledBorder("Cartes UE visibles"));
        this.handPanel.setBorder(BorderFactory.createTitledBorder("Ma main"));
        this.curriculumPanel.setBorder(BorderFactory.createTitledBorder("Mes cursus"));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.add(this.revealedCardsPanel);
        bottomPanel.add(this.handPanel);
        bottomPanel.add(this.curriculumPanel);
        bottomPanel.add(this.controlsPanel);

        // Placement des elements dans la fenêtre
        add(this.playersPanel, BorderLayout.NORTH);
        add(this.boardPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Connection des listener
        this.boardPanel.setCourseSelectionListener(this::onCourseSelected);
        this.handPanel.setColorSelectionListener(this::onHandColorSelected);
        this.revealedCardsPanel.setCardSelectionListener(this::onPickRevealedCourseCard);
        this.curriculumPanel.setConfirmSelectionListener(
                () -> onChooseCurriculumCards(this.curriculumPanel.getSelectedIndices())
        );
        this.controlsPanel.setDrawCourseCardListener(this::onDrawCourseCard);
        this.controlsPanel.setDrawCurriculumCardsListener(this::onDrawCurriculumCards);
        this.controlsPanel.setEndTurnListener(this::onEndTurn);

        setMinimumSize(new Dimension(1000, 750));
        pack();
        setLocationRelativeTo(null);
    }

    public void setInputListener(GameInputListener listener) {
        this.inputListener = listener;
    }

    public void showSetup() {
        String input = JOptionPane.showInputDialog(
                this,
                "Entrez les noms des joueurs séparés par des virgules :",
                "Nouvelle partie",
                JOptionPane.QUESTION_MESSAGE
        );

        if (input == null || input.isBlank()) {
            return;
        }

        String[] rawNames = input.split(",");
        String[] playerNames = new String[rawNames.length];
        for (int i = 0; i < rawNames.length; i++) {
            playerNames[i] = rawNames[i].trim();
        }

        onStartGame(playerNames, "default");
    }

    // Change les cursus pour permettre la selection
    public void showCurriculumChoice(List<CurriculumCardViewData> cards) {
        this.curriculumPanel.setSelectionMode(true);
        this.curriculumPanel.setCards(cards);
    }

    // Affiche le classement final des joueurs dans une nouvelle fenetre
    public void showRanking(List<PlayerViewData> players) {
        StringBuilder message = new StringBuilder("Classement final :\n\n");
        for (int i = 0; i < players.size(); i++) {
            PlayerViewData player = players.get(i);
            message.append(i + 1)
                    .append(". ")
                    .append(player.getName())
                    .append(" — ")
                    .append(player.getScore())
                    .append(" pts\n");
        }

        JOptionPane.showMessageDialog(this, message.toString(), "Fin de la partie", JOptionPane.INFORMATION_MESSAGE);
    }

    // Met à jour tous les panneaux à partir du nouvel état envoyé par le contrôleur
    public void updateView(GameViewData state) {
        if (state == null) {
            return;
        }

        this.boardPanel.setBoard(state.getBoard());
        this.playersPanel.setPlayers(state.getPlayers(), state.getCurrentPlayerId());
        this.revealedCardsPanel.setCards(state.getRevealedCourseCards());
        this.handPanel.setCards(state.getHandCourseCards());
        this.curriculumPanel.setSelectionMode(false);
        this.curriculumPanel.setCards(state.getCurriculumCards());
        this.controlsPanel.setEndTurnEnabled(state.canEndTurn());

        if (state.isFinalRoundStarted()) {
            setTitle("Projet AP4B - Dernier tour (" + state.getRemainingLastTurns() + " restants)");
        } else {
            setTitle("Projet AP4B - Parcours UTBM");
        }
    }

    // Transmission des éléménts au Contolleur
    private void onStartGame(String[] playerNames, String boardName) {
        if (this.inputListener != null) {
            this.inputListener.startGame(playerNames, boardName);
        }
    }
    private void onDrawCourseCard() {
        if (this.inputListener != null) {
            this.inputListener.drawCourseCard();
        }
    }
    private void onPickRevealedCourseCard(int index) {
        if (this.inputListener != null) {
            this.inputListener.pickRevealedCourseCard(index);
        }
    }
    private void onEndTurn() {
        if (this.inputListener != null) {
            this.inputListener.endTurn();
        }
    }
    private void onDrawCurriculumCards() {
        if (this.inputListener != null) {
            this.inputListener.drawCurriculumCards();
        }
    }
    private void onChooseCurriculumCards(List<Integer> indices) {
        if (this.inputListener != null) {
            this.inputListener.chooseCurriculumCards(indices);
        }
    }
    private void onHandColorSelected(CourseType color) {
        this.selectedCourseColor = color;
    }
    private void onCourseSelected(int courseUid) {
        if (this.inputListener == null) {
            return;
        }
        if (this.selectedCourseColor == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Sélectionne d'abord une couleur de carte dans ta main.",
                    "Aucune couleur sélectionnée",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        this.inputListener.claimCourse(courseUid, this.selectedCourseColor);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameGUI gui = new GameGUI();
            gui.setVisible(true);
        });
    }
}
