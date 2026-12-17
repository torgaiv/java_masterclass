// Ejercicio10.java
/*
 * EJERCICIO 10 · El contador de cifras que no termina    Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe devolver cuántas cifras tiene un número entero positivo, pero con cualquier número el programa se queda «colgado» (bucle infinito).
 *   Las pruebas lo cortan a los 3 segundos y te avisan con el símbolo ∞.
 *
 * EJEMPLOS
 *   contarCifras(1234) → 4
 *   contarCifras(7) → 1
 *
 * PISTA
 *   En un while hay que asegurarse de que la variable de la condición CAMBIA en cada vuelta hasta que deje de cumplirse.
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static int contarCifras(int n) {
        int cifras = 0;
        while (n > 0) {
            cifras++;
        }
        return cifras;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(contarCifras(1234));
    }

}
