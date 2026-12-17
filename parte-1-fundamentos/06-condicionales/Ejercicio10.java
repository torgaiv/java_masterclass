// Ejercicio10.java
/*
 * EJERCICIO 10 · Calculadora con switch                  Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Recibe dos números y una operación (un char: '+', '-', '*' o '/') y devuelve el resultado como double.
 *   Si la operación no es ninguna de esas cuatro, o si se pide dividir entre 0, devuelve 0.
 *
 * EJEMPLOS
 *   operar(6, 3, '+') → 9.0
 *   operar(6, 3, '/') → 2.0
 *   operar(6, 0, '/') → 0.0
 *   operar(6, 3, '?') → 0.0
 *
 * PISTA
 *   switch (operacion) { case '+': return a + b; ... }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static double operar(double a, double b, char operacion) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(operar(6, 3, '+'));
    }

}
