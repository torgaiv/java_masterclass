// Ejercicio04.java
import java.util.ArrayList;

/*
 * EJERCICIO 4 · Añadir sin repetir                       Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Añade un nombre a la lista SOLO si todavía no está. Devuelve true si lo ha añadido y false si ya estaba.
 *
 * EJEMPLOS
 *   lista ["Ana"] + "Luis" → true (la lista queda ["Ana", "Luis"])
 *   lista ["Ana"] + "Ana" → false (la lista no cambia)
 *
 * PISTA
 *   lista.contains(x) dice si x está en la lista; lista.add(x) lo añade al final.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static boolean anadirSiNoEsta(ArrayList<String> nombres, String nombre) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        System.out.println(anadirSiNoEsta(lista, "Ana"));
        System.out.println(anadirSiNoEsta(lista, "Ana"));
        System.out.println(lista);
    }

}
