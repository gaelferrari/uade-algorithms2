package tpo;

/**
 * Prioridades del sistema. Cada valor tiene un peso numerico que
 * se utiliza para ordenar los pedidos en las colas con prioridad.
 */
public enum Prioridad {
    VIP(0),
    ESTANDAR(1);

    private final int valor;

    Prioridad(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}