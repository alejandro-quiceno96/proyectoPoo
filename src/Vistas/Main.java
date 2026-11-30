package Vistas;

import Vistas.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada de Páramo, el juego de escritorio.
 */
public class Main {

    /**
     * Abre la ventana principal en el hilo de eventos de Swing.
     * @param args argumentos de inicio de la aplicación
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal();
        });
    }
}