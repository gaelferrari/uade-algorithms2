package tpo;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;

public class Pedido {
    private final int idPedido;
    private final Cliente cliente;
    private final QueueADT platos;
    private TipoPedido tipo;
    private Prioridad prioridad;
    private EstadoPedido estado;


    public Pedido(int idPedido, Cliente cliente, QueueADT platos, TipoPedido tipo, Prioridad prioridad, EstadoPedido estado) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.platos = platos;
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.estado = estado;
    }

    public int getIdPedido() {
        return idPedido;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public QueueADT getPlatos() {
        return platos;
    }
    public  TipoPedido getTipo() {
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

    public int getValorPrioridad() {
        return prioridad.getValor();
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