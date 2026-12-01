package Controlador;

import com.studiohartman.jamepad.Configuration;
import com.studiohartman.jamepad.ControllerIndex;
import com.studiohartman.jamepad.ControllerManager;
import com.studiohartman.jamepad.ControllerState;

/**
 * Lee el control de PS5 (DualSense) conectado por Bluetooth o por cable.
 * Usa la librería Jamepad, que está en la carpeta lib.
 * Si no hay control o la librería falla, el juego sigue funcionando con el teclado.
 */
public class ControlPS5 {

    private static ControlPS5 instancia;

    private ControllerManager manager;
    private boolean disponible = false;

    // Botones del control en este frame
    private ControllerState actual;

    private ControlPS5() {
        try {
            // gamecontrollerdb.txt dice qué botón es cuál en cada tipo de control
            manager = new ControllerManager(new Configuration(), "/resources/gamecontrollerdb.txt");
            manager.initSDLGamepad();
            disponible = true;
        } catch (Throwable e) {
            System.out.println("No se pudo iniciar el control: " + e.getMessage());
        }
    }

    /**
     * Devuelve la única instancia del control.
     * @return el control de PS5
     */
    public static ControlPS5 getInstancia() {
        if (instancia == null) {
            instancia = new ControlPS5();
        }
        return instancia;
    }

    /**
     * Lee otra vez los botones del control. Se llama una vez por frame.
     */
    public void actualizar() {
        if (!disponible) {
            return;
        }
        manager.update();
        actual = manager.getState(0);
    }

    /**
     * Indica si hay un control conectado.
     * @return true si está conectado
     */
    public boolean estaConectado() {
        return actual != null && actual.isConnected;
    }

    // ----- Botones mantenidos -----

    /**
     * Saltar o subir: X o flecha arriba.
     * @return true si se está presionando
     */
    public boolean arriba() {
        return estaConectado() && (actual.a || actual.dpadUp);
    }

    /**
     * Agacharse o bajar: flecha abajo.
     * @return true si se está presionando
     */
    public boolean abajo() {
        return estaConectado() && actual.dpadDown;
    }

    // ----- Botones recién presionados (solo cuentan una vez) -----

    /** @return true si se acaba de presionar X */
    public boolean equis() {
        return estaConectado() && actual.aJustPressed;
    }

    /** @return true si se acaba de presionar Círculo */
    public boolean circulo() {
        return estaConectado() && actual.bJustPressed;
    }

    /** @return true si se acaba de presionar Cuadrado */
    public boolean cuadrado() {
        return estaConectado() && actual.xJustPressed;
    }

    /** @return true si se acaba de presionar Triángulo */
    public boolean triangulo() {
        return estaConectado() && actual.yJustPressed;
    }

    /** @return true si se acaba de presionar Options */
    public boolean options() {
        return estaConectado() && actual.startJustPressed;
    }

    /**
     * Hace vibrar el control, por ejemplo cuando el oso recibe un golpe.
     * @param milisegundos cuánto dura la vibración
     */
    public void vibrar(int milisegundos) {
        if (!estaConectado()) {
            return;
        }
        try {
            ControllerIndex control = manager.getControllerIndex(0);
            control.doVibration(0.8f, 0.8f, milisegundos);
        } catch (Throwable e) {
            // Si no se puede vibrar no pasa nada
        }
    }
}
