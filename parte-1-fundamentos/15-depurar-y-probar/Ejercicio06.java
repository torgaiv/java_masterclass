// Ejercicio06.java
/*
 * EJERCICIO 6 · El intercambio que no intercambia        Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe intercambiar los valores de a y b y devolver el texto  a=<a> b=<b>  con los valores ya intercambiados, pero los dos acaban con el mismo valor.
 *
 * EJEMPLOS
 *   intercambiar(3, 5) → "a=5 b=3"
 *
 * PISTA
 *   Cuando haces  a = b;  el valor original de a se pierde. ¿Dónde lo guardas antes?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static String intercambiar(int a, int b) {
        a = b;
        b = a;
        return "a=" + a + " b=" + b;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(intercambiar(3, 5));
    }

}
