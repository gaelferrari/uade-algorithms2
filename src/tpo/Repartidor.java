package tpo;

public class Repartidor {
    private String nombre;
    private String apellido;
    private boolean estaDisponible;

    public Repartidor(String nombre, String apellido, boolean estaDisponible) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.estaDisponible = estaDisponible;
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
    public boolean isEstaDisponible() {
        return estaDisponible;
    }
    public void setDisponibilidad(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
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
