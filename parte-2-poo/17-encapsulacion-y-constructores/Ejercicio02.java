// Ejercicio02.java
/*
 * EJERCICIO 2 · Un setter que valida                     Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Alumno con un atributo PRIVADO nota (double), que empieza en 0, y los métodos:
 *       double getNota()      void setNota(double nota)
 *   setNota solo acepta notas entre 0 y 10 (ambas incluidas). Si la nota no es válida, debe lanzar una IllegalArgumentException y NO cambiar la nota.
 *
 * EJEMPLOS
 *   setNota(7.5) → la nota pasa a ser 7.5
 *   setNota(11) → lanza IllegalArgumentException (la nota sigue como estaba)
 *
 * PISTA
 *   if (nota < 0 || nota > 10) { throw new IllegalArgumentException("..."); }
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

class Alumno {
    // TODO: atributo privado nota, getNota() y setNota(double) con validación
}
