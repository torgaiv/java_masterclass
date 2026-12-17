// Ejercicio11.java
/*
 * EJERCICIO 11 · Por valor: el original no cambia        Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe el método (void) intentarDuplicar(x): dentro, duplica el parámetro (x = x * 2) y muestra por pantalla el nuevo valor de x.
 *   Después ejecuta el main de abajo y fíjate en lo que pasa con la variable original: los parámetros se pasan por VALOR, así que la variable de fuera no cambia.
 *
 * EJEMPLOS
 *   intentarDuplicar(5) muestra  10
 *
 * PISTA
 *   x = x * 2;  System.out.println(x);
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static void intentarDuplicar(int x) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        int numero = 5;
        intentarDuplicar(numero);
        System.out.println("Fuera del método sigue valiendo: " + numero);
    }

}
