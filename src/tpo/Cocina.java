package tpo;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;

/**
 * Gestiona los pedidos que están en proceso y los que quedaron listos para ser retirados, 
 * y muestra los cocineros disponibles.
 */
public class Cocina {

    private final Cocinero[] cocineros;
    private final QueueADT pedidosPendientes;
    private final QueueADT pedidosListos;

    public Cocina(Cocinero[] cocineros) {
        this.cocineros = cocineros != null ? cocineros : new Cocinero[0];
        this.pedidosPendientes = new StaticQueueADT();
        this.pedidosListos = new StaticQueueADT();
    }

    /**
     * Encola un pedido para ser procesado por los cocineros.
     */
    public void agregarPedido(int idPedido) {
        pedidosPendientes.add(idPedido);
    }

    /**
     * Simula el procesamiento de los pedidos pendientes y los mueve a la cola de listos.
     */
    public void procesarPedidosPendientes() {
        while (!pedidosPendientes.isEmpty()) {
            int idPedido = pedidosPendientes.getElement();
            pedidosPendientes.remove();
            pedidosListos.add(idPedido);
        }
    }

    public boolean hayPedidosListos() {
        return !pedidosListos.isEmpty();
    }

    public int tomarPedidoListo() {
        if (pedidosListos.isEmpty()) {
            return -1;
        }
        int idPedido = pedidosListos.getElement();
        pedidosListos.remove();
        return idPedido;
    }

    public Cocinero[] getCocineros() {
        return cocineros;
    }
}
