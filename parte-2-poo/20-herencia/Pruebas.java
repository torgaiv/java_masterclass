// Pruebas.java  ·  Tema 20: Herencia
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
        ejecutar("TEMA 20 · HERENCIA", Pruebas.class, args);
    }

    @Titulo("Perro hereda de Animal")
    static void ejercicio01() {
        verdadero(esSubtipo("Perro", "Animal"));
        Object p = crear("Perro", "Rex");
        igual("Rex", invocar(p, "getNombre"));
        igual("...", invocar(p, "hacerSonido"));
    }

    @Titulo("Sobrescribir un método (@Override)")
    static void ejercicio02() {
        verdadero(esSubtipo("Cachorro", "Mascota"));
        verdadero(esSubtipo("Gato", "Mascota"));
        igual("Guau", invocar(crear("Cachorro", "Rex"), "hacerSonido"));
        igual("Miau", invocar(crear("Gato", "Tom"), "hacerSonido"));
        igual("Tom", invocar(crear("Gato", "Tom"), "getNombre"));
    }

    @Titulo("Empleado: heredar y añadir")
    static void ejercicio03() {
        verdadero(esSubtipo("Empleado", "Persona"));
        Object e = crear("Empleado", "Ana", 30, 1500.0);
        igual(1500.0, invocar(e, "getSueldo"));
        igual("Ana", invocar(e, "getNombre"));
        igual(30, invocar(e, "getEdad"));
        igual("Ana (30 años)", invocar(e, "descripcion"));
    }

    @Titulo("Llamar al método de la superclase (super)")
    static void ejercicio04() {
        igual("Eva (45 años) [directivo]", invocar(crear("Directivo", "Eva", 45), "descripcion"));
        igual("Luis (50 años) [directivo]", invocar(crear("Directivo", "Luis", 50), "descripcion"));
        verdadero(esSubtipo("Directivo", "Socio"));
    }

    @Titulo("Sueldo con extra según el puesto")
    static void ejercicio05() {
        igual(1000.0, invocar(crear("Trabajador", "Ana", 1000.0), "calcularSueldo"));
        verdadero(esSubtipo("Gerente", "Trabajador"));
        igual(2500.0, invocar(crear("Gerente", "Eva", 2000.0, 500.0), "calcularSueldo"));
        igual(1000.0, invocar(crear("Gerente", "Pau", 1000.0, 0.0), "calcularSueldo"));
    }

    @Titulo("Una jerarquía de vehículos")
    static void ejercicio06() {
        igual("Seat con 4 ruedas", invocar(crear("Coche", "Seat"), "descripcion"));
        igual("Honda con 2 ruedas", invocar(crear("Moto", "Honda"), "descripcion"));
        verdadero(esSubtipo("Coche", "Vehiculo"));
        verdadero(esSubtipo("Moto", "Vehiculo"));
        igual("Camión con 6 ruedas", invocar(crear("Vehiculo", "Camión", 6), "descripcion"));
    }

    @Titulo("toString heredado y sobrescrito")
    static void ejercicio07() {
        igual("Figura genérica", texto(crear("Figura", "genérica")));
        igual("Figura círculo de radio 2.5", texto(crear("Circulo", 2.5)));
        igual("Figura círculo de radio 1.0", texto(crear("Circulo", 1.0)));
        verdadero(esSubtipo("Circulo", "Figura"));
    }

    @Titulo("Una cadena de tres niveles")
    static void ejercicio08() {
        igual("ser vivo", invocar(crear("Ser"), "quienSoy"));
        igual("ser vivo > planta", invocar(crear("Planta"), "quienSoy"));
        igual("ser vivo > planta > árbol", invocar(crear("Arbol"), "quienSoy"));
        verdadero(esSubtipo("Arbol", "Ser"));
        verdadero(esSubtipo("Planta", "Ser"));
    }

    @Titulo("equals heredado y sobrescrito")
    static void ejercicio09() {
        Object a = crear("Alumno", "1A", "Ana");
        verdadero(invocar(a, "equals", crear("Alumno", "1A", "Ana María")));
        falso(invocar(a, "equals", crear("Alumno", "2B", "Ana")));
        Object b = crear("Alumno", "3C", "Luis");
        falso(invocar(b, "equals", (Object) null));
        falso(invocar(b, "equals", "3C"));
        verdadero(invocar(b, "equals", b));
        verdadero(esSubtipo("Alumno", "Ciudadano"));
    }
}
