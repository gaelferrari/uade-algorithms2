package tpo;

/**
 * Barrios soportados por el sistema. Se utilizan para ubicar clientes y calcular
 * rutas de entrega en el grafo de la ciudad.
 */
public enum Barrio {
    PALERMO,
    RECOLETA,
    BELGRANO,
    VILLA_CRESPO,
    NUNEZ;

    public static Barrio fromOrdinal(int ordinal) {
        Barrio[] valores = values();
        if (ordinal < 0 || ordinal >= valores.length) {
            return null;
        }
        return valores[ordinal];
    }
}
