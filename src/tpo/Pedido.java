package tpo;

import java.util.List;

public class Pedido {
    public int idPedido;
    public String tipoPedido;
    private Cliente cliente;
    private List<Plato> platos;
    private TipoPedido tipo;
    private Prioridad prioridad;
    private EstadoPedido estado;

    public Pedido(int idPedido, String tipoPedido, Cliente cliente, List<Plato> platos, TipoPedido tipo, Prioridad priodidad, EstadoPedido estado) {
        this.idPedido = idPedido;
        this.tipoPedido = tipoPedido;
        this.cliente = cliente;
        this.platos = platos;
        this.tipo = tipo;
        this.prioridad = priodidad;
        this.estado = estado;
    }
    public int getIdPedido() {
        return idPedido;
    }
    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }
    public String getTipoPedido() {
        return tipoPedido;
    }
    public void setTipoPedido(String tipoPedido) {
        this.tipoPedido = tipoPedido;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public void setPlatos(List<Plato> platos) {
        this.platos = platos;
    }

    public TipoPedido getTipo() {
        return tipo;
    }

    public void setTipo(TipoPedido tipo) {
        this.tipo = tipo;
    }
    public Prioridad getPrioridad(){
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
    public void setEstado(EstadoPedido estado){
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", tipoPedido=" + tipoPedido +
                ", cliente=" + cliente +
                ", platos=" + platos +
                ", tipo=" + tipo +
                ", prioridad=" + prioridad +
                ", estado=" + estado +
                "}";
    }
}
