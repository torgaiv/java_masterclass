// Ejercicio11.java
/*
 * EJERCICIO 11 · Máximo común divisor                    Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el máximo común divisor (mcd) de a y b: el mayor número que divide a los dos.
 *   a y b son enteros positivos o cero. mcd(a, 0) es a, y mcd(0, b) es b.
 *
 * EJEMPLOS
 *   mcd(12, 18)  → 6
 *   mcd(7, 13)   → 1
 *   mcd(100, 75) → 25
 *
 * PISTA
 *   Algoritmo de Euclides: mientras b no sea 0, sustituye (a, b) por (b, a % b). Al final, a es la respuesta.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static int mcd(int a, int b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        System.out.println(mcd(12, 18));
    }

}
