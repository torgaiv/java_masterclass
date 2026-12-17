// Ejercicio02.java
/*
 * EJERCICIO 2 · Texto a número                           Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Convierte un texto en un entero con Integer.parseInt. Si el texto no es un número válido, devuelve 0 en lugar de dejar que se lance la excepción.
 *
 * EJEMPLOS
 *   aEntero("42") → 42
 *   aEntero("hola") → 0
 *   aEntero("") → 0
 *
 * PISTA
 *   La excepción que lanza parseInt se llama NumberFormatException.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    static int aEntero(String texto) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio02.java
    public static void main(String[] args) {
        System.out.println(aEntero("hola"));
    }

}
