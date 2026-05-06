package modelo;

import java.util.ArrayList;

/**
 * Entidad encargada de administrar libros, usuarios y préstamos.
 */
public class Biblioteca {

    // --- Atributos ---
    // El sistema debe mantener colecciones de libros, usuarios y préstamos.
    private ArrayList<Libro> libros;       // Colección de libros registrados.
    private ArrayList<Usuario> usuarios;   // Colección de usuarios registrados.
    private ArrayList<Prestamo> prestamos; // Colección de préstamos registrados.

    /**
     * Constructor de la clase Biblioteca.
     */
    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
    }
    // --- Métodos de Gestión de Libros y Usuarios ---

    /**
     * Registrar un libro.
     */
    public void agregarLibro(Libro libro) {
        // Regla: No se deben registrar libros duplicados (mismo código).
        if (buscarLibroPorCodigo(libro.getCodigo()) == null) {
            libros.add(libro);
        } else {
            throw new EntidadDuplicadaException("Ya existe un libro registrado con ese código");
        }
    }
    /**
     * Registrar un usuario.
     */
    public void agregarUsuario(Usuario usuario) {
        // Regla: No se deben registrar usuarios duplicados (mismo identificador).
        if (buscarUsuarioPorId(usuario.getId()) == null) {
            usuarios.add(usuario);
        } else {
            throw new EntidadDuplicadaException("Ya existe un usuario registrado con ese identificador");
        }
    }
    /**
     * Obtener un libro específico.
     */
    public Libro buscarLibroPorCodigo(String codigo) {
        for (Libro libro : libros) {
            if (libro.getCodigo().equals(codigo)) {
                return libro;
            }
        }
        return null;
    }
    /**
     * Obtener un usuario específico.
     */
    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        return null;
    }
    // --- Métodos de Gestión de Préstamos y Devoluciones ---
    /**
     * Crear un préstamo.
     */
    public Prestamo registrarPrestamo(String idUsuario, String codigoLibro) {
        Usuario usuario = buscarUsuarioPorId(idUsuario);
        Libro libro = buscarLibroPorCodigo(codigoLibro);

        // Reglas de negocio para registrar un préstamo:
        // 1. No se debe registrar un préstamo si el usuario no existe.
        if (usuario == null) {
            throw new EntidadNoEncontradaException("El usuario no existe");
        }
        // 2. No se debe registrar un préstamo si el libro no existe.
        if (libro == null) {
            throw new EntidadNoEncontradaException("El libro no existe");
        }
        // 3. No se debe registrar un préstamo si el libro no está disponible.
        if (!libro.estaDisponible()) {
            throw new LibroNoDisponibleException("El libro no está disponible para préstamo");
        }

        // Se crea el préstamo, lo que internamente cambia el estado del libro (prestar).
        Prestamo nuevoPrestamo = new Prestamo(usuario, libro);
        prestamos.add(nuevoPrestamo);
        return nuevoPrestamo;
    }

    /**
     * Finalizar un préstamo.
     */
    public void devolverLibro(String codigoLibro) {
        // Regla: No se puede devolver un libro que no tenga un préstamo activo.
        for (Prestamo prestamo : prestamos) {
            if (prestamo.estaActivo() && prestamo.getLibro().getCodigo().equals(codigoLibro)) {
                prestamo.finalizar(); // Esto marca el préstamo como finalizado y el libro disponible.
                return;
            }
        }
        throw new EntidadNoEncontradaException("No hay un préstamo activo para este libro");
    }
    // --- Métodos de Listado (Consultas) ---
    /**
     * Obtener libros registrados.
     */
    public ArrayList<Libro> listarLibros() {
        return libros; // Retorna la colección de libros.
    }

    /**
     * Obtener solo libros disponibles.
     */
    public ArrayList<Libro> listarLibrosDisponibles() {
        ArrayList<Libro> disponibles = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.estaDisponible()) {
                disponibles.add(libro);
            }
        }
        return disponibles;
    }

    /**
     * Obtener usuarios registrados.
     */
    public ArrayList<Usuario> listarUsuarios() {
        return usuarios; // Retorna la colección de usuarios.
    }
    /**
     * Obtener préstamos vigentes.
     */
    public ArrayList<Prestamo> listarPrestamosActivos() {
        ArrayList<Prestamo> activos = new ArrayList<>();
        for (Prestamo prestamo : prestamos) {
            if (prestamo.estaActivo()) {
                activos.add(prestamo);
            }
        }
        return activos;
    }
}
