// Ejercicio15.java
import java.util.Arrays;

/*
 * EJERCICIO 15 · ¿Son anagramas?                         Dificultad: ★★★★★
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si los dos textos tienen exactamente las mismas letras (el mismo número de cada una) aunque en distinto orden. No distingas mayúsculas de minúsculas y supón que no hay espacios.
 *
 * EJEMPLOS
 *   sonAnagramas("roma", "amor") → true
 *   sonAnagramas("hola", "halo") → true
 *   sonAnagramas("casa", "caso") → false
 *
 * PISTA
 *   Una forma: convierte cada texto en un array de caracteres (toCharArray()), ordénalos con Arrays.sort y compara los dos arrays con Arrays.equals.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 15      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio15 {

    static boolean sonAnagramas(String a, String b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio15.java
    public static void main(String[] args) {
        System.out.println(sonAnagramas("roma", "amor"));
    }

}
