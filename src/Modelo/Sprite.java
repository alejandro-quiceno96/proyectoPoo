package Modelo;

import javax.swing.*;
import java.awt.*;

/**
 * Reúne la posición, las dimensiones y el área de colisión de los elementos del juego.
 */
public class Sprite {
    protected int x, y, ancho, alto;
    protected boolean visible = true;
    protected Image imagen;

    /**
     * Inicializa la posición de un elemento.
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public Sprite(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Carga y escala una imagen para este elemento.
     * @param nombreImagen nombre del recurso en la carpeta de imágenes
     */
    protected void cargarImagen(String nombreImagen) {
        java.net.URL url = getClass().getResource("/resources/images/" + nombreImagen);
        if (url == null) {
            System.err.println("No se encontró la imagen: " + nombreImagen);
            ancho = 30; alto = 30;
            return;
        }
        Image original = new ImageIcon(url).getImage();
        imagen = original.getScaledInstance(30, 30, Image.SCALE_SMOOTH);
        ancho = 30;
        alto = 30;
    }

    /**
     * Calcula el área rectangular del elemento.
     * @return rectángulo con la posición y las dimensiones actuales
     */
    public Rectangle getBounds() { return new Rectangle(x, y, ancho, alto); }

    /**
     * Consulta la posición horizontal.
     * @return coordenada horizontal
     */
    public int getX() { return x; }
    /**
     * Consulta la posición vertical.
     * @return coordenada vertical
     */
    public int getY() { return y; }
    /**
     * Consulta la imagen asociada al elemento.
     * @return imagen cargada o {@code null} si no hay una asignada
     */
    public Image getImagen() { return imagen; }
    /**
     * Consulta el estado de visibilidad.
     * @return verdadero si el elemento está marcado como visible
     */
    public boolean isVisible() { return visible; }
    /**
     * Actualiza el estado de visibilidad.
     * @param visible nuevo estado de visibilidad
     */
    public void setVisible(boolean visible) { this.visible = visible; }
}