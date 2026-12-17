// Ejercicio11.java
import java.util.ArrayList;

/*
 * EJERCICIO 11 · Palabras largas                         Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve una NUEVA lista solo con las palabras que tienen al menos "minimo" letras.
 *
 * EJEMPLOS
 *   palabrasLargas(["sol", "luna", "estrella"], 4) → ["luna", "estrella"]
 *
 * PISTA
 *   for + if (palabra.length() >= minimo) + add.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static ArrayList<String> palabrasLargas(ArrayList<String> palabras, int minimo) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        lista.add("sol");
        lista.add("luna");
        System.out.println(palabrasLargas(lista, 4));
    }

}
