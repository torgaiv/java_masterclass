// Ejercicio03.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 3 · Contar las palabras                      Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántas palabras tiene el fichero (separadas por espacios o saltos de línea).
 *
 * EJEMPLOS
 *   Un fichero con  hola mundo / adiós  → 3
 *
 * PISTA
 *   lector.hasNext() y lector.next() leen palabra a palabra.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    static int contarPalabras(String ruta) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio03.java
    public static void main(String[] args) throws Exception {
        System.out.println(contarPalabras("texto.txt"));
    }

}
