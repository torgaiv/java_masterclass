// Ejercicio07.java
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/*
 * EJERCICIO 7 · Escribir la tabla de multiplicar         Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe en el fichero (que se creará, o se borrará si ya existe) la tabla de multiplicar del número n, una línea por cada valor del 1 al 10:
 *       n x 1 = ...   hasta   n x 10 = ...
 *
 * EJEMPLOS
 *   escribirTabla(ruta, 2) escribe 10 líneas; la primera es  2 x 1 = 2  y la última  2 x 10 = 20
 *
 * PISTA
 *   PrintWriter se usa igual que System.out: escritor.println(...)
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static void escribirTabla(String ruta, int n) throws IOException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) throws Exception {
        escribirTabla("tabla.txt", 2);
    }

}
