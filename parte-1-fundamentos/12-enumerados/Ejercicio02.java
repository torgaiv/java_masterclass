// Ejercicio02.java
/*
 * EJERCICIO 2 · El siguiente color del semáforo          Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el color que viene después: VERDE → AMARILLO → ROJO → VERDE → ...
 *   El método devuelve un valor del enum.
 *
 * EJEMPLOS
 *   siguiente(ColorSemaforo.VERDE) → ColorSemaforo.AMARILLO
 *   siguiente(ColorSemaforo.ROJO) → ColorSemaforo.VERDE
 *
 * PISTA
 *   Un switch que devuelva ColorSemaforo.AMARILLO, ColorSemaforo.ROJO o ColorSemaforo.VERDE según el caso.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
enum ColorSemaforo {
    ROJO, AMARILLO, VERDE
}

public class Ejercicio02 {

    static ColorSemaforo siguiente(ColorSemaforo actual) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio02.java
    public static void main(String[] args) {
        System.out.println(siguiente(ColorSemaforo.VERDE));
    }

}
