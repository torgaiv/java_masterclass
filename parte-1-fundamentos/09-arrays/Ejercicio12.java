// Ejercicio12.java
/*
 * EJERCICIO 12 · Contar cada valor (frecuencias)         Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Recibes un array con notas del 0 al 10. Devuelve un array de 11 posiciones donde la posición n indica cuántas veces aparece la nota n.
 *
 * EJEMPLOS
 *   frecuencias({5, 7, 5, 10}) → {0, 0, 0, 0, 0, 2, 0, 1, 0, 0, 1}
 *
 * PISTA
 *   int[] cuenta = new int[11];  y para cada nota:  cuenta[nota]++;
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 12      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio12 {

    static int[] frecuencias(int[] notas) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio12.java
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(frecuencias(new int[] {5, 7, 5, 10})));
    }

}
