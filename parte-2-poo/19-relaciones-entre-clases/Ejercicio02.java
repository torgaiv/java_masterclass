// Ejercicio02.java
import java.util.ArrayList;

/*
 * EJERCICIO 2 · Agregación: un equipo de jugadores       Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Jugador ya está escrita (nombre, goles, con getNombre() y getGoles()). Escribe la clase Equipo, que AGREGA jugadores: tiene una lista (ArrayList<Jugador>) privada que empieza vacía y los métodos:
 *       void fichar(Jugador j) → añade un jugador        int numeroDeJugadores()        int golesDelEquipo() → suma de los goles de todos
 *
 * EJEMPLOS
 *   Equipo con Ana (3 goles) y Luis (5): numeroDeJugadores() → 2, golesDelEquipo() → 8
 *
 * PISTA
 *   En la agregación los jugadores existen por sí solos: se crean fuera y se «fichan». El constructor de Equipo no recibe parámetros.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Jugador {
    private String nombre;
    private int goles;

    Jugador(String nombre, int goles) {
        this.nombre = nombre;
        this.goles = goles;
    }

    String getNombre() {
        return nombre;
    }

    int getGoles() {
        return goles;
    }
}

class Equipo {
    // TODO: lista privada de jugadores y los métodos fichar(), numeroDeJugadores() y golesDelEquipo()
}
