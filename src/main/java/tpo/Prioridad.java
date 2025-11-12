package tpo;

public enum Prioridad {
    VIP(0),
    NORMAL(1);

    private final int valor;

    Prioridad(int valor) {
        this.valor = valor;
    }
    public int getValor() {
        return valor;
    }
}
