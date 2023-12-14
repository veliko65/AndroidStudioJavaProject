package com.example.finalproject;

import org.junit.Test;

import static org.junit.Assert.*;

public class ExampleUnitTest{

    @Test
        public void testAddVertex() {
            Graph graph = new Graph();
            Vertex vertex = new Vertex(1, 42);

            graph.addVertex(vertex);

            assertTrue(graph.getVertices().contains(vertex));
        }

        @Test
        public void testGetNeighbors() {
            Graph graph = new Graph();
            Vertex vertex1 = new Vertex(1, 42);
            Vertex vertex2 = new Vertex(2, 54);

            graph.addVertex(vertex1);
            graph.addVertex(vertex2);

            graph.addEdge(vertex1, vertex2);

            assertTrue(graph.getNeighbors(vertex1).contains(vertex2));
            assertTrue(graph.getNeighbors(vertex2).contains(vertex1));
        }










    }
