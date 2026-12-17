// Ejercicio09.java
import java.util.ArrayList;

/*
 * EJERCICIO 9 · Sin duplicados                           Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve una NUEVA lista con los elementos de la original, pero sin repeticiones. Se conserva la primera aparición de cada uno y el orden original.
 *
 * EJEMPLOS
 *   sinDuplicados([1, 2, 1, 3, 2]) → [1, 2, 3]
 *
 * PISTA
 *   Recorre la original y añade a la nueva solo los que todavía no estén (contains).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static ArrayList<Integer> sinDuplicados(ArrayList<Integer> numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(1);
        lista.add(2);
        lista.add(1);
        System.out.println(sinDuplicados(lista));
    }

}
