package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.ListIterator;

import org.jgrapht.graph.Multigraph;
import org.jgrapht.graph.MaskSubgraph;
import org.jgrapht.Graph;
import org.jgrapht.alg.connectivity.ConnectivityInspector;

public class Gameboard extends Multigraph<Specialization, Course> {




    public Gameboard() {
        super(null, null, false);


        Specialization a = new Specialization("a");
        Specialization b = new Specialization("b");
        Specialization c = new Specialization("c");
        Specialization d = new Specialization("d");
        Specialization e = new Specialization("e");
        Specialization f = new Specialization("f");
        Specialization z = new Specialization("z");
        Specialization x = new Specialization("x");

        CourseType OM = CourseType.valueOf("OM");
        CourseType QC = CourseType.valueOf("QC");

        Course course1 = new Course(OM, 5, 1, a, b);
        Course course2 = new Course(QC, 5, 1, b, c);
        Course course3 = new Course(OM, 5, 0, a, c);
        Course course4 = new Course(QC, 5, 0, c, d);
        Course course5 = new Course(OM, 5, 2, d, e);
        Course course6 = new Course(QC, 5, 1, c, d);
        Course course7 = new Course(OM, 5, 0, a, d);
        Course course8 = new Course(OM, 5, 1, x, z);


        this.addVertex(a);
        this.addVertex(b);
        this.addVertex(c);
        this.addVertex(d);
        this.addVertex(e);
        this.addVertex(f);
        this.addVertex(x);
        this.addVertex(z);
        this.addEdge(course1.source(), course1.target(), course1);
        this.addEdge(b, c, course2);
        this.addEdge(a, c, course3);
        this.addEdge(c, d, course4);
        this.addEdge(d, e, course5);
        this.addEdge(c, d, course6);
        this.addEdge(a, d, course7);
        this.addEdge(x, z, course8);

        // System.out.println(this.vertexSet());
        // System.out.println(this.edgeSet());
        // System.out.println(this.incomingEdgesOf(b));


    }



    public ArrayList<Course> getCoursesById(int value) {

        Set<Course> arrayOfAllCourses = this.edgeSet();
        ArrayList<Course> arrayOfAvailableCourses = new ArrayList<Course>();

        for (Course course : arrayOfAllCourses) {

            int ownerId = course.ownerId();

            if(ownerId == value) {

                arrayOfAvailableCourses.add(course);

            }
        }

        return arrayOfAvailableCourses;
    }



    public ArrayList<Course> getAvailableCourses(boolean doubleCoursesAllowed) {

        ArrayList<Course> arrayOfAvailableCourses = new ArrayList<Course>();


        // Utiliser 0 comme valeur null

        arrayOfAvailableCourses = this.getCoursesById(0);

        // Techniquement si les routes doubles sont activées, alors pas besoin.
        // Et si elle sont désactivées, alors le graph n'en contient pas. 
        // Donc pas besoin de la variable ?
        
        // if (!doubleCoursesAllowed) {

        // }

        return arrayOfAvailableCourses;
    }


    public boolean claimCourse(Course course, int playerId, CourseType chosenColor) {

        System.err.println(course.ownerId());

        if (course.ownerId() != 0) {return false;}
        System.err.println("Oui");


        // Enlève l'arêtre
        this.removeEdge(course);

        Course newCourse = new Course(chosenColor, course.length(), playerId, course.source(), course.target());

        // Remet l'arêtre une fois mise à jour
        this.addEdge(newCourse.source(), newCourse.target(), newCourse);

        return true;
    }


    public boolean isCurriculumCompleted(Player player, CurriculumCard curriculum) {

        // MaskSubgraph takes predicates for elements to EXCLUDE (mask out)
        Graph<Specialization, Course> ownerSubgraph = new MaskSubgraph<>(
            this,
            vertex -> false, // Do not mask any vertices
            edge -> !(player.getId() == edge.ownerId()) // Mask edges with a different ownerId
        );

        // Check reachability on the subgraph
        ConnectivityInspector<Specialization, Course> inspector = new ConnectivityInspector<>(ownerSubgraph);
        boolean connected = inspector.pathExists(curriculum.SpecializationA(), curriculum.SpecializationB());

        return connected;
    }




    //     + calculateLongestPath(player : Player) : int

