// Ejercicio10.java
/*
 * EJERCICIO 10 · ¿Es primo?                              Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si n es un número primo y false si no lo es.
 *   Un primo es un entero mayor que 1 que solo es divisible entre 1 y entre sí mismo.
 *   Ojo: 0 y 1 NO son primos.
 *
 * EJEMPLOS
 *   esPrimo(29) → true
 *   esPrimo(91) → false     (91 = 7 · 13)
 *   esPrimo(1)  → false
 *
 * PISTA
 *   Prueba a dividir n entre 2, 3, 4... Si alguna división es exacta (n % i == 0), no es primo. Usa una BANDERA boolean.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static boolean esPrimo(int n) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(esPrimo(29));
    }

}
