<!-- resumen: Tu primer programa en Java, cómo se ejecuta, comentarios y los tres tipos de errores. -->
# Tema 2: Tu primer programa en Java

> **🎯 En este tema aprenderás:**
>
> - A escribir y ejecutar tu primer programa.
> - Qué significa cada parte de la plantilla básica de un programa Java.
> - Cuáles son los elementos que forman cualquier código fuente.
> - A escribir comentarios.
> - A distinguir errores de compilación, de ejecución y de lógica.

## Cómo se ejecuta un programa Java

Un programa se escribe en uno o varios archivos de **código fuente** (para Java, con extensión `.java`). Java los traduce a algo que el ordenador entiende y los ejecuta. Con las versiones modernas de Java, ambas cosas se hacen con **un solo comando**:

```bash
java Hola.java
```

Si tu código tiene errores de sintaxis, Java los muestra y no llega a ejecutar nada. Si no, el programa arranca. Eso es todo lo que necesitas saber del "proceso de compilación" por ahora.

> **💡 Consejo:** abre una terminal en la carpeta donde guardas tus archivos (en VS Code: menú *Terminal → Nuevo terminal*). Comprueba que Java está instalado con `java -version`.

## Hola, mundo

Crea un archivo llamado `Hola.java` con este contenido:

```java
// Hola.java
public class Hola {

    public static void main(String[] args) {
        System.out.println("Hola, mundo");
    }

}
```

Ejecútalo con `java Hola.java`. Verás:

```text
Hola, mundo
```

### Qué significa cada parte

```text
public class Hola {                                    ← 1
    public static void main(String[] args) {           ← 2
        System.out.println("Hola, mundo");              ← 3
    }                                                   ← 4
}                                                       ← 5
```

1. **`public class Hola {`** declara una *clase* llamada `Hola`. En Java **todo el código vive dentro de una clase**. De momento piensa en ella como "la caja que contiene mi programa". Su nombre **debe coincidir con el nombre del archivo** (`Hola` ↔ `Hola.java`).
2. **`public static void main(String[] args) {`** es el **punto de entrada**: Java empieza a ejecutar el programa por aquí. Es siempre igual y, por ahora, es una plantilla que copiarás tal cual. En los temas 8 y 16 entenderás cada palabra.
3. **`System.out.println("Hola, mundo");`** muestra un texto en pantalla y salta de línea.
4. y 5. **Las llaves `{ }`** delimitan **bloques** de código. Cada `{` que se abre tiene que cerrarse con su `}`.

> **📌 Importante:** las instrucciones simples terminan en **punto y coma (`;`)**. Olvidarlo es el error más habitual al empezar.

### Reglas básicas

- Java distingue **mayúsculas de minúsculas**: `System` no es lo mismo que `system`, y `Main` no es lo mismo que `main`.
- Los **espacios y saltos de línea** adicionales no cambian el programa, pero un código bien sangrado (con la indentación correcta) es mucho más fácil de leer. Usa **4 espacios** dentro de cada bloque.
- Las **cadenas de texto** van entre comillas dobles `"..."`.

## Comentarios

Los **comentarios** son notas para las personas: Java los ignora por completo. Se usan para explicar el *por qué* de algo que no es obvio.

```java
// Hola.java
public class Hola {

    /*
     * Este es un comentario de varias líneas.
     * Java no ejecuta nada de lo que hay aquí.
     */
    public static void main(String[] args) {
        System.out.println("Hola"); // Comentario hasta el final de la línea
        // System.out.println("Esta línea no se ejecuta");
    }

}
```

> **💡 Consejo:** no comentes lo evidente (`// muestra Hola`). Comenta lo que no se ve en el código: la razón de una decisión, una fórmula o un caso raro. Y si necesitas muchos comentarios para explicar qué hace un trozo de código, es mejor **renombrar variables y dividir el código**.

## Los elementos de un código fuente

Todo programa se construye con unas pocas piezas básicas. Fíjate en este código:

```java
// CuentaAtras.java
public class CuentaAtras {

    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            System.out.println("Hola mundo");
        }
    }

}
```

| Elemento | Qué es | Ejemplos en el código anterior |
|---|---|---|
| **Identificadores** | Nombres que eliges o que existen ya | `CuentaAtras`, `i` |
| **Literales** (constantes) | Valores escritos directamente | `0`, `3`, `"Hola mundo"` |
| **Palabras reservadas** | Palabras con significado propio en Java; no puedes usarlas como nombres | `public`, `class`, `static`, `void`, `for`, `int` |
| **Símbolos** | Signos de puntuación | `{ }`, `( )`, `;` |
| **Operadores** | Realizan cálculos o comparaciones | `=`, `<`, `++` |
| **Tipos de datos** | Qué clase de dato se guarda | `int`, `String` |

Los iremos viendo todos con detalle en los próximos temas.

## Estructura típica de un programa

Cuando el programa crezca, tendrá casi siempre esta forma:

```java
// Plantilla.java
import java.util.Scanner;                 // 1. Importaciones de lo que necesitemos

public class Plantilla {

    static final int MAX_ALUMNOS = 30;    // 2. Constantes

    static void saludar() {               // 3. Métodos auxiliares
        System.out.println("Hola");
    }

    public static void main(String[] args) {   // 4. Método principal
        saludar();
    }

}
```

