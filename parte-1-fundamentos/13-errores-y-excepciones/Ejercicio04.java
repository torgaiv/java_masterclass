// Ejercicio04.java
/*
 * EJERCICIO 4 · Lanzar una excepción: la raíz cuadrada   Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve la raíz cuadrada de x. Pero si x es negativo, el método debe LANZAR una IllegalArgumentException con el mensaje  "No existe la raíz de un número negativo".
 *
 * EJEMPLOS
 *   raiz(9) → 3.0
 *   raiz(-4) → lanza IllegalArgumentException
 *
 * PISTA
 *   if (x < 0) { throw new IllegalArgumentException("..."); }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static double raiz(double x) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(raiz(-4));
    }

}
