// Ejercicio04.java
/*
 * EJERCICIO 4 · De minutos a horas y minutos             Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Recibes una duración en minutos y debes devolverla con el formato  H:MM  (los minutos siempre con dos cifras).
 *   Por ejemplo, 135 minutos son 2 horas y 15 minutos.
 *
 * EJEMPLOS
 *   horasYMinutos(135) → "2:15"
 *   horasYMinutos(60)  → "1:00"
 *   horasYMinutos(5)   → "0:05"
 *
 * PISTA
 *   Las horas son minutos / 60 y los minutos que sobran son minutos % 60. Para los dos dígitos, usa String.format("%d:%02d", horas, resto).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static String horasYMinutos(int minutos) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio04.java
    public static void main(String[] args) {
        System.out.println(horasYMinutos(135));
    }

}
