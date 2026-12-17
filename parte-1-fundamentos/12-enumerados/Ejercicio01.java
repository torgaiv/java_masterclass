// Ejercicio01.java
/*
 * EJERCICIO 1 · ¿Qué hago con el semáforo?               Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   El enum Semaforo ya está declarado arriba. Devuelve la acción que corresponde a cada color:
 *       ROJO → "parar"     AMARILLO → "precaución"     VERDE → "avanzar"
 *
 * EJEMPLOS
 *   accion(Semaforo.ROJO) → "parar"
 *   accion(Semaforo.VERDE) → "avanzar"
 *
 * PISTA
 *   Un switch sobre el enum. Dentro de los case se escribe solo el nombre: case ROJO:
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
enum Semaforo {
    ROJO, AMARILLO, VERDE
}

public class Ejercicio01 {

    static String accion(Semaforo color) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio01.java
    public static void main(String[] args) {
        System.out.println(accion(Semaforo.ROJO));
    }

}
