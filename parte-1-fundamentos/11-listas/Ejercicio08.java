// Ejercicio08.java
import java.util.ArrayList;

/*
 * EJERCICIO 8 · Lista invertida                          Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve una NUEVA lista con los mismos elementos en orden inverso. La lista original no se modifica.
 *
 * EJEMPLOS
 *   invertirLista(["a", "b", "c"]) → ["c", "b", "a"]
 *
 * PISTA
 *   Crea una lista nueva y recorre la original de atrás hacia delante añadiendo cada elemento.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static ArrayList<String> invertirLista(ArrayList<String> lista) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        lista.add("a");
        lista.add("b");
        System.out.println(invertirLista(lista));
    }

}
