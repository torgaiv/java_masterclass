// Ejemplo04.java
/*
 * EJEMPLO 4 · Comentarios                                Ya está resuelto
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HACE
 *   Los comentarios son notas para las personas: Java los ignora.
 *     //  comenta desde ahí hasta el final de la línea.
 *     Para comentar varias líneas, se encierran entre barra-asterisco y asterisco-barra (míralo en el código).
 *
 * CÓMO SE EJECUTA
 *   Clic derecho en este archivo → Run Java.   (O en la terminal:  java Ejemplo04.java)
 *
 * PRUEBA TÚ
 *   Quita las dos barras // de la última línea del main y ejecútalo: ahora esa línea sí se muestra.
 */
public class Ejemplo04 {

    public static void main(String[] args) {
        // Esto es un comentario: no se ejecuta.
        System.out.println("Esta línea sí se ve");   // un comentario al final de una línea

        /*
           Esto es un comentario
           de varias líneas.
        */

        // System.out.println("Esta línea no se ve: está comentada");
    }

}
