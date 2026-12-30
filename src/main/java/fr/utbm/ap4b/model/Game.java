package fr.utbm.ap4b.model;

import java.rmi.UnexpectedException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

public class Game {

    private class Rules {

        private int coursesPerPlayer = 45;
        private int minCurriculumPerDraw = 1;
        private int endGameThreshold = 2;
        private int maxCourseCardDrawsPerTurn = 2;
        private int revealedCourseCardsCount = 5;
        private int minInitialCurriculumCardsToKeep = 2;
        private int initialCoursesCardsPerPlayer = 2;
        private int curriculumCardsPerDraw = 3;
        private boolean allowDoubleCourses;
        private int longestCourseBonus = 10;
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

        public Rules(int playerCount) {
            this.allowDoubleCourses = playerCount > 3;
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
    private Gameboard gameboard;
    private int currentPlayerId;
    private int remainingLastTurns;
    private int courseCardsDrawnThisTurn;
    private boolean finalRoundStarted;
    private boolean gameOver;
    private List<CurriculumCard> pendingCurriculumCards = new ArrayList<>();
    private boolean initialCurriculumSelectionInProgress;
    private boolean finalScoresCalculated;

    public Game() {

    }

    public boolean setup(String[] playerNames, String boardName) throws IOException {
        int numberOfPlayer = playerNames.length;

        if (numberOfPlayer < 2)
            return false;

        loadGameData(boardName);
        initCourseDeck();

        this.rules = new Rules(numberOfPlayer);
        this.pendingCurriculumCards.clear();
        this.initialCurriculumSelectionInProgress = false;
        this.gameOver = false;
        this.finalRoundStarted = false;
        this.finalScoresCalculated = false;
        this.remainingLastTurns = 0;
        this.courseCardsDrawnThisTurn = 0;

        int playerId = 1;
        int index = 0;
        this.players = new Player[numberOfPlayer];
        for (String playerName : playerNames)
            this.players[index++] = new Player(playerId++, playerName, this.rules.getCoursesPerPlayer());

        this.currentPlayerId = this.players[0].getId();
        this.revealedCards = new Deck<>();

        if(this.revealedCards.size() + this.deckCourse.size() < rules.revealedCourseCardsCount)
            throw new UnexpectedException("Number of cards available and revealed in the deck is less than 6");

        if(this.deckCourse.size() < 1)
            throw new UnexpectedException("Deck Course is empty");

        while (this.revealedCards.size() < rules.revealedCourseCardsCount) {
            revealedCards.add(deckCourse.pick(0));
        }

        for(Player player : players){
            for (int i = 0; i < this.rules.initialCoursesCardsPerPlayer; i++){
                player.addCourseCard(deckCourse.draw());
            }
        }

        int initialCurriculumCardsRequired = numberOfPlayer * this.rules.curriculumCardsPerDraw;
        if (this.deckCurriculum.size() < initialCurriculumCardsRequired)
            throw new IllegalStateException("Not enough curriculum cards for the initial deal");

        this.initialCurriculumSelectionInProgress = true;
        while (this.pendingCurriculumCards.size() < this.rules.curriculumCardsPerDraw)
            this.pendingCurriculumCards.add(this.deckCurriculum.draw());

        return true;
    }

    private void initCourseDeck() {
        this.deckCourse = new Deck<>(() -> {
        List<CourseCard> cards = new ArrayList<>();

        for (CourseType type : CourseType.values()) {
            for (int i = 0; i < 10; i++) {
                cards.add(new CourseCard(type.name()));
            }
        }

        return cards;
    });

    this.deckCourse.shuffle();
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
        if (name == null || name.isBlank() || name.contains("/") || name.contains("\\") || name.equals(".") || name.equals(".."))
            throw new IllegalArgumentException("Invalid board name");

        String resourcePath = "/boards/" + name + ".json";
        InputStream input = Game.class.getResourceAsStream(resourcePath);
        if (input == null) {
            throw new IOException("Board not found: " + name);
        }
        JsonNode boardData = new ObjectMapper().readTree(input);
        input.close();

        if (boardData == null || !boardData.path("vertices").isArray() || !boardData.path("edges").isArray() || !boardData.path("curriculums").isArray())
            throw new IOException("Board must contain vertices, edges and curriculums arrays: " + name);

        Gameboard loadedBoard = new Gameboard();
        Map<Integer, Specialization> specializations = new HashMap<>();
        for (JsonNode vertex : boardData.path("vertices")) {
            if (!vertex.path("id").isInt() || vertex.path("id").intValue() <= 0 || !vertex.path("name").isTextual() || vertex.path("name").textValue().isBlank())
                throw new IOException("Invalid specialization in board" + name + ": " + vertex.toString());

            int id = vertex.path("id").intValue();
            Specialization specialization = new Specialization(vertex.path("name").textValue(), id);
            if (specializations.putIfAbsent(id, specialization) != null)
                throw new IOException("Duplicate specialization id " + id + " in board: " + name);

            loadedBoard.addVertex(specialization);
        }

        Set<Integer> courseIds = new HashSet<>();
        for (JsonNode edge : boardData.path("edges")) {
            if (!edge.path("id").isInt() || edge.path("id").intValue() <= 0
                    || !edge.path("source").isInt() || !edge.path("target").isInt()
                    || !edge.path("length").isInt() || edge.path("length").intValue() < 1
                    || edge.path("length").intValue() > 6 || !edge.path("type").isTextual())
                throw new IOException("Invalid course in board: " + name);

            int id = edge.path("id").intValue();
            if (!courseIds.add(id))
                throw new IOException("Duplicate course id " + id + " in board: " + name);

            Specialization source = specializations.get(edge.path("source").intValue());
            Specialization target = specializations.get(edge.path("target").intValue());
            if (source == null || target == null || source.equals(target))
                throw new IOException("Invalid endpoints for course " + id + " in board: " + name);

            CourseType type;
            try {
                type = CourseType.valueOf(edge.path("type").textValue());
            } catch (IllegalArgumentException exception) {
                throw new IOException("Invalid type for course " + id + " in board: " + name, exception);
            }

            Course course = new Course(type, id, edge.path("length").intValue(), 0, source, target);
            if (!loadedBoard.addEdge(source, target, course))
                throw new IOException("Unable to add course " + id + " in board: " + name);
        }

        List<CurriculumCard> curriculumCards = new ArrayList<>();
        Set<Integer> curriculumIds = new HashSet<>();
        for (JsonNode curriculum : boardData.path("curriculums")) {
            if (!curriculum.path("id").isInt() || curriculum.path("id").intValue() <= 0
                    || !curriculum.path("source").isInt() || !curriculum.path("target").isInt()
                    || !curriculum.path("points").isInt() || curriculum.path("points").intValue() < 0)
                throw new IOException("Invalid curriculum in board: " + name);

            int id = curriculum.path("id").intValue();
            if (!curriculumIds.add(id))
                throw new IOException("Duplicate curriculum id " + id + " in board: " + name);

            Specialization source = specializations.get(curriculum.path("source").intValue());
            Specialization target = specializations.get(curriculum.path("target").intValue());
            if (source == null || target == null || source.equals(target))
                throw new IOException("Invalid endpoints for curriculum " + id + " in board: " + name);

            curriculumCards.add(new CurriculumCard(id, source, target, curriculum.path("points").intValue()));
        }

        Deck<CurriculumCard> loadedCurriculums = new Deck<>(() -> curriculumCards);
        loadedCurriculums.shuffle();
        this.gameboard = loadedBoard;
        this.deckCurriculum = loadedCurriculums;
    }

    public boolean drawCourseCard() {
        if (this.rules == null || isGameOver() || !this.pendingCurriculumCards.isEmpty() || this.courseCardsDrawnThisTurn >= this.rules.maxCourseCardDrawsPerTurn)
            return false;

        if (this.deckCourse.isEmpty())
            return false;

        Player player = getCurrentPlayer();
        CourseCard card = this.deckCourse.draw();
        player.addCourseCard(card);
        this.courseCardsDrawnThisTurn++;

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
                || !this.pendingCurriculumCards.isEmpty()
                || this.gameOver) {
            return false;
        }

        CourseCard card = this.revealedCards.pick(index);

        int drawsUsed = card.getColor() == CourseType.CREDITS_LIBRES ? 2 : 1;
        int remainingDraws = this.rules.maxCourseCardDrawsPerTurn - this.courseCardsDrawnThisTurn;

        if (remainingDraws < drawsUsed) {
            this.revealedCards.add(index, card);
            return false;
        }

        this.courseCardsDrawnThisTurn += drawsUsed;
        this.getCurrentPlayer().addCourseCard(card);

        if (this.deckCourse != null && !this.deckCourse.isEmpty())
            this.revealedCards.add(index, this.deckCourse.draw());

        return true;
    }

