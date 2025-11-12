package tpo;

public class Cocinero {
    private final int idCocinero;
    private final String nombre;
    private final String apellido;
    private boolean estaDisponible;
    private Pedido pedidoActual;
    private Plato platoActual;
    private int tiempoRestante;

    public Cocinero(int idCocinero, String nombre, String apellido, boolean estaDisponible) {
        this.idCocinero = idCocinero;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estaDisponible = estaDisponible;
        this.pedidoActual = null;
        this.platoActual = null;
        this.tiempoRestante = 0;
    }

    public boolean isDisponible() {
        return estaDisponible;
    }

    public void asignarPlato(Pedido pedido, Plato plato) {
        if(!estaDisponible){
            throw new IllegalStateException("El cocinero ya se encuentra trabajando en un plato...");
        }
        this.pedidoActual = pedido;
        this.platoActual = plato;
        this.tiempoRestante = plato.getTiempoPreparacion();
        this.estaDisponible = false;
    }

    public void trabajar() {
        if (platoActual != null && tiempoRestante > 0) {
            tiempoRestante--;
        }
    }

    public Plato terminarPlato(){
        if (platoActual != null && tiempoRestante <= 0){
            Plato terminado = platoActual;
            platoActual = null;
            pedidoActual = null;
            estaDisponible = true;
            return terminado;
        }
        return null;
    }

    // Getters y Setters...

    public int getIdCocinero() {
        return idCocinero;
    }
    public String getNombre() {
        return nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public Pedido getPedidoActual() {
        return pedidoActual;
    }
    public Plato getPlatoActual() {
        return platoActual;
    }
    public int getTiempoRestante() {
        return tiempoRestante;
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