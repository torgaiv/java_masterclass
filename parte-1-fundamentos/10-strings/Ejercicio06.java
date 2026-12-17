// Ejercicio06.java
/*
 * EJERCICIO 6 · Primera letra en mayúscula               Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve el texto con la primera letra en mayúscula y el resto en minúscula. Si el texto está vacío, devuelve el texto vacío.
 *
 * EJEMPLOS
 *   capitalizar("hOLA") → "Hola"
 *   capitalizar("ana") → "Ana"
 *   capitalizar("") → ""
 *
 * PISTA
 *   substring(0, 1).toUpperCase() + substring(1).toLowerCase()
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static String capitalizar(String texto) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        System.out.println(capitalizar("hOLA"));
    }

}
