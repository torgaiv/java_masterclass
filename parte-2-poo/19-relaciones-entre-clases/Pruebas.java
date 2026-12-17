// Pruebas.java  ·  Tema 19: Relaciones entre clases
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
        ejecutar("TEMA 19 · RELACIONES ENTRE CLASES", Pruebas.class, args);
    }

    @Titulo("Asociación: un libro y su autor")
    static void ejercicio01() {
        Object autor = crear("Autor", "Juan Ramón Jiménez");
        Object libro = crear("Libro", "Platero y yo", autor);
        igual("Platero y yo", invocar(libro, "getTitulo"));
        igual(autor, invocar(libro, "getAutor"));
        igual("Platero y yo, de Juan Ramón Jiménez", invocar(libro, "descripcion"));
        Object l2 = crear("Libro", "Rayuela", crear("Autor", "Cortázar"));
        igual("Rayuela, de Cortázar", invocar(l2, "descripcion"));
    }

    @Titulo("Agregación: un equipo de jugadores")
    static void ejercicio02() {
        Object e = crear("Equipo");
        igual(0, invocar(e, "numeroDeJugadores"));
        igual(0, invocar(e, "golesDelEquipo"));
        invocar(e, "fichar", crear("Jugador", "Ana", 3));
        invocar(e, "fichar", crear("Jugador", "Luis", 5));
        igual(2, invocar(e, "numeroDeJugadores"));
        igual(8, invocar(e, "golesDelEquipo"));
        Object a = crear("Equipo");
        Object b = crear("Equipo");
        invocar(a, "fichar", crear("Jugador", "Eva", 1));
        igual(1, invocar(a, "numeroDeJugadores"));
        igual(0, invocar(b, "numeroDeJugadores"));
    }

    @Titulo("Agregación: despedir y buscar")
    static void ejercicio03() {
        Object e = crear("Plantilla");
        igual(null, invocar(e, "goleador"));
        Object ana = crear("Futbolista", "Ana", 3);
        Object luis = crear("Futbolista", "Luis", 9);
        Object eva = crear("Futbolista", "Eva", 9);
        invocar(e, "fichar", ana);
        invocar(e, "fichar", luis);
        invocar(e, "fichar", eva);
        igual(luis, invocar(e, "goleador"));
        Object f = crear("Plantilla");
        invocar(f, "fichar", crear("Futbolista", "Ana", 3));
        invocar(f, "fichar", crear("Futbolista", "Luis", 9));
        verdadero(invocar(f, "despedir", "Luis"));
        falso(invocar(f, "despedir", "Luis"));
        falso(invocar(f, "despedir", "Zoe"));
        igual("Ana", invocar(invocar(f, "goleador"), "getNombre"));
    }

    @Titulo("Composición: una casa y sus habitaciones")
    static void ejercicio04() {
        Object c = crear("Casa", 3, 12);
        igual(3, invocar(c, "numeroDeHabitaciones"));
        igual(36, invocar(c, "metrosTotales"));
        Object d = crear("Casa", 0, 10);
        igual(0, invocar(d, "numeroDeHabitaciones"));
        igual(0, invocar(d, "metrosTotales"));
        igual(50, invocar(crear("Casa", 5, 10), "metrosTotales"));
    }

    @Titulo("Uso: una impresora que usa documentos")
    static void ejercicio05() {
        Object imp = crear("Impresora");
        igual("Imprimiendo Informe (12 páginas)", invocar(imp, "imprimir", crear("Documento", "Informe", 12)));
        igual(15, invocar(imp, "totalPaginas", crear("Documento", "A", 5), crear("Documento", "B", 10)));
    }

    @Titulo("Asociación opcional: la mascota (null)")
    static void ejercicio06() {
        Object p = crear("Persona", "Ana");
        igual("Ana no tiene mascota", invocar(p, "descripcion"));
        invocar(p, "adoptar", crear("Mascota", "Rex"));
        igual("Ana tiene a Rex", invocar(p, "descripcion"));
        igual("Luis no tiene mascota", invocar(crear("Persona", "Luis"), "descripcion"));
    }

    @Titulo("Asociación en los dos sentidos")
    static void ejercicio07() {
        Object curso = crear("Curso", "Java");
        Object ana = crear("Alumno", "Ana");
        Object luis = crear("Alumno", "Luis");
        igual(null, invocar(ana, "getCurso"));
        invocar(ana, "matricular", curso);
        invocar(luis, "matricular", curso);
        igual(curso, invocar(ana, "getCurso"));
        igual(2, invocar(curso, "numeroDeAlumnos"));
        igual("Java", invocar(invocar(luis, "getCurso"), "getNombre"));
        Object c2 = crear("Curso", "Python");
        igual(0, invocar(c2, "numeroDeAlumnos"));
        igual(0, ((ArrayList<?>) invocar(c2, "getAlumnos")).size());
    }
}
