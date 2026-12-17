<!-- resumen: Repetir instrucciones con while, do-while y for, y los patrones de bucle más habituales. -->
# Tema 7: Bucles

> **🎯 En este tema aprenderás:**
>
> - A repetir instrucciones con `while`, `do-while` y `for`.
> - A elegir el bucle adecuado para cada situación.
> - A usar `break` y `continue`.
> - Los patrones de bucle que se repiten en casi todos los programas: contador, acumulador, búsqueda, máximo/mínimo y validación de datos.
> - A evitar los errores típicos: bucles infinitos y errores "por uno".

Un **bucle** repite un bloque de instrucciones mientras se cumpla una condición. Sin bucles, para mostrar los números del 1 al 100 tendrías que escribir cien `println`.

## `while`: repetir mientras se cumpla

```java
while (condicion) {
    // Instrucciones: se repiten mientras la condición sea true
}
```

Funcionamiento: Java **comprueba la condición**; si es verdadera ejecuta el bloque y **vuelve a comprobar**; cuando es falsa, sale del bucle y continúa.

```java
// CuentaAtras.java
public class CuentaAtras {

    public static void main(String[] args) {
        int n = 3;

        while (n > 0) {
            System.out.println(n);
            n--;                        // ¡Imprescindible! Sin esto, el bucle no acabaría
        }
        System.out.println("¡Despegue!");
    }

}
```

Salida:

```text
3
2
1
¡Despegue!
```

> **📌 Importante:** dentro de un bucle debe haber **algo que acerque la condición a hacerse falsa** (aquí, `n--`). Si no, el bucle es **infinito** y el programa no termina nunca. Para pararlo desde la terminal, pulsa `Ctrl + C`.

Si la condición es falsa desde el principio, el bloque **no se ejecuta ni una vez**.

> **⚠️ Ojo:** desconfía de `||` en la condición de un `while`. Piensa cuándo termina este bucle:
>
> ```java
> boolean encontrado = false;
> int i = 0;
> while (i < 10 || !encontrado) {
>     System.out.println(i);
>     i++;
> }
> ```
>
> *Respuesta: nunca.* Para salir, tienen que ser falsas las dos condiciones a la vez: `i >= 10` **y** `encontrado == true`; como `encontrado` nunca cambia, no termina. Normalmente lo que se quiere es `&&`.

## `do-while`: al menos una vez

Funciona como `while`, pero **comprueba la condición al final**, así que el bloque se ejecuta **al menos una vez**:

```java
do {
    // Instrucciones: se ejecutan siempre una vez como mínimo
} while (condicion);       // ← aquí SÍ va punto y coma
```

Es ideal para **menús**: el menú se tiene que mostrar siempre la primera vez, y después solo si el usuario no ha elegido salir.

```java
// Menu.java
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println();
            System.out.println("1. Saludar");
            System.out.println("2. Despedirse");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("¡Hola!");
                    break;
                case 2:
                    System.out.println("¡Adiós!");
                    break;
                case 0:
                    System.out.println("Hasta pronto");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 0);

        teclado.close();
    }

}
```

## `for`: repetir un número conocido de veces

Cuando sabemos de antemano **cuántas veces** hay que repetir, o recorremos una serie de elementos, `for` es más compacto:

```java
for (inicializacion; condicion; actualizacion) {
    // Instrucciones
}
```

```text
for ( int i = 0 ;  i < 5 ;  i++ ) { ... }
      └───┬────┘  └──┬───┘  └─┬─┘
          1           2        3

1. Inicialización: se ejecuta UNA vez, al empezar
2. Condición: se comprueba ANTES de cada vuelta
3. Actualización: se ejecuta al FINAL de cada vuelta
```

```java
// ContarFor.java
public class ContarFor {

    public static void main(String[] args) {
        // Del 1 al 5
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // De 10 a 0, de 2 en 2
        for (int i = 10; i >= 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

}
```

Un `for` es exactamente igual que un `while` escrito de otra manera:

```java
int i = 1;                  // inicialización
while (i <= 5) {            // condición
    System.out.println(i);
    i++;                    // actualización
}
```

### ¿Cuál elijo?

