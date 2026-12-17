// Ejercicio11.java
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * EJERCICIO 11 · Guardar y cargar una lista              Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe DOS métodos:
 *       guardarLista(nombres, ruta) → escribe cada elemento de la lista en una línea del fichero.
 *       cargarLista(ruta) → lee el fichero y devuelve una lista con cada línea.
 *
 * EJEMPLOS
 *   guardarLista(["Ana", "Luis"], "n.txt") y después cargarLista("n.txt") → ["Ana", "Luis"]
 *
 * PISTA
 *   Cada método es como los anteriores: PrintWriter para guardar, Scanner con hasNextLine para cargar.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static void guardarLista(ArrayList<String> nombres, String ruta) throws IOException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static ArrayList<String> cargarLista(String ruta) throws FileNotFoundException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio11.java
    public static void main(String[] args) throws Exception {
        ArrayList<String> lista = new ArrayList<String>();
        lista.add("Ana");
        lista.add("Luis");
        guardarLista(lista, "nombres.txt");
        System.out.println(cargarLista("nombres.txt"));
    }

}
