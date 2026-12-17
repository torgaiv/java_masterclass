// Ejercicio02.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 2 · Sumar los números del fichero            Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   El fichero tiene un número entero en cada línea. Devuelve la suma de todos.
 *
 * EJEMPLOS
 *   Un fichero con  4 / 6 / 10  → 20
 *
 * PISTA
 *   lector.nextInt() lee el siguiente número mientras lector.hasNextInt() sea true.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    static int sumarNumeros(String ruta) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio02.java
    public static void main(String[] args) throws Exception {
        System.out.println(sumarNumeros("numeros.txt"));
    }

}
