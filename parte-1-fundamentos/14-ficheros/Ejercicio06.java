// Ejercicio06.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 6 · Fichero que no existe                    Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántas líneas tiene el fichero, pero si el fichero NO existe, devuelve -1 (en lugar de dejar que el programa falle).
 *   Esta vez el método no declara throws: tienes que capturar la excepción.
 *
 * EJEMPLOS
 *   Un fichero con 2 líneas → 2
 *   Una ruta que no existe → -1
 *
 * PISTA
 *   try (Scanner lector = ...) { ... } catch (FileNotFoundException e) { return -1; }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static int contarLineasSeguro(String ruta) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(contarLineasSeguro("no-existe.txt"));
    }

}
