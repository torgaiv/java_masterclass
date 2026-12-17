// Ejercicio08.java
/*
 * EJERCICIO 8 · Tu propia excepción                      Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Escribe una excepción propia SaldoInsuficienteException, que hereda de Exception y tiene un constructor SaldoInsuficienteException(String mensaje).
 *   Escribe también la clase Cuenta (atributo privado saldo, constructor Cuenta(double saldoInicial), getSaldo() y retirar(double cantidad) que lanza SaldoInsuficienteException con el mensaje "Saldo insuficiente" si no hay saldo suficiente).
 *   Como Exception es una excepción comprobada, retirar debe declarar  throws SaldoInsuficienteException.
 *
 * EJEMPLOS
 *   new Cuenta(100).retirar(30) → saldo 70
 *   new Cuenta(100).retirar(500) → lanza SaldoInsuficienteException
 *
 * PISTA
 *   class SaldoInsuficienteException extends Exception { SaldoInsuficienteException(String m) { super(m); } }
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

class SaldoInsuficienteException {
    // TODO: hereda de Exception y escribe el constructor con mensaje
}

class Cuenta {
    // TODO: saldo, constructor, getSaldo() y retirar(double) que lanza SaldoInsuficienteException
}
