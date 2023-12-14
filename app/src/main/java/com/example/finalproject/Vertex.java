package com.example.finalproject;
import android.graphics.Color;
/**
 * Represents a vertex in a graph.
 * Each vertex has an x and y coordinate, a color, and a visited status assigned to it.
 * The x and y coordinates represent the position of the vertex on the graph.
 * The color represents the color of the vertex and the visited status indicates whether the vertex has been visited or not.
 */
public class Vertex {
    private float x;
    private float y;
    private boolean visited;
    private int color;

    public Vertex(float x, float y) {
        this.x = x;
        this.y = y;
        this.visited = false;
        this.color = Color.BLUE;
    }

    /**
     *
     * @return GetX returns the X coordinate of the vertex
     * @return GetY returns the Y coordinate of the vertex
     */
    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }
    //getter method for color of node
    public int getColor() {
        return color;
    }
    //sets color of node
    public void setColor(int color) {
        this.color = color;
    }

}