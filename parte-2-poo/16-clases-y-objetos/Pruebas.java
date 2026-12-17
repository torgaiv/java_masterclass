// Pruebas.java  ·  Tema 16: Clases y objetos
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
        ejecutar("TEMA 16 · CLASES Y OBJETOS", Pruebas.class, args);
    }

    // Ayuda: crea un objeto de la clase indicada (con atributos nombre y nota) y le da valores.
    static Object conNota(String clase, String nombre, double nota) {
        Object a = crear(clase);
        asignar(a, "nombre", nombre);
        asignar(a, "nota", nota);
        return a;
    }

    @Titulo("Tu primera clase: Punto")
    static void ejercicio01() {
        Object p = crear("Punto");
        igual(0, valorDe(p, "x"));
        asignar(p, "x", 3);
        asignar(p, "y", 4);
        igual(3, valorDe(p, "x"));
        igual(4, valorDe(p, "y"));
        Object q = crear("Punto");
        asignar(q, "x", -7);
        igual("Integer", tipo(valorDe(q, "x")));
        igual(0, valorDe(q, "y"));
    }

    @Titulo("Un registro de Alumno")
    static void ejercicio02() {
        Object a = crear("Alumno");
        asignar(a, "nombre", "Ana");
        asignar(a, "nota", 7.5);
        asignar(a, "turno", 1);
        igual("Ana", valorDe(a, "nombre"));
        igual(7.5, valorDe(a, "nota"));
        igual(1, valorDe(a, "turno"));
        Object b = crear("Alumno");
        igual("Double", tipo(valorDe(b, "nota")));
        igual(0.0, valorDe(b, "nota"));
        igual(null, valorDe(b, "nombre"));
    }

    @Titulo("Rectángulo con comportamiento")
    static void ejercicio03() {
        Object r = crear("Rectangulo");
        asignar(r, "x1", 10);
        asignar(r, "y1", 20);
        asignar(r, "x2", 40);
        asignar(r, "y2", 50);
        igual(30, invocar(r, "base"));
        igual(30, invocar(r, "altura"));
        igual(900, invocar(r, "area"));
        Object s = crear("Rectangulo");
        asignar(s, "x2", 5);
        asignar(s, "y2", 4);
        igual(5, invocar(s, "base"));
        igual(4, invocar(s, "altura"));
        igual(20, invocar(s, "area"));
        Object t = crear("Rectangulo");
        igual(0, invocar(t, "area"));
    }

    @Titulo("El contador")
    static void ejercicio04() {
        Object c = crear("Contador");
        igual(0, valorDe(c, "valor"));
        invocar(c, "incrementar");
        invocar(c, "incrementar");
        invocar(c, "incrementar");
        invocar(c, "decrementar");
        igual(2, valorDe(c, "valor"));
        invocar(c, "reiniciar");
        igual(0, valorDe(c, "valor"));
        Object a = crear("Contador");
        Object b = crear("Contador");
        invocar(a, "incrementar");
        igual(1, valorDe(a, "valor"));
        igual(0, valorDe(b, "valor"));
    }

    @Titulo("El círculo")
    static void ejercicio05() {
        Object c = crear("Circulo");
        asignar(c, "radio", 1.0);
        igual(Math.PI, invocar(c, "area"));
        igual(2 * Math.PI, invocar(c, "perimetro"));
        Object d = crear("Circulo");
        asignar(d, "radio", 2.5);
        igual(Math.PI * 6.25, invocar(d, "area"));
        igual(5 * Math.PI, invocar(d, "perimetro"));
        Object e = crear("Circulo");
        igual(0.0, invocar(e, "area"));
    }

    @Titulo("La cuenta bancaria")
    static void ejercicio06() {
        Object c = crear("Cuenta");
        invocar(c, "ingresar", 100.0);
        igual(100.0, valorDe(c, "saldo"));
        verdadero(invocar(c, "retirar", 30.0));
        igual(70.0, valorDe(c, "saldo"));
        falso(invocar(c, "retirar", 100.0));
        igual(70.0, valorDe(c, "saldo"));
        Object d = crear("Cuenta");
        falso(invocar(d, "retirar", 0.01));
        verdadero(invocar(d, "retirar", 0.0));
        invocar(d, "ingresar", 50.0);
        verdadero(invocar(d, "retirar", 50.0));
        igual(0.0, valorDe(d, "saldo"));
    }

    @Titulo("Referencias: modificar un objeto que te pasan")
    static void ejercicio07() {
        Object c = crear("Cuentapasos");
        asignar(c, "valor", 5);
        llamar("sumarVarios", c, 3);
        igual(8, valorDe(c, "valor"));
        Object d = crear("Cuentapasos");
        llamar("sumarVarios", d, 0);
        igual(0, valorDe(d, "valor"));
        llamar("sumarVarios", d, 10);
        igual(10, valorDe(d, "valor"));
    }

    @Titulo("Copia frente a alias")
    static void ejercicio08() {
        Object a = crear("Marcador");
        asignar(a, "valor", 4);
        Object b = llamar("copiar", a);
        igual(4, valorDe(b, "valor"));
        asignar(b, "valor", 99);
        igual(4, valorDe(a, "valor"));
        falso(a == b);
    }

    @Titulo("El nombre de un estudiante que puede ser null")
    static void ejercicio09() {
        igual("Ana", llamar("nombreOVacio", conNota("Estudiante", "Ana", 7.0)));
        igual("", llamar("nombreOVacio", (Object) null));
    }

    @Titulo("La nota media de una lista de gimnastas")
    static void ejercicio10() {
        ArrayList<Object> lista = new ArrayList<Object>();
        lista.add(conNota("Gimnasta", "Ana", 8.0));
        lista.add(conNota("Gimnasta", "Luis", 6.0));
        igual(7.0, llamar("notaMedia", lista));
        igual(0.0, llamar("notaMedia", new ArrayList<Object>()));
        ArrayList<Object> una = new ArrayList<Object>();
        una.add(conNota("Gimnasta", "Eva", 9.5));
        igual(9.5, llamar("notaMedia", una));
    }

    @Titulo("El mejor concursante")
    static void ejercicio11() {
        Object ana = conNota("Concursante", "Ana", 8.0);
        Object luis = conNota("Concursante", "Luis", 9.0);
        Object eva = conNota("Concursante", "Eva", 7.0);
        ArrayList<Object> lista = new ArrayList<Object>();
        lista.add(ana);
        lista.add(luis);
        lista.add(eva);
        igual(luis, llamar("mejorConcursante", lista));
        Object a = conNota("Concursante", "A", 5.0);
        Object b = conNota("Concursante", "B", 5.0);
        ArrayList<Object> empate = new ArrayList<Object>();
        empate.add(a);
        empate.add(b);
        igual(a, llamar("mejorConcursante", empate));
    }
}
