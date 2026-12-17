// Ejercicio12.java
/*
 * EJERCICIO 12 · 🚀 Recursión: suma de cifras             Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Ejercicio de AMPLIACIÓN. Escribe sumaCifras(n) (devuelve la suma de las cifras de n) SIN bucles: con recursión.
 *   Caso base: si n tiene una sola cifra (n < 10), devuelve n.  Caso recursivo: la última cifra (n % 10) más sumaCifras(n / 10).
 *
 * EJEMPLOS
 *   sumaCifras(1234) → 10
 *   sumaCifras(7) → 7
 *   sumaCifras(100) → 1
 *
 * PISTA
 *   if (n < 10) { return n; }  return n % 10 + sumaCifras(n / 10);
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 12      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio12 {

    static int sumaCifras(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio12.java
    public static void main(String[] args) {
        System.out.println(sumaCifras(1234));
    }

}
