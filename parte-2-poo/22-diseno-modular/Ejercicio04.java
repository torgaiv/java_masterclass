// Ejercicio04.java
import java.util.ArrayList;

/*
 * EJERCICIO 4 · Proyecto 4 · El aparcamiento             Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Parking, que guarda las matrículas (String) de los coches aparcados:
 *       Constructor Parking(int capacidad) → lanza IllegalArgumentException si la capacidad es 0 o negativa.
 *       boolean entrar(String matricula) → aparca el coche si hay sitio y no está ya dentro; devuelve true si ha entrado.
 *       boolean salir(String matricula) → saca el coche si está dentro; devuelve true si ha salido.
 *       boolean estaDentro(String matricula)        int plazasLibres()        boolean estaLleno()
 *
 * EJEMPLOS
 *   Parking(2): entrar("A") → true; entrar("A") → false (ya está); entrar("B") → true; entrar("C") → false (lleno); plazasLibres() → 0
 *
 * PISTA
 *   Una lista de String interna (ArrayList<String>) con contains, add y remove.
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

class Parking {
    // TODO: capacidad, lista de matrículas, constructor y los métodos pedidos
}
