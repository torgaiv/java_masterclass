// Ejercicio03.java
import java.util.ArrayList;

/*
 * EJERCICIO 3 · Proyecto 3 · El banco                    Dificultad: ★★★★★
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Diseña una pequeña jerarquía:
 *       Cuenta (ABSTRACTA): atributo protected saldo (double, empieza en 0); double getSaldo(); void ingresar(double cantidad) (lanza IllegalArgumentException si la cantidad no es positiva); abstract void retirar(double cantidad).
 *       CuentaAhorro extends Cuenta: retirar lanza IllegalStateException si no hay saldo suficiente (nunca queda en negativo).
 *       CuentaCorriente extends Cuenta: constructor CuentaCorriente(double limiteDescubierto); retirar permite que el saldo baje hasta -limiteDescubierto; si se pasa de ese límite lanza IllegalStateException.
 *       Banco: lista de cuentas; void abrir(Cuenta c); double saldoTotal() → suma de los saldos; int cuentasConSaldoNegativo().
 *
 * EJEMPLOS
 *   CuentaCorriente con límite 100: ingresar(50), retirar(120) → saldo -70;  retirar(50) → lanza IllegalStateException
 *
 * PISTA
 *   Con los tipos abstractos, Banco solo conoce Cuenta: no necesita saber si es de ahorro o corriente (polimorfismo).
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
    // TODO: hazla abstracta: saldo protected, getSaldo(), ingresar() y retirar() abstracto
}

class CuentaAhorro {
    // TODO: hereda de Cuenta y escribe retirar()
}

class CuentaCorriente {
    // TODO: hereda de Cuenta, límite de descubierto, constructor y retirar()
}

class Banco {
    // TODO: lista de cuentas, abrir(), saldoTotal() y cuentasConSaldoNegativo()
}
