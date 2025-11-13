package tpo.servicio;

import tpo.Repartidor;

public class GestorRepartidores {

    private Repartidor[] repartidores;
    private int[] pedidoAsignado;
    private int siguienteId;

    public GestorRepartidores(int capacidadInicial) {
        this.repartidores = new Repartidor[capacidadInicial];
        this.pedidoAsignado = new int[capacidadInicial];
        this.siguienteId = 0;
        inicializarAsignaciones();
    }

    public int registrar(String nombre, String apellido) {
        int id = generarId();
        asegurarCapacidad(id);
        repartidores[id] = new Repartidor(id, nombre, apellido);
        pedidoAsignado[id] = -1;
        return id;
    }

    public Repartidor obtener(int id) {
        if (id < 0 || id >= repartidores.length) {
            return null;
        }
        return repartidores[id];
    }

    public int cantidad() {
        return siguienteId;
    }

    public Repartidor buscarDisponible() {
        for (int i = 0; i < siguienteId; i++) {
            Repartidor repartidor = repartidores[i];
            if (repartidor != null && repartidor.estaLibre()) {
                return repartidor;
            }
        }
        return null;
    }

    public void marcarAsignacion(Repartidor repartidor, int idPedido) {
        if (repartidor != null) {
            pedidoAsignado[repartidor.getId()] = idPedido;
        }
    }

    public void limpiarAsignacion(Repartidor repartidor) {
        if (repartidor != null) {
            pedidoAsignado[repartidor.getId()] = -1;
        }
    }

    public int buscarRepartidorPorPedido(int idPedido) {
        for (int i = 0; i < pedidoAsignado.length; i++) {
            if (pedidoAsignado[i] == idPedido) {
                return i;
            }
        }
        return -1;
    }

    public Repartidor[] obtenerRepartidores() {
        return repartidores;
    }

    private void inicializarAsignaciones() {
        for (int i = 0; i < pedidoAsignado.length; i++) {
            pedidoAsignado[i] = -1;
        }
    }

    private int generarId() {
        return siguienteId++;
    }

    private void asegurarCapacidad(int id) {
        if (id < repartidores.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(repartidores.length, id);
        repartidores = copiarRepartidores(repartidores, nuevaCapacidad);
        pedidoAsignado = copiarEnteros(pedidoAsignado, nuevaCapacidad);
        for (int i = siguienteId; i < pedidoAsignado.length; i++) {
            pedidoAsignado[i] = -1;
        }
    }

    private int nuevaCapacidad(int capacidadActual, int id) {
        int nuevaCapacidad = capacidadActual == 0 ? 1 : capacidadActual;
        while (nuevaCapacidad <= id) {
            nuevaCapacidad *= 2;
        }
        return nuevaCapacidad;
    }

    private Repartidor[] copiarRepartidores(Repartidor[] origen, int nuevoTam) {
        Repartidor[] destino = new Repartidor[nuevoTam];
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
