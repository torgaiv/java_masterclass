// Ejercicio06.java
/*
 * EJERCICIO 6 · Una jerarquía de vehículos               Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe tres clases:
 *       Vehiculo: atributos protected marca (String) y ruedas (int); constructor Vehiculo(String marca, int ruedas); String descripcion() → "<marca> con <ruedas> ruedas"
 *       Coche extends Vehiculo: constructor Coche(String marca) (siempre 4 ruedas)
 *       Moto extends Vehiculo: constructor Moto(String marca) (siempre 2 ruedas)
 *   Ni Coche ni Moto necesitan sobrescribir descripcion().
 *
 * EJEMPLOS
 *   new Coche("Seat").descripcion() → "Seat con 4 ruedas"
 *   new Moto("Honda").descripcion() → "Honda con 2 ruedas"
 *
 * PISTA
 *   El constructor de Coche solo tiene que hacer  super(marca, 4);
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Vehiculo {
    // TODO: atributos protected, constructor y descripcion()
}

class Coche {
    // TODO: hereda de Vehiculo y escribe el constructor
}

class Moto {
    // TODO: hereda de Vehiculo y escribe el constructor
}
