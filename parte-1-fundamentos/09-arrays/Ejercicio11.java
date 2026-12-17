// Ejercicio11.java
/*
 * EJERCICIO 11 · Rotar a la derecha                      Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve un NUEVO array con los elementos desplazados una posición hacia la derecha; el último pasa a ser el primero.
 *
 * EJEMPLOS
 *   rotarDerecha({1, 2, 3, 4}) → {4, 1, 2, 3}
 *   rotarDerecha({7}) → {7}
 *
 * PISTA
 *   El elemento que estaba en la posición i pasa a la posición (i + 1) % numeros.length.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static int[] rotarDerecha(int[] numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(rotarDerecha(new int[] {1, 2, 3, 4})));
    }

}