| Bucle | Úsalo cuando... |
|---|---|
| `for` | sabes cuántas vueltas hay (recorrer del 1 al 10, recorrer un array) |
| `while` | repites **mientras** pase algo, sin saber cuántas veces (leer hasta que el usuario diga basta) |
| `do-while` | el bloque debe ejecutarse **al menos una vez** (menús, validar una entrada) |

> **💡 Consejo:** la variable `i` del `for` solo existe dentro del bucle (ámbito, tema 3). Por convención, los contadores se llaman `i`, `j`, `k`.

## `break` y `continue`

- **`break`** sale inmediatamente del bucle (y también del `switch`).
- **`continue`** salta a la siguiente vuelta, ignorando lo que queda del bloque.

```java
// BreakContinue.java
public class BreakContinue {

    public static void main(String[] args) {
        // Mostrar los números hasta encontrar un múltiplo de 7
        for (int i = 1; i <= 100; i++) {
            if (i % 7 == 0) {
                System.out.println("Encontrado: " + i);
                break;                  // sale del for
            }
        }

        // Mostrar solo los impares del 1 al 9
        for (int i = 1; i <= 9; i++) {
            if (i % 2 == 0) {
                continue;               // se salta los pares
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }

}
```

> **💡 Consejo:** úsalos con cabeza. Si una condición compuesta en el `while` lo expresa con claridad, es mejor que un `break` escondido en medio del bucle.

## Bucles anidados

Un bucle puede contener otro. El **interior** completa todas sus vueltas por cada vuelta del **exterior**:

```java
// Tabla.java
public class Tabla {

    public static void main(String[] args) {
        // Tabla de multiplicar del 1 al 5
        for (int fila = 1; fila <= 5; fila++) {
            for (int columna = 1; columna <= 5; columna++) {
                System.out.printf("%4d", fila * columna);
            }
            System.out.println();           // salto de línea al terminar cada fila
        }

        // Triángulo de asteriscos
        for (int fila = 1; fila <= 4; fila++) {
            for (int j = 0; j < fila; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
```

```text
   1   2   3   4   5
   2   4   6   8  10
   3   6   9  12  15
   4   8  12  16  20
   5  10  15  20  25
*
**
***
****
```

## Patrones típicos de bucle

Casi todos los problemas con bucles son variaciones de unas pocas ideas. Aprendértelas es "pensamiento lógico" puro.

### Patrón 1: contador

Cuenta **cuántas veces** ocurre algo. La variable empieza en 0 y suma 1 cada vez que se cumple la condición.

```java
// Contador.java
public class Contador {

    public static void main(String[] args) {
        int pares = 0;
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                pares++;
            }
        }
        System.out.println("Hay " + pares + " números pares entre 1 y 20");   // 10
    }

}
```

### Patrón 2: acumulador

Va **sumando (o multiplicando)** valores. Empieza en 0 para sumas, en 1 para productos.

```java
// Acumulador.java
public class Acumulador {

    public static void main(String[] args) {
        int suma = 0;
        for (int i = 1; i <= 100; i++) {
            suma += i;
        }
        System.out.println("Suma del 1 al 100: " + suma);        // 5050

        long factorial = 1;                                     // para productos, se empieza en 1
        for (int i = 1; i <= 10; i++) {
            factorial *= i;
        }
        System.out.println("10! = " + factorial);               // 3628800
    }

}
```

### Patrón 3: máximo y mínimo

Guardamos "el mejor hasta ahora" y lo actualizamos si encontramos uno mejor. El truco está en **cómo inicializar**: con el primer valor, no con un 0 inventado.

```java
// Maximo.java
import java.util.Scanner;

public class Maximo {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Número 1: ");
        int maximo = teclado.nextInt();         // el primero es el máximo provisional
        int minimo = maximo;

        for (int i = 2; i <= 5; i++) {
            System.out.print("Número " + i + ": ");
            int n = teclado.nextInt();
            if (n > maximo) {
                maximo = n;
            }
            if (n < minimo) {
                minimo = n;
            }
        }
        System.out.println("Máximo: " + maximo + ", mínimo: " + minimo);
        teclado.close();
    }

}
```

### Patrón 4: búsqueda con "bandera"

