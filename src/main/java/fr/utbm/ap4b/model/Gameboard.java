package fr.utbm.ap4b.model;

import java.util.ArrayList; // Import the ArrayList class


public class Gameboard extends WeightMultigraph {

    private ArrayList<Course> arrayOfAllCourses;

    // Penser à mettre des couleurs à toutes les routes !!

    public Gameboard() {

        // Met toutes les villes dans le graphe

        String[] arrayOfSpecialization = ReadBoards.getSpecializations();

        for (String Specialization : arrayOfSpecialization) {

            this.addVertex(Specialization);
            
        }

        System.out.println(this.vertexSet());

        // Construire le graphe

        // ReadBoards

    }


    // public ArrayList<Course> getAvailableCourses(boolean doubleCoursesAllowed) {

    //     ArrayList<Course> arrayOfAvailableCourses;

    //     if (!doubleCoursesAllowed) {

    //     }

    //     return arrayOfAvailableCourses;

    // }



    // Pour tester
	public static void main(String[] args) {
		
        Gameboard test = new Gameboard();


	}

}

    //     + calculateLongestPath(player : Player) : int
    //     + isCurriculumCompleted(player : Player, curriculum : CurriculumCard) : boolean
    //     + claimCourse(course : Course, playerId : int, chosenColor : CourseType) : boolean
