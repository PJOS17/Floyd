package com.logistica;

import java.util.ArrayList;
import java.util.List;

public class Floyd {
    private static final int INF = 999999999;
    private int[][] distancias;
    private int[][] next;
    private Grafo grafo;

    public void calcularRutas(Grafo grafo) {
        this.grafo = grafo;
        int n = grafo.getNumNodes();
        int[][] adj = grafo.getAdjacencyMatrix();
        distancias = new int[n][n];
        next = new int[n][n];

        // Inicialización
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                distancias[i][j] = adj[i][j];
                if (adj[i][j] != INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        // Algoritmo de Floyd-Warshall
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (distancias[i][k] != INF && distancias[k][j] != INF && 
                        distancias[i][k] + distancias[k][j] < distancias[i][j]) {
                        distancias[i][j] = distancias[i][k] + distancias[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    public ResultadoRuta obtenerCamino(String origen, String destino) {
        Integer u = grafo.getCityIndex(origen);
        Integer v = grafo.getCityIndex(destino);

        if (u == null || v == null) {
            return new ResultadoRuta("Una o ambas ciudades no existen en el grafo.", -1, null);
        }

        if (distancias[u][v] == INF) {
            return new ResultadoRuta("No hay ruta disponible entre " + origen + " y " + destino, -1, null);
        }

        List<String> camino = new ArrayList<>();
        int curr = u;
        camino.add(grafo.getCityName(curr));
        while (curr != v) {
            curr = next[curr][v];
            if (curr == -1) {
                return new ResultadoRuta("Error al reconstruir el camino", -1, null);
            }
            camino.add(grafo.getCityName(curr));
        }

        return new ResultadoRuta("Ruta encontrada", distancias[u][v], camino);
    }

    public String encontrarCentro() {
        int n = grafo.getNumNodes();
        if (n == 0) return null;

        int[] maxDistancias = new int[n];
        
        // Encontrar la excentricidad para cada nodo
        for (int i = 0; i < n; i++) {
            int maxDist = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && distancias[i][j] != INF && distancias[i][j] > maxDist) {
                    maxDist = distancias[i][j];
                }
            }
            maxDistancias[i] = maxDist;
        }

        // El centro es el nodo con la mínima excentricidad
        int minExcentricidad = INF;
        int centroIndex = -1;

        for (int i = 0; i < n; i++) {
            if (maxDistancias[i] < minExcentricidad) {
                minExcentricidad = maxDistancias[i];
                centroIndex = i;
            }
        }

        return centroIndex != -1 ? grafo.getCityName(centroIndex) : null;
    }
}
