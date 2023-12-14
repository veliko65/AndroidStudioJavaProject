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

        @Test
        public void testGraphCreation() {

            Graph graph = new Graph();

            Vertex v1 = new Vertex(100, 100);
            Vertex v2 = new Vertex(250, 200);
            Vertex v3 = new Vertex(300, 350);

            graph.addVertex(v1);
            graph.addVertex(v2);
            graph.addVertex(v3);

            graph.addEdge(v1, v2);
            graph.addEdge(v2, v3);

            assertEquals(3, graph.getVertices().size());
            assertEquals(2, graph.getEdges().size());
        }

    }
