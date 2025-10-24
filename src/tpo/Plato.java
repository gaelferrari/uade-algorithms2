package tpo;

public class Plato {
    private int idPlato;
    private String nombrePlato;
    private String descripcion;
    private double precio;
    private int tiempoDePreparacion;

    public Plato(int idPlato, String nombrePlato, String descripcion, double precio) {
        this.idPlato = idPlato;
        this.nombrePlato = nombrePlato;
        this.descripcion = descripcion;
        this.precio = precio;
        this.tiempoDePreparacion = 0;
    }
    public int getIdPlato() {
        return idPlato;
    }
    public void setIdPlato(int idPlato) {
        this.idPlato = idPlato;
    }
    public String getNombrePlato() {
        return nombrePlato;
    }
    public void setNombrePlato(String nombrePlato) {
        this.nombrePlato = nombrePlato;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getTiempoDePreparacion() {
        return tiempoDePreparacion;
    }
    public void setTiempoDePreparacion(int tiempoDePreparacion) {
        this.tiempoDePreparacion = tiempoDePreparacion;
    }
    @Override
    public String toString() {
        return "Plato{"  +
                "idPlato=" + idPlato +
                ", nombrePlato=" + nombrePlato +
                ", descripcion=" + descripcion +
                ", precio=" + precio +
                ", tiempoDePreparacion=" + tiempoDePreparacion +
                "}";
    }
}
