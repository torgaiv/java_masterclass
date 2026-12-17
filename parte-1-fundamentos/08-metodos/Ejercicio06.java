// Ejercicio06.java
/*
 * EJERCICIO 6 · Repetir un carácter                      Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe dos métodos:
 *       repetir(c, veces) → devuelve un texto con el carácter c repetido "veces" veces.
 *       marco(ancho, alto) → (void) muestra un rectángulo hueco: la primera y la última línea son almohadillas, y las de en medio solo tienen # en los bordes.
 *   Usa repetir dentro de marco.
 *
 * EJEMPLOS
 *   repetir('*', 3) → "***"
 *   marco(4, 3) muestra:
 *     ####
 *     #  #
 *     ####
 *
 * PISTA
 *   Para el interior de cada línea intermedia: "#" + repetir(' ', ancho - 2) + "#". Cuidado con ancho o alto menores que 2: en las pruebas solo se usan tamaños de al menos 2.
 *
 * CÓMO SE HACE
 *   Completa los métodos de abajo (cada uno tiene una línea «throw...» que debes borrar).
 *   Puedes llamar de unos a otros: ¡para eso están los métodos auxiliares!
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static String repetir(char c, int veces) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    static void marco(int ancho, int alto) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tus métodos a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        marco(5, 3);
    }

}
