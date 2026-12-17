// Ejercicio09.java
/*
 * EJERCICIO 9 · ¿Está ordenado?                          Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si el array está ordenado de menor a mayor (cada elemento es mayor o igual que el anterior).
 *   Un array vacío o de un solo elemento se considera ordenado.
 *
 * EJEMPLOS
 *   estaOrdenado({1, 2, 2, 5}) → true
 *   estaOrdenado({1, 3, 2}) → false
 *
 * PISTA
 *   Compara cada elemento con el anterior (empieza en i = 1). Si encuentras uno menor, devuelve false.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static boolean estaOrdenado(int[] numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(estaOrdenado(new int[] {1, 2, 2, 5}));
    }

}
