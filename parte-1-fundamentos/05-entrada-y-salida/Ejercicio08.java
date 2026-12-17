// Ejercicio08.java
import java.util.Scanner;

/*
 * EJERCICIO 8 · La factura                               Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Lee el nombre de un producto (una línea), las unidades (entero) y el precio unitario (real).
 *   Muestra exactamente estas tres líneas, con printf:
 *       Producto: <nombre>
 *       Unidades: <unidades>
 *       Total:    <unidades × precio con 2 decimales> €
 *   Fíjate en los espacios: «Total:» va seguido de 4 espacios para que los valores queden alineados.
 *
 * EJEMPLOS
 *   Con  Lápiz / 3 / 0.5   →
 *     Producto: Lápiz
 *     Unidades: 3
 *     Total:    1.50 €
 *
 * PISTA
 *   El nombre va primero, así que no hay problema con el salto de línea. printf con %s, %d y %.2f, y %n al final de cada línea.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static void factura(Scanner teclado) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        factura(new Scanner(System.in));
    }

}
