package tpo;

import structure.definition.PriorityQueueADT;
import structure.implementation.StaticPriorityQueueADT;

/**
 * Tiene un repartidor encargado de entregar pedidos. Gestiona los
 * pedidos asignados mediante una cola con prioridad y lleva contadores de tareas
 * pendientes y entregas realizadas.
 */
public class Repartidor {

    private final int id;
    private final String nombre;
    private final String apellido;
    private boolean disponible;
    private final PriorityQueueADT pedidosAsignados;
    private int pedidosPendientes;
    private int entregasRealizadas;

    public Repartidor(int id, String nombre, String apellido, boolean disponible, PriorityQueueADT pedidosAsignados, int entregasRealizadas) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.disponible = disponible;
        this.pedidosAsignados = pedidosAsignados != null ? pedidosAsignados : new StaticPriorityQueueADT();
        this.pedidosPendientes = 0;
        this.entregasRealizadas = entregasRealizadas;
    }

    public Repartidor(int id, String nombre, String apellido) {
        this(id, nombre, apellido, true, new StaticPriorityQueueADT(), 0);
    }

    /**
     * Agrega un pedido a la cola prioritaria y marca al repartidor como ocupado.
     */
    public void asignarPedido(Pedido pedido) {
        if (pedido == null) {
            return;
        }
        pedidosAsignados.add(pedido.getIdPedido(), pedido.getValorPrioridad());
        pedidosPendientes++;
        disponible = false;
    }

    /**
     * Devuelve el identificador del pedido con mayor prioridad en la cola.
     */
    public int pedidoActual() {
        if (pedidosAsignados.isEmpty()) {
            return -1;
        }
        return pedidosAsignados.getElement();
    }

    /**
     * Saca el pedido actual, registra la entrega y actualiza la disponibilidad.
     */
    public int finalizarPedidoActual() {
        if (pedidosAsignados.isEmpty()) {
            return -1;
        }
        int idPedido = pedidosAsignados.getElement();
        pedidosAsignados.remove();
        pedidosPendientes--;
        entregasRealizadas++;
        if (pedidosPendientes <= 0) {
            pedidosPendientes = 0;
            disponible = true;
        }
        return idPedido;
    }

    /**
     * Muestra si el repartidor esta libre de tareas pendientes.
     */
    public boolean estaLibre() {
        return disponible && pedidosPendientes == 0;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public int getPedidosPendientes() {
        return pedidosPendientes;
    }

    public int getEntregasRealizadas() {
        return entregasRealizadas;
    }

    @Override
    public String toString() {
        return "Repartidor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", disponible=" + disponible +
                ", pedidosPendientes=" + pedidosPendientes +
                ", entregasRealizadas=" + entregasRealizadas +
                '}';
    }
}