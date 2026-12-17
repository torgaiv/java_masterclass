<!-- resumen: Qué es una excepción, cómo leerla y cómo controlarla con try/catch y throw. -->
# Tema 13: Errores y excepciones

> **🎯 En este tema aprenderás:**
>
> - Qué es una excepción y cómo leer el mensaje que muestra Java.
> - A capturar errores con `try`, `catch` y `finally`.
> - A lanzar tus propias excepciones con `throw`.
> - Cuándo conviene usar excepciones y cuándo un simple `if`.
> - A pedir datos al usuario sin que el programa se rompa.

Hasta ahora, cuando algo salía mal (dividir entre cero, escribir `hola` donde se esperaba un número, salirse de un array), **el programa se rompía**. Java lo hace mostrando una **excepción**. En este tema aprenderás a leerlas y, sobre todo, a **controlarlas** para que tu programa reaccione con elegancia.

## Qué es una excepción

Una **excepción** es un aviso que genera el programa cuando ocurre algo anormal durante la ejecución. Si nadie la controla, **el programa termina** y Java imprime un mensaje:

```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "hola"
	at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
	at java.base/java.lang.Integer.parseInt(Integer.java:661)
	at Edad.leerEdad(Edad.java:8)
	at Edad.main(Edad.java:14)
```

Aprende a leerlo de **arriba abajo**:

1. **El tipo de excepción** (`NumberFormatException`) y **el motivo** (`For input string: "hola"`).
2. Las líneas `at ...` son la **pila de llamadas**: de la más interna a la más externa. Ignora las que empiezan por `java.base`/`java.` (código de Java). **La primera línea que menciona tu archivo (`Edad.java:8`) es donde tienes que mirar**.

> **💡 Consejo:** no te asustes por el "muro de texto". Casi siempre solo importan la primera línea (qué ha pasado) y la primera línea con el nombre de tu archivo (dónde).

### Las excepciones más comunes

| Excepción | Cuándo ocurre |
|---|---|
| `ArithmeticException` | división entera entre cero |
| `ArrayIndexOutOfBoundsException` | índice fuera del array |
| `StringIndexOutOfBoundsException` | posición inexistente en un `String` |
| `IndexOutOfBoundsException` | posición inexistente en un `ArrayList` |
| `NullPointerException` | usar una variable que vale `null` (sin objeto) |
| `NumberFormatException` | convertir a número un texto que no lo es (`parseInt("hola")`) |
| `InputMismatchException` | `Scanner` esperaba un número y recibió otra cosa |
| `IllegalArgumentException` | se pasó un argumento no válido a un método |
| `FileNotFoundException` | el fichero que se intenta abrir no existe |

## `try` / `catch`: capturar una excepción

Con `try` indicamos el código **que podría fallar**, y con `catch` **qué hacer si falla**:

```java
try {
    // Código que PUEDE lanzar una excepción
} catch (TipoDeExcepcion e) {
    // Qué hacer si ocurre
}
```

```java
// DividirSeguro.java
public class DividirSeguro {

    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        try {
            int resultado = a / b;                       // lanza ArithmeticException
            System.out.println("Resultado: " + resultado);   // esta línea NO se ejecuta
        } catch (ArithmeticException e) {
            System.err.println("Error: no se puede dividir entre cero");
        }

        System.out.println("El programa continúa");      // el programa NO se rompe
    }

}
```

```text
Error: no se puede dividir entre cero
El programa continúa
```

Funcionamiento:

1. Se ejecuta el bloque `try` línea a línea.
2. **Si no hay error**, se salta el `catch`.
3. **Si hay una excepción**, el resto del `try` se abandona **inmediatamente** y se ejecuta el `catch` correspondiente.
4. Después, el programa continúa con normalidad.

La variable `e` contiene información sobre el error: `e.getMessage()` devuelve su descripción.

### Varios `catch`

Se pueden manejar errores distintos de forma distinta:

```java
// CapturarVarios.java
public class CapturarVarios {

    public static void main(String[] args) {
        String[] datos = {"10", "abc", "0"};

        for (String texto : datos) {
            try {
                int n = Integer.parseInt(texto);
                System.out.println("100 / " + n + " = " + (100 / n));
            } catch (NumberFormatException e) {
                System.err.println("'" + texto + "' no es un número");
            } catch (ArithmeticException e) {
                System.err.println("No se puede dividir entre cero");
            }
        }
    }

}
```

### `finally`: lo que se hace siempre

El bloque `finally` se ejecuta **siempre**, haya error o no. Sirve para "limpiar" (por ejemplo, cerrar un fichero):

```java
try {
    // ...
} catch (Exception e) {
    // ...
} finally {
    System.out.println("Esto se ejecuta siempre");
}
```

### Capturar cualquier error

