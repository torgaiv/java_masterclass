// Pruebas.java  ·  Tema 4: Operadores y expresiones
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
        ejecutar("TEMA 4 · OPERADORES Y EXPRESIONES", Pruebas.class, args);
    }

    @Titulo("¿Es par?")
    static void ejercicio01() {
        verdadero(llamar("esPar", 4));
        falso(llamar("esPar", 7));
        verdadero(llamar("esPar", 0));
        falso(llamar("esPar", -3));
        verdadero(llamar("esPar", -10));
    }

    @Titulo("La última cifra")
    static void ejercicio02() {
        igual(4, llamar("ultimaCifra", 1234));
        igual(7, llamar("ultimaCifra", 7));
        igual(0, llamar("ultimaCifra", 100));
        igual(9, llamar("ultimaCifra", 99999));
    }

    @Titulo("Quitar la última cifra")
    static void ejercicio03() {
        igual(123, llamar("sinUltimaCifra", 1234));
        igual(0, llamar("sinUltimaCifra", 7));
        igual(10, llamar("sinUltimaCifra", 100));
        igual(0, llamar("sinUltimaCifra", 0));
    }

    @Titulo("De minutos a horas y minutos")
    static void ejercicio04() {
        igual("2:15", llamar("horasYMinutos", 135));
        igual("1:00", llamar("horasYMinutos", 60));
        igual("0:05", llamar("horasYMinutos", 5));
        igual("0:00", llamar("horasYMinutos", 0));
        igual("25:01", llamar("horasYMinutos", 1501));
    }

    @Titulo("División con decimales")
    static void ejercicio05() {
        igual(3.5, llamar("divisionReal", 7, 2));
        igual(2.5, llamar("divisionReal", 10, 4));
        igual(4.0, llamar("divisionReal", 8, 2));
        igual(-0.5, llamar("divisionReal", 1, -2));
    }

    @Titulo("Día de la semana (módulo)")
    static void ejercicio06() {
        igual(1, llamar("diaDentroDe", 0, 1));
        igual(0, llamar("diaDentroDe", 6, 1));
        igual(5, llamar("diaDentroDe", 2, 10));
        igual(3, llamar("diaDentroDe", 3, 0));
        igual(3, llamar("diaDentroDe", 3, 700));
    }

    @Titulo("¿Está entre dos valores?")
    static void ejercicio07() {
        verdadero(llamar("estaEntre", 5, 1, 10));
        verdadero(llamar("estaEntre", 1, 1, 10));
        verdadero(llamar("estaEntre", 10, 1, 10));
        falso(llamar("estaEntre", 11, 1, 10));
        falso(llamar("estaEntre", 0, 1, 10));
        verdadero(llamar("estaEntre", -3, -5, -1));
    }

    @Titulo("¿Es múltiplo de...?")
    static void ejercicio08() {
        verdadero(llamar("esMultiploDe", 12, 4));
        falso(llamar("esMultiploDe", 13, 4));
        verdadero(llamar("esMultiploDe", 0, 5));
        verdadero(llamar("esMultiploDe", 7, 1));
        falso(llamar("esMultiploDe", 4, 12));
    }

    @Titulo("La hipotenusa")
    static void ejercicio09() {
        igual(5.0, llamar("hipotenusa", 3.0, 4.0));
        igual(13.0, llamar("hipotenusa", 5.0, 12.0));
        igual(Math.sqrt(2), llamar("hipotenusa", 1.0, 1.0));
        igual(0.0, llamar("hipotenusa", 0.0, 0.0));
    }

    @Titulo("Redondear a dos decimales")
    static void ejercicio10() {
        igual(3.14, llamar("redondear2", 3.14159));
        igual(2.5, llamar("redondear2", 2.5));
        igual(2.68, llamar("redondear2", 2.675 + 0.001));
        igual(-1.24, llamar("redondear2", -1.2449));
        igual(10.0, llamar("redondear2", 9.999));
    }

    @Titulo("Año bisiesto en una expresión")
    static void ejercicio11() {
        verdadero(llamar("esBisiesto", 2024));
        falso(llamar("esBisiesto", 1900));
        verdadero(llamar("esBisiesto", 2000));
        falso(llamar("esBisiesto", 2023));
        verdadero(llamar("esBisiesto", 1996));
        falso(llamar("esBisiesto", 2100));
    }

    @Titulo("El mayor de tres (Math.max)")
    static void ejercicio12() {
        igual(9, llamar("maximoDeTres", 3, 9, 5));
        igual(7, llamar("maximoDeTres", 7, 7, 7));
        igual(-1, llamar("maximoDeTres", -1, -5, -3));
        igual(8, llamar("maximoDeTres", 8, 2, 1));
        igual(6, llamar("maximoDeTres", 1, 2, 6));
    }

    @Titulo("División segura (cortocircuito)")
    static void ejercicio13() {
        verdadero(llamar("divideA", 3, 12));
        falso(llamar("divideA", 5, 12));
        falso(llamar("divideA", 0, 12));
        falso(llamar("divideA", 0, 0));
        verdadero(llamar("divideA", 1, 0));
    }

    @Titulo("Distancia entre dos números")
    static void ejercicio14() {
        igual(7, llamar("distancia", 3, 10));
        igual(7, llamar("distancia", 10, 3));
        igual(7, llamar("distancia", -2, 5));
        igual(0, llamar("distancia", 4, 4));
    }

    @Titulo("Contadores: x++ y ++x")
    static void ejercicio15() {
        igual("a=5 b=7 contador=7", llamar("contadores"));
    }
}
