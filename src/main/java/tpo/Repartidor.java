package tpo;

import structure.implementation.StaticPriorityQueueADT;

public class Repartidor {
    private final int id;
    private final String nombre;
    private  final String apellido;
    private boolean estaDisponible;
    private final StaticPriorityQueueADT pedidosAsignados;
    private int pedidosPendientesContador;
    private int entregasRealizadas;

    public Repartidor(int id, String nombre, String apellido, boolean estaDisponible,  StaticPriorityQueueADT pedidosAsignados,int entregasRealizadas) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estaDisponible = estaDisponible;
        this.pedidosAsignados =  pedidosAsignados;
        this.pedidosPendientesContador = 0;
        this.entregasRealizadas = entregasRealizadas;
    }

    // Metodo para asignar pedido, verificamos disponibilidad del repartidor...
    public void asignarPedido(Pedido pedido) {
        if (this.estaDisponible) {
            this.pedidosAsignados.add(pedido.getIdPedido(), pedido.getValorPrioridad());
            pedidosPendientesContador++;
            this.estaDisponible = false;
        }
    }

    // Pedido actual...

    public int pedidoActual(){
        if (pedidosAsignados.isEmpty()){
            return -1;
        }
        return  pedidosAsignados.getElement();
    }

    // Finaliza el pedido actual y incrementa la cantidad de entregas realizadas mientras que decrementa los pedidosAsingnados

    public int finalizarPedidoActual() {
        if (pedidosAsignados.isEmpty()){
            return -1;
        }
        int idPedido = pedidosAsignados.getElement();
        pedidosAsignados.remove();
        pedidosPendientesContador--;
        entregasRealizadas ++;
        if (pedidosPendientesContador==0) {
            estaDisponible = true;
        }
        return idPedido;
    }

    public boolean estaLibre() {
        return estaDisponible && pedidosPendientesContador == 0;
    }

    // Getters y Setters...

    public int getId() {
        return id;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }

    public int getPedidosPendientesContador() {
        return pedidosPendientesContador;
    }

    public int getEntregasRealizadas() {
        return entregasRealizadas;
    }

    // public void entregarPedido(Pedido pedido) {}

    @Override
    public String toString() {
        return "Repartidor{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", disponibilidad=" + estaDisponible +
                '}';
    }
}