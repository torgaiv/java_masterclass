// Ejercicio03.java
/*
 * EJERCICIO 3 · Sobrecarga de sumar                      Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe TRES métodos que se llamen sumar (sobrecarga):
 *       sumar(int, int) → devuelve int      sumar(int, int, int) → devuelve int      sumar(double, double) → devuelve double
 *
 * EJEMPLOS
 *   sumar(1, 2) → 3
 *   sumar(1, 2, 3) → 6
 *   sumar(1.5, 2.5) → 4.0
 *
 * PISTA
 *   Los tres métodos se llaman igual: Java sabe cuál usar mirando el número y el tipo de los parámetros.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    static int sumar(int a, int b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static int sumar(int a, int b, int c) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static double sumar(double a, double b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio03.java
    public static void main(String[] args) {
        System.out.println(sumar(1, 2));
    }

}
