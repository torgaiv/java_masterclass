// Ejercicio10.java
/*
 * EJERCICIO 10 · Redondear a dos decimales               Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Redondea un número real a dos decimales y devuélvelo como double.
 *
 * EJEMPLOS
 *   redondear2(3.14159) → 3.14
 *   redondear2(2.5) → 2.5
 *   redondear2(1.005) → 1.0   (los ordenadores guardan 1.005 como 1.00499999...)
 *
 * PISTA
 *   Multiplica por 100, redondea con Math.round y divide entre 100.0 (con decimales, para no hacer una división entera).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static double redondear2(double x) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(redondear2(3.14159));
    }

}
