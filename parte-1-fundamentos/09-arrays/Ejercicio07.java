// Ejercicio07.java
/*
 * EJERCICIO 7 · Invertir un array                        Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve un NUEVO array con los mismos elementos en orden inverso. El array original no se debe modificar.
 *
 * EJEMPLOS
 *   invertir({1, 2, 3}) → {3, 2, 1}
 *   invertir({}) → {}
 *
 * PISTA
 *   Crea  int[] resultado = new int[numeros.length];  y copia: resultado[i] = numeros[numeros.length - 1 - i];
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static int[] invertir(int[] numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(invertir(new int[] {1, 2, 3})));
    }

}
