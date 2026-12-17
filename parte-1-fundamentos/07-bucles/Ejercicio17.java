// Ejercicio17.java
/*
 * EJERCICIO 17 · Número perfecto                         Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Un número es PERFECTO si es igual a la suma de sus divisores propios (los que son menores que él).
 *   6 es perfecto: sus divisores propios son 1, 2 y 3, y 1 + 2 + 3 = 6.
 *   Devuelve true si n es perfecto. Los números menores que 2 no lo son.
 *
 * EJEMPLOS
 *   esPerfecto(6)  → true
 *   esPerfecto(28) → true      (1 + 2 + 4 + 7 + 14)
 *   esPerfecto(12) → false     (1 + 2 + 3 + 4 + 6 = 16)
 *
 * PISTA
 *   Acumula en una suma todos los i entre 1 y n-1 tales que n % i == 0, y compara con n.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 17      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio17 {

    static boolean esPerfecto(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio17.java
    public static void main(String[] args) {
        System.out.println(esPerfecto(28));
    }

}
