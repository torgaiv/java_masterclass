// Ejercicio01.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * EJERCICIO 1 · Contar las líneas                        Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántas líneas tiene el fichero de texto cuya ruta recibes.
 *
 * EJEMPLOS
 *   Un fichero con las líneas  uno / dos / tres  → 3
 *   Un fichero vacío → 0
 *
 * PISTA
 *   try (Scanner lector = new Scanner(new File(ruta))) { while (lector.hasNextLine()) { lector.nextLine(); contador++; } }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio01 {

    static int contarLineas(String ruta) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio01.java
    public static void main(String[] args) throws Exception {
        System.out.println(contarLineas("datos.txt"));
    }

}