Una variable `boolean` (la **bandera**) recuerda si ha pasado algo durante el bucle. Empieza en `false` y se pone en `true` al encontrarlo.

```java
// Primo.java
public class Primo {

    public static void main(String[] args) {
        int numero = 29;
        boolean esPrimo = numero > 1;           // 0 y 1 no son primos

        for (int i = 2; i * i <= numero && esPrimo; i++) {
            if (numero % i == 0) {
                esPrimo = false;                 // encontramos un divisor
            }
        }

        System.out.println(numero + (esPrimo ? " es primo" : " no es primo"));
    }

}
```

Fíjate en que la propia condición del `for` incluye `&& esPrimo`: cuando ya sabemos la respuesta, el bucle **para**.

### Patrón 5: validar una entrada

Repetir **hasta que** el usuario introduzca algo correcto. Es un caso perfecto para `do-while`:

```java
// ValidarNota.java
import java.util.Scanner;

public class ValidarNota {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double nota;

        do {
            System.out.print("Nota (entre 0 y 10): ");
            nota = teclado.nextDouble();
            if (nota < 0 || nota > 10) {
                System.err.println("Error: la nota debe estar entre 0 y 10");
            }
        } while (nota < 0 || nota > 10);

        System.out.println("Nota guardada: " + nota);
        teclado.close();
    }

}
```

### Patrón 6: centinela

Leer datos **hasta que el usuario escriba un valor especial** (el *centinela*, por ejemplo `-1` o `0`) que indica el final:

```java
// Centinela.java
import java.util.Scanner;

public class Centinela {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int suma = 0;
        int cantidad = 0;

        System.out.print("Escribe números (0 para terminar): ");
        int n = teclado.nextInt();
        while (n != 0) {
            suma += n;
            cantidad++;
            n = teclado.nextInt();             // leer el siguiente DENTRO del bucle
        }

        if (cantidad > 0) {
            System.out.println("Media: " + (double) suma / cantidad);
        } else {
            System.out.println("No has escrito ningún número");
        }
        teclado.close();
    }

}
```

Fíjate en la estructura: **lectura anticipada** (se lee el primero antes del bucle) y **se lee el siguiente al final del bloque**. Y observa que, antes de calcular la media, se comprueba que `cantidad > 0` para no dividir entre cero (tema 1).

## Traza de un bucle

Para entender un bucle, ejecútalo **a mano** con una tabla. Para el acumulador `suma += i` con `i` de 1 a 4:

| Vuelta | `i` | `suma` antes | `suma` después |
|---|---|---|---|
| 1 | 1 | 0 | 1 |
| 2 | 2 | 1 | 3 |
| 3 | 3 | 3 | 6 |
| 4 | 4 | 6 | 10 |
| (sale: `i` vale 5, `5 <= 4` es falso) | | | |

## Errores típicos

> **⚠️ Ojo:**
>
> - **Bucle infinito:** olvidas actualizar la variable de la condición. (`Ctrl + C` para pararlo).
> - **Error "por uno":** el bucle da una vuelta de más o de menos por confundir `<` con `<=`. Haz una traza con valores pequeños. `for (i = 0; i < 5; i++)` da **5** vueltas (0 a 4); `for (i = 1; i <= 5; i++)` también da 5 (1 a 5).
> - **`;` tras el paréntesis:** `for (int i = 0; i < 5; i++);` deja el bucle con un cuerpo vacío, y el bloque de abajo se ejecuta una sola vez.
> - **No inicializar el acumulador o el contador** (o inicializarlo *dentro* del bucle, con lo que se reinicia en cada vuelta).

## Resumen

- `while`: repite mientras la condición sea verdadera (puede no ejecutarse ni una vez).
- `do-while`: comprueba al final, así que se ejecuta **al menos una vez** (menús, validación).
- `for`: ideal cuando se sabe el número de vueltas.
- `break` sale del bucle; `continue` pasa a la siguiente vuelta.
- Patrones: **contador**, **acumulador**, **máximo/mínimo**, **bandera**, **validación** y **centinela**.
- Cuando un bucle no hace lo que esperas, **haz una traza** en papel.

## Ejercicios

En esta misma carpeta tienes **18 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio18.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
