package tpo;

import structure.definition.LinkedListADT;
import structure.definition.QueueADT;
import structure.implementation.StaticLinkedListADT;
import structure.implementation.StaticQueueADT;
import structure.implementation.StaticStackADT;

public class Cocina {

    private final static int MAX_PILA = 1000;

    private final Cocinero[] cocineros;
    private final QueueADT pedidosPendientes;
    private final QueueADT platosPendientes;
    private final StaticStackADT pedidosListos;

    public Cocina(Cocinero[] cocineros, QueueADT pedidosPendientes) {
        this.cocineros = cocineros;
        this.pedidosPendientes = pedidosPendientes;
        this.platosPendientes = new StaticQueueADT();
        this.pedidosListos = new StaticStackADT();
    }

    public void agregarPedido(int idPedido) {
        pedidosPendientes.add(idPedido);
    }

    public void cargarTrabajosPendientes() {
        while (!pedidosPendientes.isEmpty()) {
            int idPedido = pedidosPendientes.getElement();
            pedidosPendientes.remove();

            Pedido pedido = gestorPedidos.buscarPorId(idPedido);
            StaticLinkedListADT platos = (StaticLinkedListADT) pedido.getPlatos();
        }

    }

    public void procesarPedidos() {}

    public boolean hayPlatosListos() {
        return !pedidosListos.isEmpty();
    }

    public int tomarPedidoListo() {
        if (pedidosListos.isEmpty()) {
            return -1;
        }
        return pedidosListos.remove();
    }

    public boolean pedidoListo(int idPedido) {
        for (int i = 0; i < cocineros.length; i++) {
            Cocinero cocinero = cocineros[i];
            Pedido pedidoActual = cocinero.getPedidoActual();
            if (pedidoActual != null && pedidoActual.getIdPedido() == idPedido) {
                return false;
            }
        }

        StaticQueueADT copia = new StaticQueueADT();
        boolean estaListo = true;

        while (!platosPendientes.isEmpty()) {
             prepo = () platosPendientes.getElement();

        }
    }
    }