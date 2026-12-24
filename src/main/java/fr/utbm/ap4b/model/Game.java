package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.List;


// public abstract class Deck {
public class Game {

    private Deck<CourseCard> revealedCards;
    private Deck<CourseCard> deckCourse;
    private Deck<CurriculumCard> deckCurriculum;
    private Player[] players;
    private Rules rules;
    private int nextPlayerId;
    private Gameboard gameboard;
    private int currentPlayerId;
    private int remainingLastTurns;
    private int courseCardsDrawnThisTurn;
    private boolean finalRoundStarted = false;
    private boolean gameOver = false;
    private List<CurriculumCard> pendingCurriculumCards;
    private boolean finalScoresCalculated = false;


    public Game() {
    }

  
        //         + Game()
        // + setup(playerNames : String[], boardName : String) : boolean
        // + drawCourseCard() : boolean
        // + pickRevealedCourseCard(index : int) : boolean
        // + endTurn() : boolean
        // + drawCurriculumCards() : List<CurriculumCard>
        // + chooseCurriculumCards(indices : List<Integer>) : boolean
        // + claimCourse(courseId : int, chosenColor : CourseType) : boolean
        // + canEndTurn() : boolean
        // + isFinalRoundStarted() : boolean
        // + getRemainingLastTurns() : int
        // + isGameOver() : boolean
        // + getRanking() : List<Player>
        // + getGameboard() : Gameboard
        // + getPlayers() : List<Player>
        // + getCurrentPlayer() : Player
        // + getRevealedCards() : List<CourseCard>
        // - completeTurn() : void
        // - startFinalRound() : void
        // - finishGame() : void
        // - calculateFinalScores() : void
        // - loadGameData(name : String)
        // - initDecks() : void



}

