// Ejercicio12.java
/*
 * EJERCICIO 12 · Euros a céntimos                        Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Convierte una cantidad de euros (con decimales) en céntimos enteros.
 *   Cuidado: 0.29 * 100 da 28.999999999999996 en un ordenador, y un casting (int) lo dejaría en 28.
 *   Hay que REDONDEAR al céntimo más cercano.
 *
 * EJEMPLOS
 *   centimos(12.34) → 1234
 *   centimos(0.29)  → 29
 *   centimos(1.0)   → 100
 *
 * PISTA
 *   Math.round(x) redondea (lo estudiarás en el tema 4) y devuelve un long, así que necesitas un casting a int:  (int) Math.round(euros * 100)
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 12      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio12 {

    static int centimos(double euros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio12.java
    public static void main(String[] args) {
        System.out.println(centimos(0.29));
    }

}
