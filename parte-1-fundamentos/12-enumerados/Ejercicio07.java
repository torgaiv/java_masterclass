// Ejercicio07.java
/*
 * EJERCICIO 7 · Declara tu propio enum                   Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Esta vez el enum Estacion está vacío: complétalo tú con los valores PRIMAVERA, VERANO, OTONO e INVIERNO (en ese orden).
 *   Después escribe estacionDelMes(mes), que devuelve la estación (del hemisferio norte) de un mes del 1 al 12:
 *       diciembre, enero y febrero → INVIERNO   |   marzo a mayo → PRIMAVERA   |   junio a agosto → VERANO   |   septiembre a noviembre → OTONO
 *
 * EJEMPLOS
 *   estacionDelMes(7) → Estacion.VERANO
 *   estacionDelMes(12) → Estacion.INVIERNO
 *
 * PISTA
 *   Un switch con varios case seguidos: case 12: case 1: case 2: return Estacion.INVIERNO;
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
enum Estacion {
    // TODO: escribe aquí los cuatro valores separados por comas
    ;
}

public class Ejercicio07 {

    static Estacion estacionDelMes(int mes) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        System.out.println(estacionDelMes(7));
    }

}
