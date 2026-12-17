// Ejercicio05.java
/*
 * EJERCICIO 5 · Contar palabras                          Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántas palabras tiene una frase. Las palabras están separadas por uno o más espacios, y la frase puede empezar o terminar con espacios.
 *
 * EJEMPLOS
 *   contarPalabras("hola mundo") → 2
 *   contarPalabras("  uno   dos tres ") → 3
 *   contarPalabras("") → 0
 *
 * PISTA
 *   trim() quita los espacios de los extremos. Después split(" +") separa por uno o más espacios (cuidado: "".split(...) devuelve un array con 1 elemento vacío).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static int contarPalabras(String frase) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        System.out.println(contarPalabras("  uno   dos tres "));
    }

}
