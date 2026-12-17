// Ejercicio03.java
/*
 * EJERCICIO 3 · El año bisiesto que no acierta           Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe decir si un año es bisiesto (múltiplo de 4, salvo los múltiplos de 100 que no lo sean de 400), pero falla con algunos años.
 *   Busca qué años exactamente fallan en las pruebas y pregúntate qué tienen en común.
 *
 * EJEMPLOS
 *   esBisiesto(2024) → true
 *   esBisiesto(1900) → false
 *   esBisiesto(2000) → true
 *
 * PISTA
 *   Mira la combinación de && y ||. El año 2000 es múltiplo de 400: ¿qué hace la condición con él?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    static boolean esBisiesto(int anio) {
        return anio % 4 == 0 && anio % 100 != 0 && anio % 400 == 0;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio03.java
    public static void main(String[] args) {
        System.out.println(esBisiesto(2000));
    }

}
