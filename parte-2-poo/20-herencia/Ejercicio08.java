// Ejercicio08.java
/*
 * EJERCICIO 8 · Una cadena de tres niveles               Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe tres clases encadenadas, cada una hereda de la anterior:
 *       Ser (constructor sin parámetros): String quienSoy() → "ser vivo"
 *       Planta extends Ser: sobrescribe quienSoy() → super.quienSoy() + " > planta"
 *       Arbol extends Planta: sobrescribe quienSoy() → super.quienSoy() + " > árbol"
 *
 * EJEMPLOS
 *   new Ser().quienSoy() → "ser vivo"
 *   new Arbol().quienSoy() → "ser vivo > planta > árbol"
 *
 * PISTA
 *   Cada nivel añade su parte llamando a super.quienSoy().
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 8      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio08 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Ser {
    // TODO: método quienSoy()
}

class Planta {
    // TODO: hereda de Ser y sobrescribe quienSoy()
}

class Arbol {
    // TODO: hereda de Planta y sobrescribe quienSoy()
}
