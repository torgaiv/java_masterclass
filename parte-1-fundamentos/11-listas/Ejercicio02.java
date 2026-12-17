// Ejercicio02.java
import java.util.ArrayList;

/*
 * EJERCICIO 2 · El mayor de la lista                     Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el número más grande de una lista (que tendrá al menos un elemento).
 *
 * EJEMPLOS
 *   mayorDeLista([3, 9, 2]) → 9
 *   mayorDeLista([-4, -1]) → -1
 *
 * PISTA
 *   Empieza con el primer elemento: int mayor = numeros.get(0);
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    static int mayorDeLista(ArrayList<Integer> numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio02.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(3);
        lista.add(9);
        System.out.println(mayorDeLista(lista));
    }

}
