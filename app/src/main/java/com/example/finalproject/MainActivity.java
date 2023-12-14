package com.example.finalproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
/**
 * Main activity of the application.
 * The main activity is responsible for creating and managing the graph, and visualizing the graph using BFS or DFS algorithms.
 * It also includes methods for drawing nodes, edges, circles, and lines on the graph view.
 */
public class MainActivity extends AppCompatActivity implements GraphView {

    private GraphView graphView;

    private Graph graph;



    /**
     * This is responsible for initializing the graph and the graph view.
     * It also uses a click listener which performs the BFS and DFS when each coresponding button is clicked.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        graph = new Graph();
        graphView = findViewById(R.id.graphView);

        Button bfsButton = findViewById(R.id.bfsButton);
        Button dfsButton = findViewById(R.id.dfsButton);

        bfsButton.setOnClickListener(v -> startBFS(v));
        dfsButton.setOnClickListener(v -> startDFS(v));
    }

    /**
     * Visualizes the graph by drawing each node and edge on the graph view.
     */
    private void visualizeGraph() {

        for (Vertex vertex : graph.getVertices()) {
            graphView.drawNode(vertex);
        }

        for (Edge edge : graph.getEdges()) {
            graphView.drawEdge(edge.getStart(), edge.getEnd());
        }
    }
    /**
     * Starts the BFS and DFS algorithms once the buttons have been cicked, creates the graph,
     * and visualizes the graph.
     * @param view
     */
    public void startBFS(View view) {
        clearGraph();
        graph.createManualGraph();
        graph.visualizeBFS(this);
        visualizeGraph();
    }

    public void startDFS(View view) {
        clearGraph();
        graph.createManualGraph();
        graph.visualizeDFS(this);
        visualizeGraph();
    }
    //draws a node on the graph view
    @Override
    public void drawNode(Vertex vertex) {
        graphView.drawNode(vertex);
    }
     //draws a edge on the graph view
    @Override
    public void drawEdge(Vertex start, Vertex end) {
        graphView.drawEdge(start, end);
    }
    //clears graph view
    @Override
    public void clearGraph() {
        graphView.clearGraph();
    }
    //draws a circle which represents a node
    @Override
    public void drawCircle(float x, float y, float radius, int color) {
        graphView.drawCircle(x, y, radius, color);
    }
     //draws line which represent edges.
    @Override
    public void drawLine(float startX, float startY, float endX, float endY, int color) {
        graphView.drawLine(startX, startY, endX, endY, color);
    }

}
