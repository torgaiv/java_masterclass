// Ejercicio15.java
/*
 * EJERCICIO 15 · Transponer una matriz                   Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve la matriz traspuesta: las filas pasan a ser columnas. La matriz de entrada puede no ser cuadrada (por ejemplo 2 filas × 3 columnas).
 *
 * EJEMPLOS
 *   {{1, 2, 3}, {4, 5, 6}} → {{1, 4}, {2, 5}, {3, 6}}
 *
 * PISTA
 *   El resultado tiene tantas filas como columnas tenía la original, y al revés:  resultado[columna][fila] = m[fila][columna];
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 15      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio15 {

    static int[][] transpuesta(int[][] m) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio15.java
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.deepToString(transpuesta(new int[][] {{1, 2, 3}, {4, 5, 6}})));
    }

}
