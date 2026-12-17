// Ejercicio06.java
/*
 * EJERCICIO 6 · Asociación opcional: la mascota (null)   Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Mascota ya está escrita (con getNombre()). Escribe la clase Persona con atributos privados nombre (String) y mascota (Mascota, puede ser null: la persona puede no tener mascota).
 *       Constructor Persona(String nombre)  → sin mascota        void adoptar(Mascota m)
 *       String descripcion() → si tiene mascota: "<nombre> tiene a <nombre de la mascota>"; si no: "<nombre> no tiene mascota"
 *
 * EJEMPLOS
 *   Persona("Ana").descripcion() → "Ana no tiene mascota"
 *   tras adoptar(Mascota("Rex")) → "Ana tiene a Rex"
 *
 * PISTA
 *   Antes de llamar a mascota.getNombre() comprueba si mascota == null, o se producirá un NullPointerException.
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

class Mascota {
    private String nombre;

    Mascota(String nombre) {
        this.nombre = nombre;
    }

    String getNombre() {
        return nombre;
    }
}

class Persona {
    // TODO: atributos nombre y mascota, constructor, adoptar() y descripcion()
}
