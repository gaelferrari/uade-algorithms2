package tpo;

/**
 * Servicio encargado de generar los distintos reportes de la aplicación. Consulta al
 * restaurante para obtener los datos consolidados y mostrarlos de manera resumida.
 */
public class Reportes {

    private final Restaurante restaurante;

    public Reportes(Restaurante restaurante) {
        this.restaurante = restaurante;
    }

    /**
     * Muestra la cantidad de pedidos pendientes y entregados e informa las listas de IDs
     * que actualmente se encuentran en preparación y finalizados.
     */
    public void imprimirReportePedidos() {
        System.out.println("--- Reporte de Pedidos ---");
        System.out.println("Pendientes: " + restaurante.getPedidosPendientes());
        System.out.println("Finalizados: " + restaurante.getPedidosFinalizados());
        int[] enPreparacion = restaurante.obtenerPedidosPorEstado(EstadoPedido.EN_PREPARACION);
        int[] finalizados = restaurante.obtenerPedidosPorEstado(EstadoPedido.ENTREGADO);
        mostrarLista("Pedidos en preparacion", enPreparacion);
        mostrarLista("Pedidos finalizados", finalizados);
    }

    /**
     * Lista los repartidores y sus estadísticas de entregas y pendientes.
     */
    public void imprimirReporteRepartidores() {
        System.out.println("--- Reporte de Repartidores ---");
        int total = restaurante.getCantidadRepartidores();
        if (total == 0) {
            System.out.println("No hay repartidores registrados.");
            return;
        }
        for (int i = 0; i < total; i++) {
            Repartidor repartidor = restaurante.getRepartidor(i);
            if (repartidor != null) {
                System.out.println(repartidor.getId() + ": " + repartidor.getNombre() + " " + repartidor.getApellido()
                        + " - Entregas realizadas: " + repartidor.getEntregasRealizadas()
                        + " - Pendientes: " + repartidor.getPedidosPendientes());
            }
        }
    }

    /**
     * Identifica el cliente con mas pedidos registrados.
     */
    public void imprimirReporteClientes() {
        System.out.println("--- Reporte de Clientes ---");
        int totalClientes = restaurante.getCantidadClientes();
        if (totalClientes == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        Cliente mejorCliente = null;
        int maxPedidos = -1;
        for (int i = 0; i < totalClientes; i++) {
            Cliente cliente = restaurante.getCliente(i);
            if (cliente != null) {
                int pedidosRealizados = restaurante.obtenerPedidosDeCliente(cliente.getIdCliente());
                if (pedidosRealizados > maxPedidos) {
                    maxPedidos = pedidosRealizados;
                    mejorCliente = cliente;
                }
            }
        }
        if (mejorCliente == null || maxPedidos <= 0) {
            System.out.println("Aun no se registraron pedidos para los clientes.");
        } else {
            System.out.println("Cliente con mas pedidos: " + mejorCliente.getNombre() + " " + mejorCliente.getApellido()
                    + " (" + maxPedidos + " pedidos)");
        }
    }

    /**
     * Dice cual es el plato mas solicitado por los clientes.
     */
    public void imprimirReportePlatos() {
        System.out.println("--- Reporte de Platos ---");
        int totalPlatos = restaurante.getCantidadPlatos();
        if (totalPlatos == 0) {
            System.out.println("No hay platos registrados.");
            return;
        }
        Plato platoMasPedido = null;
        int maxPedidos = -1;
        for (int i = 0; i < totalPlatos; i++) {
            Plato plato = restaurante.getPlato(i);
            if (plato != null) {
                int pedidos = restaurante.obtenerPedidosDePlato(plato.getIdPlato());
                if (pedidos > maxPedidos) {
                    maxPedidos = pedidos;
                    platoMasPedido = plato;
                }
            }
        }
        if (platoMasPedido == null || maxPedidos <= 0) {
            System.out.println("Aun no se registraron pedidos de platos.");
        } else {
            System.out.println("Plato mas pedido: " + platoMasPedido.getNombrePlato() + " (" + maxPedidos + " pedidos)");
        }
    }

    private void mostrarLista(String titulo, int[] ids) {
        System.out.print(titulo + " (" + ids.length + "): ");
        if (ids.length == 0) {
            System.out.println("sin registros");
            return;
        }
        for (int i = 0; i < ids.length; i++) {
            System.out.print(ids[i]);
            if (i < ids.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
