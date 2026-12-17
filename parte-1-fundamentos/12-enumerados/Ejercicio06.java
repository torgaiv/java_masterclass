// Ejercicio06.java
/*
 * EJERCICIO 6 · Todos los valores de un enum             Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve un texto con los nombres de todos los días de la semana separados por una coma y un espacio, en el orden de declaración:
 *       LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
 *   No escribas los nombres a mano: recorre DiaDeLaSemana.values().
 *
 * EJEMPLOS
 *   todosLosDias() → "LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO"
 *
 * PISTA
 *   for (DiaDeLaSemana d : DiaDeLaSemana.values()) { ... }  y cuida de no dejar una coma sobrante al final.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
enum DiaDeLaSemana {
    LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
}

public class Ejercicio06 {

    static String todosLosDias() {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(todosLosDias());
    }

}
