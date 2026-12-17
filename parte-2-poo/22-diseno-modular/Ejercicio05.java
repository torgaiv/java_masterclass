// Ejercicio05.java
import java.util.ArrayList;

/*
 * EJERCICIO 5 · Proyecto 5 · Notas de un grupo           Dificultad: ★★★★★
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   El enum Calificacion ya está escrito (SUSPENSO, APROBADO, NOTABLE, SOBRESALIENTE). Escribe dos clases:
 *       Alumno: atributo privado nombre y lista de notas (ArrayList<Double>); constructor Alumno(String nombre); getNombre();
 *              void anadirNota(double nota) → lanza IllegalArgumentException si la nota no está entre 0 y 10;
 *              double media() → la media de sus notas (0 si no tiene ninguna);
 *              Calificacion calificacion() → según la media: menos de 5 SUSPENSO, de 5 a menos de 7 APROBADO, de 7 a menos de 9 NOTABLE, 9 o más SOBRESALIENTE.
 *       Grupo: lista de alumnos; void anadir(Alumno a); Alumno mejor() → el de mayor media (el primero si hay empate; null si el grupo está vacío); int aprobados() → cuántos tienen una media de 5 o más.
 *
 * EJEMPLOS
 *   Ana con notas 8 y 10 → media 9.0 → SOBRESALIENTE
 *
 * PISTA
 *   Divide el problema: primero Alumno completo (con sus pruebas), luego Grupo, que usa media() de cada alumno.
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

enum Calificacion {
    SUSPENSO, APROBADO, NOTABLE, SOBRESALIENTE
}

class Alumno {
    // TODO: nombre, notas, constructor, getNombre(), anadirNota(), media() y calificacion()
}

class Grupo {
    // TODO: lista de alumnos, anadir(), mejor() y aprobados()
}
