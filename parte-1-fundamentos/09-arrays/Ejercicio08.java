// Ejercicio08.java
/*
 * EJERCICIO 8 · Solo los pares                           Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve un NUEVO array que contenga únicamente los elementos pares, en el mismo orden.
 *   Tendrás que contar primero cuántos hay para saber el tamaño del nuevo array.
 *
 * EJEMPLOS
 *   soloPares({1, 2, 3, 4, 6}) → {2, 4, 6}
 *   soloPares({1, 3}) → {}
 *
 * PISTA
 *   Primer bucle: cuenta los pares. Después crea el array de ese tamaño y, con un segundo bucle y un índice aparte, rellénalo.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static int[] soloPares(int[] numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(soloPares(new int[] {1, 2, 3, 4, 6})));
    }

}
