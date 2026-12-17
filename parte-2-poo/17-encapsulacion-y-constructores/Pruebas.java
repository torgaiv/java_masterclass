// Pruebas.java  ·  Tema 17: Encapsulación y constructores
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
        ejecutar("TEMA 17 · ENCAPSULACIÓN Y CONSTRUCTORES", Pruebas.class, args);
    }

    @Titulo("Atributos privados con getters")
    static void ejercicio01() {
        Object p = crear("Persona", "Ana", 30);
        igual("Ana", invocar(p, "getNombre"));
        igual(30, invocar(p, "getEdad"));
        Object q = crear("Persona", "Luis", 5);
        igual("Luis", invocar(q, "getNombre"));
        igual(5, invocar(q, "getEdad"));
        Object r = crear("Persona", "Eva", 1);
        verdadero(esPrivado(r, "nombre"));
        verdadero(esPrivado(r, "edad"));
    }

    @Titulo("Un setter que valida")
    static void ejercicio02() {
        Object a = crear("Alumno");
        igual(0.0, invocar(a, "getNota"));
        invocar(a, "setNota", 7.5);
        igual(7.5, invocar(a, "getNota"));
        verdadero(esPrivado(a, "nota"));
        Object b = crear("Alumno");
        invocar(b, "setNota", 6.0);
        lanzaAlInvocar(IllegalArgumentException.class, b, "setNota", 11.0);
        lanzaAlInvocar(IllegalArgumentException.class, b, "setNota", -0.5);
        igual(6.0, invocar(b, "getNota"));
        Object c = crear("Alumno");
        invocar(c, "setNota", 0.0);
        invocar(c, "setNota", 10.0);
        igual(10.0, invocar(c, "getNota"));
    }

    @Titulo("Constructor que valida")
    static void ejercicio03() {
        Object c = crear("Cuenta", 100.0);
        igual(100.0, invocar(c, "getSaldo"));
        invocar(c, "retirar", 30.0);
        igual(70.0, invocar(c, "getSaldo"));
        invocar(c, "ingresar", 5.0);
        igual(75.0, invocar(c, "getSaldo"));
        lanzaAlCrear(IllegalArgumentException.class, "Cuenta", -5.0);
        Object d = crear("Cuenta", 0.0);
        igual(0.0, invocar(d, "getSaldo"));
        Object e = crear("Cuenta", 70.0);
        lanzaAlInvocar(IllegalStateException.class, e, "retirar", 500.0);
        igual(70.0, invocar(e, "getSaldo"));
        verdadero(esPrivado(crear("Cuenta", 1.0), "saldo"));
    }

    @Titulo("Constructores sobrecargados")
    static void ejercicio04() {
        Object f = crear("Fecha", 25, 12, 2023);
        igual(25, invocar(f, "getDia"));
        igual(12, invocar(f, "getMes"));
        igual(2023, invocar(f, "getAnio"));
        Object g = crear("Fecha", 7);
        igual(7, invocar(g, "getDia"));
        igual(1, invocar(g, "getMes"));
        igual(1900, invocar(g, "getAnio"));
        Object h = crear("Fecha");
        igual(1, invocar(h, "getDia"));
        igual(1, invocar(h, "getMes"));
        igual(1900, invocar(h, "getAnio"));
        verdadero(esPrivado(crear("Fecha"), "anio"));
    }

    @Titulo("Constructor de copia")
    static void ejercicio05() {
        Object a = crear("Punto", 3, 4);
        Object b = crear("Punto", a);
        igual(3, invocar(b, "getX"));
        igual(4, invocar(b, "getY"));
        falso(a == b);
        Object c = crear("Punto", 1, 1);
        Object d = crear("Punto", c);
        invocar(c, "setX", 99);
        igual(1, invocar(d, "getX"));
        igual(99, invocar(c, "getX"));
    }

    @Titulo("Rectángulo encapsulado")
    static void ejercicio06() {
        Object r = crear("Rectangulo", 3.0, 4.0);
        igual(12.0, invocar(r, "getArea"));
        igual(3.0, invocar(r, "getAncho"));
        igual(4.0, invocar(r, "getAlto"));
        lanzaAlCrear(IllegalArgumentException.class, "Rectangulo", 0.0, 4.0);
        lanzaAlCrear(IllegalArgumentException.class, "Rectangulo", 3.0, -1.0);
        Object s = crear("Rectangulo", 2.0, 5.0);
        invocar(s, "setAncho", 10.0);
        igual(50.0, invocar(s, "getArea"));
        lanzaAlInvocar(IllegalArgumentException.class, s, "setAncho", 0.0);
        igual(10.0, invocar(s, "getAncho"));
        verdadero(esPrivado(crear("Rectangulo", 1.0, 1.0), "ancho"));
    }

    @Titulo("El coche que acelera")
    static void ejercicio07() {
        Object c = crear("Coche");
        igual(0, invocar(c, "getVelocidad"));
        invocar(c, "acelerar", 120);
        igual(120, invocar(c, "getVelocidad"));
        invocar(c, "acelerar", 120);
        igual(200, invocar(c, "getVelocidad"));
        invocar(c, "frenar", 50);
        igual(150, invocar(c, "getVelocidad"));
        invocar(c, "frenar", 500);
        igual(0, invocar(c, "getVelocidad"));
        verdadero(esPrivado(crear("Coche"), "velocidad"));
    }

    @Titulo("Una hora siempre válida")
    static void ejercicio08() {
        Object h = crear("Hora", 23, 50);
        Object tarde = invocar(h, "masMinutos", 20);
        igual("00:10", invocar(tarde, "formato"));
        igual("23:50", invocar(h, "formato"));
        igual("07:05", invocar(crear("Hora", 7, 5), "formato"));
        igual(7, invocar(crear("Hora", 7, 5), "getHoras"));
        igual(5, invocar(crear("Hora", 7, 5), "getMinutos"));
        lanzaAlCrear(IllegalArgumentException.class, "Hora", 24, 0);
        lanzaAlCrear(IllegalArgumentException.class, "Hora", 12, 60);
        lanzaAlCrear(IllegalArgumentException.class, "Hora", -1, 0);
        Object a = crear("Hora", 10, 30);
        igual("12:00", invocar(invocar(a, "masMinutos", 90), "formato"));
        igual("10:30", invocar(invocar(a, "masMinutos", 0), "formato"));
        igual("10:30", invocar(invocar(a, "masMinutos", 24 * 60), "formato"));
    }
}
