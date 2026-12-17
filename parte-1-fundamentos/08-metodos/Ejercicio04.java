// Ejercicio04.java
/*
 * EJERCICIO 4 · El mayor de tres con un método auxiliar  Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe dos métodos: maximoDeDos(a, b) y maximoDeTres(a, b, c).
 *   maximoDeTres NO debe repetir las comparaciones: debe llamar a maximoDeDos.
 *
 * EJEMPLOS
 *   maximoDeDos(3, 8) → 8
 *   maximoDeTres(3, 9, 5) → 9
 *
 * PISTA
 *   maximoDeTres puede ser:  return maximoDeDos(maximoDeDos(a, b), c);
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static int maximoDeDos(int a, int b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static int maximoDeTres(int a, int b, int c) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(maximoDeTres(3, 9, 5));
    }

}
