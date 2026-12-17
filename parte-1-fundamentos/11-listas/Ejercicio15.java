// Ejercicio15.java
import java.util.ArrayList;
import java.util.HashMap;

/*
 * EJERCICIO 15 · 🚀 Contar palabras repetidas (HashMap)   Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Ejercicio de AMPLIACIÓN. Devuelve un diccionario (HashMap) que indique cuántas veces aparece cada palabra de la lista.
 *
 * EJEMPLOS
 *   frecuencias(["a", "b", "a"]) → {a=2, b=1}
 *
 * PISTA
 *   Para cada palabra: si ya está en el mapa (containsKey), suma 1 a su valor; si no, ponla con 1.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 15      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio15 {

    static HashMap<String, Integer> frecuencias(ArrayList<String> palabras) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio15.java
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        lista.add("a");
        lista.add("b");
        lista.add("a");
        System.out.println(frecuencias(lista));
    }

}
