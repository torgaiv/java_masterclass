// Ejercicio08.java
/*
 * EJERCICIO 8 · Una hora siempre válida                  Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Hora con atributos privados horas y minutos (int), un constructor Hora(int horas, int minutos) que lanza IllegalArgumentException si las horas no están entre 0 y 23 o los minutos entre 0 y 59, y estos métodos:
 *       getHoras(), getMinutos()
 *       Hora masMinutos(int m) → devuelve una Hora NUEVA, m minutos más tarde (pasando de 23:59 a 00:00; m ≥ 0). La original no cambia.
 *       String formato() → "HH:MM" con dos cifras cada una (por ejemplo "07:05").
 *
 * EJEMPLOS
 *   new Hora(23, 50).masMinutos(20).formato() → "00:10"
 *   new Hora(7, 5).formato() → "07:05"
 *
 * PISTA
 *   Pasa todo a minutos: total = (horas * 60 + minutos + m) % (24 * 60). Después horas = total / 60 y minutos = total % 60. String.format("%02d:%02d", ...)
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Hora {
    // TODO: constructor validado, getHoras(), getMinutos(), masMinutos(int) y formato()
}
