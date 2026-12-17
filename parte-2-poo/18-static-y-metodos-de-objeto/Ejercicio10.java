// Ejercicio10.java
import java.util.ArrayList;

/*
 * EJERCICIO 10 · El planeta más lejano                   Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Planeta ya está escrita. Completa el método static masLejano(ArrayList<Planeta> planetas), que devuelve el Planeta más alejado del origen (0, 0). La lista tendrá al menos un planeta; si hay empate, el primero.
 *
 * EJEMPLOS
 *   masLejano([(1,1), (5,0), (2,2)]) → el objeto (5, 0)
 *
 * PISTA
 *   Compara x*x + y*y (no hace falta la raíz cuadrada para comparar distancias).
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 10      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio10 {

    static Planeta masLejano(ArrayList<Planeta> planetas) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Planeta {
    private int x;
    private int y;

    Planeta(int x, int y) {
        this.x = x;
        this.y = y;
    }

    int getX() {
        return x;
    }

    int getY() {
        return y;
    }
}
