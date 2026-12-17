// Ejercicio16.java
/*
 * EJERCICIO 16 · Sumar los argumentos de main            Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Los argumentos del programa llegan al main como un array de textos (String[]). Escribe un método que sume todos los argumentos, que son números enteros escritos como texto.
 *   Para convertir un texto en un entero: Integer.parseInt("42") → 42.
 *
 * EJEMPLOS
 *   sumaArgumentos({"1", "2", "39"}) → 42
 *   sumaArgumentos({}) → 0
 *
 * PISTA
 *   Un for sobre el array y, en cada vuelta, suma Integer.parseInt(argumentos[i]).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 16      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio16 {

    static int sumaArgumentos(String[] argumentos) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio16.java
    public static void main(String[] args) {
        System.out.println(sumaArgumentos(args));
    }

}
