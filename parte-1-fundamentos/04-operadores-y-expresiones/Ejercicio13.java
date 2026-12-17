// Ejercicio13.java
/*
 * EJERCICIO 13 · División segura (cortocircuito)         Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si b divide exactamente a a (a % b == 0)... pero b puede ser 0, y en ese caso hay que devolver false SIN que el programa falle.
 *   Dividir entre 0 con enteros lanza una excepción. Aprovecha que el operador && no evalúa la parte derecha si la izquierda ya es false.
 *
 * EJEMPLOS
 *   divideA(3, 12) → true
 *   divideA(5, 12) → false
 *   divideA(0, 12) → false   (¡sin fallar!)
 *
 * PISTA
 *   b != 0 && a % b == 0
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 13      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio13 {

    static boolean divideA(int b, int a) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio13.java
    public static void main(String[] args) {
        System.out.println(divideA(0, 12));
    }

}
