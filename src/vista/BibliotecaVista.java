package vista;

import controlador.BibliotecaController;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Usuario;
import java.util.Scanner;

/**
 * Clase encargada de interactuar con el usuario, mostrar menús y delegar operaciones.
 */
public class BibliotecaVista {

    // Atributos definidos en el diagrama UML
    private BibliotecaController controller;
    private Scanner scanner;

    /**
     * Constructor que recibe el controlador para enviar solicitudes.
     */
    public BibliotecaVista(BibliotecaController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia el ciclo principal de la aplicación (menú interactivo).
     */
    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            System.out.print("Seleccione una opcion: ");
            try {
                int opcion = Integer.parseInt(scanner.nextLine());
                switch (opcion) {
                    case 1: registrarLibro(); break;
                    case 2: registrarUsuario(); break;
                    case 3: prestarLibro(); break;
                    case 4: devolverLibro(); break;
                    case 5: listarLibros(); break;
                    case 6: listarLibrosDisponibles(); break;
                    case 7: listarUsuarios(); break;
                    case 8: listarPrestamosActivos(); break;
                    case 9: salir = true; break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
            } catch (Exception e) {
                // Muestra mensajes de error originados en las reglas de negocio del modelo.
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Mostrar menú de opciones.
     */
    public void mostrarMenu() {
        System.out.println("\n===== Sistema Biblioteca =====");
        System.out.println("1. Registrar libro");
        System.out.println("2. Registrar usuario");
        System.out.println("3. Prestar libro");
        System.out.println("4. Devolver libro");
        System.out.println("5. Listar todos los libros");
        System.out.println("6. Listar libros disponibles");
        System.out.println("7. Listar usuarios");
        System.out.println("8. Listar prestamos activos");
        System.out.println("9. Salir");
    }

    /**
     * Solicitar datos de libros al usuario y pasarlos al controlador.
     */
    public void registrarLibro() {
        System.out.println("--- Registrar Libro ---");
        System.out.print("Codigo: ");
        String codigo = scanner.nextLine();
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        controller.registrarLibro(codigo, titulo, autor);
        System.out.println("Libro registrado correctamente."); // Mostrar confirmación
    }

    /**
     * Solicitar datos de usuarios al usuario.
     */
    public void registrarUsuario() {
        System.out.println("--- Registrar Usuario ---");
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Correo: ");
        String correo = scanner.nextLine();

        controller.registrarUsuario(id, nombre, correo);
        System.out.println("Usuario registrado correctamente.");
    }

    /**
     * Solicitar datos para préstamos.
     */
    public void prestarLibro() {
        System.out.println("--- Prestar Libro ---");
        System.out.print("ID Usuario: ");
        String idUsuario = scanner.nextLine();
        System.out.print("Codigo Libro: ");
        String codigoLibro = scanner.nextLine();

        controller.prestarLibro(idUsuario, codigoLibro);
        System.out.println("Préstamo registrado exitosamente.");
    }

    /**
     * Solicitar datos para devoluciones.
     */
    public void devolverLibro() {
        System.out.println("--- Devolver Libro ---");
        System.out.print("Codigo Libro: ");
        String codigoLibro = scanner.nextLine();

        controller.devolverLibro(codigoLibro);
        System.out.println("Libro devuelto exitosamente.");
    }

    /**
     * Mostrar listados de libros obtenidos del controlador.
     */
    public void listarLibros() {
        System.out.println("--- Lista de Todos los Libros ---");
        for (Libro libro : controller.obtenerLibros()) {
            System.out.println(libro.toString());
        }
    }

    /**
     * Mostrar solo los libros disponibles.
     */
    public void listarLibrosDisponibles() {
        System.out.println("--- Lista de Libros Disponibles ---");
        for (Libro libro : controller.obtenerLibrosDisponibles()) {
            System.out.println(libro.toString());
        }
    }

    /**
     * Mostrar listados de usuarios.
     */
    public void listarUsuarios() {
        System.out.println("--- Lista de Usuarios ---");
        for (Usuario usuario : controller.obtenerUsuarios()) {
            System.out.println(usuario.toString());
        }
    }

    /**
     * Mostrar listados de préstamos activos.
     */
    public void listarPrestamosActivos() {
        System.out.println("--- Préstamos Activos ---");
        for (Prestamo prestamo : controller.obtenerPrestamosActivos()) {
            System.out.println(prestamo.toString());
        }
    }
}