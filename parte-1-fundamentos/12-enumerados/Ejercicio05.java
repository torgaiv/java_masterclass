// Ejercicio05.java
/*
 * EJERCICIO 5 · Texto a enum                             Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Convierte un texto (en cualquier combinación de mayúsculas y minúsculas) en el valor del enum DiaSemana.
 *   Se garantiza que el texto es el nombre de un día (por ejemplo "lunes" o "SABADO").
 *
 * EJEMPLOS
 *   aDia("lunes") → DiaSemana.LUNES
 *   aDia("Sabado") → DiaSemana.SABADO
 *
 * PISTA
 *   DiaSemana.valueOf(texto) exige las mayúsculas exactas: conviértelas antes con toUpperCase().
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
enum DiaSemana {
    LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
}

public class Ejercicio05 {

    static DiaSemana aDia(String texto) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        System.out.println(aDia("lunes"));
    }

}
