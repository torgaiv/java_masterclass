// Ejercicio14.java
import java.util.Scanner;

/*
 * EJERCICIO 14 · Pedir un número en rango                Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Lee enteros del teclado (con nextInt) hasta que el usuario escriba uno entre min y max
 *   (ambos incluidos). Devuelve ese número.
 *   Mientras el valor no sea válido, vuelve a leer. Puedes mostrar un mensaje de error si quieres.
 *
 * EJEMPLOS
 *   Teclado: 15 -3 8   con min=1, max=10 → devuelve 8
 *   Teclado: 5         con min=1, max=10 → devuelve 5
 *   Teclado: 11 10     con min=1, max=10 → devuelve 10   (el límite también vale)
 *
 * PISTA
 *   Es el patrón 5 de la teoría (validar la entrada) con un do-while: repite mientras el número esté fuera del rango.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 14      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio14 {

    static int leerEnteroEnRango(Scanner teclado, int min, int max) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio14.java
    public static void main(String[] args) {
        System.out.println(leerEnteroEnRango(new Scanner(System.in), 1, 10));
    }

}
