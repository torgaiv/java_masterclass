// Ejercicio07.java
/*
 * EJERCICIO 7 · Referencias: modificar un objeto que te pasan  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Cuentapasos ya está escrita (abajo). Completa el método static sumarVarios(cuentapasos, veces), que debe sumar 1 al valor del cuentapasos "veces" veces.
 *   Como los objetos se pasan por referencia, al modificar el cuentapasos dentro del método, cambia también el objeto original. El método no devuelve nada (void).
 *
 * EJEMPLOS
 *   con un cuentapasos de valor 5: sumarVarios(cuentapasos, 3) → el cuentapasos pasa a valer 8
 *
 * PISTA
 *   Un for que haga cuentapasos.valor++ en cada vuelta.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static void sumarVarios(Cuentapasos cuentapasos, int veces) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Cuentapasos {
    int valor;
}
