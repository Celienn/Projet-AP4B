package fr.utbm.ap4b.model;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

// public abstract class Deck {
public class Game {

    private class Rules {

        private int coursesPerPlayer = 45;
        private int minCurriculumPerDraw = 1;
        private int endGameThreshold = 2; // Le tour final peut se déclancher à partir de 0,1,2 pions restant
        private int maxCourseCardDrawsPerTurn = 2;
        private int revealedCourseCardsCount = 5;
        private int initialCurriculumCardsPerPlayer = 2;
        private int curriculumCardsPerDraw = 3;
        private boolean allowDoubleCourses;
        private int longestCourseBonus = 10;
        private int playerCount;
        Map<Integer, Integer> pointsPerCourseLength = new HashMap<Integer, Integer>() {
            {
                put(1, 1);
                put(2, 2);
                put(3, 4);
                put(4, 7);
                put(5, 10);
                put(6, 15);
            }
        };

        public Rules(int playerCount, boolean allowDoubleCourses) {
            this.playerCount = playerCount;
            this.allowDoubleCourses = allowDoubleCourses;
        }

        public boolean isDoubleCourseAllowed() {
            return this.allowDoubleCourses;
        }

        public int getPointsPerLength(int length) {
            return this.pointsPerCourseLength.get(length);
        }

        public int getCoursesPerPlayer() {
            return this.coursesPerPlayer;
        }
    }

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


    public boolean setup(String[] playerNames, String boardName) throws IOException {
        boolean allowDoubleCourses = false;
        int numberOfPlayer = playerNames.length;

        if (numberOfPlayer < 2) 
            return false;

        if (numberOfPlayer > 2) 
            allowDoubleCourses = true;

        this.rules = new Rules(numberOfPlayer, allowDoubleCourses);
        this.players = new Player[numberOfPlayer];

        int playerId = 1;
        int index = 0;

        for (String playerName : playerNames) 
            this.players[index++] = new Player(playerId++, playerName, this.rules.getCoursesPerPlayer());   

        this.currentPlayerId = this.players[0].getId();

        loadGameData(boardName);

        return true;
    }


    public boolean isGameOver() {
        return this.gameOver;
    }

    public boolean isFinalRoundStarted() {
        return this.finalRoundStarted;
    }

    public List<Player> getPlayers() {
        return Arrays.asList(this.players);
    }

    public Player getCurrentPlayer() {
        if (this.players == null || this.players.length == 0) {
            throw new IllegalStateException("Current player not found");
        }

        for (Player player : this.players) {
            if (player.getId() == this.currentPlayerId) {
                return player;
            }
        }

        throw new IllegalStateException("Current player not found");
    }


    private void loadGameData(String name) throws IOException {

        this.gameboard = new Gameboard();

        // Mettre tous les sommets dans le graph
        // Mettre toutes les arêtes dans le graph

        // Mettre auusi toutes les arêtes dans l'objet Course 

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(new File("src/main/java/fr/utbm/ap4b/model/boards.json"));

        JsonNode verticesNode = jsonNode.get("vertices");

        if (verticesNode != null && verticesNode.isArray()) {
            for (JsonNode vertexJSON : verticesNode) {
                
                String vertexString = vertexJSON.asText(); // Ici, asText() fonctionne car c'est une String !

                System.out.println(vertexString);

                this.gameboard.addVertex(new Specialization(vertexString));

            }
        }

        System.out.println(this.gameboard.vertexSet());

        // // Specialization[] arrayOfSpecialization = ReadBoards.getSpecializations();
        // String[] arrayOfStringSpecialization;
        // Specialization[] arrayOfSpecialization;
        

        // for (Specialization Specialization : arrayOfSpecialization) {

        //     this.gameboard.addVertex(Specialization);
            
        // }
       
    }

    public boolean drawCourseCard() {
        if (this.deckCourse.isEmpty())
            return false;

        Player player = getCurrentPlayer();
        CourseCard card = this.deckCourse.draw();
        player.addCourseCard(card);

        return true;
    }

