package fr.utbm.ap4b.view;

import java.util.List;

public class GameViewData {

    private final BoardViewData board; // Pas sûr pour le final ?
    private final List<PlayerViewData> players;
    private int currentPlayerId; // Pas final, car à chaque tour ça change
    private List<CourseCardViewData> revealedCourseCards; // Pas sûr du final, car le nombre de carte dans l'objet reste le même mais, l'objet va changer
    private List<CourseCardViewData> handCourseCards; // Pas sûr du final, car le nombre de carte dans l'objet reste le même mais, l'objet va changer
    private List<CurriculumCardViewData> curriculumCards; // Pas final, car le nombre de carte va changer
    private boolean finalRoundStarted; // Pas final, sinon on peut pas changer la valeur
    private final int remainingLastTurns; // Je sais pas si ça change ?
    private boolean canEndTurn; // Pas final, sinon on peut pas changer la valeur
    private boolean gameOver; // Pas final, sinon on peut pas changer la valeur

    // Construit le plateau
    public GameViewData(
            BoardViewData board,
            List<PlayerViewData> players,
            int currentPlayerId,
            List<CourseCardViewData> revealedCourseCards,
            List<CourseCardViewData> handCourseCards,
            List<CurriculumCardViewData> curriculumCards,
            boolean finalRoundStarted,
            int remainingLastTurns,
            boolean canEndTurn,
            boolean gameOver) {
                
        this.board = board;
        this.players = List.copyOf(players);
        this.currentPlayerId = currentPlayerId;
        this.revealedCourseCards = List.copyOf(revealedCourseCards);
        this.handCourseCards = List.copyOf(handCourseCards);
        this.curriculumCards = List.copyOf(curriculumCards);
        this.finalRoundStarted = finalRoundStarted;
        this.remainingLastTurns = remainingLastTurns;
        this.canEndTurn = canEndTurn;
        this.gameOver = gameOver;
    }

    public BoardViewData getBoard() {
        return this.board;
    }

    public List<PlayerViewData> getPlayers() {
        return this.players;
    }

    public int getCurrentPlayerId() {
        return this.currentPlayerId;
    }

    public List<CourseCardViewData> getRevealedCourseCards() {
        return this.revealedCourseCards;
    }

    public List<CourseCardViewData> getHandCourseCards() {
        return this.handCourseCards;
    }

    public List<CurriculumCardViewData> getCurriculumCards() {
        return this.curriculumCards;
    }

    public boolean isFinalRoundStarted() {
        return this.finalRoundStarted;
    }

    public int getRemainingLastTurns() {
        return this.remainingLastTurns;
    }

    public boolean canEndTurn() {
        return this.canEndTurn;
    }

    public boolean isGameOver() {
        return this.gameOver;
    }
}