1. `import` indica qué herramientas externas usamos (por ejemplo, para leer del teclado).
2. Las constantes con nombre, al principio.
3. Los métodos que dividen el trabajo (tema 8).
4. El método `main`, que debe leerse como el índice del programa.

## Los tres tipos de errores

Equivocarse es normal, y forma parte del trabajo. Lo importante es saber **qué tipo de error** tienes delante, porque cada uno se arregla de forma distinta.

### 1. Errores de compilación (de sintaxis)

Ocurren **antes** de ejecutar: has escrito algo que Java no entiende. Si hay alguno, el programa no arranca.

```java
// ErrorCompilacion.java  (este programa NO compila a propósito)
public class ErrorCompilacion {

    public static void main(String[] args) {
        System.out.println("Hola")
    }

}
```

Java responde algo como:

```text
ErrorCompilacion.java:4: error: ';' expected
        System.out.println("Hola")
                                  ^
```

El mensaje te dice **el archivo, la línea y qué espera encontrar** (falta un `;`). Corrige y vuelve a ejecutar. Si hay varios errores, arregla **siempre el primero**: muchas veces los demás son consecuencia de él.

### 2. Errores de ejecución

El programa arranca, pero **se rompe en mitad de la ejecución** y Java muestra una *excepción*:

```java
// ErrorEjecucion.java
public class ErrorEjecucion {

    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        System.out.println(a / b);
    }

}
```

```text
Exception in thread "main" java.lang.ArithmeticException: / by zero
	at ErrorEjecucion.main(ErrorEjecucion.java:7)
```

Dice **qué ha pasado** (`/ by zero`: división entre cero) y **dónde** (`ErrorEjecucion.java`, línea 7). Aprender a leer estos mensajes es una de las habilidades más útiles; los estudiaremos en el tema 13.

### 3. Errores de lógica

El programa compila y se ejecuta sin quejarse... pero **hace algo distinto de lo que querías**. Java no puede avisarte, porque no sabe lo que querías.

```java
// ErrorLogica.java
public class ErrorLogica {

    public static void main(String[] args) {
        int nota1 = 8;
        int nota2 = 4;
        int media = nota1 + nota2 / 2;     // ¡Se esperaba (nota1 + nota2) / 2!
        System.out.println("La media es " + media);
    }

}
```

Muestra `La media es 10`, pero la media de 8 y 4 es 6. Estos errores se detectan **probando con casos** y se encuentran con técnicas de depuración (tema 15).

> **📌 Importante:** los errores de compilación son *los buenos*: Java te dice dónde están. Los más peligrosos son los de lógica, porque el programa parece correcto.

## Resumen

- Un programa Java se escribe en archivos `.java` y se ejecuta con `java Archivo.java`.
- Todo programa tiene una **clase** y un método **`main`** que es el punto de entrada.
- Las instrucciones acaban en `;` y los bloques van entre `{ }`.
- Java distingue **mayúsculas y minúsculas**.
- Los **comentarios** (`//` y `/* */`) son solo para las personas.
- Existen errores de **compilación** (no arranca), de **ejecución** (se rompe) y de **lógica** (funciona mal).

## Ejemplos y ejercicios

En esta misma carpeta tienes **8 ejemplos ya resueltos** (`Ejemplo01.java` … `Ejemplo08.java`) y **2 ejercicios** para ti (`Ejercicio01.java` y `Ejercicio02.java`).

**Primero, los ejemplos.** Ábrelos en orden, lee el comentario de arriba y ejecútalos: en VS Code, **clic derecho en el archivo → Run Java** (o, en la terminal, `java Ejemplo01.java`). Después haz lo que propone el apartado *PRUEBA TÚ*: cambia algo, vuelve a ejecutar y mira qué pasa. Equivocarse aquí no rompe nada.

| Ejemplo | Qué enseña |
|---|---|
| `Ejemplo01` | Hola, mundo |
| `Ejemplo02` | Varias líneas: un `println` por línea |
| `Ejemplo03` | Una línea en blanco con `println()` |
| `Ejemplo04` | Comentarios |
| `Ejemplo05` | `print` (sin saltar de línea) y `println` |
| `Ejemplo06` | Un dibujo hecho con texto |
| `Ejemplo07` | Una tarjeta de presentación |
| `Ejemplo08` | Texto entre comillas y números |

**Después, los ejercicios.** Son casi como los ejemplos: dentro del `main`, borra la línea `throw ...` y escribe en su lugar tus `System.out.println`. Mientras no lo hagas, al ejecutarlo verás el aviso `EJERCICIO SIN HACER`.

Para comprobar tu trabajo: **clic derecho en `Pruebas.java` → Run Java**, o en la terminal (abierta en esta carpeta):

```bash
java Pruebas.java            # prueba los dos ejercicios
java Pruebas.java 2          # prueba solo el ejercicio 2, con todo el detalle
```

> **💡 Consejo:** las pruebas comparan el texto **exactamente**: una tilde, un signo `¡` o un espacio de más cuentan. Si algo falla, te dicen qué texto se esperaba y cuál ha salido.
