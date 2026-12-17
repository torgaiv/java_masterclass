// Ejercicio08.java
/*
 * EJERCICIO 8 · La suma que se sale del array            Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe sumar todos los elementos de un array, pero el programa se detiene con una excepción al ejecutarse.
 *   Lee el mensaje de la excepción en el resultado de las pruebas: dice qué posición ha intentado leer.
 *
 * EJEMPLOS
 *   sumaArray({1, 2, 3}) → 6
 *
 * PISTA
 *   Un array de longitud 3 tiene las posiciones 0, 1 y 2. ¿Hasta dónde llega el bucle?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static int sumaArray(int[] numeros) {
        int suma = 0;
        for (int i = 0; i <= numeros.length; i++) {
            suma = suma + numeros[i];
        }
        return suma;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(sumaArray(new int[] {1, 2, 3}));
    }

}
