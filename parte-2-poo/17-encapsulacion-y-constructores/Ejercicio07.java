// Ejercicio07.java
/*
 * EJERCICIO 7 · El coche que acelera                     Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Coche con un atributo privado velocidad (int, empieza en 0) y los métodos getVelocidad(), acelerar(int km) y frenar(int km).
 *       La velocidad nunca puede superar 200 ni bajar de 0: si al acelerar se pasaría de 200, se queda en 200; si al frenar bajaría de 0, se queda en 0.
 *       En lugar de un setter general, el objeto solo permite cambiar la velocidad con esas dos operaciones (así protege su estado).
 *
 * EJEMPLOS
 *   acelerar(120) → 120;  acelerar(120) → 200;  frenar(500) → 0
 *
 * PISTA
 *   Math.min(200, velocidad + km) y Math.max(0, velocidad - km).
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

class Coche {
    // TODO: velocidad privada, getVelocidad(), acelerar() y frenar()
}
