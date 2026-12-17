// Ejercicio11.java
import java.util.ArrayList;

/*
 * EJERCICIO 11 · El mejor concursante                    Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Concursante ya está escrita. Completa el método static mejorConcursante(concursantes), que recibe un ArrayList<Concursante> (con al menos un concursante) y devuelve el Concursante con la nota más alta (el primero si hay empate).
 *   Devuelve el propio objeto, no una copia.
 *
 * EJEMPLOS
 *   mejorConcursante(Ana 8.0, Luis 9.0, Eva 7.0) → el objeto Luis
 *
 * PISTA
 *   Guarda en una variable de tipo Concursante el mejor visto hasta ahora y cámbialo cuando encuentres una nota mayor.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static Concursante mejorConcursante(ArrayList<Concursante> concursantes) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Concursante {
    String nombre;
    double nota;
}
