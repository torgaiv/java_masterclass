// Ejercicio06.java
/*
 * EJERCICIO 6 · Nombre del día (switch)                  Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el nombre del día de la semana (1 = lunes ... 7 = domingo) usando un switch.
 *   Si el número no está entre 1 y 7, devuelve "día no válido".
 *
 * EJEMPLOS
 *   nombreDelDia(1) → "lunes"
 *   nombreDelDia(7) → "domingo"
 *   nombreDelDia(9) → "día no válido"
 *
 * PISTA
 *   switch (dia) { case 1: return "lunes"; ... default: return "día no válido"; }  (o con flechas: case 1 -> ...)
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static String nombreDelDia(int dia) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(nombreDelDia(3));
    }

}
