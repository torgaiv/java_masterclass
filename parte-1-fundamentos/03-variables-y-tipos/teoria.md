<!-- resumen: Variables, tipos de datos, constantes, ámbito y conversiones entre tipos. -->
# Tema 3: Variables y tipos de datos

> **🎯 En este tema aprenderás:**
>
> - Qué es una variable y cómo declararla, inicializarla y modificarla.
> - Los tipos de datos básicos de Java y cuándo usar cada uno.
> - A elegir buenos nombres (identificadores).
> - A crear constantes con `final`.
> - Qué es el ámbito de una variable.
> - A convertir valores de un tipo a otro (casting).

## Qué es una variable

Una **variable** es un espacio de la memoria al que le ponemos un nombre para guardar un valor que **puede cambiar** mientras el programa se ejecuta. Piensa en una caja con una etiqueta:

```text
  ┌──────────────┐
  │      25      │   ← valor
  └──────────────┘
       edad         ← nombre
        int         ← tipo: qué puede guardar la caja
```

Java es un lenguaje de **tipado estático**: cada variable tiene un **tipo** que se declara al crearla y que **no cambia nunca**. Una caja para números enteros no puede guardar texto.

### Declarar, inicializar y modificar

```java
// Variables.java
public class Variables {

    public static void main(String[] args) {
        int edad;                // 1. Declaración: reservamos la caja
        edad = 25;               // 2. Asignación: metemos un valor

        int numeroAlumnos = 30;  // Declaración + inicialización en una línea

        numeroAlumnos = 31;      // El valor cambia (el tipo, no)
        numeroAlumnos = numeroAlumnos + 1;   // Ahora vale 32

        System.out.println(edad);
        System.out.println(numeroAlumnos);
    }

}
```

> **📌 Importante:** el signo `=` **no significa "es igual a"**, sino **"guarda en"**. `numeroAlumnos = numeroAlumnos + 1;` se lee: "calcula `numeroAlumnos + 1` y guarda el resultado en `numeroAlumnos`".

En Java, **es obligatorio dar valor a una variable antes de usarla**; si no, el programa no compila:

```java
int i;
System.out.println(i);   // ERROR de compilación: variable i might not have been initialized
```

Aun así, **inicializa siempre tus variables** al declararlas. Es la costumbre más sana.

## Los tipos de datos primitivos

Estos son los tipos básicos (llamados **primitivos**) de Java:

| Tipo | Qué guarda | Tamaño | Ejemplo |
|---|---|---|---|
| `int` | Número entero | 32 bits | `int edad = 25;` |
| `double` | Número real (con decimales) | 64 bits | `double precio = 9.99;` |
| `boolean` | Verdadero o falso | 1 bit lógico | `boolean activo = true;` |
| `char` | **Un** carácter | 16 bits | `char letra = 'a';` |
| `long` | Entero muy grande | 64 bits | `long poblacion = 8000000000L;` |
| `float` | Real de menor precisión | 32 bits | `float pi = 3.14f;` |
| `byte` / `short` | Enteros pequeños | 8 / 16 bits | rara vez se usan |

Para empezar, **necesitas casi siempre solo cuatro: `int`, `double`, `boolean` y `char`**, más el tipo `String` para texto.

Un `int` puede guardar valores entre **-2.147.483.648 y 2.147.483.647**. Si necesitas más, usa `long`. A diferencia de otros lenguajes, en Java **no existe `unsigned`**: todos los enteros pueden ser negativos.

> **💡 Consejo:** usa `double` para números con decimales (precios, medias, alturas). `float` ofrece menos precisión y no aporta nada al empezar.

### El tipo `String` (texto)

El texto no es un tipo primitivo sino un tipo "especial" que se escribe con **mayúscula**: `String`. Se escribe entre **comillas dobles**, y se pueden unir con `+` (concatenar):

```java
String nombre = "Ana";
String saludo = "Hola, " + nombre + "!";
System.out.println(saludo);          // Hola, Ana!
System.out.println("Edad: " + 25);   // Edad: 25
```

