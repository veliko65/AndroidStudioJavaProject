package com.example.finalproject;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class GraphView2 extends View implements GraphView {

    private Canvas canvas;

    private void init() {
    }


    public GraphView2(Context context, AttributeSet attrs) {
       super(context, attrs);
        init();
       }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.canvas = canvas;
    }

    @Override
    public void drawNode(Vertex vertex) {
        float x = vertex.getX();
        float y = vertex.getY();
        float radius = 50;
        int color = vertex.getColor();
        drawCircle(x, y, radius, color);
    }

    @Override
    public void drawEdge(Vertex source, Vertex destination) {
        float startX = source.getX();
        float startY = source.getY();
        float endX = destination.getX();
        float endY = destination.getY();
        int color = Color.BLACK;
        drawLine(startX, startY, endX, endY, color);
    }

    @Override
    public void clearGraph() {
        canvas.drawColor(Color.WHITE);
    }

    public void drawCircle( float x, float y, float radius, int color) {
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);

        canvas.drawCircle(x, y, radius, paint);
    }

    public void drawLine(float startX, float startY, float endX, float endY, int color) {
        Paint paint = new Paint();
        paint.setColor(color);
        paint.setStyle(Paint.Style.STROKE);

        canvas.drawLine(startX, startY, endX, endY, paint);
    }

}
