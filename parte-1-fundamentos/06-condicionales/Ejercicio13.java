// Ejercicio13.java
/*
 * EJERCICIO 13 · Piedra, papel o tijera                  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Recibe la jugada de dos jugadores como texto ("piedra", "papel" o "tijera") y devuelve:
 *       "empate", "gana el jugador 1" o "gana el jugador 2".
 *   Piedra gana a tijera, tijera gana a papel y papel gana a piedra.
 *   Para comparar dos textos NO se usa ==, sino  texto1.equals(texto2)  (el porqué lo verás en el tema 10: Strings).
 *
 * EJEMPLOS
 *   piedraPapelTijera("piedra", "tijera") → "gana el jugador 1"
 *   piedraPapelTijera("papel", "tijera") → "gana el jugador 2"
 *   piedraPapelTijera("papel", "papel") → "empate"
 *
 * PISTA
 *   Primero mira si hay empate; luego enumera los tres casos en los que gana el jugador 1; en cualquier otro caso gana el 2.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 13      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio13 {

    static String piedraPapelTijera(String jugador1, String jugador2) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio13.java
    public static void main(String[] args) {
        System.out.println(piedraPapelTijera("piedra", "tijera"));
    }

}
