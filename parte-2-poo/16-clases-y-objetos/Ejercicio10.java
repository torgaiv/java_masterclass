// Ejercicio10.java
import java.util.ArrayList;

/*
 * EJERCICIO 10 · La nota media de una lista de gimnastas  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Gimnasta ya está escrita. Completa el método static notaMedia(gimnastas), que recibe un ArrayList<Gimnasta> y devuelve la media de las notas. Si la lista está vacía, devuelve 0.
 *
 * EJEMPLOS
 *   notaMedia(Ana 8.0, Luis 6.0) → 7.0
 *
 * PISTA
 *   Recorre la lista con un for: gimnastas.get(i).nota.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static double notaMedia(ArrayList<Gimnasta> gimnastas) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Gimnasta {
    String nombre;
    double nota;
}
