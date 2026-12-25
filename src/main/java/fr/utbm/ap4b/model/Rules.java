package fr.utbm.ap4b.model;

import java.util.HashMap;
import java.util.Map;

public class Rules {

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