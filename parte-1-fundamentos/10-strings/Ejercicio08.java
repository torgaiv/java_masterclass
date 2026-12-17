// Ejercicio08.java
/*
 * EJERCICIO 8 · ¿Cuántas veces aparece?                  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve cuántas veces aparece un texto (sin solapamientos) dentro de otro.
 *
 * EJEMPLOS
 *   cuantasVeces("abracadabra", "abra") → 2
 *   cuantasVeces("aaaa", "aa") → 2
 *   cuantasVeces("hola", "x") → 0
 *
 * PISTA
 *   indexOf(buscado, desde) devuelve -1 si no está. Cada vez que lo encuentres, cuenta y sigue buscando desde la posición + buscado.length().
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static int cuantasVeces(String texto, String buscado) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(cuantasVeces("abracadabra", "abra"));
    }

}
