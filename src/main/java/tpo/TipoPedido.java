package tpo;

public enum TipoPedido {
    TAKEAWAY,
    DOMICILIO;

    @Override
    public String toString() {
        return switch (this) {
            case TAKEAWAY -> "Take away";
            case DOMICILIO -> "Domicilio";
        };
    }
}