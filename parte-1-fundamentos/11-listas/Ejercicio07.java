// Ejercicio07.java
import java.util.ArrayList;

/*
 * EJERCICIO 7 · Quitar todas las apariciones de un valor  Dificultad: ★★★★☆
 * ────────────────────────────────────────────────────────────────────────
 *
 * QUÉ HAY QUE HACER
 *   Elimina de la lista TODAS las apariciones de un valor. El método no devuelve nada (void).
 *   Ojo con la trampa de remove: en un ArrayList<Integer>, remove(3) elimina la posición 3, no el valor 3. Para eliminar el valor hay que escribir  remove(Integer.valueOf(3)).
 *
 * EJEMPLOS
 *   quitarValor([3, 1, 3, 5], 3) → la lista queda [1, 5]
 *
 * PISTA
 *   Un while con lista.contains(valor) y lista.remove(Integer.valueOf(valor)); o recorrer de atrás hacia delante con remove(i).
 *
 * CÓMO SE HACE
 *   Completa el método de abajo: borra la línea «throw...» y escribe tu código en su lugar,
 *   terminando con  return ...;  (o sin return si el método es void).
 *
 * PARA COMPROBARLO:   java Pruebas.java 7      (o sin número, para ver todos los ejercicios)
 */
public class Ejercicio07 {

    static void quitarValor(ArrayList<Integer> numeros, int valor) {
        // TODO: escribe aquí tu solución
        throw new UnsupportedOperationException("EJERCICIO SIN HACER: sustituye esta línea por tu solución");
    }

    // Zona libre: aquí puedes probar tu método a mano con  java Ejercicio07.java
    public static void main(String[] args) {
        ArrayList<Integer> lista = new ArrayList<Integer>();
        lista.add(3);
        lista.add(1);
        lista.add(3);
        quitarValor(lista, 3);
        System.out.println(lista);
    }

}
