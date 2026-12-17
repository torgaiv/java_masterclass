// Ejercicio08.java
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/*
 * EJERCICIO 8 · Añadir una línea al final                Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Añade una línea de texto al final del fichero SIN borrar lo que ya tenía (si el fichero no existe, se crea).
 *
 * EJEMPLOS
 *   Un fichero con  uno  + anadirLinea(ruta, "dos") → el fichero contiene  uno / dos
 *
 * PISTA
 *   new FileWriter(ruta, true) — el segundo parámetro true significa «añadir».
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static void anadirLinea(String ruta, String linea) throws IOException {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) throws Exception {
        anadirLinea("registro.txt", "otra línea");
    }

}
