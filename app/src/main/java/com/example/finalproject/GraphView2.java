package com.example.finalproject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
/**
 * Graphview class that implements GraphView interface.
 * This view is responsible for the UI like drawing nodes and edges of a graph on the canvas.
 * It also provides methods for clearing the graph and drawing circles and lines.
 */
public class GraphView2 extends View implements GraphView {

    private Canvas canvas;

    /**
     * Initializes GraphView2
     * Called in the constructor of the class.
     */
    private void init() {
    }

    /**
     * Constructs a new GraphView2.
     * This constructor is called when a new GraphView2 is created.
     */
    public GraphView2(Context context, AttributeSet attrs) {
       super(context, attrs);
        init();
       }
    /**
     * Called when the view is drawn.
     * It sets the canvas of the view to the canvas passed as a parameter.
     * @param canvas  which the view is drawn
     */
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.canvas = canvas;
    }
    /**
     * Draws a node on the graph.
     * It draws a circle using positions of vertex and gets color of the node.
     * @param vertex the vertex that is drawn
     */
    @Override
    public void drawNode(Vertex vertex) {
        float x = vertex.getX();
        float y = vertex.getY();
        float radius = 50;
        int color = vertex.getColor();
        drawCircle(x, y, radius, color);
    }
    /**
     * Draws an edge on the graph.
     * It draws a line from the source vertex to the destination vertex and is set to always be black.
     * @param source the source vertex of the edge
     * @param destination the destination vertex of the edge
     */
    @Override
    public void drawEdge(Vertex source, Vertex destination) {
        float startX = source.getX();
        float startY = source.getY();
        float endX = destination.getX();
        float endY = destination.getY();
        int color = Color.BLACK;
        drawLine(startX, startY, endX, endY, color);
    }
      //clears graph
     //sets canvas to white
    @Override
    public void clearGraph() {
        canvas.drawColor(Color.WHITE);
    }
    /**
     * Draws a circle on the graph.
     * Sets the color of the Paint object to the color passed as a parameter,
     * and draws a circle at the position (x, y)
     * The radius and color are also specified
     * @param x the x coordinate of the circle
     * @param y the y coordinate of the circle
     * @param radius the radius of the circle
     * @param color the color of the circle
     */
    public void drawCircle( float x, float y, float radius, int color) {
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);

        canvas.drawCircle(x, y, radius, paint);
    }
    /**
     * Draws a line on the graph.
     * Draws a line from the start position (startX, startY) to the end position (endX, endY).
     * @param startX coordinate of the start of the line
     * @param startY coordinate of the start of the line
     * @param endX coordinate of the end of the line
     * @param endY coordinate of the end of the line
     * @param color the color of the line
     */
    public void drawLine(float startX, float startY, float endX, float endY, int color) {
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);

        canvas.drawLine(startX, startY, endX, endY, paint);
    }
}
