package Modelo;

import java.io.Serializable;

/**
 * Representa una zona del páramo y su estado de descontaminación.
 */
public class ZonaContaminada implements Serializable {

    private String nombre;
    private String descripcion;
    private boolean limpia;

    /**
     * Crea una zona que empieza contaminada.
     * @param nombre nombre de la zona
     * @param descripcion descripción del problema ambiental
     */
    public ZonaContaminada(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.limpia = false;
    }

    /**
     * Consulta el nombre de la zona.
     * @return nombre de la zona
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Consulta el problema ambiental asociado.
     * @return descripción de la contaminación
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Consulta el estado de la zona.
     * @return verdadero si la zona fue limpiada
     */
    public boolean isLimpia() {
        return limpia;
    }

    /**
     * Actualiza el estado de descontaminación.
     * @param limpia nuevo estado de limpieza
     */
    public void setLimpia(boolean limpia) {
        this.limpia = limpia;
    }
}
