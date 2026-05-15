package com.logistica;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GrafoTest {

    @Test
    void testAgregarNodo() {
        Grafo grafo = new Grafo(5);
        grafo.agregarNodo("A");
        grafo.agregarNodo("B");
        
        assertEquals(2, grafo.getNumNodes());
        assertEquals(0, grafo.getCityIndex("A"));
        assertEquals(1, grafo.getCityIndex("B"));
    }

    @Test
    void testAgregarArco() {
        Grafo grafo = new Grafo(5);
        grafo.agregarArco("A", "B", 10);
        
        int[][] adj = grafo.getAdjacencyMatrix();
        int i = grafo.getCityIndex("A");
        int j = grafo.getCityIndex("B");
        
        assertEquals(10, adj[i][j]);
    }

    @Test
    void testEliminarArco() {
        Grafo grafo = new Grafo(5);
        grafo.agregarArco("A", "B", 10);
        grafo.eliminarArco("A", "B");
        
        int[][] adj = grafo.getAdjacencyMatrix();
        int i = grafo.getCityIndex("A");
        int j = grafo.getCityIndex("B");
        
        assertEquals(999999999, adj[i][j]); // INF
    }
}
