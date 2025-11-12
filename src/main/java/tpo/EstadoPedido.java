package tpo;

public enum EstadoPedido {
    PENDIENTE,
    EN_PREPARACION,
    LISTO,
    EN_CAMINO,
    ENTREGADO,
    CANCELADO;

    @Override
    public String toString() {
        return switch (this) {
            case PENDIENTE -> "Pendiente";
            case EN_PREPARACION -> "Preparando el pedido";
            case LISTO -> "Listo";
            case EN_CAMINO -> "En camino";
            case ENTREGADO -> "Pedido entregado exitosamente";
            case CANCELADO -> "Cancelado";
        };
    }
}