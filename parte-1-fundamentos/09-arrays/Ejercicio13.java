// Ejercicio13.java
/*
 * EJERCICIO 13 · Sumar dos matrices                      Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve una NUEVA matriz (array de arrays) que sea la suma de dos matrices del mismo tamaño, elemento a elemento.
 *
 * EJEMPLOS
 *   {{1, 2}, {3, 4}} + {{10, 20}, {30, 40}} → {{11, 22}, {33, 44}}
 *
 * PISTA
 *   Dos bucles anidados: uno para las filas y otro para las columnas. new int[a.length][a[0].length]
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 13      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio13 {

    static int[][] sumarMatrices(int[][] a, int[][] b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio13.java
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.deepToString(sumarMatrices(new int[][] {{1, 2}, {3, 4}}, new int[][] {{10, 20}, {30, 40}})));
    }

}
