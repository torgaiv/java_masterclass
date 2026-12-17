// Ejercicio06.java
/*
 * EJERCICIO 6 · Retirar dinero                           Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el saldo que queda tras retirar una cantidad de una cuenta.
 *       Si la cantidad es 0 o negativa → lanza IllegalArgumentException.
 *       Si la cantidad es mayor que el saldo → lanza IllegalStateException.
 *
 * EJEMPLOS
 *   retirar(100, 30) → 70
 *   retirar(100, 150) → lanza IllegalStateException
 *   retirar(100, -5) → lanza IllegalArgumentException
 *
 * PISTA
 *   Comprueba primero que la cantidad sea válida, después que haya saldo suficiente.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static int retirar(int saldo, int cantidad) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(retirar(100, 30));
    }

}
