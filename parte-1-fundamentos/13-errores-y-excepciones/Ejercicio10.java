// Ejercicio10.java
/*
 * EJERCICIO 10 · finally: contar los intentos            Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Cada vez que se llama al método con un texto, hay que intentar convertirlo con Integer.parseInt. Devuelve el texto  "ok"  si se pudo convertir o  "error"  si no.
 *   Además, antes de devolver, siempre (en un bloque finally) hay que escribir por pantalla la línea  fin  — tanto si hubo error como si no.
 *   Ejemplo: para "12" muestra  fin  y devuelve "ok". Para "ab" muestra  fin  y devuelve "error".
 *
 * EJEMPLOS
 *   procesar("12") → muestra "fin", devuelve "ok"
 *   procesar("ab") → muestra "fin", devuelve "error"
 *
 * PISTA
 *   try { Integer.parseInt(texto); return "ok"; } catch (NumberFormatException e) { return "error"; } finally { System.out.println("fin"); }
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static String procesar(String texto) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(procesar("12"));
    }

}
