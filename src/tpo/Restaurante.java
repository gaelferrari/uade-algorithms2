package tpo;

import structure.definition.MultipleDictionaryADT;
import structure.definition.PriorityQueueADT;
import structure.definition.QueueADT;
import structure.implementation.DynamicPriorityQueueADT;
import structure.implementation.StaticMultipleDictionaryADT;
import structure.implementation.StaticQueueADT;

/**
 * Tiene el catalogo de platos, clientes, repartidores
 * y pedidos, ofreciendo operaciones para ingresarlos, pasarlos por cocina y
 * entregarlos. También muestra estadisticas usadas por los reportes.
 */
public class Restaurante {

    private static final int CAPACIDAD_INICIAL = 32;

    private Plato[] platos;
    private Cliente[] clientes;
    private Repartidor[] repartidores;
    private Pedido[] pedidos;

    private int[] pedidosPorPlato;
    private int[] pedidosPorCliente;
    private int[] pedidoAsignadoARepartidor;

    private int siguientePlatoId;
    private int siguienteClienteId;
    private int siguienteRepartidorId;
    private int siguientePedidoId;

    private int pedidosPendientes;
    private int pedidosFinalizados;
    private int secuenciaPrioridad;

    private final PriorityQueueADT colaPrioridad;
    private final StaticQueueADT pedidosEnCocina;
    private final StaticQueueADT pedidosListos;
    private final MultipleDictionaryADT pedidosPorEstado;
    private final Cocina cocina;
    private final MapaBarrios mapaBarrios;
    private final Barrio barrioRestaurante;
    private Reportes reportes;

    public Restaurante() {
        inicializarEstructuras();
        colaPrioridad = new DynamicPriorityQueueADT();
        pedidosEnCocina = new StaticQueueADT();
        pedidosListos = new StaticQueueADT();
        pedidosPorEstado = new StaticMultipleDictionaryADT();
        cocina = new Cocina(new Cocinero[]{
                new Cocinero(0, "Carlos", "Sosa", true),
                new Cocinero(1, "Laura", "Diaz", true),
                new Cocinero(2, "Ernesto", "Ramos", true)
        });
        mapaBarrios = new MapaBarrios();
        barrioRestaurante = Barrio.PALERMO;
        cargarDatosIniciales();
        reportes = new Reportes(this);
    }

