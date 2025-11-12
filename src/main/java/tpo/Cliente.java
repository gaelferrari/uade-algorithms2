package tpo;

import structure.definition.LinkedListADT;
import structure.implementation.StaticLinkedListADT;

public class Cliente {
    private final int idCliente;
    private final String nombre;
    private final String apellido;
    private final Prioridad prioridad;
    private final String email;
    private final String telefono;
    private final String direccion;
    private final StaticLinkedListADT historialPedidos;

    // Constructores, getters, setters, toString()

    public Cliente(int idCliente, String nombre, String apellido, Prioridad prioridad, String email,  String telefono, String direccion) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.prioridad = prioridad;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
        this.historialPedidos = new  StaticLinkedListADT();
    }

    // registra el id de un nuevo pedido para el reporte final...

    public void registrarPedido(int idPedido) {
        historialPedidos.add(idPedido);
    }


    public int getIdCliente() {
        return idCliente;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public Prioridad getPrioridad() {
        return prioridad;
    }
    public boolean esVip() {
        return prioridad == Prioridad.VIP;
    }
    public String getEmail() {
        return email;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getDireccion() {
        return direccion;
    }
    public StaticLinkedListADT getHistorialPedidos() {return historialPedidos;}

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", prioridad=" + prioridad +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}