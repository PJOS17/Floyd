package com.logistica;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class FloydTest {

    @Test
    void testAlgoritmoFloyd() {
        Grafo grafo = new Grafo(5);
        grafo.agregarArco("A", "B", 10);
        grafo.agregarArco("B", "C", 20);
        grafo.agregarArco("A", "C", 50);
        
        Floyd floyd = new Floyd();
        floyd.calcularRutas(grafo);
        
        ResultadoRuta res = floyd.obtenerCamino("A", "C");
        assertEquals(30, res.getDistancia());
        
        List<String> ruta = res.getRuta();
        assertEquals(3, ruta.size());
        assertEquals("A", ruta.get(0));
        assertEquals("B", ruta.get(1));
        assertEquals("C", ruta.get(2));
    }

    @Test
    void testCentroGrafo() {
        Grafo grafo = new Grafo(5);
        // Grafo en estrella con B en el centro
        grafo.agregarArco("B", "A", 10);
        grafo.agregarArco("A", "B", 10);
        
        grafo.agregarArco("B", "C", 10);
        grafo.agregarArco("C", "B", 10);
        
        grafo.agregarArco("B", "D", 10);
        grafo.agregarArco("D", "B", 10);
        
        Floyd floyd = new Floyd();
        floyd.calcularRutas(grafo);
        
        String centro = floyd.encontrarCentro();
        assertEquals("B", centro);
    }
}
