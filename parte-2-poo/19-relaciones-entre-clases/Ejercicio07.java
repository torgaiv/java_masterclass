// Ejercicio07.java
import java.util.ArrayList;

/*
 * EJERCICIO 7 · Asociación en los dos sentidos           Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Una asociación bidireccional: cada Alumno conoce su Curso y cada Curso conoce a sus alumnos. Escribe las dos clases:
 *       Curso: atributo privado nombre; constructor Curso(String nombre); getNombre(); lista privada de alumnos; int numeroDeAlumnos(); ArrayList<Alumno> getAlumnos()
 *       Alumno: atributos privados nombre y curso (puede ser null); constructor Alumno(String nombre); getNombre(); getCurso(); void matricular(Curso c) → asigna el curso al alumno Y añade al alumno a la lista del curso
 *   Para añadir el alumno a la lista del curso, el Curso necesita un método void anadirAlumno(Alumno a) (que llamará matricular).
 *
 * EJEMPLOS
 *   alumno.matricular(curso) → alumno.getCurso() es el curso, y curso.numeroDeAlumnos() vale 1
 *
 * PISTA
 *   matricular: this.curso = c; c.anadirAlumno(this);   — la palabra this es el propio alumno.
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

class Curso {
    // TODO: atributo nombre, constructor, getNombre(), lista de alumnos, anadirAlumno(), numeroDeAlumnos() y getAlumnos()
}

class Alumno {
    // TODO: atributos nombre y curso, constructor, getNombre(), getCurso() y matricular(Curso)
}
