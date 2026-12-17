// Ejercicio02.java
/*
 * EJERCICIO 2 · La media que pierde los decimales        Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe devolver la media de dos enteros como número real (la media de 3 y 4 es 3.5), pero siempre devuelve un número «redondo».
 *
 * EJEMPLOS
 *   media(3, 4) → 3.5
 *   media(10, 20) → 15.0
 *   media(1, 2) → 1.5
 *
 * PISTA
 *   ¿De qué tipo es  (a + b) / 2  antes de guardarse en el double? Revisa el tema de operadores (división entera).
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    static double media(int a, int b) {
        double resultado = (a + b) / 2;
        return resultado;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio02.java
    public static void main(String[] args) {
        System.out.println(media(3, 4));
    }

}
