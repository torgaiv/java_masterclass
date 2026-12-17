// Pruebas.java  ·  Tema 10: Strings (cadenas de texto)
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
        ejecutar("TEMA 10 · STRINGS", Pruebas.class, args);
    }

    @Titulo("Longitud y primera letra")
    static void ejercicio01() {
        igual("hola tiene 4 letras y empieza por h", llamar("describir", "hola"));
        igual("a tiene 1 letras y empieza por a", llamar("describir", "a"));
        igual("Java tiene 4 letras y empieza por J", llamar("describir", "Java"));
    }

    @Titulo("Contar vocales")
    static void ejercicio02() {
        igual(4, llamar("contarVocales", "Hola Mundo"));
        igual(0, llamar("contarVocales", "xyz"));
        igual(5, llamar("contarVocales", "AEIOU"));
        igual(0, llamar("contarVocales", ""));
        igual(10, llamar("contarVocales", "Universidad de Alicante"));
    }

    @Titulo("Invertir un texto")
    static void ejercicio03() {
        igual("aloh", llamar("invertirTexto", "hola"));
        igual("", llamar("invertirTexto", ""));
        igual("a", llamar("invertirTexto", "a"));
        igual("321 cba", llamar("invertirTexto", "abc 123"));
    }

    @Titulo("¿Es palíndromo?")
    static void ejercicio04() {
        verdadero(llamar("esPalindromo", "reconocer"));
        verdadero(llamar("esPalindromo", "Ana"));
        falso(llamar("esPalindromo", "hola"));
        verdadero(llamar("esPalindromo", "a"));
        verdadero(llamar("esPalindromo", ""));
        falso(llamar("esPalindromo", "ab"));
        verdadero(llamar("esPalindromo", "abba"));
    }

    @Titulo("Contar palabras")
    static void ejercicio05() {
        igual(2, llamar("contarPalabras", "hola mundo"));
        igual(3, llamar("contarPalabras", "  uno   dos tres "));
        igual(0, llamar("contarPalabras", ""));
        igual(0, llamar("contarPalabras", "    "));
        igual(1, llamar("contarPalabras", "Java"));
    }

    @Titulo("Primera letra en mayúscula")
    static void ejercicio06() {
        igual("Hola", llamar("capitalizar", "hOLA"));
        igual("Ana", llamar("capitalizar", "ana"));
        igual("", llamar("capitalizar", ""));
        igual("A", llamar("capitalizar", "a"));
        igual("Java", llamar("capitalizar", "JAVA"));
    }

    @Titulo("Título con cada palabra capitalizada")
    static void ejercicio07() {
        igual("El Señor De Los Anillos", llamar("titulo", "el señor de LOS anillos"));
        igual("Hola", llamar("titulo", "hola"));
        igual("A B C", llamar("titulo", "a b c"));
        igual("Java Es Genial", llamar("titulo", "JAVA es GENIAL"));
    }

    @Titulo("¿Cuántas veces aparece?")
    static void ejercicio08() {
        igual(2, llamar("cuantasVeces", "abracadabra", "abra"));
        igual(2, llamar("cuantasVeces", "aaaa", "aa"));
        igual(0, llamar("cuantasVeces", "hola", "x"));
        igual(1, llamar("cuantasVeces", "hola", "hola"));
        igual(3, llamar("cuantasVeces", "a-a-a", "a"));
    }

    @Titulo("Quitar los espacios")
    static void ejercicio09() {
        igual("abc", llamar("sinEspacios", " a b  c "));
        igual("", llamar("sinEspacios", "   "));
        igual("hola", llamar("sinEspacios", "hola"));
    }

    @Titulo("La trampa del == con textos")
    static void ejercicio10() {
        verdadero(llamar("mismoTexto", new String("hola"), new String("hola")));
        falso(llamar("mismoTexto", new String("hola"), new String("Hola")));
        verdadero(llamar("mismoTexto", new String(""), new String("")));
        falso(llamar("mismoTexto", "a", "ab"));
    }

    @Titulo("Contar una letra concreta")
    static void ejercicio11() {
        igual(3, llamar("contarLetra", "Banana", 'a'));
        igual(1, llamar("contarLetra", "Banana", 'B'));
        igual(0, llamar("contarLetra", "Banana", 'z'));
        igual(3, llamar("contarLetra", "Hola Hache", 'H'));
    }

    @Titulo("Cifrado César")
    static void ejercicio12() {
        igual("bcd", llamar("cesar", "abc", 1));
        igual("abc", llamar("cesar", "xyz", 3));
        igual("hola mundo", llamar("cesar", "hola mundo", 0));
        igual("krod pxqgr", llamar("cesar", "hola mundo", 3));
        igual("Abc 12", llamar("cesar", "Abc 12", 26));
        igual("Acd 12", llamar("cesar", "Abc 12", 1));
    }

    @Titulo("Sumar los números de un texto")
    static void ejercicio13() {
        igual(6, llamar("sumaDeNumeros", "1,2,3"));
        igual(10, llamar("sumaDeNumeros", "10"));
        igual(3, llamar("sumaDeNumeros", "5,-2"));
        igual(1000, llamar("sumaDeNumeros", "500,250,250"));
    }

    @Titulo("Las iniciales")
    static void ejercicio14() {
        igual("JCP", llamar("iniciales", "juan carlos pérez"));
        igual("A", llamar("iniciales", "Ana"));
        igual("MGL", llamar("iniciales", "maría garcía López"));
    }

    @Titulo("¿Son anagramas?")
    static void ejercicio15() {
        verdadero(llamar("sonAnagramas", "roma", "amor"));
        verdadero(llamar("sonAnagramas", "hola", "halo"));
        falso(llamar("sonAnagramas", "casa", "caso"));
        falso(llamar("sonAnagramas", "ab", "abc"));
        verdadero(llamar("sonAnagramas", "Roma", "AMOR"));
    }
}
