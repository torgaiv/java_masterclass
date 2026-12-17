// Ejercicio02.java
/*
 * EJERCICIO 2 · Identificadores automáticos              Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Pedido: cada pedido nuevo recibe automáticamente un identificador distinto (1, 2, 3...) sin que se le pase como parámetro.
 *   Necesitas un atributo static (el siguiente número libre) y un atributo normal id (privado) con su getter getId(). Constructor sin parámetros.
 *
 * EJEMPLOS
 *   El primer Pedido creado tiene id 1, el segundo id 2...
 *
 * PISTA
 *   private static int siguiente = 1;   y en el constructor:  id = siguiente;  siguiente++;
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Pedido {
    // TODO: id automático con un contador static
}
