package com.example.finalproject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import android.graphics.Color;

/**
 * Class that represents a graph data structure.
 * This class is responsible for creating and managing a graph, and visualizing the graph using BFS and DFS algorithms.
 */
public class Graph {

    private HashMap<Vertex, LinkedList<Vertex>> adjacencyList;
    private List<Vertex> vertices;
    private List<Edge> edges;

    /**
     * Constructs a new Graph.
     * The constructor is called when a new Graph is created
     * It initializes the adjacency list, vertices, and edges of the graph.
     */
    public Graph() {
        adjacencyList = new HashMap<>();
        vertices = new ArrayList<>();
        edges = new ArrayList<>();
    }
    public List<Vertex> getVertices() {
        return new ArrayList<>(vertices);
    }

    public List<Edge> getEdges() {
        return new ArrayList<>(edges);
    }

    public void addVertex(Vertex v) {
        vertices.add(v);
        adjacencyList.put(v, new LinkedList<>());
    }

    public void addEdge(Vertex src, Vertex dst) {
        if (adjacencyList.containsKey(src) && adjacencyList.containsKey(dst)) {
            adjacencyList.get(src).add(dst);
            adjacencyList.get(dst).add(src);

            Edge edge = new Edge(src, dst);
            edges.add(edge);
        }
    }
    /**
     * Creates a manual graph with predetirmined vertexes created by the user.
     */
    public void createManualGraph() {
        System.out.println("Creating Manual Graph");

        Vertex v1 = new Vertex(100, 100);
        Vertex v2 = new Vertex(250, 200);
        Vertex v3 = new Vertex(300, 350);
        Vertex v4 = new Vertex(400, 250);
        Vertex v5 = new Vertex(500, 600);
        Vertex v6 = new Vertex(400, 550);
        Vertex v7 = new Vertex(300, 700);
        Vertex v8 = new Vertex(800, 200);

        addVertex(v1);
        addVertex(v2);
        addVertex(v3);
        addVertex(v4);
        addVertex(v5);
        addVertex(v6);
        addVertex(v7);
        addVertex(v8);

        addEdge(v1, v2);
        addEdge(v2, v3);
        addEdge(v3, v4);
        addEdge(v4, v5);
        addEdge(v5, v6);
        addEdge(v6, v7);
        addEdge(v7, v4);
        addEdge(v8, v1);

        System.out.println("Generated Vertices: " + vertices);
        System.out.println("Generated Edges: " + edges);
    }


    /**
     * Performs the BFS traversal so it can be visually interpreted by the UI.
     * It performs BFS on the graph and draws each visited vertex on the graph view.
     * @param graphView the graph view on which the graph is visualized
     */
    public void visualizeBFS(GraphView graphView) {
        Queue<Vertex> queue = new LinkedList<>();
        Set<Vertex> visited = new HashSet<>();
        //logcat print statements
        System.out.println("Initial Graph State - Vertices: " + vertices + ", Edges: " + edges);

        if (!vertices.isEmpty()) {
            Vertex startVertex = vertices.get(0);

            queue.add(startVertex);
            graphView.drawNode(startVertex);

            while (!queue.isEmpty()) {
                Vertex current = queue.poll();
                if (!visited.contains(current)) {
                    visited.add(current);
                    System.out.println("Visiting vertex: " + current);
                    current.setColor(Color.GREEN);
                    graphView.drawNode(current);

                    for (Vertex neighbor : getNeighbors(current)) {
                        if (!visited.contains(neighbor)) {
                            queue.add(neighbor);
                        }
                    }
                }
            }
            //logcat print statements
            System.out.println("Final Graph State - Vertices: " + vertices + ", Edges: " + edges);
        } else {
            System.out.println("The graph is empty.");
        }
    }
    /**
     * Performs the DFS traversal so it can be visually interpreted by the UI.
     * It performs DFS on the graph and draws each visited vertex on the graph view.
     * @param graphView the graph view on which the graph is visualized
     */
    public void visualizeDFS(GraphView graphView) {
        Stack<Vertex> stack = new Stack<>();
        Set<Vertex> visited = new HashSet<>();

        System.out.println("Initial Graph State - Vertices: " + vertices + ", Edges: " + edges);

        if (!vertices.isEmpty()) {
            Vertex startVertex = vertices.get(0);

            stack.push(startVertex);
            graphView.drawNode(startVertex);

            while (!stack.isEmpty()) {
                Vertex current = stack.pop();
                if (!visited.contains(current)) {
                    visited.add(current);
                    System.out.println("Visiting vertex: " + current);
                    current.setColor(Color.GREEN);
                    graphView.drawNode(current);

                    for (Vertex neighbor : getNeighbors(current)) {
                        if (!visited.contains(neighbor)) {
                            stack.push(neighbor);
                        }
                    }
                }
            }
            //logcat print statements
            System.out.println("Final Graph State - Vertices: " + vertices + ", Edges: " + edges);

        } else {
            System.out.println("The graph is empty.");
        }
    }
    /**
     * Gets the neighbors of a vertex.
     * It returns the LinkedList of neighbors of the vertex in the adjacency list.
     * @param v the vertex
     * @return the neighbors of the vertex
     */
    public LinkedList<Vertex> getNeighbors(Vertex v) {
        return adjacencyList.get(v);
    }
}
