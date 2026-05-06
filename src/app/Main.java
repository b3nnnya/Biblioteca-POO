package app;

import controlador.BibliotecaController;
import vista.BibliotecaVista;

/**
 * Clase principal que contiene el punto de entrada de la aplicación.
 */
public class Main {

    public static void main(String[] args) {
        // 1. Se instancia el controlador, que a su vez inicializa el modelo (Biblioteca).
        BibliotecaController controlador = new BibliotecaController();

        // 2. Se instancia la vista, pasándole el controlador para que puedan comunicarse.
        BibliotecaVista vista = new BibliotecaVista(controlador);

        // 3. Se inicia el ciclo principal de la aplicación (el menú iterativo de la vista).
        vista.iniciar();
    }
}