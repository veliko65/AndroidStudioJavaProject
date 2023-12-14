package com.example.finalproject;

import android.graphics.Canvas;

public interface GraphView {
    void drawNode(Vertex vertex);
    void drawEdge(Vertex source, Vertex destination);
    void clearGraph();
    void drawCircle(float x, float y, float radius, int color);
    void drawLine(float startX, float startY, float endX, float endY, int color);
}


