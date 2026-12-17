// Ejercicio12.java
/*
 * EJERCICIO 12 · Cifrado César                           Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Cifra un texto desplazando cada letra MINÚSCULA de la "a" a la "z" un número de posiciones hacia delante (al llegar a la z se vuelve a la a).
 *   Los demás caracteres (espacios, números, mayúsculas...) se dejan igual.
 *
 * EJEMPLOS
 *   cesar("abc", 1) → "bcd"
 *   cesar("xyz", 3) → "abc"
 *   cesar("hola mundo", 0) → "hola mundo"
 *
 * PISTA
 *   Para cada letra: (letra - 'a' + desplazamiento) % 26 + 'a', y luego un casting a (char).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 12      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio12 {

    static String cesar(String texto, int desplazamiento) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio12.java
    public static void main(String[] args) {
        System.out.println(cesar("xyz", 3));
    }

}
