// Ejercicio01.java
import java.util.ArrayList;

/*
 * EJERCICIO 1 · Polimorfismo: un concierto de animales   Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Las clases Animal, Perro y Gato ya están escritas (hacerSonido() devuelve "...", "Guau" y "Miau").
 *   Completa el método static concierto(animales), que recibe un ArrayList<Animal> y devuelve los sonidos de todos separados por un guion, en orden:  "Guau-Miau-Guau".
 *   Una lista vacía devuelve el texto vacío. Fíjate: tu código solo conoce Animal, y aun así cada animal responde a su manera (polimorfismo).
 *
 * EJEMPLOS
 *   concierto([Perro, Gato, Perro]) → "Guau-Miau-Guau"
 *
 * PISTA
 *   Recorre la lista y llama a animales.get(i).hacerSonido(); cuida de no dejar un guion de más.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 1      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio01 {

    static String concierto(ArrayList<Animal> animales) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Animal {
    String hacerSonido() {
        return "...";
    }
}

class Perro extends Animal {
    @Override
    String hacerSonido() {
        return "Guau";
    }
}

class Gato extends Animal {
    @Override
    String hacerSonido() {
        return "Miau";
    }
}
