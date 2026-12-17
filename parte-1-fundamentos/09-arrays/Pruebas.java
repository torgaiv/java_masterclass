// Pruebas.java  ·  Tema 9: Arrays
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
        ejecutar("TEMA 9 · ARRAYS", Pruebas.class, args);
    }

    @Titulo("Suma de un array")
    static void ejercicio01() {
        igual(6, llamar("sumaArray", (Object) new int[] {1, 2, 3}));
        igual(0, llamar("sumaArray", (Object) new int[] {}));
        igual(-1, llamar("sumaArray", (Object) new int[] {5, -6}));
        igual(100, llamar("sumaArray", (Object) new int[] {100}));
    }

    @Titulo("Media de un array")
    static void ejercicio02() {
        igual(5.0, llamar("mediaArray", (Object) new int[] {2, 4, 9}));
        igual(1.5, llamar("mediaArray", (Object) new int[] {1, 2}));
        igual(0.0, llamar("mediaArray", (Object) new int[] {}));
        igual(-2.0, llamar("mediaArray", (Object) new int[] {-2}));
    }

    @Titulo("El máximo")
    static void ejercicio03() {
        igual(9, llamar("maximo", (Object) new int[] {3, 9, 2}));
        igual(-2, llamar("maximo", (Object) new int[] {-5, -2, -8}));
        igual(7, llamar("maximo", (Object) new int[] {7}));
        igual(10, llamar("maximo", (Object) new int[] {10, 1, 10}));
        igual(8, llamar("maximo", (Object) new int[] {1, 2, 8}));
    }

    @Titulo("Posición del mínimo")
    static void ejercicio04() {
        igual(1, llamar("posicionDelMinimo", (Object) new int[] {5, 2, 8, 2}));
        igual(0, llamar("posicionDelMinimo", (Object) new int[] {1, 2, 3}));
        igual(2, llamar("posicionDelMinimo", (Object) new int[] {3, 2, 1}));
        igual(0, llamar("posicionDelMinimo", (Object) new int[] {9}));
    }

    @Titulo("Contar mayores que")
    static void ejercicio05() {
        igual(2, llamar("contarMayoresQue", new int[] {1, 5, 8, 3}, 4));
        igual(0, llamar("contarMayoresQue", new int[] {1, 2}, 10));
        igual(0, llamar("contarMayoresQue", new int[] {4, 4}, 4));
        igual(3, llamar("contarMayoresQue", new int[] {-1, 0, 1}, -5));
    }

    @Titulo("¿Contiene este valor?")
    static void ejercicio06() {
        verdadero(llamar("contiene", new int[] {4, 7, 9}, 7));
        falso(llamar("contiene", new int[] {4, 7, 9}, 5));
        falso(llamar("contiene", new int[] {}, 5));
        verdadero(llamar("contiene", new int[] {4, 7, 9}, 4));
        verdadero(llamar("contiene", new int[] {4, 7, 9}, 9));
    }

    @Titulo("Invertir un array")
    static void ejercicio07() {
        igual(new int[] {3, 2, 1}, llamar("invertir", (Object) new int[] {1, 2, 3}));
        igual(new int[] {}, llamar("invertir", (Object) new int[] {}));
        igual(new int[] {5}, llamar("invertir", (Object) new int[] {5}));
        igual(new int[] {4, 3, 2, 1}, llamar("invertir", (Object) new int[] {1, 2, 3, 4}));
        int[] original = {1, 2, 3};
        llamar("invertir", (Object) original);
        igual(new int[] {1, 2, 3}, original);
    }

    @Titulo("Solo los pares")
    static void ejercicio08() {
        igual(new int[] {2, 4, 6}, llamar("soloPares", (Object) new int[] {1, 2, 3, 4, 6}));
        igual(new int[] {}, llamar("soloPares", (Object) new int[] {1, 3}));
        igual(new int[] {0, -2}, llamar("soloPares", (Object) new int[] {0, -2, 5}));
        igual(new int[] {}, llamar("soloPares", (Object) new int[] {}));
    }

    @Titulo("¿Está ordenado?")
    static void ejercicio09() {
        verdadero(llamar("estaOrdenado", (Object) new int[] {1, 2, 2, 5}));
        falso(llamar("estaOrdenado", (Object) new int[] {1, 3, 2}));
        verdadero(llamar("estaOrdenado", (Object) new int[] {}));
        verdadero(llamar("estaOrdenado", (Object) new int[] {7}));
        falso(llamar("estaOrdenado", (Object) new int[] {5, 4, 3}));
    }

    @Titulo("Duplicar en el mismo array")
    static void ejercicio10() {
        int[] a = {1, 2, 3};
        llamar("duplicar", (Object) a);
        igual(new int[] {2, 4, 6}, a);
        int[] b = {};
        llamar("duplicar", (Object) b);
        igual(new int[] {}, b);
        int[] c = {-5, 0, 10};
        llamar("duplicar", (Object) c);
        igual(new int[] {-10, 0, 20}, c);
    }

    @Titulo("Rotar a la derecha")
    static void ejercicio11() {
        igual(new int[] {4, 1, 2, 3}, llamar("rotarDerecha", (Object) new int[] {1, 2, 3, 4}));
        igual(new int[] {7}, llamar("rotarDerecha", (Object) new int[] {7}));
        igual(new int[] {2, 1}, llamar("rotarDerecha", (Object) new int[] {1, 2}));
        igual(new int[] {}, llamar("rotarDerecha", (Object) new int[] {}));
    }

    @Titulo("Contar cada valor (frecuencias)")
    static void ejercicio12() {
        igual(new int[] {0, 0, 0, 0, 0, 2, 0, 1, 0, 0, 1}, llamar("frecuencias", (Object) new int[] {5, 7, 5, 10}));
        igual(new int[] {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, llamar("frecuencias", (Object) new int[] {}));
        igual(new int[] {3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, llamar("frecuencias", (Object) new int[] {0, 0, 0}));
    }

    @Titulo("Sumar dos matrices")
    static void ejercicio13() {
        igual(new int[][] {{11, 22}, {33, 44}}, llamar("sumarMatrices", new int[][] {{1, 2}, {3, 4}}, new int[][] {{10, 20}, {30, 40}}));
        igual(new int[][] {{0, 0, 0}}, llamar("sumarMatrices", new int[][] {{1, -1, 2}}, new int[][] {{-1, 1, -2}}));
    }

    @Titulo("Diagonal de una matriz")
    static void ejercicio14() {
        igual(5, llamar("sumaDiagonal", (Object) new int[][] {{1, 2}, {3, 4}}));
        igual(7, llamar("sumaDiagonal", (Object) new int[][] {{7}}));
        igual(15, llamar("sumaDiagonal", (Object) new int[][] {{1, 0, 0}, {9, 5, 9}, {9, 9, 9}}));
    }

    @Titulo("Transponer una matriz")
    static void ejercicio15() {
        igual(new int[][] {{1, 4}, {2, 5}, {3, 6}}, llamar("transpuesta", (Object) new int[][] {{1, 2, 3}, {4, 5, 6}}));
        igual(new int[][] {{1, 3}, {2, 4}}, llamar("transpuesta", (Object) new int[][] {{1, 2}, {3, 4}}));
        igual(new int[][] {{5}}, llamar("transpuesta", (Object) new int[][] {{5}}));
    }

    @Titulo("Sumar los argumentos de main")
    static void ejercicio16() {
        igual(42, llamar("sumaArgumentos", (Object) new String[] {"1", "2", "39"}));
        igual(0, llamar("sumaArgumentos", (Object) new String[] {}));
        igual(-3, llamar("sumaArgumentos", (Object) new String[] {"-5", "2"}));
    }
}
