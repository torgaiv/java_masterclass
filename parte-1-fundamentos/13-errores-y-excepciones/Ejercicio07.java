// Ejercicio07.java
/*
 * EJERCICIO 7 · Sumar una lista de textos                Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Recibes un array de textos. Suma los que sean números enteros válidos e IGNORA los que no lo sean (sin que el programa falle).
 *
 * EJEMPLOS
 *   sumaValidos({"1", "2", "x", "4"}) → 7
 *   sumaValidos({"a", "b"}) → 0
 *
 * PISTA
 *   Dentro del for, un try / catch por cada texto. Si falla, no hagas nada y pasa al siguiente.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static int sumaValidos(String[] textos) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        System.out.println(sumaValidos(new String[] {"1", "2", "x", "4"}));
    }

}
