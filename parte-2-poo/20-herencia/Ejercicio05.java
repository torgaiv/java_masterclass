// Ejercicio05.java
/*
 * EJERCICIO 5 · Sueldo con extra según el puesto         Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Trabajador ya está escrita (nombre y sueldo base; método double calcularSueldo(), que devuelve el sueldo base).
 *   Escribe la subclase Gerente (constructor Gerente(String nombre, double sueldoBase, double bonus)) que sobrescribe calcularSueldo() para devolver sueldo base + bonus.
 *
 * EJEMPLOS
 *   new Trabajador("Ana", 1000).calcularSueldo() → 1000.0
 *   new Gerente("Eva", 2000, 500).calcularSueldo() → 2500.0
 *
 * PISTA
 *   El atributo sueldoBase del Trabajador es protected: la subclase puede usarlo directamente.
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

class Trabajador {
    protected String nombre;
    protected double sueldoBase;

    Trabajador(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    double calcularSueldo() {
        return sueldoBase;
    }
}

class Gerente {
    // TODO: hereda de Trabajador, atributo bonus, constructor y calcularSueldo()
}
