package fr.utbm.ap4b.view;

import java.util.List;

public class GameViewData {

    private final BoardViewData board; 
    private final List<PlayerViewData> players;
    private final int currentPlayerId;
    private final List<CourseCardViewData> revealedCourseCards; 
    private final List<CourseCardViewData> handCourseCards; 
    private final List<CurriculumCardViewData> curriculumCards; 
    private final boolean finalRoundStarted; 
    private final int remainingLastTurns;
    private final boolean canEndTurn; 
    private final boolean gameOver; 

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
