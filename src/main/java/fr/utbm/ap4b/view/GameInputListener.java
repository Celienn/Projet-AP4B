package fr.utbm.ap4b.view;

import fr.utbm.ap4b.model.CourseType;
import java.util.List;

//lien entre la vue et le controlleur
public interface GameInputListener {

    // Démarre la partie avec les noms des joueurs et le nom du plateau
    void startGame(String[] playerNames, String boardName);

    // Demande au modèle de piocher une carte UE face cachée
    void drawCourseCard();

    // Demande de prendre la carte visible à la position index (0 à 4)
    void pickRevealedCourseCard(int index);

    // Demande de passer au joueur suivant
    void endTurn();

    // Demande de piocher des cartes Cursus
    void drawCurriculumCards();

    // Valide les cartes Cursus choisies (indices = est la position de la carte choisie dans la liste des 3 tirées)
    void chooseCurriculumCards(List<Integer> indices);

    // Demande de prendre possession de la route courseUid en utilisant la couleur de chosenColor
    void claimCourse(int courseUid, CourseType chosenColor);
}
