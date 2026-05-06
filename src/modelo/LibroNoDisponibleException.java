package modelo;

/**
 * Excepción personalizada para errores de reglas de negocio relacionados con la disponibilidad.
 */
public class LibroNoDisponibleException extends RuntimeException {
    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
