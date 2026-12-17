// Ejercicio02.java
import java.util.ArrayList;

/*
 * EJERCICIO 2 · Proyecto 2 · El carrito de la compra     Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Diseña dos clases:
 *       Producto: atributos privados nombre (String) y precio (double); constructor Producto(String nombre, double precio) que lanza IllegalArgumentException si el precio es negativo; getNombre(); getPrecio().
 *       Carrito: lista interna de líneas (producto + cantidad); constructor sin parámetros.
 *              void anadir(Producto p, int cantidad) → añade esa cantidad (lanza IllegalArgumentException si la cantidad es 0 o negativa).
 *              double total() → suma de precio × cantidad de todas las líneas.
 *              int numeroDeArticulos() → suma de todas las cantidades.
 *              void vaciar() → deja el carrito vacío.
 *   Para guardar las líneas puedes crear una tercera clase (por ejemplo Linea) o usar dos listas paralelas: tú decides el diseño.
 *
 * EJEMPLOS
 *   anadir(pan 1.5 ×2) + anadir(leche 1.0 ×3) → total() = 6.0, numeroDeArticulos() = 5
 *
 * PISTA
 *   Una clase Linea con producto y cantidad hace el código más claro que dos listas paralelas.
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

class Producto {
    // TODO: nombre, precio, constructor con validación, getNombre() y getPrecio()
}

class Carrito {
    // TODO: líneas del carrito, anadir(), total(), numeroDeArticulos() y vaciar()
}