    public boolean endTurn() {
        if (!this.canEndTurn())
            return false;

        return this.advanceTurn();
    }

    private boolean advanceTurn() {
        if (isGameOver() || this.players == null || this.players.length == 0 || !this.pendingCurriculumCards.isEmpty())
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
        this.courseCardsDrawnThisTurn = 0;

        if (this.finalRoundStarted) {
            this.remainingLastTurns--;
            if (this.remainingLastTurns <= 0) {
                finishGame();
            }
        }

        return true;
    }

    public List<CurriculumCard> drawCurriculumCards() {
        if (this.rules == null || this.deckCurriculum == null)
            throw new IllegalStateException("Curriculum deck is not initialized");

        if (this.gameOver)
            throw new IllegalStateException("Cannot draw curriculum cards after the game is over");

        if (this.initialCurriculumSelectionInProgress) {
            if (this.pendingCurriculumCards.isEmpty())
                throw new IllegalStateException("Initial curriculum cards are not available");
            return List.copyOf(this.pendingCurriculumCards);
        }

        if (this.courseCardsDrawnThisTurn > 0)
            throw new IllegalStateException("Cannot draw curriculum cards during this turn");

        if (!this.pendingCurriculumCards.isEmpty())
            throw new IllegalStateException("Curriculum cards are awaiting selection");

        while (this.pendingCurriculumCards.size() < this.rules.curriculumCardsPerDraw && !this.deckCurriculum.isEmpty())
            this.pendingCurriculumCards.add(this.deckCurriculum.draw());

        return List.copyOf(this.pendingCurriculumCards);
    }

