package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;

import org.jgrapht.graph.Multigraph;


public class Gameboard extends Multigraph<Specialization, Course> {


    public Gameboard() {
        super(null, null, false);


        Specialization a = new Specialization("a");
        Specialization b = new Specialization("b");

        CourseType OM = CourseType.valueOf("OM");;

        Course course = new Course(OM, 5, 101, a, b);
        Course course2 = new Course(OM, 5, 0, a, b);


        this.addVertex(a);
        this.addVertex(b);
        this.addEdge(a, b, course);
        this.addEdge(a, b, course2);

        // System.out.println(this.vertexSet());
        // System.out.println(this.edgeSet());

    }


    public ArrayList<Course> getAvailableCourses(boolean doubleCoursesAllowed) {

        Set<Course> arrayOfAllCourses = this.edgeSet();
        ArrayList<Course> arrayOfAvailableCourses = new ArrayList<Course>();

        for (Course course : arrayOfAllCourses) {

            int ownerId = course.ownerId();
            int noOwner = 0;

            if(ownerId == noOwner) {

                arrayOfAvailableCourses.add(course);

            }

        }


        // Techniquement si les routes doubles sont activées, alors pas besoin.
        // Et si elle sont désactivées, alors le graph n'en contient pas. 
        // Donc pas besoin de la variable ?
        
        // if (!doubleCoursesAllowed) {

        // }

        return arrayOfAvailableCourses;
    }



    public static void main(String[] args) {
		
        Gameboard test = new Gameboard();
        
        System.out.println(test.getAvailableCourses(false));

	}

}

    //     + calculateLongestPath(player : Player) : int
    //     + isCurriculumCompleted(player : Player, curriculum : CurriculumCard) : boolean
    //     + claimCourse(course : Course, playerId : int, chosenColor : CourseType) : boolean
