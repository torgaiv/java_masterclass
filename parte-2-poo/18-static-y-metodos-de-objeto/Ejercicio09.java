// Ejercicio09.java
/*
 * EJERCICIO 9 · Distancia entre dos puntos               Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Pueblo ya está escrita (con getX() y getY()). Completa el método static distancia(a, b), que recibe dos objetos Pueblo y devuelve la distancia entre ellos (teorema de Pitágoras).
 *
 * EJEMPLOS
 *   distancia(Pueblo(0, 0), Pueblo(3, 4)) → 5.0
 *
 * PISTA
 *   Math.sqrt(dx * dx + dy * dy) con dx = b.getX() - a.getX(), dy igual con Y.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static double distancia(Pueblo a, Pueblo b) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Pueblo {
    private int x;
    private int y;

    Pueblo(int x, int y) {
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
