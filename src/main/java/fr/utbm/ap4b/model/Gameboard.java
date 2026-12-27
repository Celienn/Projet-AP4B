package fr.utbm.ap4b.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.jgrapht.graph.Multigraph;
import org.jgrapht.graph.MaskSubgraph;
import org.jgrapht.Graph;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.Graphs;

public class Gameboard extends Multigraph<Specialization, Course> {

    public Gameboard() {
        super(null, null, false);
    }

    public ArrayList<Course> getCoursesById(int value) {

        Set<Course> arrayOfAllCourses = this.edgeSet();
        ArrayList<Course> arrayOfAvailableCourses = new ArrayList<Course>();

        for (Course course : arrayOfAllCourses) {

            int ownerId = course.ownerId();

            if (ownerId == value) {

                arrayOfAvailableCourses.add(course);

            }
        }

        return arrayOfAvailableCourses;
    }

    public ArrayList<Course> getClaimableCourses(boolean doubleCoursesAllowed, int playerId) {

        ArrayList<Course> arrayOfAvailableCourses = new ArrayList<Course>();
        ArrayList<Course> arrayOfPlayerCourses = new ArrayList<Course>();

        ArrayList<Course> arrayOfEdges;

        arrayOfAvailableCourses = this.getCoursesById(0);

        if (doubleCoursesAllowed) {

            arrayOfPlayerCourses = this.getCoursesById(playerId);

            for (Course course : arrayOfPlayerCourses) {

                arrayOfEdges = new ArrayList<Course>(this.getAllEdges(course.source(), course.target()));

                // Regarde le nombre d'arête qui existe entre 2 sommets
                if (arrayOfEdges.size() >= 2) {

                    for (Course doulbeCourse : arrayOfEdges) {

                        if (doulbeCourse.ownerId() == 0) {
                            arrayOfAvailableCourses.remove(doulbeCourse);
                        }
                    }
                }
            }
        }

        return arrayOfAvailableCourses;
    }

    public boolean claimCourse(Course course, int playerId, CourseType chosenColor) {

        if (course.ownerId() != 0) {
            return false;
        }

        // Enlève l'arêtre
        this.removeEdge(course);

        Course newCourse = new Course(chosenColor, course.length(), playerId, course.source(), course.target());

        // Remet l'arêtre une fois mise à jour
        this.addEdge(newCourse.source(), newCourse.target(), newCourse);

        return true;
    }

    public boolean isCurriculumCompleted(Player player, CurriculumCard curriculum) {

        Graph<Specialization, Course> ownerSubgraph = new MaskSubgraph<>(
                this,
                vertex -> false,
                edge -> !(player.getId() != edge.ownerId()));

        ConnectivityInspector<Specialization, Course> inspector = new ConnectivityInspector<>(ownerSubgraph);
        boolean connected = inspector.pathExists(curriculum.SpecializationA(), curriculum.SpecializationB());

        return connected;
    }

    private int deepFirstSearch(Graph<Specialization, Course> graph, Specialization currentVertex,
            Set<Course> usedCourses) {

        int longestPathFromHere = 0;

        // Récupérer toutes les arêtes reliées au sommet actuel.
        for (Course course : graph.edgesOf(currentVertex)) {

            // Vérifier si l'arête a déjà été utilisée.
            if (usedCourses.contains(course)) {
                continue;
            }

            // Marquer l'arête comme utilisée.
            usedCourses.add(course);

            // Récupérer le sommet opposé.
            Specialization nextVertex = Graphs.getOppositeVertex(graph, course, currentVertex);

            // Calculer la longueur du parcours en continuant depuis ce sommet.
            int currentPathLength = course.length() + deepFirstSearch(graph, nextVertex, usedCourses);

            // Mettre à jour la meilleure longueur trouvée.
            longestPathFromHere = Math.max(longestPathFromHere, currentPathLength);

            // Backtracking : libérer l'arête.
            usedCourses.remove(course);
        }

        return longestPathFromHere;
    }

    public int calculateLongestPath(Player player) {

        // Création du sous-graphe contenant uniquement les routes du joueur.
        Graph<Specialization, Course> ownerSubgraph = new MaskSubgraph<>(
                this,
                vertex -> false,
                edge -> player.getId() != edge.ownerId());

        int longestPath = 0;

        // Essayer chaque sommet comme point de départ.
        for (Specialization vertex : ownerSubgraph.vertexSet()) {

            Set<Course> usedCourses = new HashSet<>();

            int currentPathLength = deepFirstSearch(ownerSubgraph, vertex, usedCourses);

            longestPath = Math.max(longestPath, currentPathLength);
        }

        return longestPath;
    }

}
