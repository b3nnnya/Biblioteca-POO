package modelo;

/**
 * Clase que representa un recurso administrado por la biblioteca.
 */
public class Libro {
    // Atributos privados según el principio de encapsulamiento
    private String codigo;     // Identificador único del libro
    private String titulo;     // Título del libro
    private String autor;      // Autor del libro
    private boolean disponible; // Estado de disponibilidad

    /**
     * Constructor para registrar un nuevo libro
     * Inicialmente, el libro se registra como disponible
     */
    public Libro(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    // --- Métodos de comportamiento ---

    public boolean estaDisponible() {
        return disponible;
    }
    /**
     * Cambia el estado a no disponible cuando se realiza un préstamo
     */
    public void prestar() {
        this.disponible = false;
    }
    /**
     * Cambia el estado a disponible cuando se realiza una devolución
     */
    public void devolver() {
        this.disponible = true;
    }
    // --- Getters ---
    public String getCodigo() {
        return codigo;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    /**
     * Representación textual del libro para la vista.
     */
    @Override
    public String toString() {
        String estado = disponible ? "Disponible" : "Prestado";
        return "Libro [Código: " + codigo + ", Título: " + titulo +
                ", Autor: " + autor + ", Estado: " + estado + "]";
    }
}