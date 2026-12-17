// Ejercicio07.java
/*
 * EJERCICIO 7 · equals de un punto                       Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Pixel (atributos privados x e y, constructor Pixel(int x, int y)) con un método equals(Object otro) que devuelva true si el otro objeto es un Pixel con las mismas coordenadas.
 *   Debe devolver false si el otro objeto es null o no es un Pixel.
 *
 * EJEMPLOS
 *   new Pixel(1, 2).equals(new Pixel(1, 2)) → true
 *   new Pixel(1, 2).equals(new Pixel(2, 1)) → false
 *   new Pixel(1, 2).equals(null) → false
 *
 * PISTA
 *   Pasos: ¿es el mismo objeto? ¿es null o de otra clase (otro.getClass() != getClass())? Si no, haz un casting a Pixel y compara los atributos.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Pixel {
    // TODO: atributos, constructor y equals(Object)
}
