// Ejercicio02.java
/*
 * EJERCICIO 2 · Sobrescribir un método (@Override)       Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Mascota ya está escrita. Escribe dos subclases que SOBRESCRIBAN hacerSonido():
 *       Cachorro (constructor Cachorro(String nombre)) → "Guau"        Gato (constructor Gato(String nombre)) → "Miau"
 *
 * EJEMPLOS
 *   new Cachorro("Rex").hacerSonido() → "Guau"
 *   new Gato("Tom").hacerSonido() → "Miau"
 *
 * PISTA
 *   Añade @Override encima del método: si te equivocas en el nombre, el compilador te avisará.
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

class Mascota {
    protected String nombre;

    Mascota(String nombre) {
        this.nombre = nombre;
    }

    String getNombre() {
        return nombre;
    }

    String hacerSonido() {
        return "...";
    }
}

class Cachorro {
    // TODO: hereda de Mascota, constructor y hacerSonido()
}

class Gato {
    // TODO: hereda de Mascota, constructor y hacerSonido()
}
