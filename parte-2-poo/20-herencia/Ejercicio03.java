// Ejercicio03.java
/*
 * EJERCICIO 3 · Empleado: heredar y añadir               Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Persona ya está escrita (nombre, edad, getNombre(), getEdad() y descripcion()).
 *   Escribe la clase Empleado, que hereda de Persona y añade un atributo privado sueldo (double):
 *       Constructor Empleado(String nombre, int edad, double sueldo)     double getSueldo()
 *   Un Empleado también tiene getNombre(), getEdad() y descripcion() sin que los escribas: los hereda.
 *
 * EJEMPLOS
 *   new Empleado("Ana", 30, 1500).getSueldo() → 1500.0
 *   new Empleado("Ana", 30, 1500).descripcion() → "Ana (30 años)"
 *
 * PISTA
 *   El constructor llama primero a super(nombre, edad) y después guarda el sueldo.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 3      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio03 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Persona {
    private String nombre;
    private int edad;

    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    String getNombre() {
        return nombre;
    }

    int getEdad() {
        return edad;
    }

    String descripcion() {
        return nombre + " (" + edad + " años)";
    }
}

class Empleado {
    // TODO: hereda de Persona, atributo sueldo, constructor con super(...) y getSueldo()
}
