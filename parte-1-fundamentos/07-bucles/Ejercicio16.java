// Ejercicio16.java
/*
 * EJERCICIO 16 · Conjetura de Collatz                    Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Parte de un número n y repite: si es PAR, divídelo entre 2; si es IMPAR, multiplícalo por 3 y súmale 1.
 *   Se cree (¡y nadie lo ha demostrado!) que siempre se llega al 1. Devuelve cuántos pasos hacen falta.
 *   n es siempre mayor o igual que 1. Para n = 1 hacen falta 0 pasos.
 *
 * EJEMPLOS
 *   collatz(6) → 8      (6 → 3 → 10 → 5 → 16 → 8 → 4 → 2 → 1)
 *   collatz(1) → 0
 *   collatz(27) → 111
 *
 * PISTA
 *   Un while que dura mientras n != 1, con un if/else dentro, y un contador de pasos. Usa long para n: en el camino puede crecer mucho.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 16      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio16 {

    static int collatz(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio16.java
    public static void main(String[] args) {
        System.out.println(collatz(6));
    }

}
