// Ejercicio04.java
/*
 * EJERCICIO 4 · ¿Es palíndromo?                          Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si el texto se lee igual del derecho que del revés. No distingas entre mayúsculas y minúsculas y supón que el texto no tiene espacios.
 *
 * EJEMPLOS
 *   esPalindromo("reconocer") → true
 *   esPalindromo("Ana") → true
 *   esPalindromo("hola") → false
 *
 * PISTA
 *   Pasa a minúsculas y compara la posición i con la posición length - 1 - i, o compara con el texto invertido usando .equals(...) (¡nunca con ==!).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static boolean esPalindromo(String texto) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(esPalindromo("reconocer"));
    }

}
