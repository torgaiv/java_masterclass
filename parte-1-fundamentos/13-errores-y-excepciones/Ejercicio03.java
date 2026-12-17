// Ejercicio03.java
/*
 * EJERCICIO 3 · Elemento sin salirse del array           Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el elemento de la posición indicada. Si la posición no existe en el array (negativa o demasiado grande), devuelve -1.
 *   Hazlo capturando ArrayIndexOutOfBoundsException.
 *
 * EJEMPLOS
 *   elementoSeguro({10, 20, 30}, 1) → 20
 *   elementoSeguro({10, 20, 30}, 5) → -1
 *
 * PISTA
 *   try { return numeros[posicion]; } catch (ArrayIndexOutOfBoundsException e) { return -1; }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    static int elementoSeguro(int[] numeros, int posicion) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio03.java
    public static void main(String[] args) {
        System.out.println(elementoSeguro(new int[] {10, 20, 30}, 5));
    }

}
