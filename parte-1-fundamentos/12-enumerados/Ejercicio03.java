// Ejercicio03.java
/*
 * EJERCICIO 3 · ¿Es fin de semana?                       Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si el día es sábado o domingo.
 *
 * EJEMPLOS
 *   esFinDeSemana(Dia.SABADO) → true
 *   esFinDeSemana(Dia.MARTES) → false
 *
 * PISTA
 *   dia == Dia.SABADO || dia == Dia.DOMINGO   (los enum se comparan con ==)
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
enum Dia {
    LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
}

public class Ejercicio03 {

    static boolean esFinDeSemana(Dia dia) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio03.java
    public static void main(String[] args) {
        System.out.println(esFinDeSemana(Dia.SABADO));
    }

}