Recuerda la diferencia entre comillas:

```java
char letra = 'a';          // comillas SIMPLES: un solo carácter
String palabra = "a";      // comillas DOBLES: texto (aunque sea de una letra)
```

En el tema 10 verás todo lo que se puede hacer con un `String`.

## Identificadores: los nombres

Un **identificador** es el nombre que damos a una variable, constante o método. Los eliges tú, y deben cumplir unas reglas (el programa no compila si no las cumples) y unas convenciones (todo el mundo las sigue).

**Reglas:**

- Pueden contener letras, números y el guion bajo `_`, pero **no pueden empezar por un número**.
- No pueden ser **palabras reservadas** de Java (`int`, `class`, `for`, `new`, `if`, `while`, `static`...).
- Distinguen mayúsculas de minúsculas: `edad` y `Edad` son dos nombres distintos.

**Convenciones:**

| Qué | Estilo | Ejemplos |
|---|---|---|
| Variables y métodos | `lowerCamelCase`: empieza en minúscula; cada palabra nueva con mayúscula | `numeroAlumnos`, `calcularMedia` |
| Constantes | `MAYUSCULAS_CON_GUION_BAJO` | `MAX_ALUMNOS`, `PI` |
| Clases | `UpperCamelCase`: empieza en mayúscula | `Hola`, `CuentaBancaria` |
| Contadores de bucle | `i`, `j`, `k` | `for (int i = 0; ...)` |

Y sobre todo, los nombres deben ser **significativos**: tienen que decir para qué sirve la variable.

```java
// Buenos nombres
int numeroAlumnos = 0;
double precioFinal = 19.99;

// Malos nombres
int p, q, r, a, b;                // una letra no dice nada
int contador1, contador2;         // mejor i, j
final int OCHO = 8;               // nunca llames a una constante por su valor
```

> **💡 Consejo:** dentro de un año tú serás "otro programador" que lee tu código. Un nombre largo y claro (`totalDeVentasDelMes`) es mejor que uno corto y misterioso (`tdvm`).

## Constantes

Una **constante** es como una variable, pero **su valor no puede cambiar** una vez asignado. Se declara con la palabra `final`:

```java
// Constantes.java
public class Constantes {

    public static void main(String[] args) {
        final int MAX_ALUMNOS = 600;
        final double PI = 3.141592;
        final String DESPEDIDA = "ADIOS";

        System.out.println(MAX_ALUMNOS);
        // MAX_ALUMNOS = 700;    // ERROR: cannot assign a value to final variable
    }

}
```

Los valores escritos directamente en el código (`255`, `"Valor correcto"`, `3.14`) se llaman **literales**. Si el mismo literal se repite o puede cambiar en el futuro, **dale nombre con una constante**:

```java
// Sin constante: ¿qué es 255? Si cambia, hay que buscarlo en todo el código
if (i < 255) {
    System.out.println("Valor correcto");
}

// Con constante: se entiende y se cambia en un único sitio
final int MAX_VALOR = 255;
if (i < MAX_VALOR) {
    System.out.println("Valor correcto");
}
```

> **📌 Importante:** declara como constante *siempre que puedas* cualquier valor que pudieras querer cambiar en una versión futura (un máximo, un mensaje de error, un IVA...). Tu código será más legible y más fácil de mantener.

Tipos de literales:

| Tipo | Ejemplos |
|---|---|
| `int` | `123`, `-4`, `1_000_000` (los `_` solo ayudan a leer) |
| `long` | `8000000000L` (necesita la `L` final) |
| `double` | `123.0`, `-0.4`, `1.23e-12` |
| `float` | `3.14f` (necesita la `f` final) |
| `char` | `'a'`, `'1'`, `';'`, `'\''`, `'\n'` |
| `String` | `"hola"`, `""`, `"doble: \""` |
| `boolean` | `true`, `false` |

## Ámbito de una variable

