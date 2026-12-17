// Ejercicio07.java
/*
 * EJERCICIO 7 · El factorial que se desborda             Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe devolver el factorial de n (n! = 1 · 2 · ... · n), pero para números un poco grandes devuelve valores absurdos, incluso negativos.
 *   Los factoriales crecen muy deprisa: 13! ya no cabe en un int.
 *
 * EJEMPLOS
 *   factorial(5) → 120
 *   factorial(12) → 479001600
 *   factorial(15) → 1307674368000
 *
 * PISTA
 *   El método devuelve un long, pero ¿de qué tipo es la variable donde se acumula el producto?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static long factorial(int n) {
        int resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado = resultado * i;
        }
        return resultado;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        System.out.println(factorial(15));
    }

}
