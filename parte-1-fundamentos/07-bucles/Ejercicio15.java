// Ejercicio15.java
/*
 * EJERCICIO 15 · Fibonacci                               Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La sucesión de Fibonacci empieza 0, 1, 1, 2, 3, 5, 8, 13...  (cada término es la suma de los dos anteriores).
 *   Devuelve el término número n, contando desde 0:  F(0) = 0,  F(1) = 1,  F(2) = 1, ...
 *   Hazlo con un bucle: hay pruebas con n = 90 y no pueden tardar más de unos segundos.
 *
 * EJEMPLOS
 *   fibonacci(0)  → 0
 *   fibonacci(1)  → 1
 *   fibonacci(10) → 55
 *
 * PISTA
 *   Guarda los DOS últimos valores en dos variables y avanza n veces: el nuevo es la suma de los dos, y se desplazan.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 15      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio15 {

    static long fibonacci(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio15.java
    public static void main(String[] args) {
        System.out.println(fibonacci(10));
    }

}
