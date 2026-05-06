package modelo;

import java.time.LocalDate;

/**
 * Clase que representa el acto de prestar un libro a un usuario.
 */
public class Prestamo {

    // --- Atributos privados ---
    private Usuario usuario;         // Usuario que solicita el libro.
    private Libro libro;             // Libro solicitado.
    private LocalDate fechaPrestamo; // Fecha de inicio del préstamo.
    private LocalDate fechaDevolucion; // Fecha de devolución efectiva.
    private boolean activo;          // Estado del préstamo.

    /**
     * Constructor para crear un nuevo préstamo.
     */
    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now(); // Asigna la fecha actual como fecha de inicio.
        this.fechaDevolucion = null;          // Aún no hay devolución.
        this.activo = true;                   // El préstamo inicia activo.

        // Al registrar un préstamo, el libro queda no disponible (cambio de estado).
        this.libro.prestar();
    }

    // --- Métodos de comportamiento ---

    /**
     * Registrar devolución del préstamo.
     */
    public void finalizar() {
        // Regla: No se puede finalizar dos veces el mismo préstamo.
        if (!this.activo) {
            throw new LibroNoDisponibleException("El préstamo ya está finalizado.");
        }

        this.activo = false;                          // Al devolver un libro, el préstamo se marca como finalizado.
        this.fechaDevolucion = LocalDate.now();       // Registra la fecha de devolución efectiva.
        this.libro.devolver();                        // Al finalizar un préstamo, el libro vuelve a estar disponible.
    }

    // --- Métodos de consulta (Getters) ---

    /**
     * Consultar si el préstamo sigue vigente.
     */
    public boolean estaActivo() {
        return activo;
    }

    /**
     * Obtener usuario asociado.
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Obtener libro asociado.
     */
    public Libro getLibro() {
        return libro;
    }

    /**
     * Obtener fecha de inicio.
     */
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    /**
     * Obtener fecha de devolución.
     */
    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    /**
     * Mostrar una representación textual del préstamo.
     */
    @Override
    public String toString() {
        String estado = activo ? "Activo" : "Finalizado (" + fechaDevolucion + ")";
        return "Préstamo [Usuario: " + usuario.getNombre() +
                ", Libro: " + libro.getTitulo() +
                ", Fecha Préstamo: " + fechaPrestamo +
                ", Estado: " + estado + "]";
    }
}