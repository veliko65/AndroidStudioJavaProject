package com.example.finalproject;
import android.graphics.Color;

public class Vertex {
    private float x;
    private float y;
    private boolean visited;
    private int color;

    public Vertex(float x, float y) {
        this.x = x;
        this.y = y;
        this.visited = false;
        this.color = Color.BLUE; // Default color
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }


}