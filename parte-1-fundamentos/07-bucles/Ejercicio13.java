// Ejercicio13.java
import java.util.Scanner;

/*
 * EJERCICIO 13 · Media hasta encontrar un 0              Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Lee números enteros del teclado (con nextInt) hasta que aparezca un 0 (el CENTINELA).
 *   Devuelve la media de los números leídos, sin contar el 0 final.
 *   Si el primer número ya es 0, no hay datos: devuelve 0.0 (¡sin dividir entre cero!).
 *   Lo que venga después del primer 0 se ignora.
 *
 * EJEMPLOS
 *   Si el usuario escribe  4 6 0       → devuelve 5.0
 *   Si el usuario escribe  3 -1 0 77   → devuelve 1.0
 *   Si el usuario escribe  0           → devuelve 0.0
 *
 * PISTA
 *   Lectura anticipada: lee el primero antes del bucle y el siguiente al FINAL del bloque del while. Cuenta cuántos llevas.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 13      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio13 {

    static double mediaHastaCero(Scanner teclado) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio13.java
    public static void main(String[] args) {
        System.out.println(mediaHastaCero(new Scanner(System.in)));
    }

}
