<!-- resumen: ArrayList: listas que crecen y decrecen, y una introducción a los diccionarios HashMap. -->
# Tema 11: Listas dinámicas (`ArrayList`)

> **🎯 En este tema aprenderás:**
>
> - Por qué los arrays no siempre bastan y qué es un `ArrayList`.
> - A añadir, consultar, modificar y eliminar elementos de una lista.
> - A recorrer una lista y a evitar los errores típicos.
> - Cuándo usar un array y cuándo un `ArrayList`.
> - 🚀 Una primera idea de los diccionarios (`HashMap`).

Un array tiene **tamaño fijo**. Si estás guardando las tareas pendientes de un usuario, no sabes cuántas habrá: puede añadir y borrar cuando quiera. Para eso existe el **`ArrayList`**: una lista que **cambia de tamaño automáticamente** al añadir o eliminar elementos, y a la vez permite acceder a cualquier elemento por su posición, igual que un array.

## Crear una lista

```java
import java.util.ArrayList;          // hay que importarla

ArrayList<Integer> numeros = new ArrayList<Integer>();       // lista de enteros, vacía
ArrayList<String> nombres = new ArrayList<String>();         // lista de textos
ArrayList<Double> notas = new ArrayList<Double>();           // lista de reales
```

Lo que va entre `< >` indica **el tipo de los elementos** que contendrá la lista. Una lista de `Integer` solo admite enteros; una de `String`, solo textos.

> **📌 Importante:** entre los `< >` **no se pueden usar tipos primitivos**. Se usan sus versiones "con mayúscula", llamadas **clases envoltorio**:
>
> | Primitivo | En la lista se escribe |
> |---|---|
> | `int` | `Integer` |
> | `double` | `Double` |
> | `boolean` | `Boolean` |
> | `char` | `Character` |
>
> Java convierte automáticamente entre un `int` y un `Integer`, así que **en el día a día casi no lo notarás**: `numeros.add(5)` funciona sin más.

## Operaciones básicas

| Método | Qué hace |
|---|---|
| `add(x)` | añade `x` **al final** |
| `add(i, x)` | inserta `x` en la posición `i`, desplazando el resto |
| `get(i)` | devuelve el elemento de la posición `i` |
| `set(i, x)` | sustituye el elemento de la posición `i` por `x` |
| `size()` | número de elementos que tiene |
| `isEmpty()` | ¿está vacía? |
| `remove(i)` | elimina el elemento de la posición `i` |
| `clear()` | elimina **todos** los elementos |
| `contains(x)` | ¿contiene `x`? |
| `indexOf(x)` | posición de `x`, o `-1` si no está |

```java
// OperacionesLista.java
import java.util.ArrayList;

public class OperacionesLista {

    public static void main(String[] args) {
        ArrayList<String> compra = new ArrayList<String>();

        compra.add("pan");
        compra.add("leche");
        compra.add("huevos");
        System.out.println(compra);                 // [pan, leche, huevos]
        System.out.println(compra.size());          // 3

        System.out.println(compra.get(1));          // leche   (índices desde 0)
        compra.set(1, "leche de avena");            // reemplaza
        compra.add(0, "café");                      // inserta al principio
        System.out.println(compra);                 // [café, pan, leche de avena, huevos]

        compra.remove(2);                           // elimina la posición 2
        System.out.println(compra);                 // [café, pan, huevos]

        System.out.println(compra.contains("pan"));      // true
        System.out.println(compra.indexOf("huevos"));    // 2

        compra.clear();
        System.out.println(compra.isEmpty());       // true
    }

}
```

Una lista se puede **mostrar directamente** con `println` (a diferencia de los arrays).

### Salirse de los límites

Igual que con los arrays, usar una posición inexistente (`get(10)` en una lista de 3) lanza una **`IndexOutOfBoundsException`**. Las posiciones válidas van de `0` a `size() - 1`.

### La trampa de `remove` con números

En una lista de `Integer`, `remove` puede hacer dos cosas distintas según lo que le pases:

```java
// TrampaRemove.java
import java.util.ArrayList;

public class TrampaRemove {

    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);

        numeros.remove(1);                       // elimina la POSICIÓN 1 (el 20)
        System.out.println(numeros);             // [10, 30]

        numeros.remove(Integer.valueOf(10));     // elimina el VALOR 10
        System.out.println(numeros);             // [30]
    }

}
```

Con un `int` (`remove(1)`) se interpreta como **posición**; para eliminar un **valor**, hay que convertirlo en `Integer` con `Integer.valueOf(...)`. Con listas de `String` no existe esta confusión.

## Recorrer una lista

Hay dos formas, igual que con los arrays:

```java
// RecorrerLista.java
import java.util.ArrayList;

public class RecorrerLista {

    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<String>();
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Marta");

        // 1. Con índice (si lo necesitas)
        for (int i = 0; i < nombres.size(); i++) {      // size(), con paréntesis
            System.out.println(i + ": " + nombres.get(i));
        }

        // 2. for-each (si solo necesitas los valores)
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }

}
```

> **⚠️ Ojo:** en un array se escribe `v.length` (sin paréntesis) y en una lista `l.size()` (con paréntesis). Y para acceder, `v[i]` frente a `l.get(i)`.

### Eliminar mientras se recorre

Si quitas elementos de una lista **mientras la recorres con `for-each`**, el programa se rompe (`ConcurrentModificationException`). Con un `for` por índice también hay trampa: al eliminar, los elementos se desplazan y **te saltas uno**. La solución más sencilla es **recorrer al revés**:

