// Pruebas.java  ·  Tema 8: Métodos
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
        ejecutar("TEMA 8 · MÉTODOS", Pruebas.class, args);
    }

    @Titulo("El cuadrado")
    static void ejercicio01() {
        igual(25, llamar("cuadrado", 5));
        igual(9, llamar("cuadrado", -3));
        igual(0, llamar("cuadrado", 0));
        igual(144, llamar("cuadrado", 12));
    }

    @Titulo("Mostrar un rectángulo")
    static void ejercicio02() {
        igualTexto("####\n####", salida("mostrarRectangulo", 4, 2));
        igualTexto("#", salida("mostrarRectangulo", 1, 1));
        igualTexto("###\n###\n###\n###", salida("mostrarRectangulo", 3, 4));
        igualTexto("", salida("mostrarRectangulo", 0, 0));
    }

    @Titulo("Sobrecarga de sumar")
    static void ejercicio03() {
        igual(3, llamar("sumar", 1, 2));
        igual("Integer", tipo(llamar("sumar", 1, 2)));
        igual(6, llamar("sumar", 1, 2, 3));
        igual("Integer", tipo(llamar("sumar", 1, 2, 3)));
        igual(4.0, llamar("sumar", 1.5, 2.5));
        igual("Double", tipo(llamar("sumar", 1.5, 2.5)));
    }

    @Titulo("El mayor de tres con un método auxiliar")
    static void ejercicio04() {
        igual(8, llamar("maximoDeDos", 3, 8));
        igual(9, llamar("maximoDeDos", 9, 2));
        igual(-1, llamar("maximoDeDos", -1, -5));
        igual(9, llamar("maximoDeTres", 3, 9, 5));
        igual(7, llamar("maximoDeTres", 7, 7, 7));
        igual(10, llamar("maximoDeTres", 10, 2, 1));
        igual(-1, llamar("maximoDeTres", -1, -5, -3));
    }

    @Titulo("Aplicar un descuento")
    static void ejercicio05() {
        igual(80.0, llamar("aplicarDescuento", 100.0, 20.0));
        igual(45.0, llamar("aplicarDescuento", 50.0, 10.0));
        igual(30.0, llamar("aplicarDescuento", 30.0, 0.0));
        igual(0.0, llamar("aplicarDescuento", 80.0, 100.0));
    }

    @Titulo("Repetir un carácter")
    static void ejercicio06() {
        igual("***", llamar("repetir", '*', 3));
        igual("", llamar("repetir", 'x', 0));
        igual("aaaaa", llamar("repetir", 'a', 5));
        igualTexto("####\n#  #\n####", salida("marco", 4, 3));
        igualTexto("#####\n#   #\n#   #\n#####", salida("marco", 5, 4));
        igualTexto("##\n##", salida("marco", 2, 2));
    }

    @Titulo("Contar primos hasta n")
    static void ejercicio07() {
        verdadero(llamar("esPrimo", 7));
        falso(llamar("esPrimo", 1));
        falso(llamar("esPrimo", 0));
        verdadero(llamar("esPrimo", 2));
        falso(llamar("esPrimo", 9));
        verdadero(llamar("esPrimo", 97));
        falso(llamar("esPrimo", 100));
        igual(4, llamar("contarPrimosHasta", 10));
        igual(0, llamar("contarPrimosHasta", 1));
        igual(25, llamar("contarPrimosHasta", 100));
        igual(1, llamar("contarPrimosHasta", 2));
    }

    @Titulo("Combinaciones")
    static void ejercicio08() {
        igual(120L, llamar("factorial", 5));
        igual(1L, llamar("factorial", 0));
        igual(3628800L, llamar("factorial", 10));
        igual(10L, llamar("combinaciones", 5, 2));
        igual(20L, llamar("combinaciones", 6, 3));
        igual(1L, llamar("combinaciones", 7, 0));
        igual(1L, llamar("combinaciones", 7, 7));
        igual(1365L, llamar("combinaciones", 15, 4));
    }

    @Titulo("Palíndromo numérico")
    static void ejercicio09() {
        igual(4321, llamar("invertir", 1234));
        igual(1, llamar("invertir", 1000));
        igual(7, llamar("invertir", 7));
        verdadero(llamar("esCapicua", 12321));
        falso(llamar("esCapicua", 123));
        verdadero(llamar("esCapicua", 7));
        verdadero(llamar("esCapicua", 1221));
        falso(llamar("esCapicua", 120));
    }

    @Titulo("Simplificar una fracción")
    static void ejercicio10() {
        igual(6, llamar("mcd", 12, 18));
        igual(1, llamar("mcd", 7, 13));
        igual(5, llamar("mcd", 5, 5));
        igual(4, llamar("mcd", 0, 4));
        igual("3/4", llamar("simplificar", 6, 8));
        igual("5/7", llamar("simplificar", 5, 7));
        igual("1/2", llamar("simplificar", 50, 100));
        igual("2/1", llamar("simplificar", 10, 5));
    }

    @Titulo("Por valor: el original no cambia")
    static void ejercicio11() {
        igualTexto("10", salida("intentarDuplicar", 5));
        igualTexto("-8", salida("intentarDuplicar", -4));
        igualTexto("0", salida("intentarDuplicar", 0));
    }

    @Titulo("🚀 Recursión: suma de cifras")
    static void ejercicio12() {
        igual(10, llamar("sumaCifras", 1234));
        igual(7, llamar("sumaCifras", 7));
        igual(1, llamar("sumaCifras", 100));
        igual(0, llamar("sumaCifras", 0));
        igual(45, llamar("sumaCifras", 123456789));
    }
}
