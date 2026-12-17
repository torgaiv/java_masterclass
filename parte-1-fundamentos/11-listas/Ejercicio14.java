// Ejercicio14.java
import java.util.ArrayList;

/*
 * EJERCICIO 14 · Insertar en una lista ordenada          Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La lista recibida ya está ordenada de menor a mayor. Inserta el valor en la posición correcta para que siga ordenada (void, modificando la lista).
 *
 * EJEMPLOS
 *   [1, 3, 5] + 4 → [1, 3, 4, 5]
 *   [1, 3, 5] + 9 → [1, 3, 5, 9]
 *   [] + 7 → [7]
 *
 * PISTA
 *   lista.add(posicion, valor) inserta en esa posición desplazando el resto. Busca la primera posición cuyo elemento sea mayor que el valor.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 14      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio14 {

    static void insertarOrdenado(ArrayList<Integer> lista, int valor) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio14.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(1);
        lista.add(3);
        insertarOrdenado(lista, 2);
        System.out.println(lista);
    }

}
