<!-- resumen: Mostrar datos con System.out y leer del teclado con Scanner. -->
# Tema 5: Entrada y salida de datos

> **🎯 En este tema aprenderás:**
>
> - A mostrar texto y valores por pantalla con `print`, `println` y `printf`.
> - A leer datos que escribe el usuario con `Scanner`.
> - A evitar el clásico problema de mezclar `nextInt()` y `nextLine()`.
> - Qué es la salida de error y cómo redirigir la entrada y la salida desde la terminal.

Un programa sin entrada ni salida no sirve de mucho: tiene que poder **recibir datos** (del teclado, de un fichero...) y **mostrar resultados**. En este tema vemos el teclado y la pantalla; los ficheros llegan en el tema 14.

## Salida por pantalla

Java dispone de tres instrucciones principales para escribir en pantalla:

| Instrucción | Qué hace |
|---|---|
| `System.out.println(x)` | Muestra `x` y **salta de línea** |
| `System.out.print(x)` | Muestra `x` **sin saltar** de línea |
| `System.out.printf(formato, ...)` | Muestra texto **con formato** |

```java
// Salida.java
public class Salida {

    public static void main(String[] args) {
        int edad = 25;
        double altura = 1.756;
        String nombre = "Ana";

        System.out.println("Hola");
        System.out.print("Me llamo ");
        System.out.print(nombre);
        System.out.println();                                    // línea en blanco

        System.out.println("Tengo " + edad + " años");           // concatenación
        System.out.println("Mido " + altura + " metros");
        System.out.println(3 + 4);                               // 7 (suma)
        System.out.println("3 + 4 = " + 3 + 4);                  // 3 + 4 = 34 (¡texto!)
        System.out.println("3 + 4 = " + (3 + 4));                // 3 + 4 = 7
    }

}
```

> **⚠️ Ojo:** cuando un `+` tiene un `String` a uno de sus lados, **concatena** en vez de sumar. Usa paréntesis para forzar la suma.

### Caracteres especiales

Dentro de un texto, la barra `\` inicia una **secuencia de escape**:

| Secuencia | Significado |
|---|---|
| `\n` | salto de línea |
| `\t` | tabulador |
| `\"` | comillas dobles |
| `\'` | comilla simple |
| `\\` | una barra invertida |

```java
System.out.println("Primera línea\nSegunda línea");
System.out.println("Ella dijo: \"hola\"");
System.out.println("Ruta: C:\\datos");
```

### `printf`: salida con formato

`printf` permite colocar los valores dentro de un texto y controlar cómo se muestran (por ejemplo, el número de decimales):

| Código | Tipo | Ejemplo |
|---|---|---|
| `%d` | entero | `printf("%d", 42)` → `42` |
| `%f` | real | `printf("%f", 3.14159)` → `3,141590` |
| `%.2f` | real con 2 decimales | `printf("%.2f", 3.14159)` → `3,14` |
| `%s` | texto | `printf("%s", "hola")` → `hola` |
| `%c` | un carácter | `printf("%c", 'a')` → `a` |
| `%b` | booleano | `printf("%b", true)` → `true` |
| `%5d` | entero en 5 espacios | `printf("%5d", 42)` → `   42` |
| `%n` | salto de línea | |

```java
String producto = "Camiseta";
double precio = 12.5;
int unidades = 3;
System.out.printf("%s: %d unidades a %.2f € = %.2f €%n", producto, unidades, precio, unidades * precio);
// Camiseta: 3 unidades a 12,50 € = 37,50 €
```

> **💡 Consejo:** el separador decimal depende del idioma del sistema (coma en español, punto en inglés). Es normal que veas `12,50` en un ordenador y `12.50` en otro.

## Entrada por teclado: `Scanner`

Para leer lo que escribe el usuario usamos la clase **`Scanner`**. Hay que hacer tres cosas: importarla, crear un `Scanner` conectado al teclado (`System.in`) y llamar a sus métodos de lectura.

```java
// LeerNumero.java
import java.util.Scanner;                      // 1. Importar la herramienta

public class LeerNumero {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);   // 2. Crear el lector (una sola vez)

        System.out.print("Escribe un número entero: ");
        int n = teclado.nextInt();                  // 3. Leer
        System.out.println("Has escrito " + n);

        teclado.close();
    }

}
```

Cuando el programa llega a `nextInt()`, **se detiene y espera** a que el usuario escriba algo y pulse Intro.

Los métodos de lectura más usados:

| Método | Lee | Ejemplo de entrada |
|---|---|---|
| `nextInt()` | un número entero | `42` |
| `nextDouble()` | un número real | `3,14` (con coma en un sistema en español) |
| `next()` | **una palabra** (hasta el siguiente espacio) | `Ana` |
| `nextLine()` | **una línea completa** | `Ana García López` |
| `nextBoolean()` | `true` o `false` | `true` |

Para leer un carácter suelto se usa `next().charAt(0)`: lee una palabra y se queda con su primera letra.

Se pueden leer varios valores seguidos; los datos se separan con espacios o saltos de línea:

```java
// LeerVarios.java
import java.util.Scanner;

public class LeerVarios {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Escribe un entero y una letra: ");
        int n = teclado.nextInt();
        char c = teclado.next().charAt(0);
        System.out.println("He leído " + n + " y " + c);

        teclado.close();
    }

}
```