`Exception` es la excepción "madre" de casi todas: `catch (Exception e)` captura **cualquier** excepción. Es cómodo, pero **es mejor capturar el tipo concreto** que esperas, para no esconder errores que no esperabas.

## Ejemplo: pedir un número sin que el programa se rompa

Un patrón que usarás constantemente: **repetir hasta que el usuario escriba algo válido**.

```java
// PedirEntero.java
import java.util.Scanner;

public class PedirEntero {

    static int pedirEntero(Scanner teclado, String mensaje) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            String texto = teclado.nextLine();
            try {
                numero = Integer.parseInt(texto.trim());
                valido = true;                       // solo se llega aquí si parseInt no falló
            } catch (NumberFormatException e) {
                System.err.println("'" + texto + "' no es un número entero. Inténtalo de nuevo.");
            }
        }
        return numero;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int edad = pedirEntero(teclado, "Edad: ");
        System.out.println("Tienes " + edad + " años");
        teclado.close();
    }

}
```

> **💡 Consejo:** leer **siempre con `nextLine()`** y convertir después con `Integer.parseInt` evita dos problemas del tema 5 de golpe: el salto de línea que se queda en el buffer, y el `InputMismatchException` de `nextInt()`.

## Lanzar excepciones: `throw`

También tú puedes **provocar** una excepción cuando detectas que algo no es válido, con `throw new TipoExcepcion("mensaje")`:

```java
// RaizCuadrada.java
public class RaizCuadrada {

    static double raiz(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("No existe la raíz de un número negativo: " + n);
        }
        return Math.sqrt(n);
    }

    public static void main(String[] args) {
        try {
            System.out.println(raiz(16));        // 4.0
            System.out.println(raiz(-1));        // lanza la excepción
            System.out.println("No llega aquí");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

}
```

Al ejecutar `throw`, el método **termina inmediatamente** (sin `return`) y la excepción viaja **hacia atrás** por las llamadas hasta que alguien la captura. Si nadie lo hace, ni siquiera `main`, el programa termina con el mensaje que ya conoces.

### ¿Por qué lanzar una excepción en vez de mostrar un mensaje?

Fíjate en el método `raiz`. Él **detecta** el problema, pero **no sabe qué hacer** con él: ¿mostrar un mensaje?, ¿pedir otro número?, ¿cerrar el programa? Eso lo sabe **quien llamó al método**. La excepción **le pasa el problema** a quien sabe resolverlo.

```text
main()  ──llama a──▶  procesar()  ──llama a──▶  raiz(-1)
                                                  │ detecta el error
                                                  ▼
                                           throw new ...
  ▲                                               │
  └──────────── la excepción viaja hacia atrás ───┘
  catch ← aquí se captura y se decide qué hacer
```

### ¿Excepción o `if`?

| Usa un `if` si... | Usa una excepción si... |
|---|---|
| quien detecta el problema **sabe resolverlo** (por ejemplo, pedir de nuevo un dato) | quien detecta el problema **no sabe qué hacer** y debe avisar a quien le llamó |
| el caso es **normal y esperable** | el caso es **excepcional**: "esto no debería pasar así" |

## Excepciones comprobadas: `throws`

Algunas excepciones (las que tienen que ver con el exterior del programa, como los ficheros) son **comprobadas**: Java **te obliga** a decidir qué hacer con ellas, o no compila. Tienes dos opciones:

```java
// 1. Capturarla con try/catch
try {
    // código que puede lanzar IOException
} catch (IOException e) {
    System.err.println("Problema con el fichero");
}

// 2. Avisar de que el método NO la gestiona, y que lo haga quien le llame
static void leerFichero() throws IOException {
    // ...
}
```

Las excepciones que has visto hasta ahora en este tema (`ArithmeticException`, `NumberFormatException`...) **no** son comprobadas: Java no te obliga a nada, aunque conviene controlarlas. Verás las comprobadas en acción en el tema 14.

## Resumen

- Una **excepción** es un error en tiempo de ejecución; si no se controla, el programa termina.
- Para leerla: mira el **tipo y el mensaje** (primera línea) y **la primera línea con tu archivo**.
- `try { ... } catch (Tipo e) { ... }` captura la excepción; `finally` se ejecuta siempre.
- Captura el **tipo concreto** que esperas, no `Exception` a ciegas.
- `throw new IllegalArgumentException("...")` lanza una excepción cuando detectas un dato inválido.
- Patrón recurrente: **leer con `nextLine()`, convertir con `parseInt` dentro de un `try`, y repetir en un bucle** hasta que sea válido.

## Ejercicios

En esta misma carpeta tienes **10 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio10.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** unos ejercicios te piden **capturar** una excepción (`try`/`catch`) y otros **lanzarla** (`throw`). Las pruebas comprueban que se lanza exactamente el tipo de excepción que se pide.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
