// Pruebas.java  ·  Tema 6: Condicionales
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
        ejecutar("TEMA 6 · CONDICIONALES", Pruebas.class, args);
    }

    @Titulo("Valor absoluto")
    static void ejercicio01() {
        igual(5, llamar("valorAbsoluto", -5));
        igual(7, llamar("valorAbsoluto", 7));
        igual(0, llamar("valorAbsoluto", 0));
        igual(1, llamar("valorAbsoluto", -1));
    }

    @Titulo("El mayor de dos")
    static void ejercicio02() {
        igual(8, llamar("mayorDeDos", 3, 8));
        igual(9, llamar("mayorDeDos", 9, 2));
        igual(4, llamar("mayorDeDos", 4, 4));
        igual(-1, llamar("mayorDeDos", -1, -9));
    }

    @Titulo("Signo de un número")
    static void ejercicio03() {
        igual("positivo", llamar("signo", 5));
        igual("negativo", llamar("signo", -2));
        igual("cero", llamar("signo", 0));
        igual("positivo", llamar("signo", 1));
        igual("negativo", llamar("signo", -1000));
    }

    @Titulo("La calificación")
    static void ejercicio04() {
        igual("Suspenso", llamar("calificacion", 4.9));
        igual("Suspenso", llamar("calificacion", 0.0));
        igual("Aprobado", llamar("calificacion", 5.0));
        igual("Aprobado", llamar("calificacion", 6.99));
        igual("Notable", llamar("calificacion", 7.0));
        igual("Notable", llamar("calificacion", 8.5));
        igual("Sobresaliente", llamar("calificacion", 9.0));
        igual("Sobresaliente", llamar("calificacion", 9.9));
        igual("Matrícula de honor", llamar("calificacion", 10.0));
    }

    @Titulo("¿Año bisiesto?")
    static void ejercicio05() {
        verdadero(llamar("esBisiesto", 2024));
        falso(llamar("esBisiesto", 1900));
        verdadero(llamar("esBisiesto", 2000));
        falso(llamar("esBisiesto", 2023));
        verdadero(llamar("esBisiesto", 1996));
        falso(llamar("esBisiesto", 2100));
        verdadero(llamar("esBisiesto", 2400));
    }

    @Titulo("Nombre del día (switch)")
    static void ejercicio06() {
        igual("lunes", llamar("nombreDelDia", 1));
        igual("miércoles", llamar("nombreDelDia", 3));
        igual("sábado", llamar("nombreDelDia", 6));
        igual("domingo", llamar("nombreDelDia", 7));
        igual("día no válido", llamar("nombreDelDia", 0));
        igual("día no válido", llamar("nombreDelDia", 8));
    }

    @Titulo("Días de un mes")
    static void ejercicio07() {
        igual(31, llamar("diasDelMes", 1, 2023));
        igual(30, llamar("diasDelMes", 4, 2023));
        igual(31, llamar("diasDelMes", 12, 2023));
        igual(28, llamar("diasDelMes", 2, 2023));
        igual(29, llamar("diasDelMes", 2, 2024));
        igual(28, llamar("diasDelMes", 2, 1900));
        igual(29, llamar("diasDelMes", 2, 2000));
        igual(-1, llamar("diasDelMes", 13, 2023));
        igual(-1, llamar("diasDelMes", 0, 2023));
    }

    @Titulo("Tipo de triángulo")
    static void ejercicio08() {
        igual("equilátero", llamar("tipoTriangulo", 3, 3, 3));
        igual("isósceles", llamar("tipoTriangulo", 3, 3, 5));
        igual("isósceles", llamar("tipoTriangulo", 5, 3, 3));
        igual("isósceles", llamar("tipoTriangulo", 3, 5, 3));
        igual("escaleno", llamar("tipoTriangulo", 3, 4, 5));
        igual("no es un triángulo", llamar("tipoTriangulo", 0, 4, 5));
        igual("no es un triángulo", llamar("tipoTriangulo", 3, -4, 5));
    }

    @Titulo("Precio de la entrada")
    static void ejercicio09() {
        igual(8, llamar("precioEntrada", 30, 5));
        igual(5, llamar("precioEntrada", 10, 5));
        igual(5, llamar("precioEntrada", 11, 1));
        igual(8, llamar("precioEntrada", 12, 1));
        igual(8, llamar("precioEntrada", 64, 7));
        igual(6, llamar("precioEntrada", 65, 2));
        igual(4, llamar("precioEntrada", 30, 3));
        igual(4, llamar("precioEntrada", 5, 3));
        igual(4, llamar("precioEntrada", 80, 3));
    }

    @Titulo("Calculadora con switch")
    static void ejercicio10() {
        igual(9.0, llamar("operar", 6.0, 3.0, '+'));
        igual(3.0, llamar("operar", 6.0, 3.0, '-'));
        igual(18.0, llamar("operar", 6.0, 3.0, '*'));
        igual(2.0, llamar("operar", 6.0, 3.0, '/'));
        igual(0.0, llamar("operar", 6.0, 0.0, '/'));
        igual(0.0, llamar("operar", 6.0, 3.0, '?'));
        igual(2.5, llamar("operar", 5.0, 2.0, '/'));
    }

    @Titulo("¿Es una vocal?")
    static void ejercicio11() {
        verdadero(llamar("esVocal", 'a'));
        verdadero(llamar("esVocal", 'E'));
        verdadero(llamar("esVocal", 'u'));
        falso(llamar("esVocal", 'b'));
        falso(llamar("esVocal", 'Z'));
        falso(llamar("esVocal", '1'));
    }

    @Titulo("Ordenar tres números")
    static void ejercicio12() {
        igual("1 2 3", llamar("ordenarTres", 3, 1, 2));
        igual("1 5 5", llamar("ordenarTres", 5, 5, 1));
        igual("1 2 3", llamar("ordenarTres", 1, 2, 3));
        igual("1 2 3", llamar("ordenarTres", 3, 2, 1));
        igual("-4 0 9", llamar("ordenarTres", 9, -4, 0));
        igual("7 7 7", llamar("ordenarTres", 7, 7, 7));
    }

    @Titulo("Piedra, papel o tijera")
    static void ejercicio13() {
        igual("empate", llamar("piedraPapelTijera", "piedra", "piedra"));
        igual("empate", llamar("piedraPapelTijera", "papel", "papel"));
        igual("gana el jugador 1", llamar("piedraPapelTijera", "piedra", "tijera"));
        igual("gana el jugador 1", llamar("piedraPapelTijera", "tijera", "papel"));
        igual("gana el jugador 1", llamar("piedraPapelTijera", "papel", "piedra"));
        igual("gana el jugador 2", llamar("piedraPapelTijera", "tijera", "piedra"));
        igual("gana el jugador 2", llamar("piedraPapelTijera", "papel", "tijera"));
        igual("gana el jugador 2", llamar("piedraPapelTijera", "piedra", "papel"));
    }
}
