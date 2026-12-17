// Ejercicio08.java
/*
 * EJERCICIO 8 · Tipo de triángulo                        Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Dados los tres lados de un triángulo, devuelve "equilátero" (tres lados iguales), "isósceles" (exactamente dos iguales) o "escaleno" (los tres distintos).
 *   Si alguno de los lados es 0 o negativo, devuelve "no es un triángulo".
 *
 * EJEMPLOS
 *   tipoTriangulo(3, 3, 3) → "equilátero"
 *   tipoTriangulo(3, 3, 5) → "isósceles"
 *   tipoTriangulo(3, 4, 5) → "escaleno"
 *
 * PISTA
 *   Comprueba primero que todos los lados sean positivos. Después: a == b && b == c ...; luego si hay algún par igual (a == b || b == c || a == c).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static String tipoTriangulo(int a, int b, int c) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(tipoTriangulo(3, 3, 5));
    }

}
