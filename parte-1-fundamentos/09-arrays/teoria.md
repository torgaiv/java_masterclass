<!-- resumen: Guardar muchos datos del mismo tipo con arrays y matrices, y recibir argumentos del programa. -->
# Tema 9: Arrays y matrices

> **🎯 En este tema aprenderás:**
>
> - A guardar muchos valores del mismo tipo en un array.
> - A recorrerlos con `for` y con `for-each`.
> - Los algoritmos típicos: suma, media, máximo, búsqueda...
> - Qué pasa cuando pasas un array a un método.
> - A trabajar con matrices (arrays de dos dimensiones).
> - A recibir argumentos al ejecutar el programa.

Imagina que quieres guardar las notas de 30 alumnos. Declarar 30 variables (`nota1`, `nota2`...) sería absurdo. Un **array** (también llamado *vector*) es **un contenedor que guarda una secuencia de valores del mismo tipo**, bajo un único nombre.

```text
 notas   ┌─────┬─────┬─────┬─────┬─────┐
         │ 7.5 │ 4.0 │ 9.0 │ 6.5 │ 5.0 │
         └─────┴─────┴─────┴─────┴─────┘
 índice     0     1     2     3     4
```

> **📌 Importante:** los índices empiezan en **0**. Un array de 5 elementos tiene los índices 0, 1, 2, 3 y 4. **No existe el índice 5.**

## Declarar y crear un array

```java
// Declaración + creación con un tamaño: todos los elementos valen "cero"
int[] numeros = new int[5];              // [0, 0, 0, 0, 0]
double[] notas = new double[30];         // todos 0.0
boolean[] respuestas = new boolean[10];  // todos false
String[] nombres = new String[3];        // todos null (sin valor)

// Declaración con valores iniciales: el tamaño se deduce
int[] primos = {2, 3, 5, 7, 11};
String[] dias = {"lunes", "martes", "miércoles"};
```

El tamaño se fija **al crearlo y no puede cambiar nunca**. Se puede usar una variable para el tamaño (`new int[n]`), siempre que se conozca al crearlo.

> **💡 Consejo:** el tamaño de un array es un buen candidato para una constante: `final int NUM_ALUMNOS = 30;`.

## Acceder a los elementos

Con corchetes y el **índice**:

```java
int[] numeros = {1, 3, 5, 2, 5, 6, 1, 2};

System.out.println(numeros[2]);      // 5   (la tercera posición)
numeros[0] = 100;                    // modifica el primer elemento
numeros[1] = numeros[1] + 10;
```

La **longitud** del array se obtiene con **`.length`** (sin paréntesis):

```java
System.out.println(numeros.length);              // 8
System.out.println(numeros[numeros.length - 1]); // el último elemento
```

### Salirse de los límites

Usar un índice que no existe provoca un error en **tiempo de ejecución**:

```java
int[] numeros = {1, 3, 5, 2, 5, 6, 1, 2};   // índices válidos: 0 a 7
numeros[8] = 3;      // ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
numeros[-1] = 3;     // también error
```

> **⚠️ Ojo:** el último índice válido es **`length - 1`**. Equivocarse con `<=` en lugar de `<` en el `for` es el error más frecuente con arrays.

## Recorrer un array

### Con `for` (cuando necesitas el índice)

```java
// Recorrer.java
public class Recorrer {

    public static void main(String[] args) {
        int[] numeros = {4, 8, 15, 16, 23, 42};

        for (int i = 0; i < numeros.length; i++) {      // i < length, NO <=
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }

}
```

### Con `for-each` (cuando solo necesitas los valores)

Es más corto y no se puede salir de límites. Se lee "para cada número en numeros":

```java
for (int numero : numeros) {
    System.out.println(numero);
}
```

No sirve para **modificar** el array (la variable `numero` es una copia) ni si necesitas saber la posición.

## Algoritmos típicos con arrays

Todos usan los patrones de bucle del tema 7.

```java
// AlgoritmosArray.java
public class AlgoritmosArray {

    public static void main(String[] args) {
        double[] notas = {7.5, 4.0, 9.0, 6.5, 5.0};

        // 1. Suma y media (acumulador)
        double suma = 0;
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        double media = suma / notas.length;
        System.out.println("Media: " + media);

        // 2. Máximo y su posición
        int posMax = 0;
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > notas[posMax]) {
                posMax = i;
            }
        }
        System.out.println("Nota máxima: " + notas[posMax] + " (posición " + posMax + ")");

        // 3. Contar cuántos aprueban (contador)
        int aprobados = 0;
        for (double nota : notas) {
            if (nota >= 5) {
                aprobados++;
            }
        }
        System.out.println("Aprobados: " + aprobados);

        // 4. Búsqueda: ¿hay algún 9.0? (bandera)
        boolean encontrado = false;
        for (int i = 0; i < notas.length && !encontrado; i++) {
            if (notas[i] == 9.0) {
                encontrado = true;
            }
        }
        System.out.println("¿Hay un 9? " + encontrado);

        // 5. Invertir el array (intercambiando extremos)
        for (int i = 0; i < notas.length / 2; i++) {
            double auxiliar = notas[i];
            notas[i] = notas[notas.length - 1 - i];
            notas[notas.length - 1 - i] = auxiliar;
        }
    }

}
```

