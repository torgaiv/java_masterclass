// Ejercicio09.java
/*
 * EJERCICIO 9 · Qué excepción es                         Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Este método ejecuta una de estas operaciones según el número "caso" y devuelve un texto con el tipo de error que se produce (sin que el programa se detenga):
 *       caso 1 → 10 / 0                       → "aritmética"
 *       caso 2 → Integer.parseInt("abc")     → "formato"
 *       caso 3 → acceder a la posición 5 de un array de 2 elementos → "indice"
 *       caso 4 → "hola".charAt(10)            → "indice"
 *       cualquier otro caso → no se produce error → "ninguno"
 *   Usa varios catch seguidos. Las pruebas esperan: "aritmética", "formato", "indice" o "ninguno".
 *
 * EJEMPLOS
 *   queFalla(1) → "aritmética"
 *   queFalla(2) → "formato"
 *   queFalla(9) → "ninguno"
 *
 * PISTA
 *   En el caso 3, el array se crea con un tamaño válido: el error aparece al acceder a la posición 5 (array[5]). Capturar ArrayIndexOutOfBoundsException y StringIndexOutOfBoundsException (o la madre de las dos: IndexOutOfBoundsException).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static String queFalla(int caso) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(queFalla(1));
    }

}
