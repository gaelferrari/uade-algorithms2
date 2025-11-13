package tpo.servicio;

import tpo.Plato;

public class GestorPlatos {

    private Plato[] platos;
    private int[] pedidosPorPlato;
    private int siguienteId;

    public GestorPlatos(int capacidadInicial) {
        this.platos = new Plato[capacidadInicial];
        this.pedidosPorPlato = new int[capacidadInicial];
        this.siguienteId = 0;
    }

    public int registrar(String nombre, String descripcion, double precio) {
        int id = generarId();
        asegurarCapacidad(id);
        platos[id] = new Plato(id, nombre, descripcion, precio);
        return id;
    }

    public Plato obtener(int idPlato) {
        if (idPlato < 0 || idPlato >= platos.length) {
            return null;
        }
        return platos[idPlato];
    }

    public int cantidad() {
        return siguienteId;
    }

    public void incrementarPedidos(int idPlato) {
        asegurarCapacidad(idPlato);
        pedidosPorPlato[idPlato]++;
    }

    public int obtenerPedidosRecibidos(int idPlato) {
        if (idPlato < 0 || idPlato >= pedidosPorPlato.length) {
            return 0;
        }
        return pedidosPorPlato[idPlato];
    }

    public boolean existe(int idPlato) {
        return idPlato >= 0 && idPlato < platos.length && platos[idPlato] != null;
    }

    private int generarId() {
        return siguienteId++;
    }

    private void asegurarCapacidad(int id) {
        if (id < platos.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(platos.length, id);
        platos = copiarPlatos(platos, nuevaCapacidad);
        pedidosPorPlato = copiarEnteros(pedidosPorPlato, nuevaCapacidad);
    }

    private int nuevaCapacidad(int capacidadActual, int id) {
        int nuevaCapacidad = capacidadActual == 0 ? 1 : capacidadActual;
        while (nuevaCapacidad <= id) {
            nuevaCapacidad *= 2;
        }
        return nuevaCapacidad;
    }

    private Plato[] copiarPlatos(Plato[] origen, int nuevoTam) {
        Plato[] destino = new Plato[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }

    private int[] copiarEnteros(int[] origen, int nuevoTam) {
        int[] destino = new int[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }
}