Fíjate en el `for` de la búsqueda: `i < notas.length && !encontrado`. Con el **cortocircuito** (tema 4), la comprobación de límites va **primero**.

> **🧠 Piensa:** para intercambiar dos valores hace falta una variable auxiliar. ¿Qué ocurre si haces solo `a = b; b = a;`? *Respuesta:* los dos acaban valiendo lo mismo (el de `b`); el valor original de `a` se pierde.

## Utilidades: la clase `Arrays`

Java incluye una clase con métodos útiles para arrays. Hay que importarla: `import java.util.Arrays;`

| Método | Qué hace |
|---|---|
| `Arrays.toString(a)` | convierte el array en texto para mostrarlo |
| `Arrays.sort(a)` | **ordena** el array de menor a mayor |
| `Arrays.fill(a, valor)` | rellena todo el array con un valor |
| `Arrays.copyOf(a, n)` | crea una **copia** con `n` posiciones |
| `Arrays.equals(a, b)` | compara el **contenido** de dos arrays |

```java
// UtilArrays.java
import java.util.Arrays;

public class UtilArrays {

    public static void main(String[] args) {
        int[] numeros = {5, 3, 8, 1};

        System.out.println(numeros);                     // [I@1b6d3586  ← ¡inútil!
        System.out.println(Arrays.toString(numeros));    // [5, 3, 8, 1]

        Arrays.sort(numeros);
        System.out.println(Arrays.toString(numeros));    // [1, 3, 5, 8]
    }

}
```

## Copiar arrays y la "trampa" de la asignación

Un array **no se copia con `=`**. La variable no contiene los datos, sino una **referencia** (una "dirección") hacia ellos. Al asignar, se copia la dirección: **ambas variables apuntan al mismo array**.

```java
// Copiar.java
import java.util.Arrays;

public class Copiar {

    public static void main(String[] args) {
        int[] original = {1, 2, 3};

        int[] alias = original;                         // NO es una copia
        alias[0] = 99;
        System.out.println(Arrays.toString(original));  // [99, 2, 3] ← ¡también cambió!

        int[] copia = Arrays.copyOf(original, original.length);   // SÍ es una copia
        copia[1] = 77;
        System.out.println(Arrays.toString(original));  // [99, 2, 3]  (sin cambios)
        System.out.println(Arrays.toString(copia));     // [99, 77, 3]
    }

}
```

```text
 alias = original               copia = Arrays.copyOf(...)

 original ──┐                    original ──▶ [99, 2, 3]
            ├──▶ [99, 2, 3]      copia ────▶ [99, 77, 3]
 alias ─────┘                    (dos arrays distintos)
 (UN solo array)
```

Por la misma razón, **`a == b` con arrays** no compara el contenido, sino si son *el mismo array*. Para comparar el contenido, usa `Arrays.equals(a, b)`.

## Arrays y métodos

Cuando pasas un array a un método, **se copia la referencia**, no los datos. El método trabaja **sobre el mismo array** y por tanto **sus cambios sí se ven fuera**. A diferencia de los `int` y compañía (tema 8):

```java
// ArrayMetodo.java
import java.util.Arrays;

public class ArrayMetodo {

    // Modifica el array recibido
    static void duplicar(int[] v) {
        for (int i = 0; i < v.length; i++) {
            v[i] = v[i] * 2;
        }
    }

    // Calcula algo sin modificarlo
    static int sumar(int[] v) {
        int suma = 0;
        for (int numero : v) {
            suma += numero;
        }
        return suma;
    }

    public static void main(String[] args) {
        int[] datos = {1, 2, 3};
        duplicar(datos);
        System.out.println(Arrays.toString(datos));     // [2, 4, 6]  ← cambió
        System.out.println(sumar(datos));               // 12
    }

}
```

Fíjate en que los métodos **no necesitan saber el tamaño por separado**: lo tienen en `v.length`. Un método puede **devolver** un array:

