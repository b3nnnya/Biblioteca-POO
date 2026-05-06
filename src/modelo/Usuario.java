package modelo;

/**
 * Clase que representa a una persona que puede solicitar préstamos en la biblioteca.
 */
public class Usuario {

    // --- Atributos privados ---
    private String id;      // Identificador único del usuario.
    private String nombre;  // Nombre del usuario.
    private String correo;  // Medio de contacto / correo electrónico.

    /**
     * Constructor para registrar un nuevo usuario en el sistema.
     */
    public Usuario(String id, String nombre, String correo) {
        if (correo == null || !correo.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new ValidacionException("El formato del correo no es válido (debe contener '@').");
        }
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // --- Métodos de consulta (Getters) ---

    /**
     * Consultar identificador.
     */
    public String getId() {
        return id;
    }

    /**
     * Consultar nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Consultar correo
     */
    public String getCorreo() {
        return correo;
    }

    // --- Método de representación textual ---

    /**
     * Mostrar una representación textual del usuario.
     * Se sobrescribe (Override) para que la vista pueda mostrar el listado de usuarios fácilmente.
     */
    @Override
    public String toString() {
        return "Usuario [ID: " + id + ", Nombre: " + nombre + ", Correo: " + correo + "]";
    }
}