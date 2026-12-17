// Ejercicio01.java
/*
 * EJERCICIO 1 · Dividir sin que explote                  Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve a / b (división entera). Pero si b es 0, en lugar de dejar que el programa falle, devuelve -1.
 *   Resuélvelo con try / catch capturando ArithmeticException (aunque también se podría con un if).
 *
 * EJEMPLOS
 *   dividirSeguro(10, 2) → 5
 *   dividirSeguro(7, 0) → -1
 *
 * PISTA
 *   try { return a / b; } catch (ArithmeticException e) { return -1; }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio01 {

    static int dividirSeguro(int a, int b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio01.java
    public static void main(String[] args) {
        System.out.println(dividirSeguro(7, 0));
    }

}
