// Ejercicio13.java
/*
 * EJERCICIO 13 · El último carácter                      Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe devolver la última letra de un texto (que no estará vacío), pero el programa se detiene con una excepción.
 *
 * EJEMPLOS
 *   ultimaLetra("hola") → 'a'
 *   ultimaLetra("x") → 'x'
 *
 * PISTA
 *   Las posiciones de un texto empiezan en 0 y llegan hasta length() - 1.
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 13      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio13 {

    static char ultimaLetra(String texto) {
        return texto.charAt(texto.length());
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio13.java
    public static void main(String[] args) {
        System.out.println(ultimaLetra("hola"));
    }

}
