// Ejercicio04.java
/*
 * EJERCICIO 4 · Tipo de entrada y su precio              Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   El enum Entrada ya está declarado arriba. Devuelve su precio en euros: NORMAL 10, REDUCIDA 6, GRATIS 0.
 *
 * EJEMPLOS
 *   precio(Entrada.NORMAL) → 10
 *   precio(Entrada.GRATIS) → 0
 *
 * PISTA
 *   switch (tipo) { case NORMAL: return 10; ... }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
enum Entrada {
    NORMAL, REDUCIDA, GRATIS
}

public class Ejercicio04 {

    static int precio(Entrada tipo) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(precio(Entrada.NORMAL));
    }

}
