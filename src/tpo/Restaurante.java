package tpo;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import tpo.servicio.AsignacionResultado;
import tpo.servicio.GestorClientes;
import tpo.servicio.GestorPedidos;
import tpo.servicio.GestorPlatos;
import tpo.servicio.GestorRepartidores;

/**
 * Tiene el catalogo de platos, clientes, repartidores
 * y pedidos, ofreciendo operaciones para ingresarlos, pasarlos por cocina y
 * entregarlos. También muestra estadisticas usadas por los reportes.
 */
public class Restaurante {

    private static final int CAPACIDAD_INICIAL = 32;

    private final GestorClientes gestorClientes;
    private final GestorPlatos gestorPlatos;
    private final GestorRepartidores gestorRepartidores;
    private final MapaBarrios mapaBarrios;
    private final GestorPedidos gestorPedidos;

    private final Cocina cocina;
    private final Barrio barrioRestaurante;
    private Reportes reportes;

    public Restaurante() {
        this.cocina = new Cocina(new Cocinero[]{
                new Cocinero(0, "Carlos", "Sosa", true),
                new Cocinero(1, "Laura", "Diaz", true),
                new Cocinero(2, "Ernesto", "Ramos", true)
        });
        this.gestorClientes = new GestorClientes(CAPACIDAD_INICIAL);
        this.gestorPlatos = new GestorPlatos(CAPACIDAD_INICIAL);
        this.gestorRepartidores = new GestorRepartidores(CAPACIDAD_INICIAL);
        this.mapaBarrios = new MapaBarrios();
        this.barrioRestaurante = Barrio.PALERMO;
        this.gestorPedidos = new GestorPedidos(CAPACIDAD_INICIAL,
                gestorClientes,
                gestorPlatos,
                gestorRepartidores,
                cocina,
                mapaBarrios,
                barrioRestaurante);
        cargarDatosIniciales();
        reportes = new Reportes(this);
    }

    private void cargarDatosIniciales() {
        cargarMenuBase();
        cargarClientesBase();
        cargarRepartidoresBase();
        cargarPedidosBase();
    }

    private void cargarMenuBase() {
        registrarPlato("Milanesa con papas", "Clasica milanesa de ternera con papas fritas", 6500);
        registrarPlato("Hamburguesa gourmet", "Medallon casero con cheddar y panceta", 7200);
        registrarPlato("Ensalada Cesar", "Pollo grillado, croutons y aderezo Cesar", 5800);
        registrarPlato("Pasta al pesto", "Tallarines con salsa de albahaca fresca", 6100);
        registrarPlato("Empanadas de carne", "Docena de empanadas horneadas", 5400);
    }

    private void cargarClientesBase() {
        registrarCliente("Ana", "Lopez", "ana@example.com", "1150000001", Barrio.RECOLETA);
        registrarCliente("Carlos", "Paz", "carlos@example.com", "1150000002", Barrio.BELGRANO);
        registrarCliente("Elena", "Prado", "elena@example.com", "1150000003", Barrio.VILLA_CRESPO);
        registrarCliente("Fernando", "Rivas", "fernando@example.com", "1150000004", Barrio.NUNEZ);
        registrarCliente("Martina", "Torres", "martina@example.com", "1150000005", Barrio.PALERMO);
    }

    private void cargarRepartidoresBase() {
        registrarRepartidor("Juan", "Perez");
        registrarRepartidor("Maria", "Gomez");
        registrarRepartidor("Pedro", "Suarez");
        registrarRepartidor("Lucia", "Fernandez");
        registrarRepartidor("Nicolas", "Lopez");
        registrarRepartidor("Sofia", "Garcia");
        registrarRepartidor("Javier", "Martinez");
        registrarRepartidor("Carolina", "Rodriguez");
        registrarRepartidor("Matias", "Castro");
        registrarRepartidor("Julieta", "Rossi");
    }

    private void cargarPedidosBase() {
        registrarPedidoInicial(0, new int[]{0, 4}, TipoPedido.A_DOMICILIO, Prioridad.VIP);
        registrarPedidoInicial(1, new int[]{1}, TipoPedido.A_DOMICILIO, Prioridad.ESTANDAR);
        registrarPedidoInicial(2, new int[]{2}, TipoPedido.TAKE_AWAY, Prioridad.ESTANDAR);
        registrarPedidoInicial(3, new int[]{3, 4}, TipoPedido.A_DOMICILIO, Prioridad.VIP);
        registrarPedidoInicial(4, new int[]{0, 1}, TipoPedido.TAKE_AWAY, Prioridad.ESTANDAR);
    }