    public boolean chooseCurriculumCards(List<Integer> indices) {
        if (this.rules == null || this.deckCurriculum == null)
            throw new IllegalStateException("Curriculum deck is not initialized");

        int minimumCardsToKeep = this.initialCurriculumSelectionInProgress ? this.rules.minInitialCurriculumCardsToKeep : this.rules.minCurriculumPerDraw;
        if (this.gameOver || this.pendingCurriculumCards.isEmpty() || indices == null || indices.size() < minimumCardsToKeep)
            return false;

        Set<Integer> selectedIndices = new HashSet<>();
        for (Integer index : indices)
            if (index == null || index < 0 || index >= this.pendingCurriculumCards.size() || !selectedIndices.add(index))
                return false;

        Player player = this.getCurrentPlayer();
        for (int i = 0; i < this.pendingCurriculumCards.size(); i++) {
            CurriculumCard card = this.pendingCurriculumCards.get(i);
            if (selectedIndices.contains(i))
                player.addCurriculumCard(card);
            else
                this.deckCurriculum.getCards().add(card);
        }

        this.pendingCurriculumCards.clear();
        if (this.initialCurriculumSelectionInProgress) {
            this.completeTurn();
            if (this.currentPlayerId == this.players[0].getId()) {
                this.initialCurriculumSelectionInProgress = false;
            } else {
                while (this.pendingCurriculumCards.size() < this.rules.curriculumCardsPerDraw)
                    this.pendingCurriculumCards.add(this.deckCurriculum.draw());
            }
            return true;
        }

        return this.advanceTurn();
    }

