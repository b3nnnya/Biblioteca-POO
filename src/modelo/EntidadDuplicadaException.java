package modelo;

/**
 * Excepción personalizada para el manejo de duplicados.
 */
public class EntidadDuplicadaException extends RuntimeException {
    public EntidadDuplicadaException(String mensaje) {
        super(mensaje);
    }
}
