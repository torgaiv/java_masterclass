// Pruebas.java  ·  Tema 5: Entrada y salida de datos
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
        ejecutar("TEMA 5 · ENTRADA Y SALIDA", Pruebas.class, args);
    }

    @Titulo("Hola, mundo")
    static void ejercicio01() {
        igualTexto("Hola, mundo", salida("holaMundo"));
    }

    @Titulo("Un saludo personalizado")
    static void ejercicio02() {
        igualTexto("Hola, Ana!", salida("saludar", "Ana"));
        igualTexto("Hola, Luis!", salida("saludar", "Luis"));
        igualTexto("Hola, !", salida("saludar", ""));
    }

    @Titulo("Varias líneas con un solo println")
    static void ejercicio03() {
        igualTexto("Nombre: Ana\nEdad: 25\nCiudad: Alicante", salida("ficha"));
    }

    @Titulo("Comillas y barras")
    static void ejercicio04() {
        igualTexto("Ella dijo: \"ruta C:\\datos\"", salida("citaTextual"));
    }

    @Titulo("Suma de dos números leídos")
    static void ejercicio05() {
        igualTexto("7", salida("sumar", teclado("3 4")));
        igualTexto("0", salida("sumar", teclado("-5 5")));
        igualTexto("30", salida("sumar", teclado("10\n20")));
    }

    @Titulo("Área de un círculo")
    static void ejercicio06() {
        igualTexto("3.14", salida("areaCirculo", teclado("1")));
        igualTexto("19.63", salida("areaCirculo", teclado("2.5")));
        igualTexto("0.00", salida("areaCirculo", teclado("0")));
        igualTexto("314.16", salida("areaCirculo", teclado("10")));
    }

    @Titulo("Presentación (el clásico problema del Scanner)")
    static void ejercicio07() {
        igualTexto("Ana García tiene 25 años", salida("presentacion", teclado("25\nAna García")));
        igualTexto("Luis tiene 7 años", salida("presentacion", teclado("7\nLuis")));
        igualTexto("María del Mar Ruiz tiene 40 años", salida("presentacion", teclado("40\nMaría del Mar Ruiz")));
    }

    @Titulo("La factura")
    static void ejercicio08() {
        igualTexto("Producto: Lápiz\nUnidades: 3\nTotal:    1.50 €", salida("factura", teclado("Lápiz\n3 0.5")));
        igualTexto("Producto: Cuaderno grande\nUnidades: 2\nTotal:    7.98 €", salida("factura", teclado("Cuaderno grande\n2\n3.99")));
    }

    @Titulo("El mayor de tres números leídos")
    static void ejercicio09() {
        igualTexto("El mayor es 9", salida("mayorDeTres", teclado("3 9 5")));
        igualTexto("El mayor es -1", salida("mayorDeTres", teclado("-5 -1 -3")));
        igualTexto("El mayor es 4", salida("mayorDeTres", teclado("4 4 4")));
    }

    @Titulo("Tabla en columnas")
    static void ejercicio10() {
        igualTexto("     5    25   125", salida("columnas", teclado("5")));
        igualTexto("    10   100  1000", salida("columnas", teclado("10")));
        igualTexto("    -2     4    -8", salida("columnas", teclado("-2")));
    }

    @Titulo("Segundos a H:MM:SS")
    static void ejercicio11() {
        igualTexto("1:02:05", salida("formatoHoras", teclado("3725")));
        igualTexto("0:00:59", salida("formatoHoras", teclado("59")));
        igualTexto("2:00:00", salida("formatoHoras", teclado("7200")));
        igualTexto("0:00:00", salida("formatoHoras", teclado("0")));
    }

    @Titulo("Dos palabras al revés")
    static void ejercicio12() {
        igualTexto("mundo hola", salida("alReves", teclado("hola mundo")));
        igualTexto("dos uno", salida("alReves", teclado("uno\ndos")));
        igualTexto("b a", salida("alReves", teclado("   a    b  ")));
    }
}
