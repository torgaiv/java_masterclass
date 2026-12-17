// Ejercicio03.java
import java.util.ArrayList;

/*
 * EJERCICIO 3 · Media de una lista                       Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve la media de los números de una lista (con decimales). Si la lista está vacía, devuelve 0.
 *
 * EJEMPLOS
 *   mediaDeLista([2, 4, 9]) → 5.0
 *   mediaDeLista([]) → 0.0
 *
 * PISTA
 *   Cuidado con la división entera y con la lista vacía.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    static double mediaDeLista(ArrayList<Integer> numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio03.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(2);
        lista.add(4);
        System.out.println(mediaDeLista(lista));
    }

}
