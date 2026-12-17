// Ejercicio01.java
/*
 * EJERCICIO 1 · Perro hereda de Animal                   Dificultad: ★☆☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Animal ya está escrita (con nombre, getNombre() y hacerSonido(), que devuelve "...").
 *   Escribe la clase Perro, que HEREDA de Animal (extends) y tiene un constructor Perro(String nombre). No hace falta que redefina nada más.
 *
 * EJEMPLOS
 *   new Perro("Rex").getNombre() → "Rex"
 *   new Perro("Rex").hacerSonido() → "..."  (por ahora lo hereda tal cual)
 *
 * PISTA
 *   class Perro extends Animal { Perro(String nombre) { super(nombre); } }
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

class Animal {
    protected String nombre;

    Animal(String nombre) {
        this.nombre = nombre;
    }

    String getNombre() {
        return nombre;
    }

    String hacerSonido() {
        return "...";
    }
}

class Perro /* TODO: añade aquí extends Animal */ {
    // TODO: hereda de Animal y escribe el constructor con super(nombre)
}
