// Ejercicio04.java
import java.util.ArrayList;

/*
 * EJERCICIO 4 · Composición: una casa y sus habitaciones  Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Habitacion ya está escrita (nombre y metros cuadrados, con getMetros()). Escribe la clase Casa, que COMPONE sus habitaciones: las crea ella misma dentro de su constructor.
 *       Constructor Casa(int numeroDeHabitaciones, int metrosPorHabitacion) → crea ese número de habitaciones, todas del mismo tamaño
 *       int numeroDeHabitaciones()        int metrosTotales() → suma de los metros de todas las habitaciones
 *
 * EJEMPLOS
 *   new Casa(3, 12): numeroDeHabitaciones() → 3, metrosTotales() → 36
 *
 * PISTA
 *   En la composición las partes no existen fuera del todo: no se las pasan a la casa, las crea ella con new Habitacion(...) dentro de un bucle.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Habitacion {
    private String nombre;
    private int metros;

    Habitacion(String nombre, int metros) {
        this.nombre = nombre;
        this.metros = metros;
    }

    int getMetros() {
        return metros;
    }
}

class Casa {
    // TODO: lista privada de habitaciones creadas en el constructor, numeroDeHabitaciones() y metrosTotales()
}
