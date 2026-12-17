// Ejercicio09.java
/*
 * EJERCICIO 9 · Palíndromo numérico                      Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe dos métodos: invertir(n), que devuelve el número con sus cifras al revés, y esCapicua(n), que devuelve true si un número es igual a su inverso.
 *   esCapicua debe usar invertir.
 *
 * EJEMPLOS
 *   invertir(1234) → 4321
 *   esCapicua(12321) → true
 *   esCapicua(123) → false
 *
 * PISTA
 *   invertir: mientras queden cifras, la última (n % 10) pasa al final de un acumulador: inverso = inverso * 10 + n % 10; después n = n / 10.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static int invertir(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static boolean esCapicua(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(esCapicua(12321));
    }

}
