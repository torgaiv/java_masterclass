// Ejercicio07.java
/*
 * EJERCICIO 7 · toString heredado y sobrescrito          Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Figura (atributo protected nombre; constructor Figura(String nombre); toString() → "Figura <nombre>") y la subclase Circulo (constructor Circulo(double radio), nombre "círculo"; atributo radio) que sobrescribe toString() para devolver  "Figura círculo de radio <radio>"  reutilizando super.toString().
 *
 * EJEMPLOS
 *   new Figura("genérica").toString() → "Figura genérica"
 *   new Circulo(2.5).toString() → "Figura círculo de radio 2.5"
 *
 * PISTA
 *   return super.toString() + " de radio " + radio;   (el nombre del círculo es "círculo")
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

class Figura {
    // TODO: atributo nombre, constructor y toString()
}

class Circulo {
    // TODO: hereda de Figura, atributo radio, constructor y toString()
}
