// Ejercicio02.java
/*
 * EJERCICIO 2 · Una clase abstracta: Figura              Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase ABSTRACTA Figura con un método abstracto double area(), y dos subclases:
 *       Circulo (constructor Circulo(double radio))  → area = π · radio²
 *       Triangulo (constructor Triangulo(double base, double altura)) → area = base · altura / 2
 *   No se puede crear un objeto de una clase abstracta.
 *
 * EJEMPLOS
 *   new Circulo(1).area() → 3.141592653589793
 *   new Triangulo(4, 3).area() → 6.0
 *
 * PISTA
 *   abstract class Figura { abstract double area(); }   y   class Circulo extends Figura { ... @Override double area() {...} }
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 2      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio02 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Figura {
    // TODO: hazla abstracta, con un método abstracto area()
}

class Circulo {
    // TODO: hereda de Figura, atributo radio, constructor y area()
}

class Triangulo {
    // TODO: hereda de Figura, atributos base y altura, constructor y area()
}
