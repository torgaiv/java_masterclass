// Ejercicio12.java
import java.util.ArrayList;

/*
 * EJERCICIO 12 · Todo en mayúsculas                      Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Convierte a mayúsculas todos los textos de la lista, modificando la propia lista (void).
 *
 * EJEMPLOS
 *   ["ana", "luis"] → la lista queda ["ANA", "LUIS"]
 *
 * PISTA
 *   lista.set(i, nuevoValor) sustituye el elemento de la posición i.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 12      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio12 {

    static void aMayusculas(ArrayList<String> textos) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio12.java
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<String>();
        lista.add("ana");
        lista.add("luis");
        aMayusculas(lista);
        System.out.println(lista);
    }

}
