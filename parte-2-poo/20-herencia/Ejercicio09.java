// Ejercicio09.java
/*
 * EJERCICIO 9 · equals heredado y sobrescrito            Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Ciudadano ya está escrita (dni, nombre; getDni()). Escribe la subclase Alumno (constructor Alumno(String dni, String nombre)) que sobrescribe equals(Object): dos alumnos son iguales si tienen el mismo dni (sin importar el nombre).
 *   Si el otro objeto es null o no es un Alumno, el resultado es false.
 *
 * EJEMPLOS
 *   new Alumno("1A", "Ana").equals(new Alumno("1A", "Ana María")) → true
 *   new Alumno("1A", "Ana").equals(new Alumno("2B", "Ana")) → false
 *
 * PISTA
 *   Comprueba otro instanceof Alumno antes de hacer el casting.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Ciudadano {
    protected String dni;
    protected String nombre;

    Ciudadano(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
    }

    String getDni() {
        return dni;
    }
}

class Alumno {
    // TODO: hereda de Ciudadano, constructor y equals(Object)
}
