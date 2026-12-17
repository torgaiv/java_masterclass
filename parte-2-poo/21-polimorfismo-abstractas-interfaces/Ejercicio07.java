// Ejercicio07.java
/*
 * EJERCICIO 7 · Una interfaz con varias implementaciones  Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la interfaz Descuento con un método double aplicar(double precio) y tres clases que la implementan:
 *       SinDescuento → devuelve el precio tal cual
 *       DescuentoPorcentaje (constructor DescuentoPorcentaje(double porcentaje)) → resta ese porcentaje (por ejemplo, 20 es un 20 %)
 *       DescuentoFijo (constructor DescuentoFijo(double euros)) → resta esa cantidad, pero el precio nunca baja de 0
 *
 * EJEMPLOS
 *   new DescuentoPorcentaje(20).aplicar(50) → 40.0
 *   new DescuentoFijo(10).aplicar(6) → 0.0
 *
 * PISTA
 *   Math.max(0, precio - euros) evita los precios negativos.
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

class Descuento {
    // TODO: conviértela en una interfaz con el método double aplicar(double precio)
}

class SinDescuento {
    // TODO: implementa Descuento
}

class DescuentoPorcentaje {
    // TODO: implementa Descuento
}

class DescuentoFijo {
    // TODO: implementa Descuento
}
