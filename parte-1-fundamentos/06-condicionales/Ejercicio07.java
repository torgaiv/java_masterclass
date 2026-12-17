// Ejercicio07.java
/*
 * EJERCICIO 7 · Días de un mes                           Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántos días tiene un mes (1 a 12) de un año dado. Febrero tiene 29 días en los años bisiestos.
 *   Usa un switch. Si el mes no es válido, devuelve -1.
 *
 * EJEMPLOS
 *   diasDelMes(1, 2023) → 31
 *   diasDelMes(4, 2023) → 30
 *   diasDelMes(2, 2024) → 29
 *   diasDelMes(13, 2023) → -1
 *
 * PISTA
 *   Agrupa los meses con 31 días: case 1: case 3: case 5: ... return 31;   Para febrero necesitas el año.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static int diasDelMes(int mes, int anio) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        System.out.println(diasDelMes(2, 2024));
    }

}
