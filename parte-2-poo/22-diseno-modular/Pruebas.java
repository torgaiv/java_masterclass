// Pruebas.java  ·  Tema 22: Diseño modular (mini-proyectos)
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
        ejecutar("TEMA 22 · DISEÑO MODULAR (MINI-PROYECTOS)", Pruebas.class, args);
    }

    @Titulo("Proyecto 1 · La biblioteca")
    static void ejercicio01() {
        Object l = crear("Libro", "Quijote");
        igual("Quijote", invocar(l, "getTitulo"));
        falso(invocar(l, "isPrestado"));
        invocar(l, "prestar");
        verdadero(invocar(l, "isPrestado"));
        invocar(l, "devolver");
        falso(invocar(l, "isPrestado"));
        Object b = crear("Biblioteca");
        igual(0, invocar(b, "disponibles"));
        invocar(b, "anadir", "Quijote");
        invocar(b, "anadir", "Rayuela");
        igual(2, invocar(b, "disponibles"));
        verdadero(invocar(b, "prestar", "Quijote"));
        falso(invocar(b, "prestar", "Quijote"));
        igual(1, invocar(b, "disponibles"));
        Object c = crear("Biblioteca");
        invocar(c, "anadir", "Dune");
        falso(invocar(c, "prestar", "Inexistente"));
        falso(invocar(c, "devolver", "Dune"));
        falso(invocar(c, "devolver", "Inexistente"));
        verdadero(invocar(c, "prestar", "Dune"));
        verdadero(invocar(c, "devolver", "Dune"));
        igual(1, invocar(c, "disponibles"));
        verdadero(esPrivado(crear("Libro", "x"), "titulo"));
        verdadero(esPrivado(crear("Libro", "x"), "prestado"));
    }

    @Titulo("Proyecto 2 · El carrito de la compra")
    static void ejercicio02() {
        Object p = crear("Producto", "pan", 1.5);
        igual("pan", invocar(p, "getNombre"));
        igual(1.5, invocar(p, "getPrecio"));
        lanzaAlCrear(IllegalArgumentException.class, "Producto", "gratis?", -1.0);
        Object c = crear("Carrito");
        igual(0.0, invocar(c, "total"));
        igual(0, invocar(c, "numeroDeArticulos"));
        invocar(c, "anadir", crear("Producto", "pan", 1.5), 2);
        invocar(c, "anadir", crear("Producto", "leche", 1.0), 3);
        igual(6.0, invocar(c, "total"));
        igual(5, invocar(c, "numeroDeArticulos"));
        Object d = crear("Carrito");
        Object manzana = crear("Producto", "manzana", 0.5);
        lanzaAlInvocar(IllegalArgumentException.class, d, "anadir", manzana, 0);
        lanzaAlInvocar(IllegalArgumentException.class, d, "anadir", manzana, -2);
        igual(0, invocar(d, "numeroDeArticulos"));
        Object e = crear("Carrito");
        invocar(e, "anadir", crear("Producto", "x", 10.0), 4);
        invocar(e, "vaciar");
        igual(0.0, invocar(e, "total"));
        igual(0, invocar(e, "numeroDeArticulos"));
    }

    @Titulo("Proyecto 3 · El banco")
    static void ejercicio03() {
        verdadero(esAbstracta("Cuenta"));
        verdadero(esSubtipo("CuentaAhorro", "Cuenta"));
        verdadero(esSubtipo("CuentaCorriente", "Cuenta"));
        Object a = crear("CuentaAhorro");
        invocar(a, "ingresar", 100.0);
        invocar(a, "retirar", 30.0);
        igual(70.0, invocar(a, "getSaldo"));
        lanzaAlInvocar(IllegalStateException.class, a, "retirar", 100.0);
        lanzaAlInvocar(IllegalArgumentException.class, a, "ingresar", 0.0);
        lanzaAlInvocar(IllegalArgumentException.class, a, "ingresar", -5.0);
        igual(70.0, invocar(a, "getSaldo"));
        Object c = crear("CuentaCorriente", 100.0);
        invocar(c, "ingresar", 50.0);
        invocar(c, "retirar", 120.0);
        igual(-70.0, invocar(c, "getSaldo"));
        lanzaAlInvocar(IllegalStateException.class, c, "retirar", 50.0);
        invocar(c, "retirar", 30.0);
        igual(-100.0, invocar(c, "getSaldo"));
        Object banco = crear("Banco");
        igual(0.0, invocar(banco, "saldoTotal"));
        Object a1 = crear("CuentaAhorro");
        Object c1 = crear("CuentaCorriente", 500.0);
        invocar(a1, "ingresar", 200.0);
        invocar(c1, "retirar", 80.0);
        invocar(banco, "abrir", a1);
        invocar(banco, "abrir", c1);
        igual(120.0, invocar(banco, "saldoTotal"));
        igual(1, invocar(banco, "cuentasConSaldoNegativo"));
    }

    @Titulo("Proyecto 4 · El aparcamiento")
    static void ejercicio04() {
        lanzaAlCrear(IllegalArgumentException.class, "Parking", 0);
        lanzaAlCrear(IllegalArgumentException.class, "Parking", -3);
        Object p = crear("Parking", 2);
        igual(2, invocar(p, "plazasLibres"));
        falso(invocar(p, "estaLleno"));
        verdadero(invocar(p, "entrar", "A"));
        falso(invocar(p, "entrar", "A"));
        verdadero(invocar(p, "entrar", "B"));
        falso(invocar(p, "entrar", "C"));
        igual(0, invocar(p, "plazasLibres"));
        verdadero(invocar(p, "estaLleno"));
        Object q = crear("Parking", 1);
        invocar(q, "entrar", "X");
        verdadero(invocar(q, "estaDentro", "X"));
        falso(invocar(q, "estaDentro", "Y"));
        falso(invocar(q, "salir", "Y"));
        verdadero(invocar(q, "salir", "X"));
        falso(invocar(q, "estaDentro", "X"));
        verdadero(invocar(q, "entrar", "Y"));
    }

    @Titulo("Proyecto 5 · Notas de un grupo")
    static void ejercicio05() {
        Object a = crear("Alumno", "Ana");
        igual(0.0, invocar(a, "media"));
        invocar(a, "anadirNota", 8.0);
        invocar(a, "anadirNota", 10.0);
        igual(9.0, invocar(a, "media"));
        igual(enumerado("Calificacion", "SOBRESALIENTE"), invocar(a, "calificacion"));
        igual("Ana", invocar(a, "getNombre"));
        Object b = crear("Alumno", "Luis");
        lanzaAlInvocar(IllegalArgumentException.class, b, "anadirNota", 11.0);
        lanzaAlInvocar(IllegalArgumentException.class, b, "anadirNota", -1.0);
        igual(0.0, invocar(b, "media"));
        igual(enumerado("Calificacion", "SUSPENSO"), invocar(b, "calificacion"));
        Object c = crear("Alumno", "Eva");
        invocar(c, "anadirNota", 5.0);
        igual(enumerado("Calificacion", "APROBADO"), invocar(c, "calificacion"));
        invocar(c, "anadirNota", 9.0);
        igual(7.0, invocar(c, "media"));
        igual(enumerado("Calificacion", "NOTABLE"), invocar(c, "calificacion"));
        Object g = crear("Grupo");
        igual(null, invocar(g, "mejor"));
        igual(0, invocar(g, "aprobados"));
        Object ana = crear("Alumno", "Ana");
        invocar(ana, "anadirNota", 9.0);
        Object luis = crear("Alumno", "Luis");
        invocar(luis, "anadirNota", 4.0);
        Object eva = crear("Alumno", "Eva");
        invocar(eva, "anadirNota", 5.0);
        invocar(g, "anadir", ana);
        invocar(g, "anadir", luis);
        invocar(g, "anadir", eva);
        igual(ana, invocar(g, "mejor"));
        igual(2, invocar(g, "aprobados"));
    }
}
