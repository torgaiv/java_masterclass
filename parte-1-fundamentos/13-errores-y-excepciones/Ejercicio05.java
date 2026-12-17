// Ejercicio05.java
/*
 * EJERCICIO 5 · Validar una edad                         Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve la edad si es válida (entre 0 y 120, ambas incluidas). Si no lo es, lanza una IllegalArgumentException.
 *
 * EJEMPLOS
 *   edadValida(30) → 30
 *   edadValida(-1) → lanza IllegalArgumentException
 *   edadValida(121) → lanza IllegalArgumentException
 *
 * PISTA
 *   if (edad < 0 || edad > 120) { throw ... }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    static int edadValida(int edad) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio05.java
    public static void main(String[] args) {
        System.out.println(edadValida(-1));
    }

}
