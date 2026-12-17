// Ejercicio06.java
import java.util.ArrayList;

/*
 * EJERCICIO 6 · Hacer volar a todos                      Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La interfaz ObjetoVolador y las clases Mosca y Helicoptero ya están escritas.
 *   Completa el método static despegarTodos(voladores), que recibe un ArrayList<ObjetoVolador> y devuelve todos los textos de volar() unidos con " / ".
 *
 * EJEMPLOS
 *   despegarTodos([Mosca, Helicoptero]) → "bate las alas / despega con motores"
 *
 * PISTA
 *   Variable de tipo interfaz: ObjetoVolador v = voladores.get(i);   v.volar()
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static String despegarTodos(ArrayList<ObjetoVolador> voladores) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

interface ObjetoVolador {
    String volar();
}

class Mosca implements ObjetoVolador {
    public String volar() {
        return "bate las alas";
    }
}

class Helicoptero implements ObjetoVolador {
    public String volar() {
        return "despega con motores";
    }
}
