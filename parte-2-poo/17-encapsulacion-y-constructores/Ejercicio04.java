// Ejercicio04.java
/*
 * EJERCICIO 4 · Constructores sobrecargados              Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Fecha con atributos privados dia, mes y anio (int) y TRES constructores:
 *       Fecha(int dia, int mes, int anio)    Fecha(int dia)  → mes 1 y año 1900    Fecha()  → 1 de enero de 1900
 *   Los constructores más cortos deben llamar al completo con  this(...)  para no repetir código. Añade los getters getDia(), getMes() y getAnio().
 *
 * EJEMPLOS
 *   new Fecha(25, 12, 2023) → 25/12/2023
 *   new Fecha(7) → 7/1/1900
 *   new Fecha() → 1/1/1900
 *
 * PISTA
 *   Fecha(int dia) { this(dia, 1, 1900); }   — this(...) debe ser la PRIMERA línea del constructor.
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

class Fecha {
    // TODO: tres atributos privados, tres constructores encadenados con this(...) y los getters
}
