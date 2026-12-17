// Pruebas.java  ·  Tema 7: Bucles
//
//   Cómo se usa (desde una terminal abierta en ESTA carpeta):
//
//       java Pruebas.java              → prueba todos los ejercicios y muestra el resultado
//       java Pruebas.java 3            → prueba solo el ejercicio 3 (con todos los detalles)
//       java Pruebas.java 3 5 8        → prueba solo esos ejercicios
//
//   Cada ejercicio se compila y se prueba POR SEPARADO: si uno no compila o se queda en un
//   bucle infinito, los demás siguen funcionando.
//
//   Lo que ves aquí abajo son las comprobaciones. Léelas si un ejercicio falla: te dicen
//   exactamente qué valores se prueban. (El código que hace funcionar todo esto está en Motor.java.)

public class Pruebas extends Motor {

    public static void main(String[] args) {
        ejecutar("TEMA 7 · BUCLES", Pruebas.class, args);
    }

    @Titulo("Suma del 1 al n")
    static void ejercicio01() {
        igual(15, llamar("sumaHasta", 5));
        igual(1, llamar("sumaHasta", 1));
        igual(0, llamar("sumaHasta", 0));
        igual(55, llamar("sumaHasta", 10));
        igual(5050, llamar("sumaHasta", 100));
    }

    @Titulo("Contar los pares")
    static void ejercicio02() {
        igual(5, llamar("contarPares", 10));
        igual(3, llamar("contarPares", 7));
        igual(0, llamar("contarPares", 1));
        igual(0, llamar("contarPares", 0));
        igual(1, llamar("contarPares", 2));
        igual(50, llamar("contarPares", 100));
    }

    @Titulo("Cuenta atrás")
    static void ejercicio03() {
        igualTexto("3\n2\n1\n¡Despegue!", salida("cuentaAtras", 3));
        igualTexto("1\n¡Despegue!", salida("cuentaAtras", 1));
        igualTexto("¡Despegue!", salida("cuentaAtras", 0));
        igualTexto("5\n4\n3\n2\n1\n¡Despegue!", salida("cuentaAtras", 5));
    }

