package com.logistica;

import java.util.*;

public class Grafo {
    private Map<String, Integer> cityToIndex;
    private Map<Integer, String> indexToCity;
    private int[][] adjacencyMatrix;
    private int numNodes;
    private static final int INF = 999999999; // Representación de infinito

    public Grafo(int maxNodes) {
        cityToIndex = new HashMap<>();
        indexToCity = new HashMap<>();
        adjacencyMatrix = new int[maxNodes][maxNodes];
        numNodes = 0;
        
        for (int i = 0; i < maxNodes; i++) {
            for (int j = 0; j < maxNodes; j++) {
                if (i == j) {
                    adjacencyMatrix[i][j] = 0;
                } else {
                    adjacencyMatrix[i][j] = INF;
                }
            }
        }
    }

    private void expandirMatriz() {
        int newSize = adjacencyMatrix.length * 2;
        int[][] newMatrix = new int[newSize][newSize];
        for (int i = 0; i < newSize; i++) {
            for (int j = 0; j < newSize; j++) {
                if (i < adjacencyMatrix.length && j < adjacencyMatrix.length) {
                    newMatrix[i][j] = adjacencyMatrix[i][j];
                } else if (i == j) {
                    newMatrix[i][j] = 0;
                } else {
                    newMatrix[i][j] = INF;
                }
            }
        }
        adjacencyMatrix = newMatrix;
    }

    public void agregarNodo(String ciudad) {
        if (!cityToIndex.containsKey(ciudad)) {
            if (numNodes >= adjacencyMatrix.length) {
                expandirMatriz();
            }
            cityToIndex.put(ciudad, numNodes);
            indexToCity.put(numNodes, ciudad);
            numNodes++;
        }
    }

    public void agregarArco(String origen, String destino, int peso) {
        agregarNodo(origen);
        agregarNodo(destino);
        int i = cityToIndex.get(origen);
        int j = cityToIndex.get(destino);
        adjacencyMatrix[i][j] = peso;
    }

    public void eliminarArco(String origen, String destino) {
        if (cityToIndex.containsKey(origen) && cityToIndex.containsKey(destino)) {
            int i = cityToIndex.get(origen);
            int j = cityToIndex.get(destino);
            adjacencyMatrix[i][j] = INF;
        }
    }

    public int[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    public int getNumNodes() {
        return numNodes;
    }

    public String getCityName(int index) {
        return indexToCity.get(index);
    }
    
    public Integer getCityIndex(String ciudad) {
        return cityToIndex.get(ciudad);
    }
    
    public void mostrarMatrizAdyacencia() {
        System.out.println("\nMatriz de Adyacencia:");
        System.out.print("\t\t");
        for (int i = 0; i < numNodes; i++) {
            String name = getCityName(i);
            System.out.print((name.length() > 5 ? name.substring(0, 5) : name) + "\t");
        }
        System.out.println();
        
        for (int i = 0; i < numNodes; i++) {
            String name = getCityName(i);
            System.out.print((name.length() > 5 ? name.substring(0, 5) : name) + "\t\t");
            for (int j = 0; j < numNodes; j++) {
                if (adjacencyMatrix[i][j] == INF) {
                    System.out.print("INF\t");
                } else {
                    System.out.print(adjacencyMatrix[i][j] + "\t");
                }
            }
            System.out.println();
        }
    }
}
