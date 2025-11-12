package tpo;

import structure.definition.GraphADT;
import structure.definition.SetADT;
import structure.implementation.StaticGraphADT;
import structure.implementation.StaticSimpleDictionaryADT;

/**
 * Mantiene el grafo de barrios y provee operaciones para calcular rutas y
 * distancias utilizando el algoritmo de Dijkstra.
 */
public class MapaBarrios {

    private final GraphADT grafo;

    public MapaBarrios() {
        this.grafo = new StaticGraphADT(new StaticSimpleDictionaryADT());
        inicializarVertices();
        inicializarAristas();
    }

    public String formatearRuta(Barrio origen, Barrio destino) {
        if (origen == null || destino == null) {
            return "Ruta no disponible";
        }
        Barrio[] ruta = calcularRuta(origen, destino);
        if (ruta.length == 0) {
            return "Ruta no disponible";
        }
        StringBuilder builder = new StringBuilder();
        builder.append("Ruta sugerida: ");
        int distanciaTotal = 0;
        for (int i = 0; i < ruta.length; i++) {
            builder.append(ruta[i]);
            if (i < ruta.length - 1) {
                int peso = grafo.edgeWeight(ruta[i].ordinal(), ruta[i + 1].ordinal());
                distanciaTotal += peso;
                builder.append(" -");
                builder.append(peso);
                builder.append("-> ");
            }
        }
        builder.append(" (distancia total: ");
        builder.append(distanciaTotal);
        builder.append(")");
        return builder.toString();
    }

    public Barrio[] calcularRuta(Barrio origen, Barrio destino) {
        int[] vertices = dijkstra(origen.ordinal(), destino.ordinal());
        Barrio[] ruta = new Barrio[vertices.length];
        for (int i = 0; i < vertices.length; i++) {
            ruta[i] = Barrio.fromOrdinal(vertices[i]);
        }
        return ruta;
    }

    private void inicializarVertices() {
        Barrio[] barrios = Barrio.values();
        for (int i = 0; i < barrios.length; i++) {
            grafo.addVertx(i);
        }
    }

    private void inicializarAristas() {
        agregarConexion(Barrio.PALERMO, Barrio.RECOLETA, 4);
        agregarConexion(Barrio.PALERMO, Barrio.BELGRANO, 5);
        agregarConexion(Barrio.PALERMO, Barrio.VILLA_CRESPO, 3);
        agregarConexion(Barrio.PALERMO, Barrio.NUNEZ, 7);
        agregarConexion(Barrio.RECOLETA, Barrio.BELGRANO, 2);
        agregarConexion(Barrio.RECOLETA, Barrio.VILLA_CRESPO, 5);
        agregarConexion(Barrio.BELGRANO, Barrio.NUNEZ, 2);
        agregarConexion(Barrio.VILLA_CRESPO, Barrio.NUNEZ, 6);
    }

    private void agregarConexion(Barrio origen, Barrio destino, int distancia) {
        int o = origen.ordinal();
        int d = destino.ordinal();
        grafo.addEdge(o, d, distancia);
        grafo.addEdge(d, o, distancia);
    }

    private int[] dijkstra(int origen, int destino) {
        int[] vertices = obtenerVertices();
        int cantidad = vertices.length;
        int[] distancias = new int[cantidad];
        int[] previo = new int[cantidad];
        boolean[] visitado = new boolean[cantidad];
        for (int i = 0; i < cantidad; i++) {
            distancias[i] = Integer.MAX_VALUE;
            previo[i] = -1;
            visitado[i] = false;
        }
        int indiceOrigen = indiceDeVertice(vertices, origen);
        distancias[indiceOrigen] = 0;
        for (int contador = 0; contador < cantidad; contador++) {
            int indiceActual = seleccionarVertice(distancias, visitado);
            if (indiceActual == -1) {
                break;
            }
            visitado[indiceActual] = true;
            int verticeActual = vertices[indiceActual];
            for (int i = 0; i < cantidad; i++) {
                if (visitado[i]) {
                    continue;
                }
                int vecino = vertices[i];
                if (grafo.existsEdge(verticeActual, vecino)) {
                    int peso = grafo.edgeWeight(verticeActual, vecino);
                    if (distancias[indiceActual] != Integer.MAX_VALUE && distancias[indiceActual] + peso < distancias[i]) {
                        distancias[i] = distancias[indiceActual] + peso;
                        previo[i] = verticeActual;
                    }
                }
            }
        }
        return reconstruirCamino(vertices, previo, origen, destino);
    }

    private int[] reconstruirCamino(int[] vertices, int[] previo, int origen, int destino) {
        int indiceDestino = indiceDeVertice(vertices, destino);
        if (indiceDestino == -1) {
            return new int[0];
        }
        int actual = destino;
        int[] caminoReverso = new int[vertices.length];
        int longitud = 0;
        while (actual != -1) {
            caminoReverso[longitud] = actual;
            longitud++;
            if (actual == origen) {
                break;
            }
            int indiceActual = indiceDeVertice(vertices, actual);
            if (indiceActual == -1) {
                break;
            }
            actual = previo[indiceActual];
        }
        int[] camino = new int[longitud];
        for (int i = 0; i < longitud; i++) {
            camino[i] = caminoReverso[longitud - 1 - i];
        }
        return camino;
    }

    private int[] obtenerVertices() {
        SetADT claves = grafo.getVertxs();
        int[] vertices = new int[0];
        while (!claves.isEmpty()) {
            int vertice = claves.choose();
            claves.remove(vertice);
            vertices = copiarEnterosConNuevo(vertices, vertice);
        }
        return vertices;
    }

    private int[] copiarEnterosConNuevo(int[] origen, int nuevoValor) {
        int longitud = origen.length;
        int[] destino = new int[longitud + 1];
        for (int i = 0; i < longitud; i++) {
            destino[i] = origen[i];
        }
        destino[longitud] = nuevoValor;
        return destino;
    }

    private int seleccionarVertice(int[] distancias, boolean[] visitado) {
        int indice = -1;
        int minimo = Integer.MAX_VALUE;
        for (int i = 0; i < distancias.length; i++) {
            if (!visitado[i] && distancias[i] < minimo) {
                minimo = distancias[i];
                indice = i;
            }
        }
        return indice;
    }

    private int indiceDeVertice(int[] vertices, int vertice) {
        for (int i = 0; i < vertices.length; i++) {
            if (vertices[i] == vertice) {
                return i;
            }
        }
        return -1;
    }
}
