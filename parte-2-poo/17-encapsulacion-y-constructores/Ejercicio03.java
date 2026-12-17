// Ejercicio03.java
/*
 * EJERCICIO 3 · Constructor que valida                   Dificultad: ★★★☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe la clase Cuenta con un atributo privado saldo (double) y:
 *       Un constructor Cuenta(double saldoInicial) que lanza IllegalArgumentException si el saldo inicial es negativo.
 *       getSaldo(), ingresar(double) (suma) y retirar(double): si no hay saldo suficiente lanza IllegalStateException y no cambia el saldo.
 *
 * EJEMPLOS
 *   new Cuenta(100): retirar(30) → saldo 70
 *   new Cuenta(-5) → lanza IllegalArgumentException
 *   retirar(500) con saldo 70 → lanza IllegalStateException
 *
 * PISTA
 *   Un constructor que lanza una excepción impide que exista un objeto en un estado inválido.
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

class Cuenta {
    // TODO: saldo privado, constructor con validación, getSaldo(), ingresar() y retirar()
}
