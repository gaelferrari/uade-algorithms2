package tpo;

public class Cocinero {
    private int idCocinero;
    private String nombre;
    private String apellido;
    private boolean estaDisponible;

    public Cocinero(int idCocinero, String nombre, String apellido, boolean estaDisponible) {
        this.idCocinero = idCocinero;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estaDisponible = estaDisponible;
    }

    public int getIdCocinero() {
        return idCocinero;
    }
    public void setIdCocinero(int idCocinero) {
        this.idCocinero = idCocinero;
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
    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }

    @Override
    public String toString() {
        return "Cocinero{" +
                "idCocinero=" + idCocinero +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", estaDisponible=" + estaDisponible +
                '}';
    }
}

