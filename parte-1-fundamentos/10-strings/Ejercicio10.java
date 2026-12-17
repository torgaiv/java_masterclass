// Ejercicio10.java
/*
 * EJERCICIO 10 · La trampa del == con textos             Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Devuelve true si los dos textos tienen EXACTAMENTE el mismo contenido (distinguiendo mayúsculas).
 *   Con == compararías si son el mismo objeto, no si dicen lo mismo. Las pruebas crean los textos con new String(...) para que lo notes.
 *
 * EJEMPLOS
 *   mismoTexto(new String("hola"), new String("hola")) → true
 *
 * PISTA
 *   Usa .equals(...)
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static boolean mismoTexto(String a, String b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio10.java
    public static void main(String[] args) {
        System.out.println(mismoTexto(new String("hola"), new String("hola")));
    }

}
