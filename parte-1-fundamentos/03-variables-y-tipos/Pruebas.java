// Pruebas.java  ·  Tema 3: Variables y tipos de datos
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
        ejecutar("TEMA 3 · VARIABLES Y TIPOS", Pruebas.class, args);
    }

    @Titulo("Área de un rectángulo")
    static void ejercicio01() {
        igual(12, llamar("areaRectangulo", 3, 4));
        igual(100, llamar("areaRectangulo", 10, 10));
        igual(0, llamar("areaRectangulo", 0, 5));
        igual(7, llamar("areaRectangulo", 7, 1));
    }

    @Titulo("De Celsius a Fahrenheit")
    static void ejercicio02() {
        igual(212.0, llamar("celsiusAFahrenheit", 100.0));
        igual(32.0, llamar("celsiusAFahrenheit", 0.0));
        igual(-40.0, llamar("celsiusAFahrenheit", -40.0));
        igual(98.6, llamar("celsiusAFahrenheit", 37.0));
        igual(50.0, llamar("celsiusAFahrenheit", 10.0));
    }

    @Titulo("Horas, minutos y segundos")
    static void ejercicio03() {
        igual(3600, llamar("aSegundos", 1, 0, 0));
        igual(150, llamar("aSegundos", 0, 2, 30));
        igual(7510, llamar("aSegundos", 2, 5, 10));
        igual(0, llamar("aSegundos", 0, 0, 0));
        igual(86399, llamar("aSegundos", 23, 59, 59));
    }

    @Titulo("Media de tres números")
    static void ejercicio04() {
        igual(5.0 / 3, llamar("mediaDeTres", 1, 2, 2));
        igual(10.0, llamar("mediaDeTres", 10, 10, 10));
        igual(7.0 / 3, llamar("mediaDeTres", 1, 2, 4));
        igual(1.0 / 3, llamar("mediaDeTres", 1, 0, 0));
        igual(-1.0, llamar("mediaDeTres", -3, 0, 0));
    }

    @Titulo("Precio con IVA (constante)")
    static void ejercicio05() {
        igual(121.0, llamar("precioConIva", 100.0));
        igual(60.5, llamar("precioConIva", 50.0));
        igual(0.0, llamar("precioConIva", 0.0));
        igual(12.1, llamar("precioConIva", 10.0));
    }

    @Titulo("Quitar los decimales (casting)")
    static void ejercicio06() {
        igual(3, llamar("truncar", 3.99));
        igual(-2, llamar("truncar", -2.7));
        igual(5, llamar("truncar", 5.0));
        igual(0, llamar("truncar", 0.5));
        igual(0, llamar("truncar", -0.9));
    }

    @Titulo("La letra siguiente")
    static void ejercicio07() {
        igual('b', llamar("siguienteLetra", 'a'));
        igual('z', llamar("siguienteLetra", 'y'));
        igual('B', llamar("siguienteLetra", 'A'));
        igual('1', llamar("siguienteLetra", '0'));
    }

    @Titulo("Código de un carácter")
    static void ejercicio08() {
        igual(65, llamar("codigoDeLetra", 'A'));
        igual(97, llamar("codigoDeLetra", 'a'));
        igual(48, llamar("codigoDeLetra", '0'));
        igual(32, llamar("codigoDeLetra", ' '));
    }

    @Titulo("Suma sin desbordamiento")
    static void ejercicio09() {
        igual(2147483648L, llamar("sumaSegura", 2147483647, 1));
        igual(3L, llamar("sumaSegura", 1, 2));
        igual(-2147483649L, llamar("sumaSegura", -2147483648, -1));
        igual(4294967294L, llamar("sumaSegura", 2147483647, 2147483647));
    }

    @Titulo("Un saludo con texto y números")
    static void ejercicio10() {
        igual("Hola, Ana. Tienes 25 años.", llamar("saludo", "Ana", 25));
        igual("Hola, Luis. Tienes 0 años.", llamar("saludo", "Luis", 0));
        igual("Hola, . Tienes 7 años.", llamar("saludo", "", 7));
    }

    @Titulo("Apellido, Nombre")
    static void ejercicio11() {
        igual("García, Ana", llamar("apellidoNombre", "Ana", "García"));
        igual("Pérez, Luis", llamar("apellidoNombre", "Luis", "Pérez"));
        igual(", ", llamar("apellidoNombre", "", ""));
    }

    @Titulo("Euros a céntimos")
    static void ejercicio12() {
        igual(1234, llamar("centimos", 12.34));
        igual(29, llamar("centimos", 0.29));
        igual(100, llamar("centimos", 1.0));
        igual(7, llamar("centimos", 0.07));
        igual(0, llamar("centimos", 0.0));
        igual(1999, llamar("centimos", 19.99));
    }

    @Titulo("Intercambiar dos variables")
    static void ejercicio13() {
        igual("a=5 b=3", llamar("intercambiar", 3, 5));
        igual("a=7 b=7", llamar("intercambiar", 7, 7));
        igual("a=-1 b=0", llamar("intercambiar", 0, -1));
    }
}