```java
// EliminarPares.java
import java.util.ArrayList;

public class EliminarPares {

    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<Integer>();
        for (int i = 1; i <= 10; i++) {
            numeros.add(i);
        }

        for (int i = numeros.size() - 1; i >= 0; i--) {     // de atrás hacia adelante
            if (numeros.get(i) % 2 == 0) {
                numeros.remove(i);
            }
        }
        System.out.println(numeros);       // [1, 3, 5, 7, 9]
    }

}
```

## Utilidades: la clase `Collections`

Con `import java.util.Collections;` tienes métodos que trabajan con listas completas:

```java
Collections.sort(numeros);                  // ordena de menor a mayor
Collections.reverse(numeros);               // da la vuelta
int maximo = Collections.max(numeros);      // el mayor
int minimo = Collections.min(numeros);      // el menor
```

## Listas como parámetros

Igual que con los arrays, al pasar una lista a un método **se comparte la lista** (se copia la referencia): si el método añade o elimina elementos, **el cambio se ve fuera**.

```java
static void agregarTresNumeros(ArrayList<Integer> lista) {
    lista.add(1);
    lista.add(2);
    lista.add(3);
}
```

## ¿Array o `ArrayList`?

| | Array | `ArrayList` |
|---|---|---|
| Tamaño | **fijo** | **variable** |
| Tipos primitivos (`int`, `double`) | ✅ directamente | ❌ usa `Integer`, `Double`... |
| Acceso a un elemento | `v[i]` | `l.get(i)` |
| Tamaño | `v.length` | `l.size()` |
| Añadir / quitar | ❌ | ✅ `add`, `remove` |
| Mejor para... | datos de tamaño conocido, matrices | cantidad de datos que cambia |

> **💡 Consejo:** si no sabes cuántos elementos habrá, usa un `ArrayList`. Si el tamaño es fijo y conocido (días de la semana, un tablero 3×3), usa un array.

## Ejemplo completo: lista de tareas

```java
// Tareas.java
import java.util.ArrayList;
import java.util.Scanner;

public class Tareas {

    static void mostrar(ArrayList<String> tareas) {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println((i + 1) + ". " + tareas.get(i));
            }
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> tareas = new ArrayList<String>();
        int opcion;

        do {
            System.out.println("\n1. Añadir tarea  2. Completar tarea  3. Ver tareas  0. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(teclado.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Descripción: ");
                    tareas.add(teclado.nextLine());
                    break;
                case 2:
                    mostrar(tareas);
                    System.out.print("Número de la tarea completada: ");
                    int numero = Integer.parseInt(teclado.nextLine());
                    if (numero >= 1 && numero <= tareas.size()) {
                        tareas.remove(numero - 1);
                    } else {
                        System.err.println("Número no válido");
                    }
                    break;
                case 3:
                    mostrar(tareas);
                    break;
                default:
                    break;
            }
        } while (opcion != 0);

        teclado.close();
    }

}
```

## 🚀 Ampliación: diccionarios (`HashMap`)

Un **diccionario** (o *mapa*) guarda **pares clave → valor** y permite buscar por la clave, en lugar de por una posición numérica. Por ejemplo, el número de veces que aparece cada palabra, o la edad de cada persona.

```java
// Diccionario.java
import java.util.HashMap;

public class Diccionario {

    public static void main(String[] args) {
        HashMap<String, Integer> edades = new HashMap<String, Integer>();   // clave: String, valor: Integer

        edades.put("Ana", 25);                      // añadir o reemplazar
        edades.put("Luis", 31);
        edades.put("Ana", 26);                      // la clave "Ana" ya existía: se actualiza

        System.out.println(edades.get("Ana"));            // 26
        System.out.println(edades.get("Pepe"));           // null (no existe)
        System.out.println(edades.containsKey("Luis"));   // true
        System.out.println(edades.size());                // 2

        for (String clave : edades.keySet()) {            // recorrer las claves
            System.out.println(clave + " tiene " + edades.get(clave) + " años");
        }

        edades.remove("Luis");
    }

}
```

Un caso muy común es **contar apariciones**:

```java
// ContarFrecuencias.java
import java.util.HashMap;

public class ContarFrecuencias {

    public static void main(String[] args) {
        String[] palabras = "a b a c b a".split(" ");
        HashMap<String, Integer> frecuencias = new HashMap<String, Integer>();

        for (String palabra : palabras) {
            if (frecuencias.containsKey(palabra)) {
                frecuencias.put(palabra, frecuencias.get(palabra) + 1);
            } else {
                frecuencias.put(palabra, 1);
            }
        }
        System.out.println(frecuencias.get("a"));      // 3
    }

}
```

Las claves son **únicas** y un `HashMap` **no garantiza ningún orden**.

## Resumen

- `ArrayList<Tipo>` es una lista que **crece y decrece sola**; hay que importarla (`java.util.ArrayList`).
- Entre `< >` van **clases** (`Integer`, `Double`, `String`...), no primitivos.
- Métodos clave: `add`, `get`, `set`, `remove`, `size`, `contains`, `indexOf`, `isEmpty`, `clear`.
- En arrays `length` y `[i]`; en listas `size()` y `get(i)`.
- `remove(int)` elimina por **posición**; para eliminar un valor numérico usa `Integer.valueOf(...)`.
- Para eliminar mientras recorres, recorre **de atrás hacia delante**.
- Un `HashMap` guarda pares clave → valor y se busca por la clave.

## Ejercicios

En esta misma carpeta tienes **15 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio15.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** las pruebas crean las listas por ti. Fíjate en si el enunciado pide **modificar** la lista recibida (`void`) o **devolver una nueva**: es la diferencia más importante de este tema.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
