// Ejercicio03.java
import java.util.ArrayList;

/*
 * EJERCICIO 3 · Sumar las áreas de una lista de figuras  Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase abstracta Forma y las subclases Cuadrado y Rectangulo ya están escritas.
 *   Completa el método static areaTotal(figuras), que recibe un ArrayList<Forma> y devuelve la suma de las áreas de todas ellas.
 *
 * EJEMPLOS
 *   areaTotal([Cuadrado(2), Rectangulo(3, 4)]) → 16.0
 *
 * PISTA
 *   No importa si es un Cuadrado o un Rectangulo: sobre una Forma siempre puedes llamar a area().
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    static double areaTotal(ArrayList<Forma> figuras) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

abstract class Forma {
    abstract double area();
}

class Cuadrado extends Forma {
    private double lado;

    Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    double area() {
        return lado * lado;
    }
}

class Rectangulo extends Forma {
    private double ancho;
    private double alto;

    Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    double area() {
        return ancho * alto;
    }
}
