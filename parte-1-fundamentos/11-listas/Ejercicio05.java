// Ejercicio05.java
import java.util.ArrayList;

/*
 * EJERCICIO 5 · Contar pares                             Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántos números pares hay en la lista.
 *
 * EJEMPLOS
 *   contarPares([1, 2, 3, 4]) → 2
 *
 * PISTA
 *   Un for con lista.get(i) % 2 == 0.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static int contarPares(ArrayList<Integer> numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(1);
        lista.add(2);
        System.out.println(contarPares(lista));
    }

}
