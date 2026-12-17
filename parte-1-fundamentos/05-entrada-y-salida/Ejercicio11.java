// Ejercicio11.java
import java.util.Scanner;

/*
 * EJERCICIO 11 · Segundos a H:MM:SS                      Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Lee un número de segundos y muéstralo con el formato  H:MM:SS  (minutos y segundos siempre con dos cifras).
 *
 * EJEMPLOS
 *   3725  →  1:02:05
 *   59  →  0:00:59
 *   7200  →  2:00:00
 *
 * PISTA
 *   horas = total / 3600;  minutos = (total % 3600) / 60;  segundos = total % 60;  y printf("%d:%02d:%02d%n", ...)
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static void formatoHoras(Scanner teclado) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        formatoHoras(new Scanner(System.in));
    }

}
