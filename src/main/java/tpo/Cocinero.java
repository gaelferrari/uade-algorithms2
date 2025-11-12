package tpo;


public class Cocinero {

    private final int idCocinero;
    private final String nombre;
    private final String apellido;
    private boolean disponible;
    private Pedido pedidoActual;
    private Plato platoActual;

    public Cocinero(int idCocinero, String nombre, String apellido, boolean disponible) {
        this.idCocinero = idCocinero;
        this.nombre = nombre;
        this.apellido = apellido;
        this.disponible = disponible;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    /**
     * Asigna un plato a un cocinero, lo marca como ocupado hasta que finalice.
     */
    public void asignarPlato(Pedido pedido, Plato plato) {
        if (!disponible) {
            throw new IllegalStateException("El cocinero ya tiene un plato asignado");
        }
        this.pedidoActual = pedido;
        this.platoActual = plato;
        this.disponible = false;
    }

    /**
     * Libera al cocinero y devuelve el plato terminado, en caso de que exista.
     */
    public Plato terminarPlato() {
        if (platoActual == null) {
            return null;
        }
        Plato terminado = platoActual;
        pedidoActual = null;
        platoActual = null;
        disponible = true;
        return terminado;
    }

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

    @Override
    public String toString() {
        return "Cocinero{" +
                "idCocinero=" + idCocinero +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", disponible=" + disponible +
                '}';
    }
}