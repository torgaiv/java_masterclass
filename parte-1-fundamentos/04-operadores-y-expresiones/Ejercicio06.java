// Ejercicio06.java
/*
 * EJERCICIO 6 · Día de la semana (módulo)                Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Hoy es el día número "hoy" de la semana (0 = lunes, 1 = martes ... 6 = domingo).
 *   Devuelve qué día de la semana (0 a 6) será dentro de "dias" días.
 *
 * EJEMPLOS
 *   diaDentroDe(0, 1) → 1
 *   diaDentroDe(6, 1) → 0   (después del domingo, lunes)
 *   diaDentroDe(2, 10) → 5
 *
 * PISTA
 *   Una aritmética «circular» se resuelve con el operador resto:  (hoy + dias) % 7
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static int diaDentroDe(int hoy, int dias) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(diaDentroDe(6, 1));
    }

}
