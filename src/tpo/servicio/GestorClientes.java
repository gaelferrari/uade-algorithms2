package tpo.servicio;

import tpo.Barrio;
import tpo.Cliente;

public class GestorClientes {

    private Cliente[] clientes;
    private int[] pedidosPorCliente;
    private int siguienteId;

    public GestorClientes(int capacidadInicial) {
        this.clientes = new Cliente[capacidadInicial];
        this.pedidosPorCliente = new int[capacidadInicial];
        this.siguienteId = 0;
    }

    public Cliente registrar(String nombre, String apellido, String email, String telefono, Barrio barrio) {
        int id = generarId();
        asegurarCapacidad(id);
        Cliente cliente = new Cliente(id, nombre, apellido, email, telefono, barrio);
        clientes[id] = cliente;
        return cliente;
    }

    public Cliente obtener(int idCliente) {
        if (idCliente < 0 || idCliente >= clientes.length) {
            return null;
        }
        return clientes[idCliente];
    }

    public int cantidad() {
        return siguienteId;
    }

    public void incrementarPedidos(int idCliente) {
        asegurarCapacidad(idCliente);
        pedidosPorCliente[idCliente]++;
    }

    public int obtenerPedidosRealizados(int idCliente) {
        if (idCliente < 0 || idCliente >= pedidosPorCliente.length) {
            return 0;
        }
        return pedidosPorCliente[idCliente];
    }

    public Cliente[] obtenerClientes() {
        return clientes;
    }

    private int generarId() {
        return siguienteId++;
    }

    private void asegurarCapacidad(int id) {
        if (id < clientes.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(clientes.length, id);
        clientes = copiarClientes(clientes, nuevaCapacidad);
        pedidosPorCliente = copiarEnteros(pedidosPorCliente, nuevaCapacidad);
    }

    private int nuevaCapacidad(int capacidadActual, int id) {
        int nuevaCapacidad = capacidadActual == 0 ? 1 : capacidadActual;
        while (nuevaCapacidad <= id) {
            nuevaCapacidad *= 2;
        }
        return nuevaCapacidad;
    }

    private Cliente[] copiarClientes(Cliente[] origen, int nuevoTam) {
        Cliente[] destino = new Cliente[nuevoTam];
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
