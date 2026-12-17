// Ejercicio09.java
/*
 * EJERCICIO 9 · Dar la vuelta a un número                Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el número entero positivo n con sus cifras en orden inverso.
 *   Los ceros que queden al principio desaparecen (porque 0021 es 21).
 *
 * EJEMPLOS
 *   invertirNumero(1234) → 4321
 *   invertirNumero(120)  → 21
 *   invertirNumero(5)    → 5
 *
 * PISTA
 *   Ve sacando la última cifra de n (n % 10) y 'pegándola' al final del resultado: resultado = resultado * 10 + cifra.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static int invertirNumero(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(invertirNumero(1234));
    }

}
