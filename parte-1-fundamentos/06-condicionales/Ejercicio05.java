// Ejercicio05.java
/*
 * EJERCICIO 5 · ¿Año bisiesto?                           Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si el año es bisiesto. Esta vez escríbelo con if / else if / else.
 *   Es bisiesto si es múltiplo de 4, salvo los múltiplos de 100, que solo lo son si además son múltiplos de 400.
 *
 * EJEMPLOS
 *   esBisiesto(2024) → true
 *   esBisiesto(1900) → false
 *   esBisiesto(2000) → true
 *
 * PISTA
 *   Primero comprueba el caso más específico: si es múltiplo de 400 → true; si es múltiplo de 100 → false; si es múltiplo de 4 → true; si no → false.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static boolean esBisiesto(int anio) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        System.out.println(esBisiesto(2024));
    }

}
