// Pruebas.java  ·  Tema 18: static y métodos de objeto (toString, equals)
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
        ejecutar("TEMA 18 · STATIC Y MÉTODOS DE OBJETO", Pruebas.class, args);
    }

    @Titulo("Contar los objetos creados")
    static void ejercicio01() {
        igual(0, llamarDe("Cliente", "getTotalClientes"));
        crear("Cliente", "Ana");
        igual(1, llamarDe("Cliente", "getTotalClientes"));
        crear("Cliente", "Luis");
        crear("Cliente", "Eva");
        igual(3, llamarDe("Cliente", "getTotalClientes"));
    }

    @Titulo("Identificadores automáticos")
    static void ejercicio02() {
        Object a = crear("Pedido");
        Object b = crear("Pedido");
        Object c = crear("Pedido");
        igual(1, invocar(a, "getId"));
        igual(2, invocar(b, "getId"));
        igual(3, invocar(c, "getId"));
        igual(1, invocar(a, "getId"));
    }

    @Titulo("Una clase de utilidades")
    static void ejercicio03() {
        igual(8, llamarDe("Mates", "maximo", 3, 8));
        igual(9, llamarDe("Mates", "maximo", 9, 2));
        verdadero(llamarDe("Mates", "esPar", 4));
        falso(llamarDe("Mates", "esPar", 7));
        igual(9, llamarDe("Mates", "cuadrado", -3));
        igual(0, llamarDe("Mates", "cuadrado", 0));
    }

    @Titulo("Constante de clase")
    static void ejercicio04() {
        igual(121.0, llamarDe("Precio", "conIva", 100.0));
        igual(0.0, llamarDe("Precio", "conIva", 0.0));
        igual(60.5, llamarDe("Precio", "conIva", 50.0));
    }

    @Titulo("toString de un punto")
    static void ejercicio05() {
        igual("(3, 4)", texto(crear("Punto", 3, 4)));
        igual("(0, 0)", texto(crear("Punto", 0, 0)));
        igual("(-1, 7)", texto(crear("Punto", -1, 7)));
    }

    @Titulo("toString de un alumno")
    static void ejercicio06() {
        igual("Ana (nota 7.5)", texto(crear("Alumno", "Ana", 7.5)));
        igual("Luis (nota 10.0)", texto(crear("Alumno", "Luis", 10.0)));
        igual("Eva (nota 0.0)", texto(crear("Alumno", "Eva", 0.0)));
    }

    @Titulo("equals de un punto")
    static void ejercicio07() {
        Object a = crear("Pixel", 1, 2);
        verdadero(invocar(a, "equals", crear("Pixel", 1, 2)));
        falso(invocar(a, "equals", crear("Pixel", 2, 1)));
        falso(invocar(a, "equals", crear("Pixel", 1, 3)));
        Object b = crear("Pixel", 5, 5);
        verdadero(invocar(b, "equals", b));
        falso(invocar(b, "equals", (Object) null));
        falso(invocar(b, "equals", "no soy un punto"));
    }

    @Titulo("Una fecha con toString y equals")
    static void ejercicio08() {
        igual("05/03/2024", texto(crear("Fecha", 5, 3, 2024)));
        igual("25/12/1999", texto(crear("Fecha", 25, 12, 1999)));
        Object a = crear("Fecha", 1, 1, 2000);
        verdadero(invocar(a, "equals", crear("Fecha", 1, 1, 2000)));
        falso(invocar(a, "equals", crear("Fecha", 2, 1, 2000)));
        falso(invocar(a, "equals", crear("Fecha", 1, 2, 2000)));
        falso(invocar(a, "equals", crear("Fecha", 1, 1, 2001)));
        falso(invocar(a, "equals", (Object) null));
    }

    @Titulo("Distancia entre dos puntos")
    static void ejercicio09() {
        igual(5.0, llamar("distancia", crear("Pueblo", 0, 0), crear("Pueblo", 3, 4)));
        igual(0.0, llamar("distancia", crear("Pueblo", 2, 2), crear("Pueblo", 2, 2)));
        igual(10.0, llamar("distancia", crear("Pueblo", -3, 0), crear("Pueblo", 3, 8)));
    }

    @Titulo("El planeta más lejano")
    static void ejercicio10() {
        Object a = crear("Planeta", 1, 1);
        Object b = crear("Planeta", 5, 0);
        Object c = crear("Planeta", 2, 2);
        java.util.ArrayList<Object> lista = new java.util.ArrayList<Object>();
        lista.add(a);
        lista.add(b);
        lista.add(c);
        igual(b, llamar("masLejano", lista));
        Object d = crear("Planeta", 3, 4);
        Object e = crear("Planeta", 4, 3);
        java.util.ArrayList<Object> empate = new java.util.ArrayList<Object>();
        empate.add(d);
        empate.add(e);
        igual(d, llamar("masLejano", empate));
    }

    @Titulo("🚀 Un record")
    static void ejercicio11() {
        Object p = crear("Par", 1, 2);
        igual(1, invocar(p, "a"));
        igual(2, invocar(p, "b"));
        igual("Par[a=1, b=2]", texto(p));
        verdadero(invocar(crear("Par", 3, 4), "equals", crear("Par", 3, 4)));
        falso(invocar(crear("Par", 3, 4), "equals", crear("Par", 4, 3)));
    }
}
