// Ejercicio13.java
import java.util.ArrayList;

/*
 * EJERCICIO 13 · Unir dos listas                         Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve una NUEVA lista con todos los elementos de la primera seguidos de los de la segunda. Las originales no se modifican.
 *
 * EJEMPLOS
 *   unir([1, 2], [3, 4]) → [1, 2, 3, 4]
 *
 * PISTA
 *   Crea una lista nueva y usa addAll(...), o dos bucles con add.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 13      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio13 {

    static ArrayList<Integer> unir(ArrayList<Integer> a, ArrayList<Integer> b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio13.java
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        a.add(1);
        ArrayList<Integer> b = new ArrayList<Integer>();
        b.add(2);
        System.out.println(unir(a, b));
    }

}
