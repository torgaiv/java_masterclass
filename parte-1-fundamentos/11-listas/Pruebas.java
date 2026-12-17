// Pruebas.java  ·  Tema 11: Listas dinámicas (ArrayList)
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
import java.util.HashMap;

public class Pruebas extends Motor {

    public static void main(String[] args) {
        ejecutar("TEMA 11 · LISTAS (ArrayList)", Pruebas.class, args);
    }

    // Ayudas para construir listas rápidamente dentro de las pruebas.
    static ArrayList<Integer> listaInt(int... valores) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        for (int i = 0; i < valores.length; i++) {
            lista.add(valores[i]);
        }
        return lista;
    }

    static ArrayList<String> listaTxt(String... valores) {
        ArrayList<String> lista = new ArrayList<String>();
        for (int i = 0; i < valores.length; i++) {
            lista.add(valores[i]);
        }
        return lista;
    }

    @Titulo("Suma de una lista")
    static void ejercicio01() {
        igual(6, llamar("sumaLista", listaInt(1, 2, 3)));
        igual(0, llamar("sumaLista", listaInt()));
        igual(-2, llamar("sumaLista", listaInt(5, -7)));
    }

    @Titulo("El mayor de la lista")
    static void ejercicio02() {
        igual(9, llamar("mayorDeLista", listaInt(3, 9, 2)));
        igual(-1, llamar("mayorDeLista", listaInt(-4, -1)));
        igual(5, llamar("mayorDeLista", listaInt(5)));
    }

    @Titulo("Media de una lista")
    static void ejercicio03() {
        igual(5.0, llamar("mediaDeLista", listaInt(2, 4, 9)));
        igual(0.0, llamar("mediaDeLista", listaInt()));
        igual(1.5, llamar("mediaDeLista", listaInt(1, 2)));
    }

    @Titulo("Añadir sin repetir")
    static void ejercicio04() {
        ArrayList<String> a = listaTxt("Ana");
        verdadero(llamar("anadirSiNoEsta", a, "Luis"));
        igual(listaTxt("Ana", "Luis"), a);
        ArrayList<String> b = listaTxt("Ana");
        falso(llamar("anadirSiNoEsta", b, "Ana"));
        igual(listaTxt("Ana"), b);
        ArrayList<String> c = listaTxt();
        verdadero(llamar("anadirSiNoEsta", c, "Eva"));
        igual(listaTxt("Eva"), c);
    }

    @Titulo("Contar pares")
    static void ejercicio05() {
        igual(2, llamar("contarPares", listaInt(1, 2, 3, 4)));
        igual(0, llamar("contarPares", listaInt(1, 3)));
        igual(3, llamar("contarPares", listaInt(0, -2, 8)));
        igual(0, llamar("contarPares", listaInt()));
    }

    @Titulo("Quitar los negativos")
    static void ejercicio06() {
        ArrayList<Integer> a = listaInt(1, -2, -3, 4);
        llamar("quitarNegativos", a);
        igual(listaInt(1, 4), a);
        ArrayList<Integer> b = listaInt(-1, -1, -1);
        llamar("quitarNegativos", b);
        igual(listaInt(), b);
        ArrayList<Integer> c = listaInt(5, 6);
        llamar("quitarNegativos", c);
        igual(listaInt(5, 6), c);
    }

    @Titulo("Quitar todas las apariciones de un valor")
    static void ejercicio07() {
        ArrayList<Integer> a = listaInt(3, 1, 3, 5);
        llamar("quitarValor", a, 3);
        igual(listaInt(1, 5), a);
        ArrayList<Integer> b = listaInt(10, 20, 30, 40, 3);
        llamar("quitarValor", b, 3);
        igual(listaInt(10, 20, 30, 40), b);
        ArrayList<Integer> c = listaInt(1, 2);
        llamar("quitarValor", c, 9);
        igual(listaInt(1, 2), c);
    }

    @Titulo("Lista invertida")
    static void ejercicio08() {
        igual(listaTxt("c", "b", "a"), llamar("invertirLista", listaTxt("a", "b", "c")));
        igual(listaTxt(), llamar("invertirLista", listaTxt()));
        ArrayList<String> original = listaTxt("x", "y");
        llamar("invertirLista", original);
        igual(listaTxt("x", "y"), original);
    }

    @Titulo("Sin duplicados")
    static void ejercicio09() {
        igual(listaInt(1, 2, 3), llamar("sinDuplicados", listaInt(1, 2, 1, 3, 2)));
        igual(listaInt(7), llamar("sinDuplicados", listaInt(7, 7, 7)));
        igual(listaInt(), llamar("sinDuplicados", listaInt()));
        igual(listaInt(3, 1, 2), llamar("sinDuplicados", listaInt(3, 1, 2)));
    }

    @Titulo("Los primeros cuadrados")
    static void ejercicio10() {
        igual(listaInt(1, 4, 9, 16), llamar("cuadrados", 4));
        igual(listaInt(), llamar("cuadrados", 0));
        igual(listaInt(1), llamar("cuadrados", 1));
        igual(listaInt(1, 4, 9, 16, 25, 36, 49, 64, 81, 100), llamar("cuadrados", 10));
    }

    @Titulo("Palabras largas")
    static void ejercicio11() {
        igual(listaTxt("luna", "estrella"), llamar("palabrasLargas", listaTxt("sol", "luna", "estrella"), 4));
        igual(listaTxt(), llamar("palabrasLargas", listaTxt("a", "bb"), 5));
        igual(listaTxt("a", "bb"), llamar("palabrasLargas", listaTxt("a", "bb"), 1));
    }

    @Titulo("Todo en mayúsculas")
    static void ejercicio12() {
        ArrayList<String> a = listaTxt("ana", "luis");
        llamar("aMayusculas", a);
        igual(listaTxt("ANA", "LUIS"), a);
        ArrayList<String> b = listaTxt();
        llamar("aMayusculas", b);
        igual(listaTxt(), b);
        ArrayList<String> c = listaTxt("Hola Mundo", "ya");
        llamar("aMayusculas", c);
        igual(listaTxt("HOLA MUNDO", "YA"), c);
    }

    @Titulo("Unir dos listas")
    static void ejercicio13() {
        igual(listaInt(1, 2, 3, 4), llamar("unir", listaInt(1, 2), listaInt(3, 4)));
        igual(listaInt(5), llamar("unir", listaInt(), listaInt(5)));
        ArrayList<Integer> x = listaInt(1);
        ArrayList<Integer> y = listaInt(2);
        llamar("unir", x, y);
        igual(listaInt(1), x);
        igual(listaInt(2), y);
    }

    @Titulo("Insertar en una lista ordenada")
    static void ejercicio14() {
        ArrayList<Integer> a = listaInt(1, 3, 5);
        llamar("insertarOrdenado", a, 4);
        igual(listaInt(1, 3, 4, 5), a);
        ArrayList<Integer> b = listaInt(1, 3, 5);
        llamar("insertarOrdenado", b, 9);
        igual(listaInt(1, 3, 5, 9), b);
        ArrayList<Integer> c = listaInt(1, 3, 5);
        llamar("insertarOrdenado", c, 0);
        igual(listaInt(0, 1, 3, 5), c);
        ArrayList<Integer> d = listaInt();
        llamar("insertarOrdenado", d, 7);
        igual(listaInt(7), d);
    }

    @Titulo("🚀 Contar palabras repetidas (HashMap)")
    static void ejercicio15() {
        HashMap<String, Integer> esperado = new HashMap<String, Integer>();
        esperado.put("a", 2);
        esperado.put("b", 1);
        igual(esperado, llamar("frecuencias", listaTxt("a", "b", "a")));
        igual(new HashMap<String, Integer>(), llamar("frecuencias", listaTxt()));
        HashMap<String, Integer> uno = new HashMap<String, Integer>();
        uno.put("hola", 3);
        igual(uno, llamar("frecuencias", listaTxt("hola", "hola", "hola")));
    }
}
