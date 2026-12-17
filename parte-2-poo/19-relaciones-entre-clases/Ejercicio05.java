// Ejercicio05.java
/*
 * EJERCICIO 5 · Uso: una impresora que usa documentos    Dificultad: ★★☆☆☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   La clase Documento ya está escrita (con getTitulo() y getPaginas()). Escribe la clase Impresora, que USA documentos solo en sus métodos (no los guarda como atributo):
 *       String imprimir(Documento d) → devuelve  "Imprimiendo <título> (<páginas> páginas)"
 *       int totalPaginas(Documento a, Documento b) → suma de las páginas de los dos
 *
 * EJEMPLOS
 *   imprimir(Documento("Informe", 12)) → "Imprimiendo Informe (12 páginas)"
 *
 * PISTA
 *   Es una relación de uso (dependencia): el Documento llega como parámetro y se olvida al terminar el método.
 *
 * CÓMO SE HACE
 *   Escribe tú la clase (o clases) que se piden, en el hueco marcado con TODO.
 *   Respeta los nombres EXACTOS de la clase, los atributos y los métodos: las pruebas los buscan por su nombre.
 *
 * PARA COMPROBARLO:   java Pruebas.java 5      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio05 {

    public static void main(String[] args) {
        // Zona libre: crea aquí tus objetos y pruébalos a mano
    }

}

class Documento {
    private String titulo;
    private int paginas;

    Documento(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = paginas;
    }

    String getTitulo() {
        return titulo;
    }

    int getPaginas() {
        return paginas;
    }
}

class Impresora {
    // TODO: métodos imprimir(Documento) y totalPaginas(Documento, Documento)
}