    private void registrarPedidoInicial(int idCliente, int[] platosIds, TipoPedido tipo, Prioridad prioridad) {
        Cliente cliente = gestorClientes.obtener(idCliente);
        if (cliente == null) {
            return;
        }
        QueueADT platosQueue = crearColaPlatos(platosIds);
        registrarPedido(cliente, platosQueue, tipo, prioridad);
    }

    private QueueADT crearColaPlatos(int[] platosIds) {
        StaticQueueADT queue = new StaticQueueADT();
        if (platosIds != null) {
            for (int i = 0; i < platosIds.length; i++) {
                queue.add(platosIds[i]);
            }
        }
        return queue;
    }

    public Reportes getReportes() {
        return reportes;
    }

    public int registrarPlato(String nombre, String descripcion, double precio) {
        return gestorPlatos.registrar(nombre, descripcion, precio);
    }

    public Cliente registrarCliente(String nombre, String apellido, String email, String telefono, Barrio barrio) {
        return gestorClientes.registrar(nombre, apellido, email, telefono, barrio);
    }

    public int registrarRepartidor(String nombre, String apellido) {
        return gestorRepartidores.registrar(nombre, apellido);
    }

    public int registrarPedido(Cliente cliente, QueueADT platos, TipoPedido tipo, Prioridad prioridad) {
        return gestorPedidos.registrarPedido(cliente, platos, tipo, prioridad);
    }

    public int avanzarPreparacion() {
        return gestorPedidos.avanzarPreparacion();
    }

    public boolean marcarPedidoListo(int idPedido) {
        return gestorPedidos.marcarPedidoListo(idPedido);
    }

    public int asignarPedidoADelivery() {
        AsignacionResultado resultado = gestorPedidos.asignarPedidoADelivery();
        if (!resultado.isAsignado()) {
            return -1;
        }
        Repartidor repartidor = resultado.getRepartidor();
        System.out.println(resultado.getDescripcionRuta());
        System.out.println("Pedido " + resultado.getIdPedido() + " asignado al repartidor "
                + repartidor.getNombre() + " " + repartidor.getApellido());
        return resultado.getIdPedido();
    }

    public boolean registrarEntregaFinalizada(int idPedido) {
        return gestorPedidos.registrarEntregaFinalizada(idPedido);
    }

    public int getPedidosPendientes() {
        return gestorPedidos.getPedidosPendientes();
    }

    public int getPedidosFinalizados() {
        return gestorPedidos.getPedidosFinalizados();
    }

    public int getCantidadPlatos() {
        return gestorPlatos.cantidad();
    }

    public Plato getPlato(int id) {
        return gestorPlatos.obtener(id);
    }

    public boolean existePlato(int idPlato) {
        return gestorPlatos.existe(idPlato);
    }

    public int getCantidadClientes() {
        return gestorClientes.cantidad();
    }

    public Cliente getCliente(int idCliente) {
        return gestorClientes.obtener(idCliente);
    }

    public int getCantidadRepartidores() {
        return gestorRepartidores.cantidad();
    }

    public Repartidor getRepartidor(int id) {
        return gestorRepartidores.obtener(id);
    }

    public int obtenerPedidosDeCliente(int idCliente) {
        return gestorClientes.obtenerPedidosRealizados(idCliente);
    }

    public int obtenerPedidosDePlato(int idPlato) {
        return gestorPlatos.obtenerPedidosRecibidos(idPlato);
    }

    public int[] obtenerPedidosPendientesOrdenadosPorPrioridad() {
        return gestorPedidos.obtenerPendientesOrdenados();
    }

    public int[] obtenerPlatosDelPedido(Pedido pedido) {
        return gestorPedidos.obtenerPlatosDelPedido(pedido);
    }

    public boolean existePedido(int idPedido) {
        return gestorPedidos.existe(idPedido);
    }

    public Pedido getPedido(int idPedido) {
        return gestorPedidos.obtener(idPedido);
    }

    public int[] obtenerPedidosPorEstado(EstadoPedido estado) {
        return gestorPedidos.obtenerPedidosPorEstado(estado);
    }
}
