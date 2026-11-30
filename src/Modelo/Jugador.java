package Modelo;

import java.io.Serializable;

/**
 * Representa un resultado de partida que se puede guardar en el historial.
 */
public class Jugador implements Serializable {
    private String nombre;
    private int puntaje;

    /**
     * Crea un resultado de partida.
     * @param nombre nombre del jugador
     * @param puntaje puntaje obtenido
     */
    public Jugador(String nombre, int puntaje){
        this.nombre = nombre;
        this.puntaje = puntaje;
    }

    /**
     * Consulta el nombre asociado al resultado.
     * @return nombre del jugador
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Consulta el puntaje de la partida.
     * @return puntaje registrado
     */
    public int getPuntaje() {
        return puntaje;
    }
}