    public boolean pickRevealedCourseCard(int index) {
        if (this.revealedCards == null
                || this.revealedCards.isEmpty()
                || index < 0
                || index >= this.revealedCards.size()
                || this.players == null
                || this.rules == null
                || this.courseCardsDrawnThisTurn >= this.rules.maxCourseCardDrawsPerTurn
                || this.gameOver) {
            return false;
        }

        CourseCard card = this.revealedCards.pick(index);

        int drawsUsed = card.getColor() == CourseType.CREDITS_LIBRES ? 2 : 1;
        int remainingDraws = this.rules.maxCourseCardDrawsPerTurn - this.courseCardsDrawnThisTurn;

        if (remainingDraws < drawsUsed) {
            this.revealedCards.getCards().add(index, card);
            return false;
        }

        this.courseCardsDrawnThisTurn += drawsUsed;
        this.getCurrentPlayer().addCourseCard(card);

        if (this.deckCourse != null && !this.deckCourse.isEmpty()) 
            this.revealedCards.getCards().add(index, this.deckCourse.draw());

        this.courseCardsDrawnThisTurn++;
        return true;
    }

    public boolean endTurn() {
        if (isGameOver() || this.players == null || this.players.length == 0) 
            return false;

        int currentIndex = -1;
        for (int i = 0; i < this.players.length; i++) {
            if (this.players[i].getId() == this.currentPlayerId) {
                currentIndex = i;
                break;
            }
        }

        if (currentIndex == -1) 
            return false;

        int nextIndex = (currentIndex + 1) % this.players.length;
        this.currentPlayerId = this.players[nextIndex].getId();
        this.nextPlayerId = this.currentPlayerId;
        this.courseCardsDrawnThisTurn = 0;

        return true;
    }

    public List<CurriculumCard> drawCurriculumCards() {
        throw new UnsupportedOperationException("Not implemented");
    }

    public boolean chooseCurriculumCards(List<Integer> indices) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public boolean claimCourse(int courseId, CourseType chosenColor) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public boolean canEndTurn() {
        throw new UnsupportedOperationException("Not implemented");
    }

    public int getRemainingLastTurns() {
        throw new UnsupportedOperationException("Not implemented");
    }

    public List<Player> getRanking() {
        throw new UnsupportedOperationException("Not implemented");
    }

    public Gameboard getGameboard() {
        throw new UnsupportedOperationException("Not implemented");
    }

    public List<CourseCard> getRevealedCards() {
        throw new UnsupportedOperationException("Not implemented");
    }

    private void completeTurn() {
        throw new UnsupportedOperationException("Not implemented");
    }

    private void startFinalRound() {
        throw new UnsupportedOperationException("Not implemented");
    }

    private void finishGame() {
        throw new UnsupportedOperationException("Not implemented");
    }

    private void calculateFinalScores() {
        throw new UnsupportedOperationException("Not implemented");
    }

    private void initDecks() {
        throw new UnsupportedOperationException("Not implemented");
    }
  
    public static void main(String[] args)  throws IOException {

        Game game = new Game();

        String[] playerName = {"Enzo", "Célien", "Yann", "Lilko"};

        game.setup(playerName, "Monkey");
        // System.out.println(game.getPlayers());
        // System.out.println(game.isFinalRoundStarted());

        game.loadGameData("Monkey");

        // CourseCard QC = new CourseCard("QC"); 
        // CourseCard OM = new CourseCard("OM"); 
        // CourseCard TM = new CourseCard("TM"); 

        // // Utilisation si vous avez déjà une liste existante
        // List<CourseCard> existingList = new ArrayList<>();
        // existingList.add(QC);
        // existingList.add(OM);
        // existingList.add(TM);
        // existingList.add(QC);
        // existingList.add(OM);
        // existingList.add(TM);
   
        // // On passe une fonction qui retourne cette liste : () -> existingList
        // Deck<CourseCard> deckFromExisting = new Deck<>(() -> existingList);

  
        // System.out.println(deckFromExisting.size());

	}

}

