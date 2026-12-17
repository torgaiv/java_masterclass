// Pruebas.java  ·  Tema 2: Tu primer programa en Java
//
//   Cómo se usa:
//
//       Clic derecho en este archivo → Run Java   → prueba todos los ejercicios de esta carpeta
//
//   o desde una terminal abierta en ESTA carpeta:
//
//       java Pruebas.java              → prueba todos los ejercicios y muestra el resultado
//       java Pruebas.java 2            → prueba solo el ejercicio 2 (con todos los detalles)
//
//   Cada ejercicio se compila y se prueba POR SEPARADO: si uno no compila, los demás
//   siguen funcionando. (Los archivos EjemploNN.java ya están resueltos: no se prueban.)
//
//   Lo que ves aquí abajo son las comprobaciones. Léelas si un ejercicio falla: te dicen
//   exactamente qué texto se espera. (El código que hace funcionar todo esto está en Motor.java.)

public class Pruebas extends Motor {

    public static void main(String[] args) {
        ejecutar("TEMA 2 · TU PRIMER PROGRAMA", Pruebas.class, args);
    }

    // Ayuda: ejecuta el main del ejercicio y devuelve lo que ha escrito en pantalla.
    static String loQueMuestra() {
        return salida("main", (Object) new String[0]);
    }

    @Titulo("Tu propio saludo")
    static void ejercicio01() {
        igualTexto("¡Hola, Java!", loQueMuestra());
    }

    @Titulo("Tres líneas")
    static void ejercicio02() {
        igualTexto("Me llamo Java\nEstoy aprendiendo a programar\n¡Allá voy!", loQueMuestra());
    }
}
