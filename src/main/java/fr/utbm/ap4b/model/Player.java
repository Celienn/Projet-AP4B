package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class Player {

    private int id;
    private int score;
    private int pawns;
    private String name;
    private EnumMap<CourseType, Integer> courses = new EnumMap<CourseType, Integer>(CourseType.class);;
    private ArrayList<CurriculumCard> curriculums = new ArrayList<CurriculumCard>();

    public Player(int id, String name, int pawns) {
        this.id = id;
        this.name = name;
        this.pawns = pawns;
    }

    public boolean placeCourses(int cardCount, CourseType chosenColor) {
        if (cardCount <= 0 || chosenColor == null || this.pawns < cardCount)
            return false;

        int chosenCount = this.courses.getOrDefault(chosenColor, 0);
        int chosenUsed = Math.min(chosenCount, cardCount);
        int wildCardsNeeded = cardCount - chosenUsed;
        int wildCount = (chosenColor == CourseType.CREDITS_LIBRES) ? 0 : this.courses.getOrDefault(CourseType.CREDITS_LIBRES, 0);

        if (wildCardsNeeded > wildCount)
            return false;

        if (chosenUsed > 0) 
            this.courses.put(chosenColor, chosenCount - chosenUsed);

        if (wildCardsNeeded > 0) 
            this.courses.put(CourseType.CREDITS_LIBRES, wildCount - wildCardsNeeded);
        
        this.pawns -= cardCount;
        return true;
    }

    public void addCourseCard(CourseCard card) {
        if (card == null) 
            throw new IllegalArgumentException("Card is null");
        
        this.courses.put(card.getColor(), this.courses.getOrDefault(card.getColor(), 0) + 1);
    } 

    public boolean addCurriculumCard(CurriculumCard card) {
        return this.curriculums.add(card);
    } 

    public void addScore(int points) {
        this.score += points;
    } 

    public int getScore() {
        return this.score;
    } 
    
    public int getPawns() {
        return this.pawns;
    } 

    public String getName() {
        return this.name;
    } 

    public int getId() {
        return this.id;
    } 

    public Map<CourseType, Integer> getCourses() {
        return Collections.unmodifiableMap(this.courses);
    } 

    public ArrayList<CurriculumCard> getCurriculums() {
        return this.curriculums;
    } 

}