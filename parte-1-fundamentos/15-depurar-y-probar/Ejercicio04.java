// Ejercicio04.java
/*
 * EJERCICIO 4 · El máximo que nunca es negativo          Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe devolver el mayor número de un array (con al menos un elemento), pero con algunos arrays devuelve un valor que ni siquiera está en él.
 *
 * EJEMPLOS
 *   maximo({3, 9, 2}) → 9
 *   maximo({-5, -2, -8}) → -2
 *
 * PISTA
 *   ¿Con qué valor empieza la variable «max»? ¿Qué pasa si todos los números son negativos?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static int maximo(int[] numeros) {
        int max = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
        }
        return max;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(maximo(new int[] {-5, -2, -8}));
    }

}
