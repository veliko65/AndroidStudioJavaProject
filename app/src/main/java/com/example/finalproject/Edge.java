package com.example.finalproject;
/**
 * Class that represents an edge in a graph.
 * It provides methods for getting the start and end vertices of the edge.
 */
public class Edge {
    private Vertex start;
    private Vertex end;

    /**
     * Constructs a new Edge.
     * It initializes the start and end vertices of the edge
     * @param start the start vertex of the edge
     * @param end the end vertex of the edge
     */
    public Edge(Vertex start, Vertex end) {
        this.start = start;
        this.end = end;
    }

    public Vertex getStart() {
        return start;
    }

    public Vertex getEnd() {
        return end;
    }
}