    @Titulo("Tabla de multiplicar")
    static void ejercicio04() {
        igualTexto("2 x 1 = 2\n2 x 2 = 4\n2 x 3 = 6\n2 x 4 = 8\n2 x 5 = 10\n"
                + "2 x 6 = 12\n2 x 7 = 14\n2 x 8 = 16\n2 x 9 = 18\n2 x 10 = 20", salida("tablaDelNumero", 2));

        StringBuilder esperado = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            esperado.append("7 x ").append(i).append(" = ").append(7 * i).append("\n");
        }
        igualTexto(esperado.toString(), salida("tablaDelNumero", 7));
        igualTexto("0 x 1 = 0\n0 x 2 = 0\n0 x 3 = 0\n0 x 4 = 0\n0 x 5 = 0\n"
                + "0 x 6 = 0\n0 x 7 = 0\n0 x 8 = 0\n0 x 9 = 0\n0 x 10 = 0", salida("tablaDelNumero", 0));
    }

    @Titulo("Potencia sin Math.pow")
    static void ejercicio05() {
        igual(1024L, llamar("potencia", 2, 10));
        igual(1L, llamar("potencia", 5, 0));
        igual(81L, llamar("potencia", 3, 4));
        igual(7L, llamar("potencia", 7, 1));
        igual(0L, llamar("potencia", 0, 5));
        igual(1099511627776L, llamar("potencia", 2, 40));
        igual(1000000000000000000L, llamar("potencia", 10, 18));
    }

    @Titulo("Factorial")
    static void ejercicio06() {
        igual(120L, llamar("factorial", 5));
        igual(1L, llamar("factorial", 0));
        igual(1L, llamar("factorial", 1));
        igual(6L, llamar("factorial", 3));
        igual(3628800L, llamar("factorial", 10));
        igual(2432902008176640000L, llamar("factorial", 20));
    }

    @Titulo("Contar dígitos")
    static void ejercicio07() {
        igual(4, llamar("contarDigitos", 1234));
        igual(1, llamar("contarDigitos", 7));
        igual(1, llamar("contarDigitos", 0));
        igual(2, llamar("contarDigitos", 10));
        igual(2, llamar("contarDigitos", 99));
        igual(6, llamar("contarDigitos", 999999));
        igual(7, llamar("contarDigitos", 1000000));
        igual(10, llamar("contarDigitos", 2147483647));
    }

    @Titulo("Suma de las cifras")
    static void ejercicio08() {
        igual(10, llamar("sumaDeDigitos", 1234));
        igual(5, llamar("sumaDeDigitos", 5));
        igual(0, llamar("sumaDeDigitos", 0));
        igual(1, llamar("sumaDeDigitos", 1000));
        igual(45, llamar("sumaDeDigitos", 99999));
        igual(46, llamar("sumaDeDigitos", 2147483647));
    }

    @Titulo("Dar la vuelta a un número")
    static void ejercicio09() {
        igual(4321, llamar("invertirNumero", 1234));
        igual(21, llamar("invertirNumero", 120));
        igual(5, llamar("invertirNumero", 5));
        igual(21, llamar("invertirNumero", 12));
        igual(1, llamar("invertirNumero", 1000));
        igual(909, llamar("invertirNumero", 909));
        igual(0, llamar("invertirNumero", 0));
    }

    @Titulo("¿Es primo?")
    static void ejercicio10() {
        falso(llamar("esPrimo", 0));
        falso(llamar("esPrimo", 1));
        verdadero(llamar("esPrimo", 2));
        verdadero(llamar("esPrimo", 3));
        falso(llamar("esPrimo", 4));
        falso(llamar("esPrimo", 9));
        verdadero(llamar("esPrimo", 29));
        falso(llamar("esPrimo", 91));
        verdadero(llamar("esPrimo", 97));
        verdadero(llamar("esPrimo", 7919));
        falso(llamar("esPrimo", 7917));
        verdadero(llamar("esPrimo", 1000003));
    }

    @Titulo("Máximo común divisor")
    static void ejercicio11() {
        igual(6, llamar("mcd", 12, 18));
        igual(1, llamar("mcd", 7, 13));
        igual(25, llamar("mcd", 100, 75));
        igual(5, llamar("mcd", 5, 0));
        igual(9, llamar("mcd", 0, 9));
        igual(6, llamar("mcd", 48, 18));
        igual(17, llamar("mcd", 17, 17));
    }

    @Titulo("Triángulo de asteriscos")
    static void ejercicio12() {
        igualTexto("*\n**\n***", salida("triangulo", 3));
        igualTexto("*", salida("triangulo", 1));
        igualTexto("", salida("triangulo", 0));
        igualTexto("*\n**\n***\n****\n*****", salida("triangulo", 5));
    }

    @Titulo("Media hasta encontrar un 0")
    static void ejercicio13() {
        igual(5.0, llamar("mediaHastaCero", teclado("4 6 0")));
        igual(10.0, llamar("mediaHastaCero", teclado("10 0")));
        igual(0.0, llamar("mediaHastaCero", teclado("0")));
        igual(2.5, llamar("mediaHastaCero", teclado("1 2 3 4 0")));
        igual(1.0, llamar("mediaHastaCero", teclado("3 -1 0 77")));
        igual(0.0, llamar("mediaHastaCero", teclado("0 5 6 7")));
    }

    @Titulo("Pedir un número en rango")
    static void ejercicio14() {
        igual(5, llamar("leerEnteroEnRango", teclado("5"), 1, 10));
        igual(8, llamar("leerEnteroEnRango", teclado("15 -3 8"), 1, 10));
        igual(10, llamar("leerEnteroEnRango", teclado("11 10"), 1, 10));
        igual(1, llamar("leerEnteroEnRango", teclado("0 0 0 0 1"), 1, 5));
        igual(-5, llamar("leerEnteroEnRango", teclado("-9 -5"), -5, 5));
    }

    @Titulo("Fibonacci")
    static void ejercicio15() {
        igual(0L, llamar("fibonacci", 0));
        igual(1L, llamar("fibonacci", 1));
        igual(1L, llamar("fibonacci", 2));
        igual(55L, llamar("fibonacci", 10));
        igual(6765L, llamar("fibonacci", 20));
        igual(12586269025L, llamar("fibonacci", 50));
        igual(2880067194370816120L, llamar("fibonacci", 90));
    }

    @Titulo("Conjetura de Collatz")
    static void ejercicio16() {
        igual(0, llamar("collatz", 1));
        igual(1, llamar("collatz", 2));
        igual(8, llamar("collatz", 6));
        igual(16, llamar("collatz", 7));
        igual(118, llamar("collatz", 97));
        igual(111, llamar("collatz", 27));
    }

    @Titulo("Número perfecto")
    static void ejercicio17() {
        verdadero(llamar("esPerfecto", 6));
        verdadero(llamar("esPerfecto", 28));
        verdadero(llamar("esPerfecto", 496));
        verdadero(llamar("esPerfecto", 8128));
        falso(llamar("esPerfecto", 12));
        falso(llamar("esPerfecto", 27));
        falso(llamar("esPerfecto", 1));
        falso(llamar("esPerfecto", 0));
    }

    @Titulo("Pirámide centrada")
    static void ejercicio18() {
        igualTexto("  *\n ***\n*****", salida("piramide", 3));
        igualTexto("*", salida("piramide", 1));
        igualTexto("   *\n  ***\n *****\n*******", salida("piramide", 4));
        igualTexto("", salida("piramide", 0));
    }
}
