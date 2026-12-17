// Ejercicio09.java
/*
 * EJERCICIO 9 · 🚀 instanceof: acceder a lo específico    Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Ejercicio de AMPLIACIÓN. Las clases Mascota, Cachorro y Gatito ya están escritas; además Cachorro tiene un método propio String buscarHueso().
 *   Completa el método static accion(mascota): si la mascota es un Cachorro devuelve lo que devuelve buscarHueso(); si es un Gatito devuelve "se estira"; y en cualquier otro caso, "nada".
 *
 * EJEMPLOS
 *   accion(un Cachorro) → "encuentra un hueso"
 *   accion(un Gatito) → "se estira"
 *   accion(una Mascota) → "nada"
 *
 * PISTA
 *   if (mascota instanceof Cachorro) { Cachorro c = (Cachorro) mascota; return c.buscarHueso(); } ...
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 9      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio09 {

    static String accion(Mascota mascota) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Mascota {
}

class Cachorro extends Mascota {
    String buscarHueso() {
        return "encuentra un hueso";
    }
}

class Gatito extends Mascota {
}
