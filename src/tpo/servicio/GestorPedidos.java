package tpo.servicio;

import structure.definition.MultipleDictionaryADT;
import structure.definition.PriorityQueueADT;
import structure.definition.QueueADT;
import structure.implementation.DynamicPriorityQueueADT;
import structure.implementation.StaticMultipleDictionaryADT;
import structure.implementation.StaticQueueADT;
import tpo.Barrio;
import tpo.Cliente;
import tpo.Cocina;
import tpo.EstadoPedido;
import tpo.MapaBarrios;
import tpo.Pedido;
import tpo.Prioridad;
import tpo.Repartidor;
import tpo.TipoPedido;

public class GestorPedidos {

    private final GestorClientes gestorClientes;
    private final GestorPlatos gestorPlatos;
    private final GestorRepartidores gestorRepartidores;
    private final Cocina cocina;
    private final MapaBarrios mapaBarrios;
    private final Barrio barrioRestaurante;

    private final PriorityQueueADT colaPrioridad;
    private final StaticQueueADT pedidosEnCocina;
    private final StaticQueueADT pedidosListos;
    private final MultipleDictionaryADT pedidosPorEstado;

    private Pedido[] pedidos;
    private int siguienteId;
    private int pedidosPendientes;
    private int pedidosFinalizados;
    private int secuenciaPrioridad;

    public GestorPedidos(int capacidadInicial,
                         GestorClientes gestorClientes,
                         GestorPlatos gestorPlatos,
                         GestorRepartidores gestorRepartidores,
                         Cocina cocina,
                         MapaBarrios mapaBarrios,
                         Barrio barrioRestaurante) {
        this.gestorClientes = gestorClientes;
        this.gestorPlatos = gestorPlatos;
        this.gestorRepartidores = gestorRepartidores;
        this.cocina = cocina;
        this.mapaBarrios = mapaBarrios;
        this.barrioRestaurante = barrioRestaurante;
        this.colaPrioridad = new DynamicPriorityQueueADT();
        this.pedidosEnCocina = new StaticQueueADT();
        this.pedidosListos = new StaticQueueADT();
        this.pedidosPorEstado = new StaticMultipleDictionaryADT();
        this.pedidos = new Pedido[capacidadInicial];
        this.siguienteId = 0;
        this.pedidosPendientes = 0;
        this.pedidosFinalizados = 0;
        this.secuenciaPrioridad = 0;
    }

    public int registrarPedido(Cliente cliente, QueueADT platos, TipoPedido tipo, Prioridad prioridad) {
        if (cliente == null || platos == null || prioridad == null || platos.isEmpty()) {
            return -1;
        }
        int id = generarId();
        asegurarCapacidad(id);
        Pedido pedido = new Pedido(id, cliente, clonarCola(platos), tipo, prioridad, EstadoPedido.PENDIENTE);
        pedidos[id] = pedido;
        pedidosPendientes++;
        registrarEstadoPedido(EstadoPedido.PENDIENTE, id);
        gestorClientes.incrementarPedidos(cliente.getIdCliente());
        actualizarConteoPlatos(pedido);
        agregarPedidoAPrioridad(pedido);
        return id;
    }

    public int avanzarPreparacion() {
        if (colaPrioridad.isEmpty()) {
            return -1;
        }
        int idPedido = colaPrioridad.getElement();
        colaPrioridad.remove();
        pedidosEnCocina.add(idPedido);
        Pedido pedido = obtener(idPedido);
        if (pedido != null) {
            cambiarEstadoPedido(pedido, EstadoPedido.EN_PREPARACION);
        }
        cocina.agregarPedido(idPedido);
        cocina.procesarPedidosPendientes();
        return idPedido;
    }

    public boolean marcarPedidoListo(int idPedido) {
        if (!existe(idPedido)) {
            return false;
        }
        if (!quitarDeCola(pedidosEnCocina, idPedido)) {
            return false;
        }
        Pedido pedido = obtener(idPedido);
        if (pedido == null) {
            return false;
        }
        EstadoPedido nuevoEstado = pedido.getTipo() == TipoPedido.A_DOMICILIO ? EstadoPedido.LISTO : EstadoPedido.RETIRAR;
        cambiarEstadoPedido(pedido, nuevoEstado);
        pedidosListos.add(idPedido);
        return true;
    }

