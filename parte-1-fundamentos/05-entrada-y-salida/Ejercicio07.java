// Ejercicio07.java
import java.util.Scanner;

/*
 * EJERCICIO 7 · Presentación (el clásico problema del Scanner)  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Lee primero la edad (un entero) y DESPUÉS el nombre completo (una línea entera, que puede tener espacios).
 *   Muestra:  <nombre> tiene <edad> años
 *   Cuidado: después de nextInt() queda un salto de línea pendiente que hay que limpiar.
 *
 * EJEMPLOS
 *   Si se teclea  25  y luego  Ana García  →  Ana García tiene 25 años
 *
 * PISTA
 *   Tras leer la edad con nextInt(), haz un teclado.nextLine(); extra para descartar el salto de línea.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static void presentacion(Scanner teclado) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        presentacion(new Scanner(System.in));
    }

}
