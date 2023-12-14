package com.example.finalproject;
/**
 * Interface that represents a graph view.
 * The interface provides methods for drawing nodes, edges, circles, and lines on a graph view.
 */
public interface GraphView {
    void drawNode(Vertex vertex);
    void drawEdge(Vertex source, Vertex destination);
    void clearGraph();
    void drawCircle(float x, float y, float radius, int color);
    void drawLine(float startX, float startY, float endX, float endY, int color);
}