    public int calculateLongestPath(Player player) {

        ArrayList<Course> arrayOfPlayerCourses = new ArrayList<Course>();

        ArrayList<Course> arrayOfCurrentPath = new ArrayList<Course>();

        Set<Specialization> arrayOfVertex = new HashSet<>();

        Set<Course> arrayOfAdjacent = new HashSet<>();

        ArrayList<Course> arrayOfLongestPath = new ArrayList<Course>();


        arrayOfPlayerCourses = this.getCoursesById(player.getId());


        boolean changeInCurrentPath = false;

        ListIterator<Course> itr = arrayOfPlayerCourses.listIterator();


        // for (Course thisCourse : arrayOfPlayerCourses) { 
        while (itr.hasNext()) {
            Course thisCourse = itr.next();

            System.out.println("thisCourse");
            System.out.println("thisCourse");
            System.out.println("thisCourse");
            System.out.println(thisCourse);

            arrayOfCurrentPath.add(thisCourse);



            arrayOfVertex.add(thisCourse.source());
            arrayOfVertex.add(thisCourse.target());

            System.out.println("arrayOfVertex");
            System.out.println(arrayOfVertex);

        //     // Tester quand il reste 1 valeur et 0 valeur dans le tableau  !!!!!!!!!!!

            do  {

        //         // Regarder les routes adjactentes de tous les sommets dans mon tableau de sommets
        //         // Ajouter toutes les routes qui ont le même id + mettre leurs sommets dans le tableau des sommets
        //         // Supprimer les routes du tableau arrayOfPlayerCourses
        //         // Faire juqu'à ce que ça ne bouge plus 
                
                changeInCurrentPath = false;


                for (Specialization vertex : arrayOfVertex) { 

                    // System.out.println("vertex");
                    // System.out.println(vertex);

                    // System.out.println("For Edges");
                    // System.out.println(this.incomingEdgesOf(vertex));
                    // System.out.println(this.incomingEdgesOf(vertex).size());

                    arrayOfAdjacent.addAll(this.incomingEdgesOf(vertex));

                }

                // System.out.println("");
                // System.out.println("Total arrayOfAdjacent");
                // System.out.println(arrayOfAdjacent);
                // System.out.println(arrayOfAdjacent.size());
                // System.out.println("");


                for (Course courseToExplore : arrayOfAdjacent) {

                    // System.out.println("Non");
                    System.out.println(courseToExplore);

                    // if(courseToExplore.ownerId() == player.getId()) {

                    //     System.out.println("NORMALEMENT OUI");


                    // }

                    if(courseToExplore.ownerId() == player.getId() && !arrayOfCurrentPath.contains(courseToExplore) ) {

                        System.out.println("OUI");
                    // if(courseToExplore.id() == player.getId() && !arrayOfCurrentPath.contains(courseToExplore)) {

                        arrayOfVertex.add(courseToExplore.source());
                        arrayOfVertex.add(courseToExplore.target());

                        arrayOfCurrentPath.add(courseToExplore);

                        changeInCurrentPath = true;

                        arrayOfPlayerCourses.remove(courseToExplore);

                    }
                }

            } while (changeInCurrentPath);


            if (arrayOfLongestPath.size() <=  arrayOfCurrentPath.size()) {
                
                arrayOfLongestPath = new ArrayList<>(arrayOfCurrentPath);
            }
            
            // réinitialisation
            arrayOfCurrentPath = new ArrayList<Course>();
            arrayOfVertex = new HashSet<>();
            arrayOfAdjacent = new HashSet<>();
        
        }
      
        return arrayOfLongestPath.size();
    }



    public static void main(String[] args) {
		
        Gameboard test = new Gameboard();
        Player player = new Player(2, "Enzo", 0);

        // ArrayList<Course> courses = test.getAvailableCourses(true);

        // Specialization a = new Specialization("a");
        // Specialization b = new Specialization("b");
        // CourseType OM = CourseType.valueOf("OM");
        // Course courseTest = new Course(OM, 5, 0, a, b);

        // Set<Course> courses2 = test.edgeSet();


        // Course courseTest = new Course(OM, 5, 0, a, b);

        // Set<Specialization> setSpecialization = test.vertexSet();

        // Specialization a = new Specialization("a");
        // Specialization b = new Specialization("b");

        //   for (Specialization specialization : setSpecialization) {

        //     if (specialization.id() == 4) {
        //         a = specialization;
        //         System.out.println(specialization);

        //     }

        //     if (specialization.id() == 5) {
        //         b = specialization;
        //         System.out.println(specialization);
        //     }
            
        // }


 
        // for (Course course : courses2) {

        //     System.out.println(course);
        //     if (course.id() == 1) {
        //         courseTest = course;

        //         System.out.println(courseTest);

        //     }
            
        // }

        // CurriculumCard curriculumCard = new CurriculumCard(a, b);
        // System.out.println(test.getAvailableCourses(false));
        // System.out.println(test.calculateLongestPath(player));
        // System.out.println(test.isCurriculumCompleted(player, curriculumCard));
        // System.out.println(test.claimCourse(courseTest, player.getId(), courseTest.type()));

	}

}

