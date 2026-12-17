// Ejercicio06.java
import java.util.ArrayList;

/*
 * EJERCICIO 6 · Quitar los negativos                     Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Elimina de la lista (modificándola) todos los números negativos. El método no devuelve nada (void).
 *   Cuidado: si eliminas elementos mientras avanzas con un for normal, te saltarás elementos. Piensa cómo evitarlo (por ejemplo, recorriendo de atrás hacia delante).
 *
 * EJEMPLOS
 *   [1, -2, -3, 4] → la lista queda [1, 4]
 *
 * PISTA
 *   Recorre de la última posición a la 0:  for (int i = lista.size() - 1; i >= 0; i--)  y usa lista.remove(i).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 6      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio06 {

    static void quitarNegativos(ArrayList<Integer> numeros) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio06.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(1);
        lista.add(-2);
        lista.add(-3);
        quitarNegativos(lista);
        System.out.println(lista);
    }

}
