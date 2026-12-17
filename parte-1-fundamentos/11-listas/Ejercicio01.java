// Ejercicio01.java
import java.util.ArrayList;

/*
 * EJERCICIO 1 · Suma de una lista                        Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve la suma de todos los números de una lista.
 *
 * EJEMPLOS
 *   sumaLista([1, 2, 3]) → 6
 *   sumaLista([]) → 0
 *
 * PISTA
 *   En una lista se usa  lista.size()  (no length) y  lista.get(i)  (no corchetes).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio01 {

    static int sumaLista(ArrayList<Integer> numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio01.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(1);
        lista.add(2);
        System.out.println(sumaLista(lista));
    }

}
