// Ejercicio05.java
/*
 * EJERCICIO 5 · Las vocales que se escapan               Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe contar las vocales de un texto, sean mayúsculas o minúsculas, pero algunas no las cuenta.
 *
 * EJEMPLOS
 *   contarVocales("Hola") → 2
 *   contarVocales("AEIOU") → 5
 *
 * PISTA
 *   ¿Qué letras estás comparando? «A» y «a» son caracteres distintos.
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static int contarVocales(String texto) {
        int contador = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }
        return contador;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        System.out.println(contarVocales("AEIOU"));
    }

}
