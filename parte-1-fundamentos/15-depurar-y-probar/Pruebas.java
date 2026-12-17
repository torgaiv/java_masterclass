// Pruebas.java  ·  Tema 15: Depurar y probar (¡encuentra el fallo!)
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

import java.util.ArrayList;

public class Pruebas extends Motor {

    public static void main(String[] args) {
        ejecutar("TEMA 15 · DEPURAR Y PROBAR", Pruebas.class, args);
    }

    static ArrayList<Integer> listaInt(int... valores) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        for (int i = 0; i < valores.length; i++) {
            lista.add(valores[i]);
        }
        return lista;
    }

    @Titulo("La suma que se queda corta")
    static void ejercicio01() {
        igual(6, llamar("sumaHasta", 3));
        igual(55, llamar("sumaHasta", 10));
        igual(1, llamar("sumaHasta", 1));
        igual(0, llamar("sumaHasta", 0));
    }

    @Titulo("La media que pierde los decimales")
    static void ejercicio02() {
        igual(3.5, llamar("media", 3, 4));
        igual(15.0, llamar("media", 10, 20));
        igual(1.5, llamar("media", 1, 2));
        igual(0.0, llamar("media", 0, 0));
    }

    @Titulo("El año bisiesto que no acierta")
    static void ejercicio03() {
        verdadero(llamar("esBisiesto", 2024));
        falso(llamar("esBisiesto", 1900));
        verdadero(llamar("esBisiesto", 2000));
        falso(llamar("esBisiesto", 2023));
        verdadero(llamar("esBisiesto", 1996));
    }

    @Titulo("El máximo que nunca es negativo")
    static void ejercicio04() {
        igual(9, llamar("maximo", (Object) new int[] {3, 9, 2}));
        igual(-2, llamar("maximo", (Object) new int[] {-5, -2, -8}));
        igual(-7, llamar("maximo", (Object) new int[] {-7}));
        igual(4, llamar("maximo", (Object) new int[] {4}));
    }

    @Titulo("Las vocales que se escapan")
    static void ejercicio05() {
        igual(2, llamar("contarVocales", "Hola"));
        igual(5, llamar("contarVocales", "AEIOU"));
        igual(0, llamar("contarVocales", "xyz"));
        igual(3, llamar("contarVocales", "AbEjO"));
    }

    @Titulo("El intercambio que no intercambia")
    static void ejercicio06() {
        igual("a=5 b=3", llamar("intercambiar", 3, 5));
        igual("a=-1 b=0", llamar("intercambiar", 0, -1));
        igual("a=7 b=7", llamar("intercambiar", 7, 7));
    }

    @Titulo("El factorial que se desborda")
    static void ejercicio07() {
        igual(120L, llamar("factorial", 5));
        igual(1L, llamar("factorial", 0));
        igual(479001600L, llamar("factorial", 12));
        igual(1307674368000L, llamar("factorial", 15));
        igual(2432902008176640000L, llamar("factorial", 20));
    }

    @Titulo("La suma que se sale del array")
    static void ejercicio08() {
        igual(6, llamar("sumaArray", (Object) new int[] {1, 2, 3}));
        igual(0, llamar("sumaArray", (Object) new int[] {}));
        igual(-1, llamar("sumaArray", (Object) new int[] {2, -3}));
    }

    @Titulo("Los textos que parecen distintos")
    static void ejercicio09() {
        verdadero(llamar("sonIguales", new String("hola"), new String("hola")));
        falso(llamar("sonIguales", new String("hola"), new String("adiós")));
        verdadero(llamar("sonIguales", new String(""), new String("")));
    }

    @Titulo("El contador de cifras que no termina")
    static void ejercicio10() {
        igual(4, llamar("contarCifras", 1234));
        igual(1, llamar("contarCifras", 7));
        igual(6, llamar("contarCifras", 100000));
    }

    @Titulo("El 1 no es primo")
    static void ejercicio11() {
        verdadero(llamar("esPrimo", 7));
        falso(llamar("esPrimo", 1));
        falso(llamar("esPrimo", 0));
        falso(llamar("esPrimo", -3));
        verdadero(llamar("esPrimo", 2));
        falso(llamar("esPrimo", 9));
    }

    @Titulo("La media de una lista vacía")
    static void ejercicio12() {
        igual(5, llamar("mediaEntera", listaInt(2, 4, 9)));
        igual(0, llamar("mediaEntera", listaInt()));
        igual(7, llamar("mediaEntera", listaInt(7)));
    }

    @Titulo("El último carácter")
    static void ejercicio13() {
        igual('a', llamar("ultimaLetra", "hola"));
        igual('x', llamar("ultimaLetra", "x"));
        igual('!', llamar("ultimaLetra", "¡hola!"));
    }
}
