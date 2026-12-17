// Ejercicio08.java
import java.util.Scanner;

/*
 * EJERCICIO 8 · Pedir un número hasta que sea válido     Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Lee del teclado una palabra tras otra hasta que sea un número entero válido, y devuelve ese número.
 *   Si el usuario escribe algo que no es un número, vuelve a pedirlo (sin mostrar nada por pantalla).
 *
 * EJEMPLOS
 *   Si se teclea  hola  abc  42  →  devuelve 42
 *
 * PISTA
 *   Un bucle while (true) con un try { ... return Integer.parseInt(teclado.next()); } catch (NumberFormatException e) { }  (dejar el catch vacío significa «vuelve a intentarlo»). Lee con next() (no con nextInt()).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static int leerEntero(Scanner teclado) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(leerEntero(new Scanner(System.in)));
    }

}
