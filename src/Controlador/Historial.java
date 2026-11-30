package Controlador;

import Modelo.Jugador;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Guarda y consulta el historial de puntajes de las partidas.
 */
public class Historial {

    private static final String ARCHIVO = "puntajes.txt";

    /**
     * Añade un resultado al historial y lo guarda en disco.
     * @param j jugador con el puntaje de la partida
     */
    public static void guardarPuntaje(Jugador j){
        List<Jugador> lista = leerTodos();

        lista.add(j);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))){
            oos.writeObject(lista);

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Lee los resultados almacenados.
     * @return registros guardados o una lista vacía si no se pueden leer
     */
    public static List<Jugador> leerTodos(){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))){
            return (List<Jugador>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    // Deja el historial vacío (para empezar el juego de cero)
    /**
     * Reemplaza el historial guardado por una lista vacía.
     */
    public static void borrarTodo(){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))){
            oos.writeObject(new ArrayList<Jugador>());
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Ordena el historial de mayor a menor puntaje y conserva hasta tres registros.
     * @return los mejores puntajes disponibles
     */
    public static List<Jugador> getTop3(){
        return leerTodos().stream()
                .sorted((j1, j2) -> Integer.compare(j2.getPuntaje(), j1.getPuntaje()))
                .limit(3)
                .collect(Collectors.toList());
    }

}
