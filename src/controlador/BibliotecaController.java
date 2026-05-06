package controlador;

import java.util.ArrayList;
import modelo.Biblioteca;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Usuario;

/**
 * Clase que coordina las operaciones entre la vista y el modelo.
 */
public class BibliotecaController {

    // Atributo: Modelo principal administrado por el controlador.
    private Biblioteca biblioteca;

    /**
     * Constructor que inicializa el modelo principal.
     */
    public BibliotecaController() {
        this.biblioteca = new Biblioteca();
    }

    /**
     * Coordinar registro de libros.
     */
    public void registrarLibro(String codigo, String titulo, String autor) {
        Libro libro = new Libro(codigo, titulo, autor);
        biblioteca.agregarLibro(libro);
    }

    /**
     * Coordinar registro de usuarios.
     */
    public void registrarUsuario(String id, String nombre, String correo) {
        Usuario usuario = new Usuario(id, nombre, correo);
        biblioteca.agregarUsuario(usuario);
    }

    /**
     * Coordinar operación de préstamo.
     */
    public void prestarLibro(String idUsuario, String codigoLibro) {
        biblioteca.registrarPrestamo(idUsuario, codigoLibro);
    }

    /**
     * Coordinar operación de devolución.
     */
    public void devolverLibro(String codigoLibro) {
        biblioteca.devolverLibro(codigoLibro);
    }

    /**
     * Entregar libros a la vista.
     */
    public ArrayList<Libro> obtenerLibros() {
        return biblioteca.listarLibros();
    }

    /**
     * Entregar libros disponibles a la vista.
     */
    public ArrayList<Libro> obtenerLibrosDisponibles() {
        return biblioteca.listarLibrosDisponibles();
    }

    /**
     * Entregar usuarios a la vista.
     */
    public ArrayList<Usuario> obtenerUsuarios() {
        return biblioteca.listarUsuarios();
    }

    /**
     * Entregar préstamos activos a la vista.
     */
    public ArrayList<Prestamo> obtenerPrestamosActivos() {
        return biblioteca.listarPrestamosActivos();
    }
}