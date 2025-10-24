package tpo;

public class Repartidor {
    private String nombre;
    private String apellido;
    private boolean disponibilidad;

    public Repartidor(String nombre, String apellido, boolean disponibilidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.disponibilidad = disponibilidad;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public boolean isDisponibilidad() {
        return disponibilidad;
    }
    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }
    // public void entregarPedido(Pedido pedido) {}

    @Override
    public String toString() {
        return "Repartidor{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", disponibilidad=" + disponibilidad +
                '}';
    }
}
