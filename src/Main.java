import java.util.Scanner;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import tpo.Barrio;
import tpo.Cliente;
import tpo.Controlador;
import tpo.Pedido;
import tpo.Plato;
import tpo.Prioridad;
import tpo.Reportes;
import tpo.Restaurante;
import tpo.TipoPedido;

/**
 * La consola: muestra el menu principal y
 * muestra las operaciones del restaurante usando las validaciones
 * del controlador.
 */
public class Main {

    private static final Restaurante RESTAURANTE = new Restaurante();
    private static final Controlador CONTROLADOR = new Controlador(new Scanner(System.in));
    private static final Reportes REPORTES = RESTAURANTE.getReportes();

    public static void main(String[] args) {
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = CONTROLADOR.leerOpcion("Seleccione una opcion: ", 0, 13);
            switch (opcion) {
                case 1 -> registrarPedido();
                case 2 -> avanzarPreparacion();
                case 3 -> marcarPedidoListo();
                case 4 -> asignarPedidoADelivery();
                case 5 -> registrarEntrega();
                case 6 -> REPORTES.imprimirReportePedidos();
                case 7 -> REPORTES.imprimirReporteRepartidores();
                case 8 -> REPORTES.imprimirReporteClientes();
                case 9 -> REPORTES.imprimirReportePlatos();
                case 10 -> mostrarPlatos();
                case 11 -> mostrarClientes();
                case 12 -> registrarNuevoRepartidor();
                case 13 -> mostrarPedidosPendientes();
                case 0 -> {
                    continuar = false;
                    System.out.println("Saliendo del sistema. Gracias!");
                }
                default -> CONTROLADOR.mostrarDatoInvalido();
            }
        }
        CONTROLADOR.cerrar();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== Sistema de Gestion del Restaurante ===");
        System.out.println("1. Registrar nuevo pedido");
        System.out.println("2. Pasar siguiente pedido a cocina");
        System.out.println("3. Marcar pedido listo");
        System.out.println("4. Asignar pedido a repartidor");
        System.out.println("5. Registrar entrega finalizada");
        System.out.println("6. Reporte de pedidos");
        System.out.println("7. Reporte de repartidores");
        System.out.println("8. Cliente con mas pedidos");
        System.out.println("9. Platos mas pedidos");
        System.out.println("10. Mostrar menu de platos");
        System.out.println("11. Mostrar clientes registrados");
        System.out.println("12. Registrar nuevo repartidor");
        System.out.println("13. Mostrar pedidos pendientes");
        System.out.println("0. Salir");
    }

    private static void registrarPedido() {
        Cliente cliente = seleccionarCliente();
        if (cliente == null) {
            return;
        }
        TipoPedido tipo = solicitarTipoPedido();
        Prioridad prioridad = solicitarPrioridad();
        QueueADT platosSeleccionados = seleccionarPlatos();
        if (platosSeleccionados.isEmpty()) {
            System.out.println("Debe seleccionar al menos un plato para registrar el pedido.");
            return;
        }
        int idPedido = RESTAURANTE.registrarPedido(cliente, platosSeleccionados, tipo, prioridad);
        if (idPedido == -1) {
            System.out.println("No se pudo registrar el pedido.");
        } else {
            System.out.println("Pedido registrado con ID: " + idPedido);
        }
    }

    private static void avanzarPreparacion() {
        int idPedido = RESTAURANTE.avanzarPreparacion();
        if (idPedido == -1) {
            System.out.println("No hay pedidos pendientes para ingresar a cocina.");
        } else {
            System.out.println("El pedido " + idPedido + " paso a preparacion.");
        }
    }

    private static void marcarPedidoListo() {
        int idPedido = CONTROLADOR.leerEntero("Ingrese el ID del pedido listo: ");
        if (RESTAURANTE.marcarPedidoListo(idPedido)) {
            System.out.println("Pedido " + idPedido + " marcado como listo.");
        } else {
            System.out.println("No se pudo marcar el pedido como listo.");
        }
    }

    private static void asignarPedidoADelivery() {
        int idPedido = RESTAURANTE.asignarPedidoADelivery();
        if (idPedido == -1) {
            System.out.println("No se pudo asignar un pedido a repartidor.");
        } else {
            System.out.println("Pedido " + idPedido + " asignado a un repartidor disponible.");
        }
    }

    private static void registrarEntrega() {
        int idPedido = CONTROLADOR.leerEntero("Ingrese el ID del pedido entregado o retirado: ");
        if (RESTAURANTE.registrarEntregaFinalizada(idPedido)) {
            System.out.println("Pedido " + idPedido + " registrado como finalizado.");
        } else {
            System.out.println("No se pudo registrar la entrega del pedido.");
        }
    }

    private static Cliente seleccionarCliente() {
        System.out.println("1. Registrar nuevo cliente");
        System.out.println("2. Seleccionar cliente existente");
        int opcion = CONTROLADOR.leerOpcion("Elija una opcion: ", 1, 2);
        if (opcion == 1) {
            return registrarNuevoCliente();
        }
        return seleccionarClienteExistente();
    }

    private static Cliente registrarNuevoCliente() {
        String nombre = CONTROLADOR.leerTextoObligatorio("Nombre: ");
        String apellido = CONTROLADOR.leerTextoObligatorio("Apellido: ");
        String email = CONTROLADOR.leerTextoObligatorio("Email: ");
        String telefono = CONTROLADOR.leerTextoObligatorio("Telefono: ");
        Barrio barrio = seleccionarBarrio();
        Cliente cliente = RESTAURANTE.registrarCliente(nombre, apellido, email, telefono, barrio);
        System.out.println("Cliente registrado con ID: " + cliente.getIdCliente());
        return cliente;
    }

    private static Cliente seleccionarClienteExistente() {
        if (RESTAURANTE.getCantidadClientes() == 0) {
            System.out.println("No hay clientes registrados.");
            return null;
        }
        mostrarClientes();
        int idCliente = CONTROLADOR.leerEntero("Ingrese el ID del cliente: ");
        Cliente cliente = RESTAURANTE.getCliente(idCliente);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
        }
        return cliente;
    }

    private static TipoPedido solicitarTipoPedido() {
        System.out.println("Tipo de pedido: 1) A domicilio  2) Para llevar");
        int opcion = CONTROLADOR.leerOpcion("Seleccione una opcion: ", 1, 2);
        return opcion == 1 ? TipoPedido.A_DOMICILIO : TipoPedido.TAKE_AWAY;
    }

    private static Prioridad solicitarPrioridad() {
        System.out.println("Asignar prioridad: 1) VIP  2) Estandar");
        int opcion = CONTROLADOR.leerOpcion("Seleccione una opcion: ", 1, 2);
        return opcion == 1 ? Prioridad.VIP : Prioridad.ESTANDAR;
    }

    private static QueueADT seleccionarPlatos() {
        StaticQueueADT seleccion = new StaticQueueADT();
        boolean continuar = true;
        while (continuar) {
            mostrarPlatos();
            int idPlato = CONTROLADOR.leerEntero("Ingrese el ID del plato a agregar (o -1 para finalizar): ");
            if (idPlato == -1) {
                continuar = false;
            } else if (!RESTAURANTE.existePlato(idPlato)) {
                CONTROLADOR.mostrarDatoInvalido();
                System.out.println("Plato no encontrado.");
            } else {
                seleccion.add(idPlato);
                System.out.println("Plato agregado al pedido.");
            }
        }
        return seleccion;
    }

    private static Barrio seleccionarBarrio() {
        Barrio[] barrios = Barrio.values();
        System.out.println("Seleccione el barrio del cliente:");
        for (int i = 0; i < barrios.length; i++) {
            System.out.println((i + 1) + ". " + barrios[i]);
        }
        int opcion = CONTROLADOR.leerOpcion("Barrio: ", 1, barrios.length);
        return barrios[opcion - 1];
    }

    private static void mostrarPlatos() {
        int total = RESTAURANTE.getCantidadPlatos();
        if (total == 0) {
            System.out.println("No hay platos cargados en el menu.");
            return;
        }
        System.out.println("--- Menu ---");
        for (int i = 0; i < total; i++) {
            tpo.Plato plato = RESTAURANTE.getPlato(i);
            if (plato != null) {
                System.out.println(plato.getIdPlato() + ". " + plato.getNombrePlato() + " - $" + plato.getPrecio());
            }
        }
    }

    private static void mostrarClientes() {
        int total = RESTAURANTE.getCantidadClientes();
        if (total == 0) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        System.out.println("--- Clientes ---");
        for (int i = 0; i < total; i++) {
            Cliente cliente = RESTAURANTE.getCliente(i);
            if (cliente != null) {
                System.out.println(cliente.getIdCliente() + ". " + cliente.getNombre() + " " + cliente.getApellido()
                        + " - Barrio: " + cliente.getBarrio());
            }
        }
    }

    private static void registrarNuevoRepartidor() {
        String nombre = CONTROLADOR.leerTextoObligatorio("Nombre: ");
        String apellido = CONTROLADOR.leerTextoObligatorio("Apellido: ");
        int id = RESTAURANTE.registrarRepartidor(nombre, apellido);
        System.out.println("Repartidor registrado con ID: " + id);
    }

    private static void mostrarPedidosPendientes() {
        int[] ids = RESTAURANTE.obtenerPedidosPendientesOrdenadosPorPrioridad();
        if (ids.length == 0) {
            System.out.println("No hay pedidos pendientes.");
            return;
        }
        System.out.println("--- Pedidos pendentes ---");
        for (int i = 0; i < ids.length; i++) {
            Pedido pedido = RESTAURANTE.getPedido(ids[i]);
            if (pedido == null) {
                continue;
            }
            Cliente cliente = pedido.getCliente();
            System.out.println("ID " + pedido.getIdPedido() + " - Cliente: "
                    + (cliente != null ? cliente.getNombre() + " " + cliente.getApellido() : "desconocido")
                    + " - Prioridad: " + (pedido.getPrioridad() != null ? pedido.getPrioridad().name() : "ESTANDAR")
                    + " - Barrio: " + (cliente != null ? cliente.getBarrio() : "NO DEFINIDO"));
            int[] platosIds = RESTAURANTE.obtenerPlatosDelPedido(pedido);
            if (platosIds.length == 0) {
                System.out.println("    Platos: sin platos asociados");
            } else {
                System.out.print("    Platos: ");
                for (int j = 0; j < platosIds.length; j++) {
                    Plato plato = RESTAURANTE.getPlato(platosIds[j]);
                    String nombrePlato = plato != null ? plato.getNombrePlato() : "Plato " + platosIds[j];
                    System.out.print(nombrePlato);
                    if (j < platosIds.length - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }
        }
    }
}