    public boolean claimCourse(int courseId, CourseType chosenColor) {
        if (this.rules == null || this.gameboard == null || this.players == null || this.gameOver || !this.pendingCurriculumCards.isEmpty() || this.courseCardsDrawnThisTurn > 0 || chosenColor == null)
            return false;

        Player player = this.getCurrentPlayer();
        Course selected = null;
        for (Course course : this.gameboard.getClaimableCourses(this.rules.isDoubleCourseAllowed(), player.getId())) {
            if (course.id() == courseId) {
                selected = course;
                break;
            }
        }

        if (selected == null || ((selected.type() != CourseType.CREDITS_LIBRES) && (chosenColor != selected.type()) && (chosenColor != CourseType.CREDITS_LIBRES)))
            return false;

        if (!player.placeCourses(selected.length(), chosenColor))
            return false;

        if (!this.gameboard.claimCourse(selected, player.getId(), chosenColor))
            throw new IllegalStateException("Unable to claim an available course");

        player.addScore(this.rules.getPointsPerLength(selected.length()));
        if (!this.finalRoundStarted && player.getPawns() <= this.rules.endGameThreshold) {
            this.finalRoundStarted = true;
            this.remainingLastTurns = this.players.length;
        }

        return this.advanceTurn();
    }

    public boolean canEndTurn() {
        if (this.rules == null || this.players == null || this.players.length == 0 || this.gameboard == null)
            throw new IllegalStateException("Game is not initialized");

        if (isGameOver() || !this.pendingCurriculumCards.isEmpty() || this.courseCardsDrawnThisTurn <= 0)
            return false;

        for (Player player : this.players) {
            if (player.getId() == this.currentPlayerId)
                return true;
        }

        throw new IllegalStateException("Current player not found");
    }

    public int getRemainingLastTurns() {
        return this.remainingLastTurns;
    }

    public List<Player> getRanking() {
        List<Player> ranking = new ArrayList<>(Arrays.asList(this.players));
        ranking.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
        return ranking;
    }

    public Gameboard getGameboard() {
        if (this.gameboard == null)
            throw new IllegalStateException("Gameboard is not initialized");
        return this.gameboard;
    }

    public List<CourseCard> getRevealedCards() {
        if(revealedCards == null) 
            throw new UnknownError("RevealedCards is empty");

        return revealedCards.getCards();
    }

    private void completeTurn() {
        if (this.players == null || this.players.length == 0 || isGameOver())
            return;

        if (this.finalRoundStarted) {
            this.remainingLastTurns--;
            if (this.remainingLastTurns <= 0) {
                finishGame();
                return;
            }
        }

        int currentIndex = -1;
        for (int i = 0; i < this.players.length; i++) {
            if (this.players[i].getId() == this.currentPlayerId) {
                currentIndex = i;
                break;
            }
        }

        if (currentIndex == -1)
            return;

        int nextIndex = (currentIndex + 1) % this.players.length;
        this.currentPlayerId = this.players[nextIndex].getId();
        this.courseCardsDrawnThisTurn = 0;
    }

    private void startFinalRound() {
        boolean RealEndTurn = false;
        for(Player player : players){
            if (player.getPawns() < this.rules.endGameThreshold+1) {
                RealEndTurn = true;
            }
        }

        if(RealEndTurn){
            finalRoundStarted = true;
            remainingLastTurns = players.length - 1;
            completeTurn();
        }
    }

    private void finishGame() {
        calculateFinalScores();
        this.gameOver = true;
    }

    private void calculateFinalScores() {
        if (this.finalScoresCalculated) return;
        for (Player player : players) {
            ArrayList<CurriculumCard> curri = player.getCurriculums();

            for (CurriculumCard curriculum : curri) {
                if (this.gameboard.isCurriculumCompleted(player, curriculum)) {
                    player.addScore(curriculum.getPoints());
                } else {
                    player.addScore(-curriculum.getPoints());
                }
            }
        }

        for (Player player : findPlayersWithLongestPath()) {
            player.addScore(this.rules.longestCourseBonus);
        }

        this.finalScoresCalculated = true;
    }

    private List<Player> findPlayersWithLongestPath(){
        int maxLength = 0;
        List<Player> longestPathPlayers = new ArrayList<>();

        for (Player player : players) {
            int length = this.gameboard.calculateLongestPath(player);

            if (length > maxLength) {
                maxLength = length;
                longestPathPlayers.clear();
                longestPathPlayers.add(player);
            } else if (length == maxLength && length > 0) {
                longestPathPlayers.add(player);
            }
        }

        return longestPathPlayers;
    }
}