```java
static int[] crearSerie(int cuantos) {
    int[] serie = new int[cuantos];
    for (int i = 0; i < cuantos; i++) {
        serie[i] = i * i;
    }
    return serie;
}
```

## Matrices: arrays de dos dimensiones

Una **matriz** es un array de arrays: una tabla de filas y columnas.

```text
              columna 0  columna 1  columna 2
  fila 0   [      1          2          3    ]
  fila 1   [      4          5          6    ]
```

```java
// Matrices.java
public class Matrices {

    public static void main(String[] args) {
        int[][] matriz = new int[2][3];                 // 2 filas, 3 columnas
        int[][] tabla = {{1, 2, 3}, {4, 5, 6}};         // con valores iniciales

        matriz[0][2] = 31;                              // fila 0, columna 2

        System.out.println(tabla[1][0]);                // 4  (fila 1, columna 0)
        System.out.println(tabla.length);               // 2  (número de filas)
        System.out.println(tabla[0].length);            // 3  (número de columnas)

        // Recorrer una matriz: dos bucles anidados
        for (int fila = 0; fila < tabla.length; fila++) {
            for (int columna = 0; columna < tabla[fila].length; columna++) {
                System.out.print(tabla[fila][columna] + " ");
            }
            System.out.println();
        }
    }

}
```

Las matrices son ideales para tableros (tres en raya, ajedrez, sudokus) o tablas de datos (notas de alumnos por asignatura).

## Argumentos del programa

Fíjate de nuevo en la plantilla de `main`: `public static void main(String[] args)`. El parámetro **`args` es un array de `String`** con los **argumentos** que el usuario escribe al ejecutar el programa, **detrás del nombre**. Permite ejecutar un programa sin interacción (por ejemplo, en lotes o desde otros scripts) y evita tener que preguntar todo por teclado. El comando `ls -l -a` es un ejemplo: `-l` y `-a` son argumentos.

```java
// Argumentos.java
public class Argumentos {

    public static void main(String[] args) {
        System.out.println("Número de argumentos: " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = " + args[i]);
        }
    }

}
```

```bash
java Argumentos.java uno dos tres
```

```text
Número de argumentos: 3
args[0] = uno
args[1] = dos
args[2] = tres
```

> **📌 Importante:** `args[0]` es el **primer argumento** (no el nombre del programa). Si no se pasa ninguno, `args.length` vale 0.

Los argumentos siempre llegan como `String`. Para usarlos como números hay que convertirlos (`Integer.parseInt(args[0])`, tema 10). Para gestionar muchos parámetros posibles, un `switch` sobre texto es muy cómodo:

```java
// Opciones.java
public class Opciones {

    static void mostrarAyuda() {
        System.err.println("Sintaxis: java Opciones.java [uno|dos|tres]");
    }

    public static void main(String[] args) {
        if (args.length == 0 || args.length > 3) {
            mostrarAyuda();
            return;                                   // termina el programa
        }

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "uno":
                    System.out.println("Hacer algo con uno");
                    break;
                case "dos":
                    System.out.println("Hacer algo con dos");
                    break;
                case "tres":
                    System.out.println("Hacer algo con tres");
                    break;
                default:
                    mostrarAyuda();
                    return;
            }
        }
    }

}
```

Cuando el procesado de parámetros se complica, se aparta en un método propio para que `main` se siga leyendo bien.

## Limitaciones de los arrays

El tamaño **fijo** es el gran inconveniente. Si no sabes cuántos elementos tendrás (por ejemplo, una lista de la compra a la que se añaden y quitan productos), necesitas una estructura que crezca sola: el **`ArrayList`** del tema 11.

## Resumen

- Un array guarda **valores del mismo tipo**, con **tamaño fijo** y acceso por **índice desde 0**.
- `new int[5]` crea el array; `{1, 2, 3}` lo crea con valores; `v.length` da su tamaño.
- Salirse de límites provoca `ArrayIndexOutOfBoundsException`. El último índice es `length - 1`.
- Recorre con `for` (si necesitas el índice) o `for-each` (si solo los valores).
- `Arrays.toString`, `Arrays.sort`, `Arrays.copyOf` y `Arrays.equals` ahorran mucho trabajo.
- **`=` no copia un array**: copia la referencia. Un método que recibe un array **sí puede modificarlo**.
- Una matriz es un array de arrays: `matriz[fila][columna]`.
- `String[] args` recoge los argumentos con los que se ejecuta el programa.

## Ejercicios

En esta misma carpeta tienes **16 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio16.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** si un ejercicio dice «devuelve un array **nuevo**», no modifiques el array que recibes; si dice «modifica el array», hazlo directamente sobre el parámetro (los arrays se pasan por referencia).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
