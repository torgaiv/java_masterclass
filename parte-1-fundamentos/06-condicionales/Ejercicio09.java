// Ejercicio09.java
/*
 * EJERCICIO 9 · Precio de la entrada                     Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Una entrada de cine cuesta 8 €. Los menores de 12 años pagan 5 € y los mayores de 64 años pagan 6 €.
 *   Los miércoles (dia == 3) hay un descuento: todas las entradas cuestan 4 €, sea cual sea la edad.
 *   Devuelve el precio según la edad y el día de la semana (1 = lunes ... 7 = domingo).
 *
 * EJEMPLOS
 *   precioEntrada(30, 5) → 8
 *   precioEntrada(10, 5) → 5
 *   precioEntrada(70, 5) → 6
 *   precioEntrada(30, 3) → 4
 *
 * PISTA
 *   Mira primero si es miércoles; si no, la edad.
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static int precioEntrada(int edad, int dia) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio09.java
    public static void main(String[] args) {
        System.out.println(precioEntrada(30, 5));
    }

}