Toda variable tiene un **ámbito**: la zona del código donde existe y se puede usar. Empieza donde se declara y **termina cuando se cierra el bloque `{ }`** que la contiene.

```java
if (i < 10) {
    int j = 20;          // j nace aquí
    System.out.println(j);
}                         // j "muere" aquí

j = 10;                   // ERROR: j no existe fuera del bloque
```

Lo mismo en un bucle:

```java
for (int i = 0; i < 10; i++) {
    System.out.println("Hola mundo");
}

i = 2;                    // ERROR: i solo existía dentro del for
```

En Java **no se puede declarar otra variable con el mismo nombre dentro de un ámbito en el que ya existe una**:

```java
int numCajas = 0;
if (i < 10) {
    int numCajas = 100;   // ERROR: ya existe una variable numCajas
}
```

### No existen las variables globales

En algunos lenguajes se pueden declarar variables fuera de cualquier función, accesibles desde todo el programa (**variables globales**). En Java no hay variables globales (más adelante verás los atributos de las clases) y es **bueno que sea así**: provocan efectos colaterales muy difíciles de seguir. En el tema 8 veremos un ejemplo de lo que ocurre cuando varias partes del programa comparten una variable.

> **💡 Consejo:** declara cada variable **lo más cerca posible de donde la vas a usar** y con el ámbito más pequeño posible.

## Conversión entre tipos

A veces hay que convertir un valor de un tipo a otro.

### Conversión implícita (automática)

Java la hace solo cuando **no se puede perder información**: del tipo "pequeño" al "grande".

```text
byte → short → int → long → float → double
              ↑
            char
```

```java
int num = 'A' + 2;           // 'A' vale 65 → num vale 67
double precio = 5;           // el entero 5 se convierte en 5.0
long grande = 100;           // int → long
double d = 3 + 0.5;          // 3 se convierte a 3.0 antes de sumar: 3.5
```

### Conversión explícita (casting)

Cuando se **puede perder información** (por ejemplo, de `double` a `int`, que descarta los decimales), Java **no lo hace solo**: tienes que pedirlo poniendo el tipo destino entre paréntesis. Esto se llama *casting*:

```java
// Casting.java
public class Casting {

    public static void main(String[] args) {
        double pi = 3.99;
        int enteroPi = (int) pi;            // 3: se descarta la parte decimal, NO se redondea
        System.out.println(enteroPi);

        char letra = (char) ('A' + 2);      // 'C'
        System.out.println(letra);

        // int x = pi;                      // ERROR: possible lossy conversion from double to int
    }

}
```

> **⚠️ Ojo:** `(int) 3.99` vale `3`, no `4`. El casting **trunca**. Para redondear usa `Math.round` (tema 4).

### Valores que no se mezclan

- Un `boolean` **nunca** se convierte a número ni al revés: `int c = true;` o `boolean b = 77212;` no compilan. En Java no existe la idea de "distinto de cero es verdadero".
- Un `String` no se convierte automáticamente a número. Para eso se usa `Integer.parseInt("25")` (tema 10).

### Desbordamiento (overflow)

Si un valor se sale del rango del tipo, **Java no avisa**: da la vuelta.

```java
int maximo = 2147483647;      // el mayor int posible
int resultado = maximo + 1;   // -2147483648 (¡negativo!)
```

Si trabajas con números grandes, usa `long`.

## Resumen

- Una **variable** tiene un **tipo**, un **nombre** y un **valor**; el tipo no cambia.
- Los tipos básicos son `int`, `double`, `boolean`, `char`, además de `String` para texto.
- `=` significa "guarda en", no "igual".
- Usa nombres significativos en `lowerCamelCase`, y `MAYUSCULAS` para las constantes.
- `final` crea constantes; evita los "números mágicos" y los textos repetidos.
- El **ámbito** de una variable llega hasta el cierre de su bloque `{ }`.
- Un **cast** `(int)` es necesario cuando se puede perder información, y **trunca** en vez de redondear.

## Ejercicios

En esta misma carpeta tienes **13 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio13.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
