package fr.utbm.ap4b.model;

import java.util.ArrayList; // Import the ArrayList class

public class Player {

    private int id;
    private int score;
    private int pawns;
    private String name;
    private ArrayList<CourseCard> courses = new ArrayList<CourseCard>();
    private ArrayList<CurriculumCard> curriculums = new ArrayList<CurriculumCard>();



    public Player(int id, String name, int pawns) {

        this.id = id;
        this.name = name;
        this.pawns = pawns;

    }

    // + placeCourses(cardCount : int, chosenColor : CourseType) : boolean


    public boolean addCourseCard(CourseCard card) {

        return courses.add(card);
    
    } 

    public boolean addCurriculumCard(CurriculumCard card) {

        return curriculums.add(card);
    
    } 

    public void addScore(int points) {

        this.score = points;
    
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

    public ArrayList<CourseCard> getCourses() {

        return this.courses;
    
    } 

    public ArrayList<CurriculumCard> getCurriculums() {

        return this.curriculums;
    
    } 


}