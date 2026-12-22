package fr.utbm.ap4b.model;

// import org.jgrapht.*;
import org.jgrapht.graph.*;

import java.util.*;



// Faire des méthodes pour mettre le poids

public class WeightMultigraph {

    // Pour moi, pour voir le graph
    public String display() {
        return this.graph.toString();
    }

    // Si besoin
    public WeightedMultigraph<String, DefaultWeightedEdge> getGraph() {
        return this.graph;
    }

    private WeightedMultigraph<String, DefaultWeightedEdge> graph; 

    public WeightMultigraph() {
        this.graph = new WeightedMultigraph<>(DefaultWeightedEdge.class);
    }

    public boolean addVertex(String vertex) {
        return this.graph.addVertex(vertex);
    }

    public DefaultWeightedEdge addEdge(String vertexSource, String vertexTarget) {
        return this.graph.addEdge(vertexSource, vertexTarget);
    }

    public boolean containsVertex(String vertex) {
        return this.graph.containsVertex(vertex);
    }

    public boolean containsEdge(DefaultWeightedEdge edge) {
        return this.graph.containsEdge(edge);
    }

    public boolean containsEdge(String vertexSource, String vertexTarget) {
        return this.graph.containsEdge(vertexSource, vertexTarget);
    }

    public Set<String> vertexSet() {
        return this.graph.vertexSet();
    }

    public Set<DefaultWeightedEdge> edgeSet() {
        return this.graph.edgeSet();
    }

    public Set<DefaultWeightedEdge> edgesOf(String vertex) {
        return this.graph.edgesOf(vertex);
    }

    public String getEdgeSource(DefaultWeightedEdge edge) {
        return this.graph.getEdgeSource(edge);
    }

    public String getEdgeTarget(DefaultWeightedEdge edge) {
        return this.graph.getEdgeTarget(edge);
    }
   

    // Pour tester :
    // public static void main(String[] args)
    // {
    //     System.out.println("Graph :");
    //     WeightMultigraph test = new WeightMultigraph();
    //     System.out.println(test);
    //     System.out.println(test.display());

    //     System.out.println(test.addVertex("b"));
    //     System.out.println(test.addVertex("c"));
    //     System.out.println(test.addVertex("d"));
    //     System.out.println(test.addVertex("e"));

    //     System.out.println(test.display());

    //     System.out.println(test.addEdge("b", "c"));
    //     System.out.println(test.addEdge("b", "c"));
    //     System.out.println(test.addEdge("c", "e"));
    //     System.out.println(test.display());

    //     System.out.println(test.containsVertex("b"));
    //     System.out.println(test.containsVertex("a"));

    //     System.out.println(test.containsEdge("b", "c"));


    //     System.out.println(test.vertexSet());
    //     System.out.println(test.edgeSet());
    //     System.out.println(test.edgesOf("b"));
    //     System.out.println(test.edgesOf("c"));

    //     DefaultWeightedEdge edge = test.addEdge("b", "c");

    //     System.out.println(test.containsEdge(edge));
    //     System.out.println(test.getEdgeSource(edge));
    //     System.out.println(test.getEdgeTarget(edge));


    //     System.exit(0);
    // }
}