    private void inicializarEstructuras() {
        platos = new Plato[CAPACIDAD_INICIAL];
        clientes = new Cliente[CAPACIDAD_INICIAL];
        repartidores = new Repartidor[CAPACIDAD_INICIAL];
        pedidos = new Pedido[CAPACIDAD_INICIAL];
        pedidosPorPlato = new int[CAPACIDAD_INICIAL];
        pedidosPorCliente = new int[CAPACIDAD_INICIAL];
        pedidoAsignadoARepartidor = new int[CAPACIDAD_INICIAL];
        for (int i = 0; i < pedidoAsignadoARepartidor.length; i++) {
            pedidoAsignadoARepartidor[i] = -1;
        }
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
        Cliente cliente = getCliente(idCliente);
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

    /**
     * Registra un nuevo plato en el menu.
     */
    public int registrarPlato(String nombre, String descripcion, double precio) {
        int id = generarIdPlato();
        asegurarCapacidadPlatos(id);
        platos[id] = new Plato(id, nombre, descripcion, precio);
        return id;
    }

    /**
     * Crea un cliente y lo guarda en el sistema.
     */
    public Cliente registrarCliente(String nombre, String apellido, String email, String telefono, Barrio barrio) {
        int id = generarIdCliente();
        asegurarCapacidadClientes(id);
        Cliente cliente = new Cliente(id, nombre, apellido, email, telefono, barrio);
        clientes[id] = cliente;
        return cliente;
    }

    /**
     * Añade un repartidor disponible al pool de repartidores.
     */
    public int registrarRepartidor(String nombre, String apellido) {
        int id = generarIdRepartidor();
        asegurarCapacidadRepartidores(id);
        Repartidor repartidor = new Repartidor(id, nombre, apellido);
        repartidores[id] = repartidor;
        pedidoAsignadoARepartidor[id] = -1;
        return id;
    }

    /**
     * Guarda un pedido y lo incorpora a la cola prioritaria para su preparacion.
     */
    public int registrarPedido(Cliente cliente, QueueADT platos, TipoPedido tipo, Prioridad prioridad) {
        if (cliente == null || platos == null || prioridad == null || platos.isEmpty()) {
            return -1;
        }
        int id = generarIdPedido();
        asegurarCapacidadPedidos(id);
        Pedido pedido = new Pedido(id, cliente, platos, tipo, prioridad, EstadoPedido.PENDIENTE);
        pedidos[id] = pedido;
        pedidosPendientes++;
        registrarEstadoPedido(EstadoPedido.PENDIENTE, id);
        actualizarConteoPlatos(platos);
        actualizarConteoCliente(cliente.getIdCliente());
        agregarPedidoAPrioridad(pedido);
        return id;
    }

    private void agregarPedidoAPrioridad(Pedido pedido) {
        int prioridadBase = pedido.getValorPrioridad() * 1000 + secuenciaPrioridad++;
        colaPrioridad.add(pedido.getIdPedido(), prioridadBase);
    }

    /**
     * Pasa el proximo pedido priorizado a cocina y simula que se esta preparando.
     */
    public int avanzarPreparacion() {
        if (colaPrioridad.isEmpty()) {
            return -1;
        }
        int idPedido = colaPrioridad.getElement();
        colaPrioridad.remove();
        pedidosEnCocina.add(idPedido);
        Pedido pedido = getPedido(idPedido);
        if (pedido != null) {
            cambiarEstadoPedido(pedido, EstadoPedido.EN_PREPARACION);
        }
        cocina.agregarPedido(idPedido);
        cocina.procesarPedidosPendientes();
        return idPedido;
    }

    /**
     * Marca un pedido como listo para ser retirado.
     */
    public boolean marcarPedidoListo(int idPedido) {
        if (!existePedido(idPedido)) {
            return false;
        }
        if (!quitarDeCola(pedidosEnCocina, idPedido)) {
            return false;
        }
        Pedido pedido = getPedido(idPedido);
        if (pedido == null) {
            return false;
        }
        EstadoPedido nuevoEstado = pedido.getTipo() == TipoPedido.A_DOMICILIO ? EstadoPedido.LISTO : EstadoPedido.RETIRAR;
        cambiarEstadoPedido(pedido, nuevoEstado);
        pedidosListos.add(idPedido);
        return true;
    }

    /**
     * Asigna un pedido listo a un repartidor libre y actualiza su disponibilidad.
     */
    public int asignarPedidoADelivery() {
        if (repartidoresDisponibles() == 0) {
            return -1;
        }
        int pedidoId = extraerPedidoListoParaEnvio();
        if (pedidoId == -1) {
            return -1;
        }
        Repartidor repartidor = buscarRepartidorDisponible();
        if (repartidor == null) {
            pedidosListos.add(pedidoId);
            return -1;
        }
        Pedido pedido = getPedido(pedidoId);
        if (pedido == null) {
            pedidosListos.add(pedidoId);
            return -1;
        }
        repartidor.asignarPedido(pedido);
        cambiarEstadoPedido(pedido, EstadoPedido.EN_CAMINO);
        pedidoAsignadoARepartidor[repartidor.getId()] = pedidoId;
        mostrarRutaEntrega(pedido.getCliente());
        System.out.println("Pedido " + pedidoId + " asignado al repartidor " + repartidor.getNombre() + " " + repartidor.getApellido());
        return pedidoId;
    }

    /**
     * Registra la finalizacion de un pedido, ya sea entregado o retirado.
     */
    public boolean registrarEntregaFinalizada(int idPedido) {
        if (!existePedido(idPedido)) {
            return false;
        }
        Pedido pedido = getPedido(idPedido);
        if (pedido == null) {
            return false;
        }
        if (pedido.getEstado() == EstadoPedido.EN_CAMINO) {
            int repartidorId = buscarRepartidorPorPedido(idPedido);
            if (repartidorId == -1) {
                return false;
            }
            Repartidor repartidor = repartidores[repartidorId];
            if (repartidor.finalizarPedidoActual() == -1) {
                return false;
            }
            pedidoAsignadoARepartidor[repartidorId] = -1;
        } else if (pedido.getEstado() != EstadoPedido.RETIRAR) {
            return false;
        }
        cambiarEstadoPedido(pedido, EstadoPedido.ENTREGADO);
        pedidosPendientes--;
        pedidosFinalizados++;
        quitarDeCola(pedidosListos, idPedido);
        return true;
    }

    public int getPedidosPendientes() {
        return pedidosPendientes;
    }

    public int getPedidosFinalizados() {
        return pedidosFinalizados;
    }

    public int getCantidadPlatos() {
        return siguientePlatoId;
    }

    public Plato getPlato(int id) {
        if (id < 0 || id >= platos.length) {
            return null;
        }
        return platos[id];
    }

    public boolean existePlato(int id) {
        return id >= 0 && id < platos.length && platos[id] != null;
    }

    public int getCantidadClientes() {
        return siguienteClienteId;
    }

    public Cliente getCliente(int idCliente) {
        if (idCliente < 0 || idCliente >= clientes.length) {
            return null;
        }
        return clientes[idCliente];
    }

    public int getCantidadRepartidores() {
        return siguienteRepartidorId;
    }

    public Repartidor getRepartidor(int id) {
        if (id < 0 || id >= repartidores.length) {
            return null;
        }
        return repartidores[id];
    }

    public int obtenerPedidosDeCliente(int idCliente) {
        if (idCliente < 0 || idCliente >= pedidosPorCliente.length) {
            return 0;
        }
        return pedidosPorCliente[idCliente];
    }

    public int obtenerPedidosDePlato(int idPlato) {
        if (idPlato < 0 || idPlato >= pedidosPorPlato.length) {
            return 0;
        }
        return pedidosPorPlato[idPlato];
    }

    public int[] obtenerPedidosPendientesIds() {
        return obtenerPedidosPorEstado(EstadoPedido.PENDIENTE);
    }

    public int[] obtenerPedidosPendientesOrdenadosPorPrioridad() {
        int[] pendientes = obtenerPedidosPorEstado(EstadoPedido.PENDIENTE);
        ordenarPorPrioridad(pendientes);
        return pendientes;
    }

    public int[] obtenerPlatosDelPedido(Pedido pedido) {
        if (pedido == null) {
            return new int[0];
        }
        QueueADT platosQueue = pedido.getPlatos();
        StaticQueueADT respaldo = new StaticQueueADT();
        int[] resultado = new int[0];
        int cantidad = 0;
        while (!platosQueue.isEmpty()) {
            int id = platosQueue.getElement();
            platosQueue.remove();
            respaldo.add(id);
            int[] nuevo = copiarEnteros(resultado, resultado.length + 1);
            nuevo[cantidad] = id;
            resultado = nuevo;
            cantidad++;
        }
        while (!respaldo.isEmpty()) {
            int id = respaldo.getElement();
            respaldo.remove();
            platosQueue.add(id);
        }
        return resultado;
    }

    public int[] obtenerPedidosPorEstado(EstadoPedido estado) {
        try {
            return pedidosPorEstado.get(obtenerClaveEstado(estado));
        } catch (RuntimeException excepcion) {
            return new int[0];
        }
    }

    public boolean existePedido(int idPedido) {
        return idPedido >= 0 && idPedido < pedidos.length && pedidos[idPedido] != null;
    }

    public Pedido getPedido(int idPedido) {
        if (idPedido < 0 || idPedido >= pedidos.length) {
            return null;
        }
        return pedidos[idPedido];
    }

    private void actualizarConteoPlatos(QueueADT platosQueue) {
        StaticQueueADT respaldo = new StaticQueueADT();
        while (!platosQueue.isEmpty()) {
            int platoId = platosQueue.getElement();
            platosQueue.remove();
            asegurarCapacidadPlatos(platoId);
            pedidosPorPlato[platoId]++;
            respaldo.add(platoId);
        }
        while (!respaldo.isEmpty()) {
            int platoId = respaldo.getElement();
            respaldo.remove();
            platosQueue.add(platoId);
        }
    }

    private void actualizarConteoCliente(int idCliente) {
        asegurarCapacidadClientes(idCliente);
        pedidosPorCliente[idCliente]++;
    }

    private boolean quitarDeCola(QueueADT cola, int elemento) {
        boolean encontrado = false;
        StaticQueueADT auxiliar = new StaticQueueADT();
        while (!cola.isEmpty()) {
            int actual = cola.getElement();
            cola.remove();
            if (!encontrado && actual == elemento) {
                encontrado = true;
            } else {
                auxiliar.add(actual);
            }
        }
        while (!auxiliar.isEmpty()) {
            int valor = auxiliar.getElement();
            auxiliar.remove();
            cola.add(valor);
        }
        return encontrado;
    }

    private int extraerPedidoListoParaEnvio() {
        StaticQueueADT auxiliar = new StaticQueueADT();
        int resultado = -1;
        while (!pedidosListos.isEmpty()) {
            int pedidoId = pedidosListos.getElement();
            pedidosListos.remove();
            Pedido pedido = getPedido(pedidoId);
            if (resultado == -1 && pedido != null && pedido.getTipo() == TipoPedido.A_DOMICILIO) {
                resultado = pedidoId;
                break;
            } else {
                auxiliar.add(pedidoId);
            }
        }
        while (!auxiliar.isEmpty()) {
            int valor = auxiliar.getElement();
            auxiliar.remove();
            pedidosListos.add(valor);
        }
        return resultado;
    }

    private Repartidor buscarRepartidorDisponible() {
        for (int i = 0; i < siguienteRepartidorId; i++) {
            Repartidor repartidor = repartidores[i];
            if (repartidor != null && repartidor.estaLibre()) {
                return repartidor;
            }
        }
        return null;
    }

    private int buscarRepartidorPorPedido(int idPedido) {
        for (int i = 0; i < pedidoAsignadoARepartidor.length; i++) {
            if (pedidoAsignadoARepartidor[i] == idPedido) {
                return i;
            }
        }
        return -1;
    }

    private int repartidoresDisponibles() {
        int contador = 0;
        for (int i = 0; i < siguienteRepartidorId; i++) {
            Repartidor repartidor = repartidores[i];
            if (repartidor != null && repartidor.estaLibre()) {
                contador++;
            }
        }
        return contador;
    }

    private int generarIdPlato() {
        return siguientePlatoId++;
    }

    private int generarIdCliente() {
        return siguienteClienteId++;
    }

    private int generarIdRepartidor() {
        return siguienteRepartidorId++;
    }

    private int generarIdPedido() {
        return siguientePedidoId++;
    }

    private void asegurarCapacidadPlatos(int id) {
        if (id < platos.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(platos.length, id);
        platos = copiarPlatos(platos, nuevaCapacidad);
        pedidosPorPlato = copiarEnteros(pedidosPorPlato, nuevaCapacidad);
    }

    private void asegurarCapacidadClientes(int id) {
        if (id < clientes.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(clientes.length, id);
        clientes = copiarClientes(clientes, nuevaCapacidad);
        pedidosPorCliente = copiarEnteros(pedidosPorCliente, nuevaCapacidad);
    }

    private void asegurarCapacidadRepartidores(int id) {
        if (id < repartidores.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(repartidores.length, id);
        int longitudAnterior = repartidores.length;
        repartidores = copiarRepartidores(repartidores, nuevaCapacidad);
        pedidoAsignadoARepartidor = copiarEnteros(pedidoAsignadoARepartidor, nuevaCapacidad);
        for (int i = longitudAnterior; i < pedidoAsignadoARepartidor.length; i++) {
            pedidoAsignadoARepartidor[i] = -1;
        }
    }

    private void asegurarCapacidadPedidos(int id) {
        if (id < pedidos.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(pedidos.length, id);
        pedidos = copiarPedidos(pedidos, nuevaCapacidad);
    }

    private int nuevaCapacidad(int capacidadActual, int id) {
        int nuevaCapacidad = capacidadActual == 0 ? CAPACIDAD_INICIAL : capacidadActual;
        while (nuevaCapacidad <= id) {
            nuevaCapacidad *= 2;
        }
        return nuevaCapacidad;
    }

    private Plato[] copiarPlatos(Plato[] origen, int nuevoTam) {
        Plato[] destino = new Plato[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }

    private Cliente[] copiarClientes(Cliente[] origen, int nuevoTam) {
        Cliente[] destino = new Cliente[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }

    private Repartidor[] copiarRepartidores(Repartidor[] origen, int nuevoTam) {
        Repartidor[] destino = new Repartidor[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }

    private Pedido[] copiarPedidos(Pedido[] origen, int nuevoTam) {
        Pedido[] destino = new Pedido[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }

    private int[] copiarEnteros(int[] origen, int nuevoTam) {
        int[] destino = new int[nuevoTam];
        int limite = origen.length < nuevoTam ? origen.length : nuevoTam;
        for (int i = 0; i < limite; i++) {
            destino[i] = origen[i];
        }
        return destino;
    }

    private void registrarEstadoPedido(EstadoPedido estado, int idPedido) {
        pedidosPorEstado.add(obtenerClaveEstado(estado), idPedido);
    }

    private void ordenarPorPrioridad(int[] ids) {
        for (int i = 1; i < ids.length; i++) {
            int actualId = ids[i];
            int j = i - 1;
            while (j >= 0 && compararPrioridad(actualId, ids[j]) < 0) {
                ids[j + 1] = ids[j];
                j--;
            }
            ids[j + 1] = actualId;
        }
    }

    private int compararPrioridad(int idA, int idB) {
        Pedido pedidoA = getPedido(idA);
        Pedido pedidoB = getPedido(idB);
        if (pedidoA == null && pedidoB == null) {
            return 0;
        }
        if (pedidoA == null) {
            return 1;
        }
        if (pedidoB == null) {
            return -1;
        }
        int valorA = pedidoA.getValorPrioridad();
        int valorB = pedidoB.getValorPrioridad();
        if (valorA != valorB) {
            return valorA < valorB ? -1 : 1;
        }
        return idA < idB ? -1 : (idA > idB ? 1 : 0);
    }

    private void cambiarEstadoPedido(Pedido pedido, EstadoPedido nuevoEstado) {
        removerEstadoPedido(pedido.getEstado(), pedido.getIdPedido());
        pedido.setEstado(nuevoEstado);
        registrarEstadoPedido(nuevoEstado, pedido.getIdPedido());
    }

    private void removerEstadoPedido(EstadoPedido estado, int idPedido) {
        if (estado == null) {
            return;
        }
        try {
            pedidosPorEstado.remove(obtenerClaveEstado(estado), idPedido);
        } catch (RuntimeException excepcion) {
            // se ignora si la clave no existe
        }
    }

    private int obtenerClaveEstado(EstadoPedido estado) {
        return estado.ordinal();
    }

    private void mostrarRutaEntrega(Cliente cliente) {
        if (cliente == null) {
            return;
        }
        String descripcion = mapaBarrios.formatearRuta(barrioRestaurante, cliente.getBarrio());
        System.out.println(descripcion);
    }
}
