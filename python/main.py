import networkx as nx

def cargar_grafo(archivo):
    G = nx.DiGraph()
    try:
        with open(archivo, 'r') as f:
            for linea in f:
                partes = linea.strip().split()
                if len(partes) == 3:
                    origen, destino, peso = partes[0], partes[1], int(partes[2])
                    G.add_edge(origen, destino, weight=peso)
        print(f"Grafo cargado exitosamente de {archivo}.")
    except FileNotFoundError:
        print(f"No se pudo leer {archivo}. Se iniciará con un grafo vacío.")
    return G

def mostrar_matriz_adyacencia(G):
    print("\nMatriz de Adyacencia:")
    if len(G.nodes) == 0:
        print("Grafo vacío")
        return
    
    nodos = list(G.nodes)
    adj_matrix = nx.to_numpy_array(G, nodelist=nodos, nonedge=float('inf'))
    
    print("\t\t" + "\t".join([n[:5] for n in nodos]))
    for i, nodo in enumerate(nodos):
        fila = []
        for val in adj_matrix[i]:
            if val == float('inf'):
                fila.append("INF")
            else:
                fila.append(str(int(val)))
        print(f"{nodo[:5]}\t\t" + "\t".join(fila))

def calcular_floyd(G):
    try:
        pred, dist = nx.floyd_warshall_predecessor_and_distance(G, weight='weight')
        return pred, dist
    except Exception as e:
        print("Error calculando Floyd-Warshall:", e)
        return None, None

def reconstruir_camino(pred, origen, destino):
    if origen not in pred or destino not in pred:
        return None
    
    if origen == destino:
        return [origen]
        
    camino = []
    actual = destino
    while actual != origen:
        if actual not in pred[origen]:
            return None
        camino.insert(0, actual)
        actual = pred[origen][actual]
    camino.insert(0, origen)
    return camino

def encontrar_centro(dist):
    if not dist:
        return None
        
    excentricidades = {}
    for nodo_origen, distancias in dist.items():
        max_dist = 0
        for nodo_destino, d in distancias.items():
            if nodo_origen != nodo_destino and d != float('inf') and d > max_dist:
                max_dist = d
        excentricidades[nodo_origen] = max_dist
        
    if not excentricidades:
        return None
        
    centro = min(excentricidades, key=excentricidades.get)
    return centro

def main():
    import os
    ruta_archivo = 'guategrafo.txt'
    if not os.path.exists(ruta_archivo):
        ruta_archivo = '../guategrafo.txt'
        
    G = cargar_grafo(ruta_archivo)
    pred, dist = calcular_floyd(G)
    mostrar_matriz_adyacencia(G)

    while True:
        print("\n--- Centro de Respuesta al Covid-19 (Python) ---")
        print("1. Buscar ruta más corta entre dos ciudades")
        print("2. Indicar ciudad en el centro del grafo")
        print("3. Modificar el grafo (agregar/eliminar arco)")
        print("4. Finalizar programa")
        
        opcion = input("Seleccione una opción: ")
        
        if opcion == '1':
            origen = input("Ingrese ciudad origen: ")
            destino = input("Ingrese ciudad destino: ")
            
            if origen not in G.nodes or destino not in G.nodes:
                print("Una o ambas ciudades no existen.")
            else:
                distancia = dist[origen].get(destino, float('inf'))
                if distancia == float('inf'):
                    print(f"No hay ruta disponible entre {origen} y {destino}")
                else:
                    camino = reconstruir_camino(pred, origen, destino)
                    print(f"Distancia más corta: {distancia} KM")
                    print(f"Ruta: {' -> '.join(camino)}")
        
        elif opcion == '2':
            centro = encontrar_centro(dist)
            if centro:
                print(f"La ciudad que queda en el centro del grafo es: {centro}")
            else:
                print("No se pudo determinar el centro del grafo.")
                
        elif opcion == '3':
            print("a) Indicar interrupción de tráfico (eliminar arco)")
            print("b) Establecer nueva conexión (agregar arco)")
            sub = input("Elija 'a' o 'b': ").lower()
            
            orig_mod = input("Ciudad origen: ")
            dest_mod = input("Ciudad destino: ")
            
            if sub == 'a':
                if G.has_edge(orig_mod, dest_mod):
                    G.remove_edge(orig_mod, dest_mod)
                    print("Arco eliminado.")
                else:
                    print("El arco no existía.")
            elif sub == 'b':
                try:
                    peso = int(input("Distancia (KM): "))
                    G.add_edge(orig_mod, dest_mod, weight=peso)
                    print("Arco agregado/actualizado.")
                except ValueError:
                    print("Distancia inválida.")
            else:
                print("Opción inválida.")
                continue
                
            pred, dist = calcular_floyd(G)
            print("Rutas y centro recalculados.")
            
        elif opcion == '4':
            print("Saliendo del programa...")
            break
        else:
            print("Opción inválida.")

if __name__ == "__main__":
    main()
