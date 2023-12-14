package com.example.finalproject;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements GraphView {

    private GraphView graphView;

    private Graph graph;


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


    private void visualizeGraph() {

        for (Vertex vertex : graph.getVertices()) {
            graphView.drawNode(vertex);
        }

        for (Edge edge : graph.getEdges()) {
            graphView.drawEdge(edge.getStart(), edge.getEnd());
        }
    }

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

    @Override
    public void drawNode(Vertex vertex) {
        graphView.drawNode(vertex);
    }

    @Override
    public void drawEdge(Vertex start, Vertex end) {
        graphView.drawEdge(start, end);
    }

    @Override
    public void clearGraph() {
        graphView.clearGraph();
    }

    @Override
    public void drawCircle(float x, float y, float radius, int color) {
        graphView.drawCircle(x, y, radius, color);
    }

    @Override
    public void drawLine(float startX, float startY, float endX, float endY, int color) {
        graphView.drawLine(startX, startY, endX, endY, color);
    }

}
