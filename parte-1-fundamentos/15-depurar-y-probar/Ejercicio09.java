// Ejercicio09.java
/*
 * EJERCICIO 9 · Los textos que parecen distintos         Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe decir si dos textos son iguales. Con textos creados con new String(...) siempre dice que no, aunque tengan las mismas letras.
 *
 * EJEMPLOS
 *   sonIguales(new String("hola"), new String("hola")) → true
 *
 * PISTA
 *   == compara si son el mismo objeto; para comparar el contenido de dos textos hay otro método.
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static boolean sonIguales(String a, String b) {
        return a == b;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(sonIguales(new String("hola"), new String("hola")));
    }

}
