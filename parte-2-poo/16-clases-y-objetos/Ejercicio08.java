// Ejercicio08.java
/*
 * EJERCICIO 8 · Copia frente a alias                     Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Marcador ya está escrita. Completa el método static copiar(original), que devuelve un Marcador NUEVO con el mismo valor que el original.
 *   Fíjate en la diferencia: con  Marcador b = a;  los dos nombres apuntan al MISMO objeto (alias). Aquí quieres un objeto distinto que solo tenga el mismo valor.
 *
 * EJEMPLOS
 *   copiar(marcador de valor 4) → otro marcador con valor 4; si luego cambias uno, el otro no cambia
 *
 * PISTA
 *   Crea un objeto con new Marcador(), copia el atributo valor y devuélvelo.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    static Marcador copiar(Marcador original) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Marcador {
    int valor;
}
