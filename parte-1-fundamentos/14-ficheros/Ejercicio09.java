// Ejercicio09.java
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * EJERCICIO 9 · Copiar un fichero                        Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Copia el contenido del fichero de origen al de destino, línea por línea.
 *
 * EJEMPLOS
 *   copiar("a.txt", "b.txt") → b.txt acaba con las mismas líneas que a.txt
 *
 * PISTA
 *   Abre DOS recursos en el mismo try:  try (Scanner lector = ...; PrintWriter escritor = ...) { ... }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static void copiar(String origen, String destino) throws IOException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) throws Exception {
        copiar("a.txt", "b.txt");
    }

}
