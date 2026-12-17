// Ejercicio08.java
/*
 * EJERCICIO 8 · 🚀 Enum con datos: el peso en otro planeta  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Ejercicio de AMPLIACIÓN. El enum Planeta ya guarda la gravedad de cada planeta (en m/s²) y tiene el método getGravedad().
 *   Devuelve cuánto pesaría (en Newtons) una masa en kg en ese planeta: masa × gravedad.
 *
 * EJEMPLOS
 *   pesoEn(Planeta.TIERRA, 10) → 98.0
 *   pesoEn(Planeta.LUNA, 10) → 16.0
 *
 * PISTA
 *   masa * planeta.getGravedad()
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
enum Planeta {
    TIERRA(9.8), MARTE(3.7), LUNA(1.6);

    private final double gravedad;

    Planeta(double gravedad) {
        this.gravedad = gravedad;
    }

    public double getGravedad() {
        return gravedad;
    }
}

public class Ejercicio08 {

    static double pesoEn(Planeta planeta, double masa) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio08.java
    public static void main(String[] args) {
        System.out.println(pesoEn(Planeta.TIERRA, 10));
    }

}
