// Ejemplo05.java
/*
 * EJEMPLO 5 · print y println                            Ya está resuelto
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HACE
 *   System.out.print (sin «ln») escribe el texto pero NO salta de línea: lo siguiente sale a continuación.
 *   System.out.println escribe el texto y SÍ salta de línea («ln» viene de line, línea).
 *
 * CÓMO SE EJECUTA
 *   Clic derecho en este archivo → Run Java.   (O en la terminal:  java Ejemplo05.java)
 *
 * PRUEBA TÚ
 *   Cambia el último print por println y mira la diferencia.
 */
public class Ejemplo05 {

    public static void main(String[] args) {
        System.out.print("Hola, ");
        System.out.print("¿qué ");
        System.out.println("tal?");
        System.out.println("Esto sale en una línea nueva.");
    }

}
