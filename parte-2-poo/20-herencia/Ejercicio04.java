// Ejercicio04.java
/*
 * EJERCICIO 4 · Llamar al método de la superclase (super)  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Socio ya está escrita. Escribe la clase Directivo, que hereda de Socio (constructor Directivo(String nombre, int edad)) y SOBRESCRIBE descripcion() para que devuelva lo mismo que Socio más el texto " [directivo]".
 *   No copies el código de Socio: llama a super.descripcion().
 *
 * EJEMPLOS
 *   new Directivo("Eva", 45).descripcion() → "Eva (45 años) [directivo]"
 *
 * PISTA
 *   return super.descripcion() + " [directivo]";
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Socio {
    private String nombre;
    private int edad;

    Socio(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    String getNombre() {
        return nombre;
    }

    int getEdad() {
        return edad;
    }

    String descripcion() {
        return nombre + " (" + edad + " años)";
    }
}

class Directivo {
    // TODO: hereda de Socio, constructor y descripcion() que usa super.descripcion()
}
