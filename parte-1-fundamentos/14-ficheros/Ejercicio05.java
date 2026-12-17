// Ejercicio05.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 5 · ¿Existe esta línea?                      Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si alguna línea del fichero es EXACTAMENTE igual al texto buscado.
 *
 * EJEMPLOS
 *   Un fichero con  Ana / Luis  y buscado "Luis" → true
 *   buscado "Lu" → false
 *
 * PISTA
 *   Compara con .equals(...), no con ==.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static boolean hayLinea(String ruta, String buscado) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) throws Exception {
        System.out.println(hayLinea("nombres.txt", "Luis"));
    }

}
