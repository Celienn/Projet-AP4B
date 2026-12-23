package fr.utbm.ap4b.model;

import java.util.ArrayList;
import org.jgrapht.graph.Multigraph;


public class Gameboard extends Multigraph<Specialization, Course> {

    private ArrayList<Course> arrayOfAllCourses;

    // Penser à mettre des couleurs à toutes les routes !!

    public Gameboard() {
        super(null, null, false);
    }


    // public ArrayList<Course> getAvailableCourses(boolean doubleCoursesAllowed) {

    //     ArrayList<Course> arrayOfAvailableCourses;

    //     if (!doubleCoursesAllowed) {

    //     }

    //     return arrayOfAvailableCourses;

    // }

}

    //     + calculateLongestPath(player : Player) : int
    //     + isCurriculumCompleted(player : Player, curriculum : CurriculumCard) : boolean
    //     + claimCourse(course : Course, playerId : int, chosenColor : CourseType) : boolean
