// Ejercicio10.java
/*
 * EJERCICIO 10 · Simplificar una fracción                Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe dos métodos: mcd(a, b), que devuelve el máximo común divisor (con el algoritmo de Euclides), y simplificar(numerador, denominador), que devuelve la fracción simplificada como texto "n/d".
 *   simplificar debe usar mcd.
 *
 * EJEMPLOS
 *   mcd(12, 18) → 6
 *   simplificar(6, 8) → "3/4"
 *   simplificar(5, 7) → "5/7"
 *
 * PISTA
 *   Euclides: mientras b no sea 0, calcula  resto = a % b;  a = b;  b = resto;   El mcd es el último a.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static int mcd(int a, int b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static String simplificar(int numerador, int denominador) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(simplificar(6, 8));
    }

}
