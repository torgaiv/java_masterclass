// Ejercicio08.java
/*
 * EJERCICIO 8 · Combinaciones                            Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe dos métodos: factorial(n) (devuelve long) y combinaciones(n, k), que indica de cuántas formas se pueden elegir k elementos entre n.
 *   combinaciones(n, k) = factorial(n) / (factorial(k) · factorial(n − k)).  Usa factorial dentro de combinaciones.
 *
 * EJEMPLOS
 *   factorial(5) → 120
 *   combinaciones(5, 2) → 10
 *   combinaciones(6, 3) → 20
 *
 * PISTA
 *   Usa el tipo long en los dos métodos (los factoriales crecen muy rápido). Para n hasta 15 no hay desbordamiento.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static long factorial(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static long combinaciones(int n, int k) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(combinaciones(5, 2));
    }

}
