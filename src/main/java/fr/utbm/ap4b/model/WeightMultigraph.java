package fr.utbm.ap4b.model;

import org.jgrapht.*;
import org.jgrapht.graph.*;

import java.util.*;


public class WeightMultigraph
{
    private WeightMultigraph()
    {
    }


    public static void WeighMultigraph()
    {
        Graph<String, DefaultEdge> g;

        g = new WeightedMultigraph<String, DefaultEdge>(DefaultEdge.class);

        // Add vertices
        g.addVertex("a");
        g.addVertex("b");
        g.addVertex("c");
        g.addVertex("d");
        g.addVertex("e");

        // Add edges
        g.addEdge("b", "a");
        g.addEdge("c", "b");
        g.addEdge("e", "d");
   

        // Printing the vetrices and the edges
        System.out.println(g.toString());
   
    }

   
    public static void main(String[] args)
    {
        System.out.println("Graph :");
        WeighMultigraph();

        System.out.println("\nAll done");
        System.exit(0);
    }
}