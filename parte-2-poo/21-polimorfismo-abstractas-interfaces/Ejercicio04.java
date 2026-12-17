// Ejercicio04.java
import java.util.ArrayList;

/*
 * EJERCICIO 4 · La parcela más grande                    Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase abstracta Parcela y las subclases ParcelaCuadrada y ParcelaRectangular ya están escritas.
 *   Completa el método static masGrande(parcelas), que devuelve la Parcela con mayor área (la primera si hay empate). La lista tendrá al menos una parcela.
 *
 * EJEMPLOS
 *   masGrande([ParcelaCuadrada(2), ParcelaRectangular(3, 4), ParcelaCuadrada(1)]) → la parcela rectangular (área 12)
 *
 * PISTA
 *   Guarda la mejor parcela vista hasta ahora y compara areas con area().
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 4      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio04 {

    static Parcela masGrande(ArrayList<Parcela> parcelas) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

abstract class Parcela {
    abstract double area();
}

class ParcelaCuadrada extends Parcela {
    private double lado;

    ParcelaCuadrada(double lado) {
        this.lado = lado;
    }

    @Override
    double area() {
        return lado * lado;
    }
}

class ParcelaRectangular extends Parcela {
    private double ancho;
    private double alto;

    ParcelaRectangular(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    double area() {
        return ancho * alto;
    }
}
