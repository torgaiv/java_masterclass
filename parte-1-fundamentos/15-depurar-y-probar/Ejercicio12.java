// Ejercicio12.java
import java.util.ArrayList;

/*
 * EJERCICIO 12 · La media de una lista vacía             Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Debe devolver la media entera (suma / cantidad) de los números de una lista, y 0 si la lista está vacía. Con una lista vacía, el programa se detiene con una excepción.
 *
 * EJEMPLOS
 *   mediaEntera([2, 4, 9]) → 5
 *   mediaEntera([]) → 0
 *
 * PISTA
 *   Dividir un entero entre 0 lanza ArithmeticException. ¿Qué comprobación te falta antes de dividir?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 12      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio12 {

    static int mediaEntera(ArrayList<Integer> numeros) {
        int suma = 0;
        for (int i = 0; i < numeros.size(); i++) {
            suma = suma + numeros.get(i);
        }
        return suma / numeros.size();
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio12.java
    public static void main(String[] args) {
        System.out.println(mediaEntera(new ArrayList<Integer>()));
    }

}
