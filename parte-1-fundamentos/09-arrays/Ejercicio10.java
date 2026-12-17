// Ejercicio10.java
/*
 * EJERCICIO 10 · Duplicar en el mismo array              Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Multiplica por 2 TODOS los elementos del array que recibes, modificándolo directamente. El método no devuelve nada (void).
 *   Esto funciona porque los arrays se pasan por referencia: el método trabaja sobre el array original.
 *
 * EJEMPLOS
 *   int[] a = {1, 2, 3};  duplicar(a);  → a vale {2, 4, 6}
 *
 * PISTA
 *   numeros[i] = numeros[i] * 2;
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static void duplicar(int[] numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        duplicar(a);
        System.out.println(java.util.Arrays.toString(a));
    }

}
