package com.logistica;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(10);
        Floyd floyd = new Floyd();

        // Buscar el archivo guategrafo.txt en la ruta actual o un nivel arriba
        String rutaArchivo = "guategrafo.txt";
        File f = new File(rutaArchivo);
        if (!f.exists()) {
            rutaArchivo = "../guategrafo.txt";
        }

        // Leer archivo
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.trim().split("\\s+");
                if (partes.length == 3) {
                    String origen = partes[0];
                    String destino = partes[1];
                    int peso = Integer.parseInt(partes[2]);
                    grafo.agregarArco(origen, destino, peso);
                }
            }
            System.out.println("Grafo cargado exitosamente de " + rutaArchivo);
        } catch (IOException e) {
            System.out.println("No se pudo leer " + rutaArchivo + ". Se iniciará con un grafo vacío.");
        }

        floyd.calcularRutas(grafo);
        grafo.mostrarMatrizAdyacencia();

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("\n--- Centro de Respuesta al Covid-19 ---");
            System.out.println("1. Buscar ruta más corta entre dos ciudades");
            System.out.println("2. Indicar ciudad en el centro del grafo");
            System.out.println("3. Modificar el grafo (agregar/eliminar arco)");
            System.out.println("4. Finalizar programa");
            System.out.print("Seleccione una opción: ");
            
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese ciudad origen: ");
                    String origen = scanner.nextLine();
                    System.out.print("Ingrese ciudad destino: ");
                    String destino = scanner.nextLine();
                    
                    ResultadoRuta res = floyd.obtenerCamino(origen, destino);
                    if (res.getDistancia() != -1) {
                        System.out.println("Distancia más corta: " + res.getDistancia() + " KM");
                        System.out.println("Ruta: " + String.join(" -> ", res.getRuta()));
                    } else {
                        System.out.println(res.getMensaje());
                    }
                    break;
                case 2:
                    String centro = floyd.encontrarCentro();
                    if (centro != null) {
                        System.out.println("La ciudad que queda en el centro del grafo es: " + centro);
                    } else {
                        System.out.println("No se pudo determinar el centro del grafo.");
                    }
                    break;
                case 3:
                    System.out.println("a) Indicar interrupción de tráfico (eliminar arco)");
                    System.out.println("b) Establecer nueva conexión (agregar arco)");
                    System.out.print("Elija 'a' o 'b': ");
                    String sub = scanner.nextLine().toLowerCase();
                    
                    System.out.print("Ciudad origen: ");
                    String origMod = scanner.nextLine();
                    System.out.print("Ciudad destino: ");
                    String destMod = scanner.nextLine();
                    
                    if (sub.equals("a")) {
                        grafo.eliminarArco(origMod, destMod);
                        System.out.println("Arco eliminado.");
                    } else if (sub.equals("b")) {
                        System.out.print("Distancia (KM): ");
                        try {
                            int dist = Integer.parseInt(scanner.nextLine());
                            grafo.agregarArco(origMod, destMod, dist);
                            System.out.println("Arco agregado/actualizado.");
                        } catch (NumberFormatException e) {
                            System.out.println("Distancia inválida.");
                        }
                    } else {
                        System.out.println("Opción inválida.");
                        continue;
                    }
                    // Recalcular Floyd
                    floyd.calcularRutas(grafo);
                    System.out.println("Rutas y centro recalculados.");
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        scanner.close();
    }
}
