// Ejercicio04.java
/*
 * EJERCICIO 4 · La calificación                          Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Convierte una nota (0 a 10, con decimales) en su calificación escrita:
 *       menos de 5 → "Suspenso"   |   5 a menos de 7 → "Aprobado"   |   7 a menos de 9 → "Notable"
 *       9 o más pero menos de 10 → "Sobresaliente"   |   10 → "Matrícula de honor"
 *
 * EJEMPLOS
 *   calificacion(4.9) → "Suspenso"
 *   calificacion(5) → "Aprobado"
 *   calificacion(10) → "Matrícula de honor"
 *
 * PISTA
 *   Cuidado con los límites: 5 ya es aprobado, 7 ya es notable. Empieza comprobando por el caso más alto.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static String calificacion(double nota) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(calificacion(7.5));
    }

}
