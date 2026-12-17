// Ejercicio05.java
/*
 * EJERCICIO 5 · Tu primera interfaz                      Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la INTERFAZ Volador con un método String volar() y dos clases que la implementan (implements):
 *       Pajaro → volar() devuelve "bate las alas"        Avion → volar() devuelve "despega con motores"
 *   Ninguna de las dos hereda de la otra: lo único que tienen en común es el «contrato» Volador.
 *
 * EJEMPLOS
 *   new Pajaro().volar() → "bate las alas"
 *
 * PISTA
 *   interface Volador { String volar(); }    class Pajaro implements Volador { public String volar() { ... } }   (los métodos de una interfaz son public)
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Volador {
    // TODO: conviértela en una interfaz con el método String volar()
}

class Pajaro {
    // TODO: implementa Volador
}

class Avion {
    // TODO: implementa Volador
}
