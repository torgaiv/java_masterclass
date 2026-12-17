// Ejercicio03.java
import java.util.ArrayList;

/*
 * EJERCICIO 3 · Agregación: despedir y buscar            Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Futbolista ya está escrita. Escribe la clase Plantilla con una lista privada de futbolistas (vacía al empezar) y los métodos:
 *       void fichar(Futbolista j)
 *       boolean despedir(String nombre) → quita al primer futbolista con ese nombre; devuelve true si lo encontró y false si no
 *       Futbolista goleador() → el futbolista con más goles (el primero si hay empate); devuelve null si la plantilla está vacía
 *
 * EJEMPLOS
 *   despedir("Ana") → true (y ya no está);  despedir("Zoe") → false;  goleador() → el de más goles
 *
 * PISTA
 *   Para despedir, recorre la lista y usa remove(i) con el índice cuando getNombre().equals(nombre).
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Futbolista {
    private String nombre;
    private int goles;

    Futbolista(String nombre, int goles) {
        this.nombre = nombre;
        this.goles = goles;
    }

    String getNombre() {
        return nombre;
    }

    int getGoles() {
        return goles;
    }
}

class Plantilla {
    // TODO: lista de futbolistas y los métodos fichar(), despedir() y goleador()
}
