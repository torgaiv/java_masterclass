// Ejercicio11.java
/*
 * EJERCICIO 11 · Año bisiesto en una expresión           Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si el año es bisiesto, escrito como UNA sola expresión booleana (sin if).
 *   Es bisiesto si es múltiplo de 4, salvo los múltiplos de 100, que solo lo son si además son múltiplos de 400.
 *
 * EJEMPLOS
 *   esBisiesto(2024) → true
 *   esBisiesto(1900) → false
 *   esBisiesto(2000) → true
 *   esBisiesto(2023) → false
 *
 * PISTA
 *   (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 11      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio11 {

    static boolean esBisiesto(int anio) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio11.java
    public static void main(String[] args) {
        System.out.println(esBisiesto(2024));
    }

}
