package modelo;

/**
 * Excepción personalizada para indicar que un registro no existe.
 */
public class EntidadNoEncontradaException extends RuntimeException {
    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
