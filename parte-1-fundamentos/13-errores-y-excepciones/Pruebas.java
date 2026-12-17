// Pruebas.java  ·  Tema 13: Errores y excepciones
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
        ejecutar("TEMA 13 · ERRORES Y EXCEPCIONES", Pruebas.class, args);
    }

    @Titulo("Dividir sin que explote")
    static void ejercicio01() {
        igual(5, llamar("dividirSeguro", 10, 2));
        igual(-1, llamar("dividirSeguro", 7, 0));
        igual(0, llamar("dividirSeguro", 0, 5));
        igual(-3, llamar("dividirSeguro", -9, 3));
    }

    @Titulo("Texto a número")
    static void ejercicio02() {
        igual(42, llamar("aEntero", "42"));
        igual(0, llamar("aEntero", "hola"));
        igual(0, llamar("aEntero", ""));
        igual(-7, llamar("aEntero", "-7"));
        igual(0, llamar("aEntero", "3.5"));
    }

    @Titulo("Elemento sin salirse del array")
    static void ejercicio03() {
        igual(20, llamar("elementoSeguro", new int[] {10, 20, 30}, 1));
        igual(-1, llamar("elementoSeguro", new int[] {10, 20, 30}, 5));
        igual(-1, llamar("elementoSeguro", new int[] {10, 20, 30}, -1));
        igual(30, llamar("elementoSeguro", new int[] {10, 20, 30}, 2));
        igual(-1, llamar("elementoSeguro", new int[] {}, 0));
    }

    @Titulo("Lanzar una excepción: la raíz cuadrada")
    static void ejercicio04() {
        igual(3.0, llamar("raiz", 9.0));
        igual(0.0, llamar("raiz", 0.0));
        lanza(IllegalArgumentException.class, "raiz", -4.0);
        lanza(IllegalArgumentException.class, "raiz", -0.5);
    }

    @Titulo("Validar una edad")
    static void ejercicio05() {
        igual(30, llamar("edadValida", 30));
        igual(0, llamar("edadValida", 0));
        igual(120, llamar("edadValida", 120));
        lanza(IllegalArgumentException.class, "edadValida", -1);
        lanza(IllegalArgumentException.class, "edadValida", 121);
    }

    @Titulo("Retirar dinero")
    static void ejercicio06() {
        igual(70, llamar("retirar", 100, 30));
        igual(0, llamar("retirar", 100, 100));
        lanza(IllegalStateException.class, "retirar", 100, 150);
        lanza(IllegalArgumentException.class, "retirar", 100, -5);
        lanza(IllegalArgumentException.class, "retirar", 100, 0);
    }

    @Titulo("Sumar una lista de textos")
    static void ejercicio07() {
        igual(7, llamar("sumaValidos", (Object) new String[] {"1", "2", "x", "4"}));
        igual(0, llamar("sumaValidos", (Object) new String[] {"a", "b"}));
        igual(0, llamar("sumaValidos", (Object) new String[] {}));
        igual(-1, llamar("sumaValidos", (Object) new String[] {"5", "-6", "7.5", ""}));
    }

    @Titulo("Pedir un número hasta que sea válido")
    static void ejercicio08() {
        igual(42, llamar("leerEntero", teclado("hola abc 42")));
        igual(7, llamar("leerEntero", teclado("7")));
        igual(-3, llamar("leerEntero", teclado("1.5 x -3 99")));
    }

    @Titulo("Qué excepción es")
    static void ejercicio09() {
        igual("aritmética", llamar("queFalla", 1));
        igual("formato", llamar("queFalla", 2));
        igual("indice", llamar("queFalla", 3));
        igual("indice", llamar("queFalla", 4));
        igual("ninguno", llamar("queFalla", 9));
    }

    @Titulo("finally: contar los intentos")
    static void ejercicio10() {
        igualTexto("fin", salida("procesar", "12"));
        igualTexto("fin", salida("procesar", "ab"));
        igual("ok", llamar("procesar", "12"));
        igual("error", llamar("procesar", "ab"));
    }
}
