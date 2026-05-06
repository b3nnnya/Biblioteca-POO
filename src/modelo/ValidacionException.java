package modelo;

/**
 * Excepción personalizada para errores de validación de datos.
 */
public class ValidacionException extends RuntimeException {
    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
