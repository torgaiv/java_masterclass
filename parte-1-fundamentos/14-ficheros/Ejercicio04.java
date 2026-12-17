// Ejercicio04.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 4 · La línea más larga                       Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve la línea más larga del fichero (la primera si hay empate). Si el fichero está vacío, devuelve "".
 *
 * EJEMPLOS
 *   Un fichero con  sol / luna llena / mar  → "luna llena"
 *
 * PISTA
 *   Guarda la mejor línea hasta ahora y compárala con length().
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static String lineaMasLarga(String ruta) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) throws Exception {
        System.out.println(lineaMasLarga("texto.txt"));
    }

}
