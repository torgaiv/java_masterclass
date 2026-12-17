// Pruebas.java  ·  Tema 14: Ficheros de texto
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
        ejecutar("TEMA 14 · FICHEROS DE TEXTO", Pruebas.class, args);
    }

    @Titulo("Contar las líneas")
    static void ejercicio01() {
        igual(3, llamar("contarLineas", temporal("uno\ndos\ntres\n")));
        igual(0, llamar("contarLineas", temporal("")));
        igual(1, llamar("contarLineas", temporal("solo una")));
        igual(2, llamar("contarLineas", temporal("a\n\n")));
    }

    @Titulo("Sumar los números del fichero")
    static void ejercicio02() {
        igual(20, llamar("sumarNumeros", temporal("4\n6\n10\n")));
        igual(0, llamar("sumarNumeros", temporal("")));
        igual(-1, llamar("sumarNumeros", temporal("5\n-6\n")));
    }

    @Titulo("Contar las palabras")
    static void ejercicio03() {
        igual(3, llamar("contarPalabras", temporal("hola mundo\nadiós\n")));
        igual(0, llamar("contarPalabras", temporal("")));
        igual(4, llamar("contarPalabras", temporal("  a   b\n\n c d  ")));
    }

    @Titulo("La línea más larga")
    static void ejercicio04() {
        igual("luna llena", llamar("lineaMasLarga", temporal("sol\nluna llena\nmar\n")));
        igual("", llamar("lineaMasLarga", temporal("")));
        igual("aaa", llamar("lineaMasLarga", temporal("aaa\nbbb\n")));
    }

    @Titulo("¿Existe esta línea?")
    static void ejercicio05() {
        verdadero(llamar("hayLinea", temporal("Ana\nLuis\n"), "Luis"));
        falso(llamar("hayLinea", temporal("Ana\nLuis\n"), "Lu"));
        falso(llamar("hayLinea", temporal(""), "Ana"));
        verdadero(llamar("hayLinea", temporal("Ana\nLuis"), "Ana"));
    }

    @Titulo("Fichero que no existe")
    static void ejercicio06() {
        igual(2, llamar("contarLineasSeguro", temporal("a\nb\n")));
        igual(-1, llamar("contarLineasSeguro", rutaNueva()));
        igual(0, llamar("contarLineasSeguro", temporal("")));
    }

    @Titulo("Escribir la tabla de multiplicar")
    static void ejercicio07() {
        String r = rutaNueva();
        llamar("escribirTabla", r, 2);
        igualTexto("2 x 1 = 2\n2 x 2 = 4\n2 x 3 = 6\n2 x 4 = 8\n2 x 5 = 10\n2 x 6 = 12\n2 x 7 = 14\n2 x 8 = 16\n2 x 9 = 18\n2 x 10 = 20", leerFichero(r));
        String r2 = temporal("contenido viejo que debe desaparecer\n");
        llamar("escribirTabla", r2, 1);
        igualTexto("1 x 1 = 1\n1 x 2 = 2\n1 x 3 = 3\n1 x 4 = 4\n1 x 5 = 5\n1 x 6 = 6\n1 x 7 = 7\n1 x 8 = 8\n1 x 9 = 9\n1 x 10 = 10", leerFichero(r2));
    }

    @Titulo("Añadir una línea al final")
    static void ejercicio08() {
        String r = temporal("uno\n");
        llamar("anadirLinea", r, "dos");
        igualTexto("uno\ndos", leerFichero(r));
        String r2 = rutaNueva();
        llamar("anadirLinea", r2, "primera");
        igualTexto("primera", leerFichero(r2));
        String r3 = temporal("a\n");
        llamar("anadirLinea", r3, "b");
        llamar("anadirLinea", r3, "c");
        igualTexto("a\nb\nc", leerFichero(r3));
    }

    @Titulo("Copiar un fichero")
    static void ejercicio09() {
        String o = temporal("uno\ndos\ntres\n");
        String d = rutaNueva();
        llamar("copiar", o, d);
        igualTexto("uno\ndos\ntres", leerFichero(d));
        String o2 = temporal("");
        String d2 = rutaNueva();
        llamar("copiar", o2, d2);
        igualTexto("", leerFichero(d2));
    }

    @Titulo("Media de las notas (CSV)")
    static void ejercicio10() {
        igual(8.0, llamar("mediaNotas", temporal("Ana,7\nLuis,9\nEva,8\n")));
        igual(0.0, llamar("mediaNotas", temporal("")));
        igual(7.5, llamar("mediaNotas", temporal("Ana,7.5\n")));
    }

    @Titulo("Guardar y cargar una lista")
    static void ejercicio11() {
        ArrayList<String> lista = new ArrayList<String>();
        lista.add("Ana");
        lista.add("Luis");
        String r = rutaNueva();
        llamar("guardarLista", lista, r);
        igualTexto("Ana\nLuis", leerFichero(r));
        ArrayList<String> esperada = new ArrayList<String>();
        esperada.add("uno");
        esperada.add("dos");
        igual(esperada, llamar("cargarLista", temporal("uno\ndos\n")));
        igual(new ArrayList<String>(), llamar("cargarLista", temporal("")));
    }
}
