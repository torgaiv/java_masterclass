// Ejercicio09.java
/*
 * EJERCICIO 9 · Suma sin desbordamiento                  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Suma dos enteros (int) y devuelve el resultado como long, SIN que se desborde.
 *   Con ints, 2147483647 + 1 da un número negativo (desbordamiento). Hay que pasar a long ANTES de sumar.
 *
 * EJEMPLOS
 *   sumaSegura(2147483647, 1) → 2147483648
 *   sumaSegura(1, 2) → 3
 *
 * PISTA
 *   Un casting a long en uno de los operandos:  (long) a + b
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static long sumaSegura(int a, int b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(sumaSegura(2147483647, 1));
    }

}