Si escribes `124 k` y pulsas Intro, mostrará `He leído 124 y k`.

> **📌 Importante:** el tipo del método tiene que coincidir con lo que escribe el usuario. Si el programa hace `nextInt()` y el usuario escribe `hola`, el programa se rompe con una `InputMismatchException`. Aprenderás a controlarlo en los temas 7 y 13.

### El problema de `nextInt()` + `nextLine()`

Este es el fallo más típico al empezar con `Scanner`. Fíjate en este programa:

```java
// ProblemaLinea.java
import java.util.Scanner;

public class ProblemaLinea {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Edad: ");
        int edad = teclado.nextInt();

        System.out.print("Nombre completo: ");
        String nombre = teclado.nextLine();     // ¡No espera! Lee una línea vacía

        System.out.println(nombre + " tiene " + edad);
    }

}
```

Al escribir `25` y pulsar Intro, el teclado envía **`25` + un salto de línea**. `nextInt()` lee solo el `25` y deja el salto de línea esperando. Entonces `nextLine()` lee "lo que queda hasta el final de la línea", que está **vacío**, y el programa no te deja escribir el nombre.

Hay dos soluciones. La primera es "tragarse" el salto de línea sobrante con un `nextLine()` extra:

```java
int edad = teclado.nextInt();
teclado.nextLine();                         // descarta el salto de línea que queda
String nombre = teclado.nextLine();         // ahora sí lee el nombre
```

La segunda, más limpia, es **leer siempre líneas completas** y convertir después el texto a número (`Integer.parseInt`, que veremos en el tema 10):

```java
int edad = Integer.parseInt(teclado.nextLine());
String nombre = teclado.nextLine();
```

> **💡 Consejo:** la regla de oro es que **tras un `nextInt()`, `nextDouble()` o `next()` y antes de un `nextLine()`, hay que limpiar la línea**. Si solo lees números y palabras (sin `nextLine()`), no tendrás ningún problema.

## Salida de error

Además de la pantalla "normal" (`System.out`), existe una salida separada para mensajes de error: **`System.err`**.

```java
System.out.println("Resultado: 42");               // salida normal
System.err.println("Error: el fichero no existe"); // salida de error
```

En pantalla se ven igual (a menudo el IDE pinta los errores en rojo), pero son **dos canales distintos**: así puedes guardar los resultados en un sitio y los errores en otro. Por convención, los mensajes de error y los avisos van por `System.err`.

## Redirección desde la terminal

Cuando ejecutas un programa desde la terminal, puedes cambiar de dónde lee y adónde escribe, **sin tocar el código**:

```bash
java Programa.java > salida.txt             # guarda la salida normal en un fichero
java Programa.java < entrada.txt            # lee del fichero en vez del teclado
java Programa.java < entrada.txt > salida.txt
java Programa.java 2> errores.txt           # guarda solo la salida de error
```

Es muy práctico para **probar**: en vez de escribir los datos a mano cada vez, los guardas en `entrada.txt`. Por ejemplo, si `entrada.txt` contiene `124 k`, el programa `LeerVarios` no pide nada y muestra directamente `He leído 124 y k`.

## Ejemplo completo: factura sencilla

```java
// Factura.java
import java.util.Scanner;

public class Factura {

    public static void main(String[] args) {
        final double IVA = 0.21;
        Scanner teclado = new Scanner(System.in);

        System.out.print("Nombre del producto: ");
        String producto = teclado.nextLine();

        System.out.print("Precio sin IVA: ");
        double precio = teclado.nextDouble();

        System.out.print("Unidades: ");
        int unidades = teclado.nextInt();

        double base = precio * unidades;
        double total = base * (1 + IVA);

        System.out.println();
        System.out.println("===== FACTURA =====");
        System.out.printf("Producto: %s%n", producto);
        System.out.printf("Base:     %.2f €%n", base);
        System.out.printf("IVA:      %.2f €%n", base * IVA);
        System.out.printf("TOTAL:    %.2f €%n", total);

        teclado.close();
    }

}
```

Fíjate en que el `nextLine()` va **primero** (antes de leer números), así que no hay problema con el salto de línea.

## Resumen

- `println` muestra y salta de línea, `print` no salta, `printf` da formato (`%d`, `%.2f`, `%s`).
- `+` con un `String` **concatena**; usa paréntesis para sumar.
- Para leer: `import java.util.Scanner;` + `new Scanner(System.in)` + `nextInt()`, `nextDouble()`, `next()`, `nextLine()`.
- Tras `nextInt()`/`nextDouble()`/`next()`, limpia la línea con un `nextLine()` antes de leer una línea completa.
- `System.err` es la salida para errores; `>`, `<` y `2>` redirigen en la terminal.

## Ejercicios

En esta misma carpeta tienes **12 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio12.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** en este tema los ejercicios **leen de un `Scanner`** que te llega como parámetro y **muestran por pantalla** con `println`/`printf`. Las pruebas simulan el teclado y recogen lo que escribes en pantalla, así que no tienes que teclear nada para comprobarlos (aunque puedes hacerlo en la «zona libre» del `main`).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
