// Ejercicio09.java
/*
 * EJERCICIO 9 · El nombre de un estudiante que puede ser null  Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Estudiante ya está escrita. Completa el método static nombreOVacio(estudiante), que devuelve el nombre del estudiante, o un texto vacío ("") si la referencia recibida es null.
 *   Acceder a un atributo de una referencia null provoca un NullPointerException: hay que comprobarlo antes.
 *
 * EJEMPLOS
 *   nombreOVacio(estudiante con nombre "Ana") → "Ana"
 *   nombreOVacio(null) → ""
 *
 * PISTA
 *   if (estudiante == null) { return ""; }
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static String nombreOVacio(Estudiante estudiante) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Estudiante {
    String nombre;
    double nota;
}
