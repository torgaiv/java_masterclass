// Ejercicio05.java
/*
 * EJERCICIO 5 · Potencia sin Math.pow                    Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Calcula base elevado a exponente SIN usar Math.pow, multiplicando en un bucle.
 *   El exponente es siempre 0 o mayor. Cualquier número elevado a 0 vale 1.
 *
 * EJEMPLOS
 *   potencia(2, 10) → 1024
 *   potencia(5, 0)  → 1
 *   potencia(3, 4)  → 81
 *
 * PISTA
 *   Un ACUMULADOR que empieza en 1 (no en 0) y se multiplica por la base 'exponente' veces. Devuelve long.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static long potencia(int base, int exponente) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        System.out.println(potencia(2, 10));
    }

}
