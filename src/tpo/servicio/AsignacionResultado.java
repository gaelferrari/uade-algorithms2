package tpo.servicio;

import tpo.Repartidor;

public class AsignacionResultado {

    private final boolean asignado;
    private final int idPedido;
    private final Repartidor repartidor;
    private final String descripcionRuta;

    private AsignacionResultado(boolean asignado, int idPedido, Repartidor repartidor, String descripcionRuta) {
        this.asignado = asignado;
        this.idPedido = idPedido;
        this.repartidor = repartidor;
        this.descripcionRuta = descripcionRuta;
    }

    public static AsignacionResultado fallo() {
        return new AsignacionResultado(false, -1, null, "");
    }

    public static AsignacionResultado exito(int idPedido, Repartidor repartidor, String ruta) {
        return new AsignacionResultado(true, idPedido, repartidor, ruta);
    }

    public boolean isAsignado() {
        return asignado;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public String getDescripcionRuta() {
        return descripcionRuta;
    }
}