    public AsignacionResultado asignarPedidoADelivery() {
        if (gestorRepartidores.cantidad() == 0) {
            return AsignacionResultado.fallo();
        }
        int pedidoId = extraerPedidoAEnviar();
        if (pedidoId == -1) {
            return AsignacionResultado.fallo();
        }
        Repartidor repartidor = gestorRepartidores.buscarDisponible();
        if (repartidor == null) {
            pedidosListos.add(pedidoId);
            return AsignacionResultado.fallo();
        }
        Pedido pedido = obtener(pedidoId);
        if (pedido == null) {
            pedidosListos.add(pedidoId);
            return AsignacionResultado.fallo();
        }
        repartidor.asignarPedido(pedido);
        gestorRepartidores.marcarAsignacion(repartidor, pedidoId);
        cambiarEstadoPedido(pedido, EstadoPedido.EN_CAMINO);
        String ruta = mapaBarrios.formatearRuta(barrioRestaurante, pedido.getCliente().getBarrio());
        return AsignacionResultado.exito(pedidoId, repartidor, ruta);
    }

    public boolean registrarEntregaFinalizada(int idPedido) {
        if (!existe(idPedido)) {
            return false;
        }
        Pedido pedido = obtener(idPedido);
        if (pedido == null) {
            return false;
        }
        if (pedido.getEstado() == EstadoPedido.EN_CAMINO) {
            int repartidorId = gestorRepartidores.buscarRepartidorPorPedido(idPedido);
            if (repartidorId == -1) {
                return false;
            }
            Repartidor repartidor = gestorRepartidores.obtener(repartidorId);
            if (repartidor.finalizarPedidoActual() == -1) {
                return false;
            }
            gestorRepartidores.limpiarAsignacion(repartidor);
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

    public Pedido obtener(int idPedido) {
        if (idPedido < 0 || idPedido >= pedidos.length) {
            return null;
        }
        return pedidos[idPedido];
    }

    public boolean existe(int idPedido) {
        return idPedido >= 0 && idPedido < pedidos.length && pedidos[idPedido] != null;
    }

    public int[] obtenerPendientesOrdenados() {
        int[] pendientes = obtenerPorEstado(EstadoPedido.PENDIENTE);
        ordenarPorPrioridad(pendientes);
        return pendientes;
    }

    public int[] obtenerPedidosPorEstado(EstadoPedido estado) {
        return obtenerPorEstado(estado);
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

    private void registrarEstadoPedido(EstadoPedido estado, int idPedido) {
        pedidosPorEstado.add(estado.ordinal(), idPedido);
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
            pedidosPorEstado.remove(estado.ordinal(), idPedido);
        } catch (RuntimeException excepcion) {
            // se ignora si no existe la clave/valor
        }
    }

    private void agregarPedidoAPrioridad(Pedido pedido) {
        int prioridadBase = pedido.getValorPrioridad() * 1000 + secuenciaPrioridad++;
        colaPrioridad.add(pedido.getIdPedido(), prioridadBase);
    }

    private void actualizarConteoPlatos(Pedido pedido) {
        int[] platos = obtenerPlatosDelPedido(pedido);
        for (int i = 0; i < platos.length; i++) {
            gestorPlatos.incrementarPedidos(platos[i]);
        }
    }

    private int extraerPedidoAEnviar() {
        StaticQueueADT auxiliar = new StaticQueueADT();
        int resultado = -1;
        while (!pedidosListos.isEmpty()) {
            int pedidoId = pedidosListos.getElement();
            pedidosListos.remove();
            Pedido pedido = obtener(pedidoId);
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
        Pedido pedidoA = obtener(idA);
        Pedido pedidoB = obtener(idB);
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

    private int[] obtenerPorEstado(EstadoPedido estado) {
        try {
            return pedidosPorEstado.get(estado.ordinal());
        } catch (RuntimeException excepcion) {
            return new int[0];
        }
    }

    private QueueADT clonarCola(QueueADT original) {
        StaticQueueADT respaldo = new StaticQueueADT();
        StaticQueueADT copia = new StaticQueueADT();
        while (!original.isEmpty()) {
            int valor = original.getElement();
            original.remove();
            respaldo.add(valor);
            copia.add(valor);
        }
        while (!respaldo.isEmpty()) {
            int valor = respaldo.getElement();
            respaldo.remove();
            original.add(valor);
        }
        return copia;
    }

    private void asegurarCapacidad(int id) {
        if (id < pedidos.length) {
            return;
        }
        int nuevaCapacidad = nuevaCapacidad(pedidos.length, id);
        pedidos = copiarPedidos(pedidos, nuevaCapacidad);
    }

    private int nuevaCapacidad(int capacidadActual, int id) {
        int nuevaCapacidad = capacidadActual == 0 ? 1 : capacidadActual;
        while (nuevaCapacidad <= id) {
            nuevaCapacidad *= 2;
        }
        return nuevaCapacidad;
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

    private int generarId() {
        return siguienteId++;
    }

    private boolean quitarDeCola(StaticQueueADT cola, int id) {
        StaticQueueADT auxiliar = new StaticQueueADT();
        boolean encontrado = false;
        while (!cola.isEmpty()) {
            int actual = cola.getElement();
            cola.remove();
            if (!encontrado && actual == id) {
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
}
