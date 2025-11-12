package tpo;

import java.util.Scanner;

/**
 * Se centralizan las validaciones
 * Provee métodos para solicitar enteros dentro de un rango, textos obligatorios y
 * para mostrar mensajes de error en todo el sistema.
 */
public class Controlador {

    private static final String MENSAJE_DATO_INVALIDO = "Dato invalido. Intentelo nuevamente.";
    private static final String MENSAJE_RANGO = "El numero debe estar dentro del rango indicado";

    private final Scanner scanner;

    public Controlador(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Lee un número entero cualquiera desde la entrada estándar.
     */
    public int leerEntero(String mensaje) {
        if (mensaje != null && !mensaje.isEmpty()) {
            System.out.print(mensaje);
        }
        while (!scanner.hasNextInt()) {
            mostrarDatoInvalido();
            scanner.nextLine();
            if (mensaje != null && !mensaje.isEmpty()) {
                System.out.print(mensaje);
            }
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    /**
     * Lee un entero verificando que este dentro del rango indicado.
     */
    public int leerOpcion(String mensaje, int minimo, int maximo) {
        int valor;
        do {
            valor = leerEntero(mensaje);
            if (valor < minimo || valor > maximo) {
                mostrarNumeroFueraDeRango(minimo, maximo);
            }
        } while (valor < minimo || valor > maximo);
        return valor;
    }

    /**
     * Solicita una cadena no vacia al usuario.
     */
    public String leerTextoObligatorio(String mensaje) {
        String valor;
        do {
            System.out.print(mensaje);
            valor = scanner.nextLine().trim();
            if (valor.isEmpty()) {
                mostrarDatoInvalido();
            }
        } while (valor.isEmpty());
        return valor;
    }

    /**
     * Muestra un mensaje generico de dato invalido.
     */
    public void mostrarDatoInvalido() {
        System.out.println(MENSAJE_DATO_INVALIDO);
    }

    /**
     * Informa que el valor ingresado esta afuera de los limites esperados.
     */
    public void mostrarNumeroFueraDeRango(int minimo, int maximo) {
        System.out.println(MENSAJE_RANGO + " (" + minimo + " - " + maximo + ")");
    }

    /**
     * Cierra el scanner
     */
    public void cerrar() {
        scanner.close();
    }
}
