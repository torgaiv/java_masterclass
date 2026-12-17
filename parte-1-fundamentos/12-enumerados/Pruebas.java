// Pruebas.java  ·  Tema 12: Enumerados (enum)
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
        ejecutar("TEMA 12 · ENUMERADOS", Pruebas.class, args);
    }

    @Titulo("¿Qué hago con el semáforo?")
    static void ejercicio01() {
        igual("parar", llamar("accion", enumerado("Semaforo", "ROJO")));
        igual("precaución", llamar("accion", enumerado("Semaforo", "AMARILLO")));
        igual("avanzar", llamar("accion", enumerado("Semaforo", "VERDE")));
    }

    @Titulo("El siguiente color del semáforo")
    static void ejercicio02() {
        igual(enumerado("ColorSemaforo", "AMARILLO"), llamar("siguiente", enumerado("ColorSemaforo", "VERDE")));
        igual(enumerado("ColorSemaforo", "ROJO"), llamar("siguiente", enumerado("ColorSemaforo", "AMARILLO")));
        igual(enumerado("ColorSemaforo", "VERDE"), llamar("siguiente", enumerado("ColorSemaforo", "ROJO")));
    }

    @Titulo("¿Es fin de semana?")
    static void ejercicio03() {
        verdadero(llamar("esFinDeSemana", enumerado("Dia", "SABADO")));
        verdadero(llamar("esFinDeSemana", enumerado("Dia", "DOMINGO")));
        falso(llamar("esFinDeSemana", enumerado("Dia", "MARTES")));
        falso(llamar("esFinDeSemana", enumerado("Dia", "VIERNES")));
        falso(llamar("esFinDeSemana", enumerado("Dia", "LUNES")));
    }

    @Titulo("Tipo de entrada y su precio")
    static void ejercicio04() {
        igual(10, llamar("precio", enumerado("Entrada", "NORMAL")));
        igual(6, llamar("precio", enumerado("Entrada", "REDUCIDA")));
        igual(0, llamar("precio", enumerado("Entrada", "GRATIS")));
    }

    @Titulo("Texto a enum")
    static void ejercicio05() {
        igual(enumerado("DiaSemana", "LUNES"), llamar("aDia", "lunes"));
        igual(enumerado("DiaSemana", "SABADO"), llamar("aDia", "Sabado"));
        igual(enumerado("DiaSemana", "DOMINGO"), llamar("aDia", "DOMINGO"));
    }

    @Titulo("Todos los valores de un enum")
    static void ejercicio06() {
        igual("LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO", llamar("todosLosDias"));
    }

    @Titulo("Declara tu propio enum")
    static void ejercicio07() {
        igual(enumerado("Estacion", "VERANO"), llamar("estacionDelMes", 7));
        igual(enumerado("Estacion", "INVIERNO"), llamar("estacionDelMes", 12));
        igual(enumerado("Estacion", "INVIERNO"), llamar("estacionDelMes", 1));
        igual(enumerado("Estacion", "PRIMAVERA"), llamar("estacionDelMes", 3));
        igual(enumerado("Estacion", "OTONO"), llamar("estacionDelMes", 10));
        igual(enumerado("Estacion", "VERANO"), llamar("estacionDelMes", 8));
        igual(enumerado("Estacion", "OTONO"), llamar("estacionDelMes", 11));
    }

    @Titulo("🚀 Enum con datos: el peso en otro planeta")
    static void ejercicio08() {
        igual(98.0, llamar("pesoEn", enumerado("Planeta", "TIERRA"), 10.0));
        igual(16.0, llamar("pesoEn", enumerado("Planeta", "LUNA"), 10.0));
        igual(37.0, llamar("pesoEn", enumerado("Planeta", "MARTE"), 10.0));
        igual(0.0, llamar("pesoEn", enumerado("Planeta", "MARTE"), 0.0));
    }
}
