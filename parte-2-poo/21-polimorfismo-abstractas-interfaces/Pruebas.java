// Pruebas.java  ·  Tema 21: Polimorfismo, clases abstractas e interfaces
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
        ejecutar("TEMA 21 · POLIMORFISMO, ABSTRACTAS E INTERFACES", Pruebas.class, args);
    }

    @Titulo("Polimorfismo: un concierto de animales")
    static void ejercicio01() {
        ArrayList<Object> lista = new ArrayList<Object>();
        lista.add(crear("Perro"));
        lista.add(crear("Gato"));
        lista.add(crear("Perro"));
        igual("Guau-Miau-Guau", llamar("concierto", lista));
        igual("", llamar("concierto", new ArrayList<Object>()));
        ArrayList<Object> una = new ArrayList<Object>();
        una.add(crear("Animal"));
        igual("...", llamar("concierto", una));
    }

    @Titulo("Una clase abstracta: Figura")
    static void ejercicio02() {
        verdadero(esAbstracta("Figura"));
        falso(esAbstracta("Circulo"));
        verdadero(esSubtipo("Circulo", "Figura"));
        verdadero(esSubtipo("Triangulo", "Figura"));
        igual(Math.PI, invocar(crear("Circulo", 1.0), "area"));
        igual(Math.PI * 4, invocar(crear("Circulo", 2.0), "area"));
        igual(6.0, invocar(crear("Triangulo", 4.0, 3.0), "area"));
        igual(0.0, invocar(crear("Triangulo", 0.0, 5.0), "area"));
    }

    @Titulo("Sumar las áreas de una lista de figuras")
    static void ejercicio03() {
        ArrayList<Object> lista = new ArrayList<Object>();
        lista.add(crear("Cuadrado", 2.0));
        lista.add(crear("Rectangulo", 3.0, 4.0));
        igual(16.0, llamar("areaTotal", lista));
        igual(0.0, llamar("areaTotal", new ArrayList<Object>()));
        ArrayList<Object> dos = new ArrayList<Object>();
        dos.add(crear("Cuadrado", 1.0));
        dos.add(crear("Cuadrado", 3.0));
        igual(10.0, llamar("areaTotal", dos));
    }

    @Titulo("La parcela más grande")
    static void ejercicio04() {
        Object c = crear("ParcelaCuadrada", 2.0);
        Object r = crear("ParcelaRectangular", 3.0, 4.0);
        Object c2 = crear("ParcelaCuadrada", 1.0);
        ArrayList<Object> lista = new ArrayList<Object>();
        lista.add(c);
        lista.add(r);
        lista.add(c2);
        igual(r, llamar("masGrande", lista));
        Object a = crear("ParcelaCuadrada", 2.0);
        Object b = crear("ParcelaRectangular", 1.0, 4.0);
        ArrayList<Object> empate = new ArrayList<Object>();
        empate.add(a);
        empate.add(b);
        igual(a, llamar("masGrande", empate));
    }

    @Titulo("Tu primera interfaz")
    static void ejercicio05() {
        verdadero(esInterfaz("Volador"));
        falso(esInterfaz("Pajaro"));
        verdadero(esSubtipo("Pajaro", "Volador"));
        verdadero(esSubtipo("Avion", "Volador"));
        igual("bate las alas", invocar(crear("Pajaro"), "volar"));
        igual("despega con motores", invocar(crear("Avion"), "volar"));
    }

    @Titulo("Hacer volar a todos")
    static void ejercicio06() {
        ArrayList<Object> lista = new ArrayList<Object>();
        lista.add(crear("Mosca"));
        lista.add(crear("Helicoptero"));
        igual("bate las alas / despega con motores", llamar("despegarTodos", lista));
        igual("", llamar("despegarTodos", new ArrayList<Object>()));
    }

    @Titulo("Una interfaz con varias implementaciones")
    static void ejercicio07() {
        verdadero(esInterfaz("Descuento"));
        verdadero(esSubtipo("SinDescuento", "Descuento"));
        verdadero(esSubtipo("DescuentoPorcentaje", "Descuento"));
        verdadero(esSubtipo("DescuentoFijo", "Descuento"));
        igual(50.0, invocar(crear("SinDescuento"), "aplicar", 50.0));
        igual(40.0, invocar(crear("DescuentoPorcentaje", 20.0), "aplicar", 50.0));
        igual(0.0, invocar(crear("DescuentoPorcentaje", 100.0), "aplicar", 50.0));
        igual(40.0, invocar(crear("DescuentoFijo", 10.0), "aplicar", 50.0));
        igual(0.0, invocar(crear("DescuentoFijo", 10.0), "aplicar", 6.0));
    }

    @Titulo("Tu propia excepción")
    static void ejercicio08() {
        verdadero(esSubtipo("SaldoInsuficienteException", "Exception"));
        Object c = crear("Cuenta", 100.0);
        invocar(c, "retirar", 30.0);
        igual(70.0, invocar(c, "getSaldo"));
        Object d = crear("Cuenta", 100.0);
        lanzaAlInvocar("SaldoInsuficienteException", d, "retirar", 500.0);
        igual(100.0, invocar(d, "getSaldo"));
        Object e = crear("Cuenta", 10.0);
        igual("Saldo insuficiente", mensajeDeError(e, "retirar", 20.0));
    }

    @Titulo("🚀 instanceof: acceder a lo específico")
    static void ejercicio09() {
        igual("encuentra un hueso", llamar("accion", crear("Cachorro")));
        igual("se estira", llamar("accion", crear("Gatito")));
        igual("nada", llamar("accion", crear("Mascota")));
    }
}
