// Ejercicio11.java
/*
 * EJERCICIO 11 · El 1 no es primo                        Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe decir si un número es primo. Funciona bien con casi todos los números, pero falla con uno de ellos (y con los números menores que 2).
 *
 * EJEMPLOS
 *   esPrimo(7) → true
 *   esPrimo(1) → false
 *   esPrimo(0) → false
 *
 * PISTA
 *   Un número primo es mayor que 1. ¿Qué hace el bucle cuando n = 1?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static boolean esPrimo(int n) {
        for (int divisor = 2; divisor < n; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        System.out.println(esPrimo(1));
    }

}
