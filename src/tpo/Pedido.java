package tpo;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;

/**
 * Representa un pedido realizado por un cliente. Almacena la información clave
 * para la gestion del flujo completo: cliente, platos solicitados, tipo de
 * entrega, prioridad y estado actual.
 */
public class Pedido {

    private final int idPedido;
    private final Cliente cliente;
    private final QueueADT platos;
    private TipoPedido tipo;
    private Prioridad prioridad;
    private EstadoPedido estado;

    public Pedido(int idPedido,
                  Cliente cliente,
                  QueueADT platos,
                  TipoPedido tipo,
                  Prioridad prioridad,
                  EstadoPedido estado) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.platos = platos != null ? platos : new StaticQueueADT();
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    /**
     * Identificador unico del pedido.
     */
    public int getIdPedido() {
        return idPedido;
    }

    /**
     * Cliente que solicito el pedido.
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Cola con los platos seleccionados. Se utiliza para procesar la preparacion.
     */
    public QueueADT getPlatos() {
        return platos;
    }

    public TipoPedido getTipo() {
        return tipo;
    }

    public void setTipo(TipoPedido tipo) {
        this.tipo = tipo;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    /**
     * Obtiene el peso numerico de la prioridad para ordenar el pedido en
     * estructuras con prioridad.
     */
    public int getValorPrioridad() {
        return prioridad != null ? prioridad.getValor() : Prioridad.ESTANDAR.getValor();
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", cliente=" + cliente +
                ", platos=" + platos +
                ", tipo=" + tipo +
                ", prioridad=" + prioridad +
                ", estado=" + estado +
                '}';
    }
}