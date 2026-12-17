// Ejercicio07.java
/*
 * EJERCICIO 7 · Contar primos hasta n                    Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe dos métodos: esPrimo(n), que devuelve true si n es primo, y contarPrimosHasta(n), que devuelve cuántos primos hay entre 1 y n (ambos incluidos).
 *   contarPrimosHasta debe usar esPrimo. Recuerda que 1 no es primo.
 *
 * EJEMPLOS
 *   esPrimo(7) → true
 *   esPrimo(1) → false
 *   contarPrimosHasta(10) → 4   (2, 3, 5 y 7)
 *
 * PISTA
 *   esPrimo: prueba a dividir entre 2, 3, ... hasta n - 1 (o hasta la raíz de n). contarPrimosHasta: un for que recorra 1..n y cuente con un contador cuando esPrimo(i) sea true.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static boolean esPrimo(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static int contarPrimosHasta(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        System.out.println(contarPrimosHasta(10));
    }

}
