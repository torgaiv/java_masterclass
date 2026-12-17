// Ejercicio01.java
import java.util.ArrayList;

/*
 * EJERCICIO 1 · Proyecto 1 · La biblioteca               Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Diseña dos clases que colaboran entre sí:
 *       Libro: atributos privados titulo (String) y prestado (boolean, empieza en false).
 *              Constructor Libro(String titulo); getTitulo(); isPrestado(); void prestar(); void devolver().
 *       Biblioteca: guarda una lista (ArrayList<Libro>) privada de libros; constructor sin parámetros.
 *              void anadir(String titulo) → crea un libro nuevo con ese título y lo guarda.
 *              boolean prestar(String titulo) → presta el libro SI existe y NO está ya prestado; devuelve true si lo ha prestado.
 *              boolean devolver(String titulo) → devuelve el libro SI existe y está prestado; devuelve true si lo ha devuelto.
 *              int disponibles() → cuántos libros no están prestados.
 *
 * EJEMPLOS
 *   anadir("Quijote"); prestar("Quijote") → true; prestar("Quijote") → false; disponibles() → 0; devolver("Quijote") → true
 *
 * PISTA
 *   Un método privado auxiliar en Biblioteca, como  private Libro buscar(String titulo)  (devuelve null si no existe), simplifica prestar y devolver.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio01 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Libro {
    // TODO: titulo, prestado, constructor, getTitulo(), isPrestado(), prestar() y devolver()
}

class Biblioteca {
    // TODO: lista de libros, anadir(), prestar(), devolver() y disponibles()
}
