// Ejercicio01.java
/*
 * EJERCICIO 1 · La suma que se queda corta               Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Este método debe devolver la suma de los números del 1 al n (ambos incluidos), pero da un resultado equivocado.
 *   Ejecuta las pruebas, mira qué valores fallan y encuentra el error. (Pista de depuración: prueba con n = 1 y n = 2 a mano.)
 *
 * EJEMPLOS
 *   sumaHasta(3) → 6
 *   sumaHasta(10) → 55
 *   sumaHasta(1) → 1
 *
 * PISTA
 *   Un clásico error «por uno» (off-by-one): ¿llega el bucle realmente hasta n?
 *
 * CÓMO SE HACE
 *   El método de abajo YA está escrito, pero tiene un error. Encuéntralo y arréglalo.
 *   Ejecuta las pruebas para ver qué casos fallan y usa esa información como pista.
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio01 {

    static int sumaHasta(int n) {
        int suma = 0;
        for (int i = 1; i < n; i++) {
            suma = suma + i;
        }
        return suma;
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio01.java
    public static void main(String[] args) {
        System.out.println(sumaHasta(3));
    }

}
