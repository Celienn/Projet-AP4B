package fr.utbm.ap4b.controller;

import fr.utbm.ap4b.model.*;
import fr.utbm.ap4b.view.*;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class GameController implements GameInputListener {

    private final Game game;
    private final GameGUI view;

    // Cartes de cursus actuellement proposées au joueur.
    // On les conserve pour pouvoir les convertir en ViewData
    // et réafficher le choix si la sélection est invalide.
    private List<CurriculumCard> pendingCurriculumCards = new ArrayList<>();

    // Identifiants utilisés pour représenter les cartes dans la vue.
    private final Map<CourseCard, Integer> courseCardIds = new IdentityHashMap<>();
    private int nextCourseCardUid = 1;

    private static final int BOARD_CENTER_X = 500;
    private static final int BOARD_CENTER_Y = 350;
    private static final int BOARD_RADIUS = 250;

    public GameController(Game game, GameGUI view) {

        this.game = Objects.requireNonNull(game);
        this.view = Objects.requireNonNull(view);

        // La vue transmettra désormais ses actions au contrôleur.
        this.view.setInputListener(this);

        // Affichage initial de l'écran de configuration.
        this.view.showSetup();
    }

    @Override
    public void startGame(String[] playerNames, String boardName) {

        boolean success = game.setup(playerNames, boardName);

        if (success) {
            pendingCurriculumCards.clear();
            updateView();
        } else {
            // La configuration n'a pas pu être effectuée.
            view.showSetup();
        }

    }

    // @Override
    // public void startGame(String[] playerNames, String boardName) throws
    // IOException {

    // boolean success = game.setup(playerNames, boardName);

    // if (success) {
    // pendingCurriculumCards.clear();
    // updateView();
    // } else {
    // // La configuration n'a pas pu être effectuée.
    // view.showSetup();
    // }
    // }

    @Override
    public void drawCourseCard() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'drawCourseCard'");
    }

    @Override
    public void pickRevealedCourseCard(int index) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'pickRevealedCourseCard'");
    }

    @Override
    public void endTurn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'endTurn'");
    }

    @Override
    public void drawCurriculumCards() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'drawCurriculumCards'");
    }

    @Override
    public void chooseCurriculumCards(List<Integer> indices) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'chooseCurriculumCards'");
    }

    @Override
    public void claimCourse(int courseUid, CourseType chosenColor) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'claimCourse'");
    }

    // public void drawCourseCard() {

    // game.drawCourseCard();

    // updateView();
    // }

    // public void pickRevealedCourseCard(int index) {

    // game.pickRevealedCourseCard(index);

    // updateView();
    // }

    // public void endTurn() {

    // game.endTurn();

    // updateView();
    // }

    // public void drawCurriculumCards() {

    // // Le modèle tire les cartes de cursus.
    // List<CurriculumCard> drawnCards = game.drawCurriculumCards();

    // if (drawnCards == null) {
    // pendingCurriculumCards.clear();
    // return;
    // }

    // pendingCurriculumCards = new ArrayList<>(drawnCards);

    // // Conversion des cartes du modèle en objets adaptés à la vue.
    // List<CurriculumCardViewData> cardsViewData = pendingCurriculumCards.stream()
    // .map(this::toCurriculumCardViewData)
    // .collect(Collectors.toList());

    // // La vue affiche les cartes pour que le joueur puisse faire son choix.
    // view.showCurriculumChoice(cardsViewData);

    // updateView();
    // }

    // public void chooseCurriculumCards(List<Integer> indices) {

    // // Vérification élémentaire des indices reçus depuis la vue.
    // if (!areValidIndices(indices, pendingCurriculumCards.size())) {

    // // On réaffiche les cartes proposées.
    // showPendingCurriculumCards();

    // return;
    // }

    // // Le modèle vérifie les règles du jeu et traite la sélection.
    // boolean success = game.chooseCurriculumCards(indices);

    // if (success) {

    // pendingCurriculumCards.clear();

    // updateView();

    // } else {

    // // La sélection n'a pas été acceptée par le modèle.
    // showPendingCurriculumCards();
    // }
    // }

    // public void claimCourse(int courseId, CourseType chosenColor) {

    // game.claimCourse(courseId, chosenColor);

    // updateView();
    // }

    private void updateView() {

        // Construction d'une représentation de l'état actuel du jeu.
        GameViewData state = buildViewData();

        // this.game.getCurrentPlayerId(),
        // this.game.getRevealedCards(),
        // this.game.getRevealedCards(),

        // this.game.getCurrentPlayer().getCourses(),
        // this.game.getCurrentPlayer().getCurriculums(),
        // this.game.isFinalRoundStarted(),
        // this.game.getRemainingLastTurns(),
        // this.game.canEndTurn(),
        // this.game.isGameOver()
        // );

        // BoardViewData board,
        // List<PlayerViewData> players,

        // Transmission des données à la vue.
        view.updateView(state);

        // Affichage du classement lorsque la partie est terminée.
        if (game.isGameOver()) {

            List<PlayerViewData> ranking = game.getRanking()
                    .stream()
                    .map(this::toPlayerViewData)
                    .collect(Collectors.toList());

            view.showRanking(ranking);
        }
    }

    // private GameViewData buildViewData() {

    // Player currentPlayer = game.getCurrentPlayer();

    // int currentPlayerId = (currentPlayer != null)
    // ? currentPlayer.getId()
    // : -1;

    // BoardViewData boardViewData = buildBoardViewData();

    // List<PlayerViewData> playersViewData = game.getPlayers()
    // .stream()
    // .map(this::toPlayerViewData)
    // .collect(Collectors.toList());

    // List<CourseCardViewData> revealedCardsViewData = game.getRevealedCards()
    // .stream()
    // .map(this::toRevealedCourseCardViewData)
    // .collect(Collectors.toList());

    // List<CourseCardViewData> handCardsViewData =
    // buildHandCourseCards(currentPlayer);

    // List<CurriculumCardViewData> curriculumCardsViewData =
    // buildPlayerCurriculumCards(currentPlayer);

    // return new GameViewData(
    // boardViewData,
    // playersViewData,
    // currentPlayerId,
    // revealedCardsViewData,
    // handCardsViewData,
    // curriculumCardsViewData,
    // game.isFinalRoundStarted(),
    // game.getRemainingLastTurns(),
    // game.canEndTurn(),
    // game.isGameOver());
    // }

    // // --------------------------------------------------
    // // Conversion du plateau
    // // --------------------------------------------------

    // private BoardViewData buildBoardViewData() {

    // Gameboard gameboard = game.getGameboard();

    // List<Specialization> specializations = new
    // ArrayList<>(gameboard.vertexSet());

    // List<Course> courses = new ArrayList<>(gameboard.edgeSet());

    // // On trie les spécialisations pour conserver
    // // une disposition stable entre les rafraîchissements.
    // specializations.sort(
    // Comparator.comparingInt(Specialization::getId));

    // List<SpecializationViewData> specializationViewData = new ArrayList<>();

    // Map<Integer, Specialization> specializationById = new HashMap<>();

    // // Disposition circulaire provisoire des spécialisations.
    // for (int i = 0; i < specializations.size(); i++) {

    // Specialization specialization = specializations.get(i);

    // double angle = 2 * Math.PI * i / specializations.size()
    // - Math.PI / 2;

    // int x = BOARD_CENTER_X
    // + (int) (BOARD_RADIUS * Math.cos(angle));

    // int y = BOARD_CENTER_Y
    // + (int) (BOARD_RADIUS * Math.sin(angle));

    // specializationViewData.add(
    // new SpecializationViewData(
    // specialization.getId(),
    // specialization.getName(),
    // x,
    // y));

    // specializationById.put(
    // specialization.getId(),
    // specialization);
    // }

    // // Tri des liaisons pour obtenir un ordre stable.
    // courses.sort(Comparator.comparingInt(Course::getId));

    // List<CourseViewData> courseViewData = new ArrayList<>();

    // for (Course course : courses) {

    // // JGraphT permet de récupérer les deux extrémités de l'arête.
    // Specialization source = gameboard.getEdgeSource(course);
    // Specialization target = gameboard.getEdgeTarget(course);

    // // Convention supposée : ownerId = -1 signifie
    // // que la liaison n'appartient à aucun joueur.
    // Integer ownerPlayerId = course.getOwnerId() < 0
    // ? null
    // : course.getOwnerId();

    // courseViewData.add(
    // new CourseViewData(
    // course.getId(),
    // source.getId(),
    // target.getId(),
    // course.getLength(),
    // course.getType(),
    // ownerPlayerId));
    // }

    // return new BoardViewData(
    // specializationViewData,
    // courseViewData);
    // }

    // --------------------------------------------------
    // Construction de GameViewData
    // --------------------------------------------------

    private GameViewData buildViewData() {

        Player currentPlayer = game.getCurrentPlayer();

        int currentPlayerId = (currentPlayer != null) ? currentPlayer.getId() : -1;

        BoardViewData boardViewData = buildBoardViewData();

        List<PlayerViewData> playersViewData = game.getPlayers()
                .stream()
                .map(this::toPlayerViewData)
                .collect(Collectors.toList());

        List<CourseCardViewData> revealedCardsViewData = game.getRevealedCards()
                .stream()
                .map(this::toRevealedCourseCardViewData)
                .collect(Collectors.toList());

        List<CourseCardViewData> handCardsViewData = buildHandCourseCards(currentPlayer);

        List<CurriculumCardViewData> curriculumCardsViewData = buildPlayerCurriculumCards(currentPlayer);

        return new GameViewData(
                boardViewData,
                playersViewData,
                currentPlayerId,
                revealedCardsViewData,
                handCardsViewData,
                curriculumCardsViewData,
                game.isFinalRoundStarted(),
                game.getRemainingLastTurns(),
                game.canEndTurn(),
                game.isGameOver());
    }

    // --------------------------------------------------
    // Conversion du plateau
    // --------------------------------------------------

    private BoardViewData buildBoardViewData() {

        Gameboard gameboard = game.getGameboard();

        List<Specialization> specializations = new ArrayList<>(gameboard.vertexSet());

        List<Course> courses = new ArrayList<>(gameboard.edgeSet());

        // // On trie les spécialisations pour conserver une disposition stable entre
        // les rafraîchissements.
        // specializations.sort(Comparator.comparingInt(Specialization::getId));
        specializations.sort((a, b) -> ((Specialization) a).name().compareTo(((Specialization) b).name()));

        List<SpecializationViewData> specializationViewData = new ArrayList<>();

        Map<Integer, Specialization> specializationById = new HashMap<>();

        // Disposition circulaire provisoire des spécialisations.
        for (int i = 0; i < specializations.size(); i++) {

            Specialization specialization = specializations.get(i);

            double angle = 2 * Math.PI * i / specializations.size() - Math.PI / 2;

            int x = BOARD_CENTER_X + (int) (BOARD_RADIUS * Math.cos(angle));

            int y = BOARD_CENTER_Y + (int) (BOARD_RADIUS * Math.sin(angle));

            specializationViewData.add(
                new SpecializationViewData(
                        specialization.id(),
                        specialization.name(),
                        x,
                        y)
            );

            specializationById.put(specialization.id(), specialization);
        }

        // Tri des liaisons pour obtenir un ordre stable.
        courses.sort((a, b) -> ((Course) a).type().compareTo(((Course) b).type()));

        List<CourseViewData> courseViewData = new ArrayList<>();

        for (Course course : courses) {

            // JGraphT permet de récupérer les deux extrémités de l'arête.
            Specialization source = gameboard.getEdgeSource(course);
            Specialization target = gameboard.getEdgeTarget(course);

            // ownerId = 0 signifie que la liaison n'appartient à aucun joueur.
            Integer ownerPlayerId = course.ownerId() == 0 ? 0 : course.ownerId();

            courseViewData.add(
                    new CourseViewData(
                            course.getId(),
                            source.getId(),
                            target.getId(),
                            course.getLength(),
                            course.getType(),
                            ownerPlayerId));
        }

        return new BoardViewData(
                specializationViewData,
                courseViewData);
    }

    // --------------------------------------------------
    // Conversion des joueurs
    // --------------------------------------------------

    private PlayerViewData toPlayerViewData(Player player) {

        return new PlayerViewData(
                player.getId(),
                player.getName(),
                player.getScore(),
                player.getPawns());
    }

    // --------------------------------------------------
    // Conversion des cartes de cours
    // --------------------------------------------------

    private CourseCardViewData toRevealedCourseCardViewData(
            CourseCard card) {

        // On conserve le même identifiant pour une même instance
        // de carte pendant toute la durée de vie du contrôleur.
        int uid = courseCardIds.computeIfAbsent(
                card,
                ignored -> nextCourseCardUid++);

        return new CourseCardViewData(
                uid,
                card.getColor());
    }

    private List<CourseCardViewData> buildHandCourseCards(
            Player player) {

        List<CourseCardViewData> handCards = new ArrayList<>();

        if (player == null) {
            return handCards;
        }

        Map<CourseType, Integer> courses = player.getCourses();

        // Le modèle conserve les quantités de cartes par couleur,
        // et non une liste d'objets CourseCard.
        for (CourseType type : CourseType.values()) {

            int count = courses.getOrDefault(type, 0);

            for (int i = 0; i < count; i++) {

                // Identifiant synthétique négatif pour les cartes en main.
                int uid = -((player.getId() + 1) * 100_000
                        + type.ordinal() * 1_000
                        + i + 1);

                handCards.add(
                        new CourseCardViewData(uid, type));
            }
        }

        return handCards;
    }

    // --------------------------------------------------
    // Conversion des cartes de cursus
    // --------------------------------------------------

    private CurriculumCardViewData toCurriculumCardViewData(
            CurriculumCard card) {

        Player currentPlayer = game.getCurrentPlayer();

        boolean completed = currentPlayer != null
                && game.getGameboard().isCurriculumCompleted(
                        currentPlayer,
                        card);

        return new CurriculumCardViewData(
                card.getId(),
                card.getSpecializationA().getName(),
                card.getSpecializationB().getName(),
                card.getPoints(),
                completed);
    }

    private List<CurriculumCardViewData> buildPlayerCurriculumCards(
            Player player) {

        if (player == null) {
            return new ArrayList<>();
        }

        return player.getCurriculums()
                .stream()
                .map(this::toCurriculumCardViewData)
                .collect(Collectors.toList());
    }

    // --------------------------------------------------
    // Gestion des cartes de cursus en attente
    // --------------------------------------------------

    private void showPendingCurriculumCards() {

        List<CurriculumCardViewData> cardsViewData = pendingCurriculumCards.stream()
                .map(this::toCurriculumCardViewData)
                .collect(Collectors.toList());

        view.showCurriculumChoice(cardsViewData);
    }

    private boolean areValidIndices(
            List<Integer> indices,
            int numberOfCards) {

        if (indices == null) {
            return false;
        }

        Set<Integer> uniqueIndices = new HashSet<>();

        for (Integer index : indices) {

            if (index == null
                    || index < 0
                    || index >= numberOfCards
                    || !uniqueIndices.add(index)) {

                return false;
            }
        }

        return true;
    }
}