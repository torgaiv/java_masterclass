// Ejercicio01.java
/*
 * EJERCICIO 1 · Asociación: un libro y su autor          Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Autor ya está escrita (nombre y getNombre()). Escribe la clase Libro con atributos privados titulo (String) y autor (Autor), un constructor Libro(String titulo, Autor autor) y los métodos getTitulo(), getAutor() y
 *       String descripcion() → "<título>, de <nombre del autor>"
 *
 * EJEMPLOS
 *   new Libro("Platero y yo", new Autor("Juan Ramón Jiménez")).descripcion() → "Platero y yo, de Juan Ramón Jiménez"
 *
 * PISTA
 *   Un atributo puede ser de otra clase: private Autor autor;  y la navegación es  autor.getNombre()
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

class Autor {
    private String nombre;

    Autor(String nombre) {
        this.nombre = nombre;
    }

    String getNombre() {
        return nombre;
    }
}

class Libro {
    // TODO: atributos titulo y autor, constructor, getters y descripcion()
}
