// Ejercicio10.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 10 · Media de las notas (CSV)                Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Cada línea del fichero tiene el formato  nombre,nota  (por ejemplo  Ana,7.5). Devuelve la media de todas las notas (un double). Si el fichero está vacío, devuelve 0.
 *
 * EJEMPLOS
 *   Un fichero con  Ana,7 / Luis,9 / Eva,8  → 8.0
 *
 * PISTA
 *   Para cada línea: split(",") separa el nombre y la nota; Double.parseDouble(partes[1]) convierte la nota.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static double mediaNotas(String ruta) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) throws Exception {
        System.out.println(mediaNotas("notas.csv"));
    }

}
