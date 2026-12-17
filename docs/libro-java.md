# Programación en Java desde cero


## Presentación

Este material es una **masterclass de programación en Java pensada para empezar desde cero**. Está adaptada a partir de los apuntes de *Programación 2* de la Universidad de Alicante (originalmente en C++), pero reescrita y simplificada: no necesitas saber nada de programación para seguirla.

### Cómo está organizada

El material avanza **de lo sencillo a lo complejo**, y cada tema se apoya en los anteriores:

- **Parte 1 · Fundamentos de programación (temas 1–15).** Aquí aprendes *a programar*: pensar un algoritmo, usar variables, tomar decisiones con condicionales, repetir con bucles, dividir el trabajo en métodos, guardar colecciones de datos, leer y escribir ficheros y encontrar tus propios errores. Casi todo lo que aprendas aquí sirve igual en cualquier otro lenguaje.
- **Parte 2 · Programación orientada a objetos (temas 16–22).** Con la base anterior, aprendes a organizar programas grandes en *clases* y *objetos*: encapsulación, relaciones, herencia, polimorfismo e interfaces.

La programación orientada a objetos va **al final a propósito**: es mucho más fácil de entender cuando ya dominas variables, condicionales, bucles y métodos.

### Cómo estudiar cada tema

1. **Lee la teoría** sin prisa y **escribe tú mismo cada ejemplo**. Copiar y pegar no sirve: tus dedos tienen que aprender.
2. **Ejecuta** el código y cambia cosas para ver qué pasa. Romper un programa a propósito es una de las mejores formas de entenderlo.
3. **Antes de ver la solución** de un bloque marcado con 🧠, piensa y prueba tu propia respuesta.
4. No avances al siguiente tema hasta que puedas **explicar con tus palabras** el actual.

### Convenciones del material

Los avisos de colores tienen un significado fijo:

> **🎯 Objetivos:** lo que aprenderás en el tema.

> **📌 Importante:** una idea que tienes que retener sí o sí.

> **💡 Consejo:** una buena práctica o un truco útil.

> **⚠️ Ojo:** un error típico en el que casi todo el mundo cae al principio.

> **🧠 Piensa:** una pregunta para que pruebes antes de leer la respuesta.

> **🚀 Ampliación:** contenido extra, opcional en una primera lectura.

Todos los ejemplos usan **tipos escritos de forma explícita** (por ejemplo `int numero = 5;`) y evitan atajos como `var`, expresiones lambda o *streams*, para que siempre veas qué está pasando.

Los programas completos empiezan con un comentario con el nombre del archivo (por ejemplo `// Hola.java`). Se ejecutan así, con Java 22 o superior y sin ningún paso previo de compilación:

```bash
java Hola.java
```

### Qué necesitas

- **Java (JDK) 22 o superior** instalado. Para comprobarlo: `java -version`.
- **Un editor de código.** Recomendado: Visual Studio Code con la extensión *Extension Pack for Java*, o IntelliJ IDEA Community. En VS Code, abre el curso con **Archivo → Abrir área de trabajo desde archivo…** → `masterclass.code-workspace`: así *Run Java* (clic derecho) ejecuta solo el ejercicio que tienes abierto, y sobre `Pruebas.java` prueba todos los de ese tema.
- Una **terminal** (en VS Code y en IntelliJ ya viene integrada).


---

## Parte 1 · Fundamentos de programación


### Tema 1: Pensar como un programador

> **🎯 En este tema aprenderás:**
>
> - Qué es un programa y qué es un algoritmo.
> - Las fases para construir un programa, de la idea a las pruebas.
> - A escribir una solución en pseudocódigo antes de tocar el teclado.
> - A "ejecutar a mano" un algoritmo con una tabla de traza.
> - A pensar en casos de prueba, incluidos los que hacen fallar tu programa.

Este tema no tiene casi código, y es **el más importante del curso**. Un programa no es más que una solución a un problema, escrita de forma que un ordenador pueda ejecutarla. Si no sabes resolver el problema, no hay lenguaje que te salve.

#### Programa y algoritmo

Un **algoritmo** es una lista finita de pasos ordenados que resuelve un problema. Una receta de cocina es un algoritmo: ingredientes (datos de entrada), pasos (instrucciones) y un plato (resultado).

Un **programa** es un algoritmo escrito en un **lenguaje de programación** (en nuestro caso, Java) para que lo ejecute el ordenador. El ordenador es muy rápido pero muy literal: hace **exactamente** lo que le dices, no lo que querías decir.

> **📌 Importante:** programar es, sobre todo, **pensar**. Escribir el código es la parte fácil, y sale casi solo cuando el algoritmo está claro.

#### Las fases para crear un programa

Antes de sentarte delante del ordenador hay que analizar el problema. Crear un programa implica estas fases:

1. **Estudio de los requerimientos:** ¿qué tiene que hacer exactamente el programa?
2. **Diseño del algoritmo:** ¿cómo lo va a hacer? (se puede hacer en papel).
3. **Escritura del código fuente** en el ordenador.
4. **Corrección de errores** que detecta Java antes de arrancar.
5. **Ejecución** del programa.
6. **Pruebas** con todos los casos posibles (o casi).

```text
Requerimientos → Diseño → Código → Errores de compilación → Ejecución → Pruebas
      ↑             ↑        ↑                                              │
      └─────────────┴────────┴──────────────── si algo falla, volvemos ─────┘
```

No es un camino recto. Al ejecutar puedes darte cuenta de que el programa no hace lo que debía y tener que volver al diseño. Por eso conviene **dedicar tiempo a las primeras fases**: un buen diseño evita casi todos los problemas posteriores.

> **💡 Consejo:** el proceso de escribir, ejecutar y probar debe ser **iterativo**. Escribe unas pocas líneas (o un método), ejecútalas y comprueba que hacen lo esperado antes de seguir. No esperes a tener el programa entero escrito para probarlo: si hay muchos errores a la vez, es muy difícil localizarlos.

#### 1. Requerimientos: ¿qué debe hacer?

Los **requerimientos** son la lista de lo que tiene que hacer el programa. En problemas grandes se obtienen hablando con el cliente; en los pequeños (los tuyos) vienen en el enunciado, pero **tienes que leerlos con cuidado y buscar lo que falta**.

Por ejemplo, para un videojuego sencillo de tipo "lanzar pájaros contra cerdos" los requerimientos podrían ser:

- Habrá varios niveles ordenados por dificultad.
- En cada nivel hay cerdos, pájaros y otros objetos que interactúan.
- El usuario lanza un pájaro con un tirachinas para acabar con los cerdos.
- Un cerdo se destruye si un pájaro o un objeto impacta contra él.
- Puede haber varios tipos de pájaros.

Un ejemplo más pequeño, que usaremos en este tema: **"un programa que calcule la media de tres notas"**. Aparentemente es claro, pero hay preguntas que hacerse:

- ¿Las notas son enteras o pueden tener decimales?
- ¿Entre qué valores son válidas? ¿Qué hacemos si alguien escribe un 15 o un -3?
- ¿Cómo se muestra el resultado? ¿Con cuántos decimales?

> **💡 Consejo:** si un requerimiento es ambiguo, **decide una respuesta y anótala**. Un programa solo puede hacer lo que está definido.

#### 2. Diseño: ¿cómo lo hago?

En la fase de diseño pensamos "cómo" lo vamos a resolver. Se hace mejor **en papel**, con tres preguntas:

1. **¿Qué datos tengo?** (entradas) Tres notas.
2. **¿Qué quiero obtener?** (salida) Su media.
3. **¿Qué pasos llevan de unos a otros?** (proceso) Sumar y dividir entre 3.

##### Pseudocódigo

El **pseudocódigo** es una forma de escribir el algoritmo con frases casi normales, sin preocuparnos de la sintaxis del lenguaje:

```text
ALGORITMO media de tres notas
    LEER nota1, nota2, nota3
    media ← (nota1 + nota2 + nota3) / 3
    ESCRIBIR media
FIN
```

Con una decisión (una condicional) sería:

```text
ALGORITMO aprobado o suspenso
    LEER nota
    SI nota >= 5 ENTONCES
        ESCRIBIR "Aprobado"
    SI NO
        ESCRIBIR "Suspenso"
    FIN SI
FIN
```

Y con una repetición (un bucle):

```text
ALGORITMO cuenta atrás
    LEER n
    MIENTRAS n > 0 HACER
        ESCRIBIR n
        n ← n - 1
    FIN MIENTRAS
    ESCRIBIR "¡Despegue!"
FIN
```

Toda la programación se construye con solo **tres ingredientes**:

| Ingrediente | Idea | Lo veremos en |
|---|---|---|
| **Secuencia** | Hacer un paso detrás de otro | Temas 2 al 5 |
| **Selección** | Elegir un camino según una condición | Tema 6 |
| **Repetición** | Repetir pasos mientras algo se cumpla | Tema 7 |

##### Diagrama de flujo

Otra forma de pensar un algoritmo es dibujarlo. Este es el de "aprobado o suspenso":

```text
                 ┌─────────┐
                 │  INICIO │
                 └────┬────┘
                      ▼
                ┌───────────┐
                │ leer nota │
                └─────┬─────┘
                      ▼
        ┌───────────────────────────┐
        │        ¿nota >= 5?        │
        └─┬───────────────────────┬─┘
       sí │                       │ no
          ▼                       ▼
   ┌─────────────┐         ┌─────────────┐
   │  "Aprobado" │         │  "Suspenso" │
   └──────┬──────┘         └──────┬──────┘
          └───────────┬───────────┘
                      ▼
                   ┌─────┐
                   │ FIN │
                   └─────┘
```

##### Dividir para vencer

Un problema grande se resuelve **dividiéndolo en problemas más pequeños**, y cada uno se resuelve por separado. Por ejemplo, un programa de "gestión de alumnos" se divide en: *leer los alumnos*, *calcular la media*, *mostrar el listado*, *guardar en fichero*... Más adelante, cada una de esas partes será un **método** (tema 8).

La regla es que tu programa principal, al leerlo, **se entienda como el índice de un libro**:

```text
leer los datos
SI los datos son correctos ENTONCES
    procesar los datos
    mostrar el resultado
SI NO
    mostrar un error
```

#### 3. Ejecutar a mano: la tabla de traza

Antes de escribir código, **comprueba tu algoritmo con un ejemplo concreto**, ejecutándolo a mano y apuntando cómo cambia cada variable. Esto se llama **traza**.

Probemos la cuenta atrás con `n = 3`:

| Paso | Instrucción | `n` | Salida |
|---|---|---|---|
| 1 | `LEER n` | 3 | |
| 2 | `n > 0` → sí; `ESCRIBIR n` | 3 | 3 |
| 3 | `n ← n - 1` | 2 | |
| 4 | `n > 0` → sí; `ESCRIBIR n` | 2 | 2 |
| 5 | `n ← n - 1` | 1 | |
| 6 | `n > 0` → sí; `ESCRIBIR n` | 1 | 1 |
| 7 | `n ← n - 1` | 0 | |
| 8 | `n > 0` → no; sale del bucle | 0 | |
| 9 | `ESCRIBIR "¡Despegue!"` | 0 | ¡Despegue! |

> **🧠 Piensa:** ¿qué pasaría con la cuenta atrás si el usuario escribe `n = -2`? ¿Y si escribe `n = 0`?
>
> *Respuesta:* en ambos casos la condición `n > 0` es falsa desde el principio: no se escribe ningún número y solo aparece "¡Despegue!". ¿Es lo que queremos? Esa pregunta es la base de las pruebas.

#### 4. Probar: los casos de prueba

Cuando el programa funciona con el ejemplo "normal", todavía no has terminado. Hay que pensar **qué casos pueden darse** y comprobar que el programa responde bien en todos. Una buena lista de casos incluye:

- **Casos normales:** los valores habituales.
- **Casos límite:** los valores justo en la frontera (en "aprobado o suspenso": 4,99, 5 y 5,01).
- **Casos extremos:** vacío, cero, el mayor o menor valor posible.
- **Casos inválidos:** lo que *no* debería llegar pero llegará (un número negativo, una letra donde se espera un número).

Veamos un ejemplo clásico. Queremos dividir dos números enteros. Un primer intento, en pseudocódigo, sería:

```text
resultado ← a / b
```

Para probarlo hacemos una tabla de casos:

| a | b | Resultado esperado | ¿Funciona? |
|---|---|---|---|
| 6 | 3 | 2 | ✅ |
| 7 | 2 | 3,5 | ❓ Cuidado: en muchos lenguajes la división de dos enteros descarta los decimales (lo veremos en el tema 4). |
| -6 | 3 | -2 | ✅ |
| 5 | 0 | ¿? | ❌ **No se puede dividir entre cero.** |

Gracias a los casos límite hemos descubierto **dos errores** antes de escribir una sola línea de código: los decimales y la división entre cero. Una versión correcta del algoritmo comprueba el caso especial:

```text
SI b = 0 ENTONCES
    ESCRIBIR "Error: no se puede dividir entre cero"
SI NO
    resultado ← a / b
    ESCRIBIR resultado
FIN SI
```

> **⚠️ Ojo:** el ordenador no se queja de un programa que *funciona pero resuelve otra cosa*. Los errores de lógica solo los detectas tú probando con casos pensados a propósito para romperlo.

#### 5. Metodología recomendada

Un resumen de consejos que te ahorrarán muchas horas:

- **Estudia el problema** con detenimiento antes de buscar una solución.
- **Diseña el algoritmo en papel.** El papel y el lápiz son dos de las principales herramientas de un ingeniero.
- Haz **muchos métodos con poco código** (unas 30 líneas como máximo cada uno).
- **Evita el código repetido**: si copias y pegas un trozo de código, necesitas un método.
- El programa principal (`main`) debe leerse **como el índice de un libro**.
- **Escribe y prueba por partes**; no esperes a tener todo el programa para empezar a probar.
- Cuando algo falle, **no cambies cosas al azar**: entiende primero por qué falla (lo veremos en el tema 15).

#### Resumen

- Un **algoritmo** es una lista de pasos que resuelve un problema; un **programa** es un algoritmo escrito en un lenguaje.
- Las fases son: requerimientos, diseño, código, corrección de errores, ejecución y pruebas, y se repiten en bucle.
- Se piensa con **pseudocódigo**, diagramas de flujo y **trazas** antes de escribir código.
- Todo algoritmo se construye con **secuencia, selección y repetición**.
- Probar es pensar en **casos normales, límite, extremos e inválidos**.

### Tema 2: Tu primer programa en Java

> **🎯 En este tema aprenderás:**
>
> - A escribir y ejecutar tu primer programa.
> - Qué significa cada parte de la plantilla básica de un programa Java.
> - Cuáles son los elementos que forman cualquier código fuente.
> - A escribir comentarios.
> - A distinguir errores de compilación, de ejecución y de lógica.

#### Cómo se ejecuta un programa Java

Un programa se escribe en uno o varios archivos de **código fuente** (para Java, con extensión `.java`). Java los traduce a algo que el ordenador entiende y los ejecuta. Con las versiones modernas de Java, ambas cosas se hacen con **un solo comando**:

```bash
java Hola.java
```

Si tu código tiene errores de sintaxis, Java los muestra y no llega a ejecutar nada. Si no, el programa arranca. Eso es todo lo que necesitas saber del "proceso de compilación" por ahora.

> **💡 Consejo:** abre una terminal en la carpeta donde guardas tus archivos (en VS Code: menú *Terminal → Nuevo terminal*). Comprueba que Java está instalado con `java -version`.

#### Hola, mundo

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

##### Qué significa cada parte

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

##### Reglas básicas

- Java distingue **mayúsculas de minúsculas**: `System` no es lo mismo que `system`, y `Main` no es lo mismo que `main`.
- Los **espacios y saltos de línea** adicionales no cambian el programa, pero un código bien sangrado (con la indentación correcta) es mucho más fácil de leer. Usa **4 espacios** dentro de cada bloque.
- Las **cadenas de texto** van entre comillas dobles `"..."`.

#### Comentarios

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

#### Los elementos de un código fuente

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

#### Estructura típica de un programa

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

#### Los tres tipos de errores

Equivocarse es normal, y forma parte del trabajo. Lo importante es saber **qué tipo de error** tienes delante, porque cada uno se arregla de forma distinta.

##### 1. Errores de compilación (de sintaxis)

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

##### 2. Errores de ejecución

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

##### 3. Errores de lógica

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

#### Resumen

- Un programa Java se escribe en archivos `.java` y se ejecuta con `java Archivo.java`.
- Todo programa tiene una **clase** y un método **`main`** que es el punto de entrada.
- Las instrucciones acaban en `;` y los bloques van entre `{ }`.
- Java distingue **mayúsculas y minúsculas**.
- Los **comentarios** (`//` y `/* */`) son solo para las personas.
- Existen errores de **compilación** (no arranca), de **ejecución** (se rompe) y de **lógica** (funciona mal).

#### Ejemplos y ejercicios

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

### Tema 3: Variables y tipos de datos

> **🎯 En este tema aprenderás:**
>
> - Qué es una variable y cómo declararla, inicializarla y modificarla.
> - Los tipos de datos básicos de Java y cuándo usar cada uno.
> - A elegir buenos nombres (identificadores).
> - A crear constantes con `final`.
> - Qué es el ámbito de una variable.
> - A convertir valores de un tipo a otro (casting).

#### Qué es una variable

Una **variable** es un espacio de la memoria al que le ponemos un nombre para guardar un valor que **puede cambiar** mientras el programa se ejecuta. Piensa en una caja con una etiqueta:

```text
  ┌──────────────┐
  │      25      │   ← valor
  └──────────────┘
       edad         ← nombre
        int         ← tipo: qué puede guardar la caja
```

Java es un lenguaje de **tipado estático**: cada variable tiene un **tipo** que se declara al crearla y que **no cambia nunca**. Una caja para números enteros no puede guardar texto.

##### Declarar, inicializar y modificar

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

#### Los tipos de datos primitivos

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

##### El tipo `String` (texto)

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

#### Identificadores: los nombres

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

#### Constantes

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

#### Ámbito de una variable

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

##### No existen las variables globales

En algunos lenguajes se pueden declarar variables fuera de cualquier función, accesibles desde todo el programa (**variables globales**). En Java no hay variables globales (más adelante verás los atributos de las clases) y es **bueno que sea así**: provocan efectos colaterales muy difíciles de seguir. En el tema 8 veremos un ejemplo de lo que ocurre cuando varias partes del programa comparten una variable.

> **💡 Consejo:** declara cada variable **lo más cerca posible de donde la vas a usar** y con el ámbito más pequeño posible.

#### Conversión entre tipos

A veces hay que convertir un valor de un tipo a otro.

##### Conversión implícita (automática)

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

##### Conversión explícita (casting)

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

##### Valores que no se mezclan

- Un `boolean` **nunca** se convierte a número ni al revés: `int c = true;` o `boolean b = 77212;` no compilan. En Java no existe la idea de "distinto de cero es verdadero".
- Un `String` no se convierte automáticamente a número. Para eso se usa `Integer.parseInt("25")` (tema 10).

##### Desbordamiento (overflow)

Si un valor se sale del rango del tipo, **Java no avisa**: da la vuelta.

```java
int maximo = 2147483647;      // el mayor int posible
int resultado = maximo + 1;   // -2147483648 (¡negativo!)
```

Si trabajas con números grandes, usa `long`.

#### Resumen

- Una **variable** tiene un **tipo**, un **nombre** y un **valor**; el tipo no cambia.
- Los tipos básicos son `int`, `double`, `boolean`, `char`, además de `String` para texto.
- `=` significa "guarda en", no "igual".
- Usa nombres significativos en `lowerCamelCase`, y `MAYUSCULAS` para las constantes.
- `final` crea constantes; evita los "números mágicos" y los textos repetidos.
- El **ámbito** de una variable llega hasta el cierre de su bloque `{ }`.
- Un **cast** `(int)` es necesario cuando se puede perder información, y **trunca** en vez de redondear.

#### Ejercicios

En esta misma carpeta tienes **13 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio13.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 4: Operadores y expresiones

> **🎯 En este tema aprenderás:**
>
> - A hacer cálculos con operadores aritméticos, incluida la división entera y el resto.
> - A usar `++`, `--` y las asignaciones compuestas.
> - A comparar valores y combinar condiciones con `&&`, `||` y `!`.
> - Qué es la evaluación en cortocircuito.
> - A usar la clase `Math` para cálculos habituales.

Una **expresión** es una combinación de **operandos** (valores o variables) y **operadores** (signos que realizan una operación) que se evalúa y da **un resultado**. Por ejemplo, en `10 + 12` los operandos son `10` y `12`, y el operador es `+`.

#### Operadores aritméticos

| Operador | Operación | Ejemplo | Resultado |
|---|---|---|---|
| `+` | Suma | `5 + 2` | `7` |
| `-` | Resta | `5 - 2` | `3` |
| `*` | Multiplicación | `5 * 2` | `10` |
| `/` | División | `5 / 2` | `2` (¡ojo!) |
| `%` | Resto (módulo) | `5 % 2` | `1` |

##### La división entera

> **⚠️ Ojo:** cuando **los dos operandos son enteros**, el resultado de `/` es **un entero**: se descarta la parte decimal.

```java
// Division.java
public class Division {

    public static void main(String[] args) {
        System.out.println(7 / 2);          // 3     (entero entre entero → entero)
        System.out.println(7.0 / 2);        // 3.5   (basta con que uno sea real)
        System.out.println((double) 7 / 2); // 3.5   (casting de uno de los operandos)

        double mal = 7 / 2;                 // 3.0   ← ¡el error clásico!
        double bien = 7 / 2.0;              // 3.5
        System.out.println(mal);
        System.out.println(bien);
    }

}
```

El error típico es escribir `double resultado = 7 / 2;` y esperar un `3.5`: la división se hace **primero** entre dos enteros (da `3`) y **después** se guarda en un `double` (queda `3.0`). Para evitarlo, convierte al menos uno de los operandos a `double` **antes** de dividir.

##### El operador resto `%`

Devuelve el **resto** de una división entera:

```java
int resto = 30 % 7;      // 2, porque 30 = 4 * 7 + 2
```

Es mucho más útil de lo que parece:

```java
numero % 2 == 0          // ¿es par?
numero % 10              // la última cifra de un número (1234 % 10 = 4)
numero / 10              // el número sin su última cifra (1234 / 10 = 123)
minutos % 60             // minutos sobrantes al pasar a horas
numero % 5 == 0          // ¿es múltiplo de 5?
```

##### Dividir entre cero

- Con **enteros**, dividir entre cero **rompe el programa** (`ArithmeticException: / by zero`).
- Con **reales** no se rompe: da `Infinity` o `NaN` ("no es un número").

Por eso, siempre que un divisor pueda ser cero, **compruébalo antes** con un `if` (tema 6).

##### Precedencia de los operadores

Igual que en matemáticas, `*`, `/` y `%` se calculan **antes** que `+` y `-`:

```java
int num = 2 + 3 * 2;       // 8, no 10: primero 3*2, luego 2+6
int num2 = (2 + 3) * 2;    // 10: los paréntesis mandan
```

> **💡 Consejo:** ante cualquier duda, **usa paréntesis**. No gastes energía en recordar la tabla de precedencia; hacen el código más claro. `(a + b) / 2` es siempre mejor que confiar en recordar el orden.

##### Operaciones con `char`

Un `char` en operaciones aritméticas se convierte en su **código numérico** (la tabla Unicode: `'A'` = 65, `'a'` = 97, `'0'` = 48):

```java
int i = 'a' + 3;                // 100
char c = (char) ('A' + 3);      // 'D' (hay que hacer el casting a char)
```

#### Asignaciones compuestas e incremento

Es muy común modificar una variable usando su propio valor. Existen atajos:

| Forma larga | Forma corta |
|---|---|
| `x = x + 5;` | `x += 5;` |
| `x = x - 5;` | `x -= 5;` |
| `x = x * 2;` | `x *= 2;` |
| `x = x / 2;` | `x /= 2;` |
| `x = x % 3;` | `x %= 3;` |
| `x = x + 1;` | `x++;` |
| `x = x - 1;` | `x--;` |

##### `++` y `--` antes o después

Los operadores `++` y `--` suman o restan uno. Pueden ir antes (**pre**) o después (**post**) de la variable:

```java
// Incremento.java
public class Incremento {

    public static void main(String[] args) {
        int i = 3;
        int k = ++i;      // PRE: primero incrementa, luego usa el valor → k = 4, i = 4
        System.out.println("k = " + k + ", i = " + i);

        i = 3;
        int j = i++;      // POST: primero usa el valor, luego incrementa → j = 3, i = 4
        System.out.println("j = " + j + ", i = " + i);
    }

}
```

Si van **solos en una línea** (`i++;`), el resultado es idéntico. La diferencia solo importa cuando se usan dentro de otra expresión.

> **⚠️ Ojo:** no mezcles `++`/`--` con otras operaciones en una misma instrucción. ¿Cuánto vale `j` en `i = 3; j = i++ + --i;`? En Java el resultado está definido (`6`), pero **nadie debería tener que averiguarlo** al leer tu código. Usa `++` y `--` en su propia línea.

#### Operadores relacionales

Comparan dos valores y devuelven siempre un `boolean` (`true` o `false`):

| Operador | Significado | Ejemplo | Resultado |
|---|---|---|---|
| `==` | igual a | `5 == 5` | `true` |
| `!=` | distinto de | `5 != 5` | `false` |
| `<` | menor que | `3 < 5` | `true` |
| `>` | mayor que | `3 > 5` | `false` |
| `<=` | menor o igual | `5 <= 5` | `true` |
| `>=` | mayor o igual | `4 >= 5` | `false` |

> **⚠️ Ojo:** **`=` guarda y `==` compara.** Escribir `if (x = 5)` en lugar de `if (x == 5)` es un error muy común (en Java, al menos, ni compila con números).

Si los operandos son de tipos distintos, se convierten al tipo más general: `2 < 3.4` se calcula como `2.0 < 3.4`.

Con **`double`**, ten cuidado: los decimales se guardan con una precisión limitada y por eso no conviene comparar con `==`:

```java
System.out.println(0.1 + 0.2 == 0.3);   // false  (0.1 + 0.2 vale 0.30000000000000004)
```

Para comparar reales, mira si la **diferencia** es muy pequeña: `Math.abs(a - b) < 0.000001`.

Y **para comparar `String` no uses `==`** (se explica en el tema 10).

##### No se encadenan comparaciones

En matemáticas escribimos `3 < x < 10`. En Java **no se puede**: hay que dividirlo en dos comparaciones unidas con `&&`:

```java
if (3 < x && x < 10) {
    // x está entre 3 y 10 (sin incluirlos)
}
```

#### Operadores lógicos

Combinan valores `boolean`:

| Operador | Nombre | Significado |
|---|---|---|
| `!` | NO (negación) | invierte el valor: `!true` es `false` |
| `&&` | Y | verdadero si **ambos** lados son verdaderos |
| `\|\|` | O | verdadero si **al menos uno** es verdadero |

Tablas de verdad:

| `a` | `b` | `a && b` | `a \|\| b` | `!a` |
|---|---|---|---|---|
| `true` | `true` | `true` | `true` | `false` |
| `true` | `false` | `false` | `true` | `false` |
| `false` | `true` | `false` | `true` | `true` |
| `false` | `false` | `false` | `false` | `true` |

```java
int i = 2;
boolean salir = false;

if (i == 2 && !salir) {
    // Se cumple: i es 2 Y salir no es verdadero
}
```

##### Evaluación en cortocircuito

Java evalúa las condiciones **de izquierda a derecha y se detiene en cuanto conoce el resultado**:

- En `a || b`: si `a` es `true`, el resultado ya es `true` y **`b` no se evalúa**.
- En `a && b`: si `a` es `false`, el resultado ya es `false` y **`b` no se evalúa**.

Esto no es solo una optimización: **protege tu programa**. Observa:

```java
// Cortocircuito.java
public class Cortocircuito {

    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        // Si b es 0, la división NO llega a evaluarse
        if (b != 0 && a / b > 2) {
            System.out.println("El cociente es mayor que 2");
        } else {
            System.out.println("No se puede dividir o el cociente es pequeño");
        }
    }

}
```

Si escribieras la condición al revés (`a / b > 2 && b != 0`), con `b = 0` el programa se rompería al dividir entre cero antes de comprobar el `b != 0`.

> **📌 Importante:** el **orden** de las condiciones en una expresión lógica importa. Pon primero la comprobación de seguridad.

#### La clase `Math`

Java incluye una "caja de herramientas" matemática llamada `Math`. No hay que importar nada:

| Expresión | Qué hace | Ejemplo |
|---|---|---|
| `Math.sqrt(x)` | raíz cuadrada | `Math.sqrt(16)` → `4.0` |
| `Math.pow(base, exp)` | potencia | `Math.pow(2, 10)` → `1024.0` |
| `Math.abs(x)` | valor absoluto | `Math.abs(-7)` → `7` |
| `Math.max(a, b)` | el mayor | `Math.max(3, 9)` → `9` |
| `Math.min(a, b)` | el menor | `Math.min(3, 9)` → `3` |
| `Math.round(x)` | redondea al entero más cercano | `Math.round(2.5)` → `3` |
| `Math.floor(x)` | redondea hacia abajo | `Math.floor(2.9)` → `2.0` |
| `Math.ceil(x)` | redondea hacia arriba | `Math.ceil(2.1)` → `3.0` |
| `Math.random()` | número aleatorio entre 0 (incluido) y 1 (excluido) | `0.7391...` |

```java
// Circulo.java
public class Circulo {

    public static void main(String[] args) {
        final double RADIO = 2.5;
        double area = Math.PI * Math.pow(RADIO, 2);
        System.out.println("Área: " + area);
        System.out.println("Redondeada: " + Math.round(area));
    }

}
```

#### Resumen

- `/` entre enteros da un **entero**; para decimales convierte un operando a `double`.
- `%` da el **resto** y sirve para saber si un número es par, múltiplo de otro, etc.
- Los operadores relacionales devuelven `boolean`; `=` guarda y `==` compara.
- `&&` (y), `||` (o) y `!` (no) combinan condiciones y **se evalúan en cortocircuito**.
- Usa **paréntesis** en caso de duda y no mezcles `++`/`--` con otras operaciones.
- `Math` te da raíz, potencia, valor absoluto, máximo, mínimo y redondeos.

#### Ejercicios

En esta misma carpeta tienes **15 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio15.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 5: Entrada y salida de datos

> **🎯 En este tema aprenderás:**
>
> - A mostrar texto y valores por pantalla con `print`, `println` y `printf`.
> - A leer datos que escribe el usuario con `Scanner`.
> - A evitar el clásico problema de mezclar `nextInt()` y `nextLine()`.
> - Qué es la salida de error y cómo redirigir la entrada y la salida desde la terminal.

Un programa sin entrada ni salida no sirve de mucho: tiene que poder **recibir datos** (del teclado, de un fichero...) y **mostrar resultados**. En este tema vemos el teclado y la pantalla; los ficheros llegan en el tema 14.

#### Salida por pantalla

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

##### Caracteres especiales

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

##### `printf`: salida con formato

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

#### Entrada por teclado: `Scanner`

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

##### El problema de `nextInt()` + `nextLine()`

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

#### Salida de error

Además de la pantalla "normal" (`System.out`), existe una salida separada para mensajes de error: **`System.err`**.

```java
System.out.println("Resultado: 42");               // salida normal
System.err.println("Error: el fichero no existe"); // salida de error
```

En pantalla se ven igual (a menudo el IDE pinta los errores en rojo), pero son **dos canales distintos**: así puedes guardar los resultados en un sitio y los errores en otro. Por convención, los mensajes de error y los avisos van por `System.err`.

#### Redirección desde la terminal

Cuando ejecutas un programa desde la terminal, puedes cambiar de dónde lee y adónde escribe, **sin tocar el código**:

```bash
java Programa.java > salida.txt             # guarda la salida normal en un fichero
java Programa.java < entrada.txt            # lee del fichero en vez del teclado
java Programa.java < entrada.txt > salida.txt
java Programa.java 2> errores.txt           # guarda solo la salida de error
```

Es muy práctico para **probar**: en vez de escribir los datos a mano cada vez, los guardas en `entrada.txt`. Por ejemplo, si `entrada.txt` contiene `124 k`, el programa `LeerVarios` no pide nada y muestra directamente `He leído 124 y k`.

#### Ejemplo completo: factura sencilla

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

#### Resumen

- `println` muestra y salta de línea, `print` no salta, `printf` da formato (`%d`, `%.2f`, `%s`).
- `+` con un `String` **concatena**; usa paréntesis para sumar.
- Para leer: `import java.util.Scanner;` + `new Scanner(System.in)` + `nextInt()`, `nextDouble()`, `next()`, `nextLine()`.
- Tras `nextInt()`/`nextDouble()`/`next()`, limpia la línea con un `nextLine()` antes de leer una línea completa.
- `System.err` es la salida para errores; `>`, `<` y `2>` redirigen en la terminal.

#### Ejercicios

En esta misma carpeta tienes **12 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio12.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** en este tema los ejercicios **leen de un `Scanner`** que te llega como parámetro y **muestran por pantalla** con `println`/`printf`. Las pruebas simulan el teclado y recogen lo que escribes en pantalla, así que no tienes que teclear nada para comprobarlos (aunque puedes hacerlo en la «zona libre» del `main`).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 6: Condicionales

> **🎯 En este tema aprenderás:**
>
> - A hacer que el programa tome decisiones con `if`, `else if` y `else`.
> - A combinar condiciones y evitar errores de lógica típicos.
> - A elegir entre varias opciones con `switch`.
> - A decidir cuándo usar `if` y cuándo `switch`.

Hasta ahora, nuestros programas ejecutaban siempre las mismas instrucciones, en el mismo orden. El **control de flujo** permite que el programa ejecute unas instrucciones **solo si se cumple una condición**.

#### `if`

```java
if (condicion) {
    // Instrucciones que se ejecutan solo si la condición es true
}
```

La **condición** es cualquier expresión que dé un `boolean` (tema 4), siempre **entre paréntesis**.

```java
// Aprobado.java
import java.util.Scanner;

public class Aprobado {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Nota: ");
        double nota = teclado.nextDouble();

        if (nota >= 5) {
            System.out.println("Aprobado");
        }
        System.out.println("Fin del programa");   // esto se ejecuta siempre

        teclado.close();
    }

}
```

##### `if` / `else`

Con `else` indicamos qué hacer **cuando la condición no se cumple**:

```java
if (nota >= 5) {
    System.out.println("Aprobado");
} else {
    System.out.println("Suspenso");
}
```

Solo se ejecuta **uno** de los dos bloques, nunca los dos ni ninguno.

##### `else if`: varias opciones

Cuando hay más de dos caminos, encadenamos condiciones. Java las comprueba **de arriba abajo** y ejecuta **solo el primer bloque cuya condición sea verdadera**:

```java
// Calificacion.java
public class Calificacion {

    public static void main(String[] args) {
        double nota = 7.5;

        if (nota < 0 || nota > 10) {
            System.out.println("Nota no válida");
        } else if (nota < 5) {
            System.out.println("Suspenso");
        } else if (nota < 7) {
            System.out.println("Aprobado");
        } else if (nota < 9) {
            System.out.println("Notable");
        } else {
            System.out.println("Sobresaliente");
        }
    }

}
```

> **💡 Consejo:** como las condiciones se evalúan en orden, **no hace falta repetir los límites**. En la rama `nota < 7` ya sabemos que `nota >= 5`, porque si no, se habría ejecutado la rama anterior.

> **⚠️ Ojo:** el **orden** importa. Si pusieras primero `if (nota < 9)`, un 3 caería ahí y nunca llegaría a "Suspenso". Ordena de lo más restrictivo a lo más general, o de menor a mayor.

##### Reglas de estilo

- **Usa siempre llaves `{ }`**, aunque el bloque tenga una sola línea. Sin ellas, es muy fácil añadir una segunda línea creyendo que forma parte del `if` cuando en realidad no.
- Sangra (indenta) el contenido de cada bloque.
- Un `;` justo después del paréntesis (`if (x > 3);`) es un error: el `if` queda con un cuerpo vacío y el bloque siguiente **se ejecuta siempre**.

```java
if (edad >= 18) {
    System.out.println("Eres mayor de edad");
}
```

##### Condiciones compuestas y anidadas

Se pueden combinar condiciones con `&&`, `||` y `!`:

```java
if (edad >= 18 && tieneCarnet) {
    System.out.println("Puedes conducir");
}

if (dia == 6 || dia == 7) {
    System.out.println("Es fin de semana");
}
```

También se pueden **anidar** unos `if` dentro de otros. Úsalo con moderación: más de dos o tres niveles de anidación vuelven el código ilegible.

```java
if (usuarioValido) {
    if (passwordCorrecta) {
        System.out.println("Bienvenido");
    } else {
        System.out.println("Contraseña incorrecta");
    }
} else {
    System.out.println("Usuario desconocido");
}
```

##### Ejemplo para pensar: año bisiesto

Un año es bisiesto si es divisible entre 4, **excepto** los divisibles entre 100, salvo que también sean divisibles entre 400. Así, 2024 y 2000 son bisiestos; 1900 y 2023 no.

> **🧠 Piensa:** antes de mirar la solución, escribe en pseudocódigo la condición. Prueba con 2024, 1900, 2000 y 2023.

```java
// Bisiesto.java
public class Bisiesto {

    public static void main(String[] args) {
        int anio = 1900;
        boolean esBisiesto;

        if (anio % 400 == 0) {
            esBisiesto = true;
        } else if (anio % 100 == 0) {
            esBisiesto = false;
        } else {
            esBisiesto = anio % 4 == 0;
        }

        if (esBisiesto) {
            System.out.println(anio + " es bisiesto");
        } else {
            System.out.println(anio + " no es bisiesto");
        }
    }

}
```

La misma lógica, en una sola expresión: `(anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0`.

##### 🚀 El operador ternario

Para elegir entre **dos valores** según una condición existe una forma abreviada de `if/else`:

```java
String resultado = (nota >= 5) ? "Aprobado" : "Suspenso";
//                  condición     si true      si false
```

Úsalo solo para casos simples y cortos, como el de arriba.

#### `switch`

Cuando queremos hacer cosas distintas según el **valor concreto** de una variable (y no según rangos), el `switch` es más claro que una cadena larga de `else if`:

```java
// Dia.java
public class Dia {

    public static void main(String[] args) {
        int dia = 3;

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            default:
                System.out.println("Otro día");
                break;
        }
    }

}
```

- Java compara el valor de la variable con cada `case` y salta al que coincide.
- **`break`** termina el `switch`. Si lo olvidas, Java **sigue ejecutando el siguiente `case`** aunque no coincida (esto se llama *fall-through*).
- **`default`** se ejecuta si ningún `case` coincide (es opcional).
- El `switch` funciona con `int`, `char`, `String` y enumerados (tema 12). **No** funciona con `double` ni con `boolean`.

##### Agrupar casos (fall-through a propósito)

A veces queremos que varios valores hagan lo mismo. Dejamos un `case` sin `break` para que "caiga" en el siguiente:

```java
// Opcion.java
import java.util.Scanner;

public class Opcion {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Elige una letra: ");
        char c = teclado.next().charAt(0);

        switch (c) {
            case 'a':
                System.out.println("Seleccionado a");
                break;
            case 'b':                                    // sin break: cae en 'c'
            case 'c':
                System.out.println("Seleccionado b o c");
                break;
            default:
                System.out.println("Valor desconocido");
                break;
        }

        teclado.close();
    }

}
```

> **⚠️ Ojo:** olvidar un `break` por error es uno de los fallos más habituales. Si dejas un fall-through intencionado, añade un comentario que lo explique.

##### 🚀 `switch` moderno (con flecha)

Las versiones recientes de Java permiten una forma más corta, **sin `break`** y sin fall-through:

```java
// DiaModerno.java
public class DiaModerno {

    public static void main(String[] args) {
        int dia = 6;

        switch (dia) {
            case 1, 2, 3, 4, 5 -> System.out.println("Laborable");
            case 6, 7 -> System.out.println("Fin de semana");
            default -> System.out.println("Día no válido");
        }

        // También puede devolver un valor
        String tipo = switch (dia) {
            case 1, 2, 3, 4, 5 -> "Laborable";
            case 6, 7 -> "Fin de semana";
            default -> "Día no válido";
        };
        System.out.println(tipo);
    }

}
```

Es más cómodo y menos propenso a errores. Las dos formas son válidas; con el tiempo usarás casi siempre esta.

##### ¿`if` o `switch`?

| Usa... | Cuando... |
|---|---|
| `if / else if` | comparas **rangos o condiciones complejas** (`nota < 5`, `edad >= 18 && ...`) |
| `switch` | comparas **una variable con valores concretos** (opciones de un menú, días, letras) |

#### Ejemplo completo: calculadora

```java
// Calculadora.java
import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Primer número: ");
        double a = teclado.nextDouble();
        System.out.print("Operación (+ - * /): ");
        char operacion = teclado.next().charAt(0);
        System.out.print("Segundo número: ");
        double b = teclado.nextDouble();

        switch (operacion) {
            case '+':
                System.out.println("Resultado: " + (a + b));
                break;
            case '-':
                System.out.println("Resultado: " + (a - b));
                break;
            case '*':
                System.out.println("Resultado: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Resultado: " + (a / b));
                } else {
                    System.err.println("Error: no se puede dividir entre cero");
                }
                break;
            default:
                System.err.println("Operación no reconocida");
                break;
        }

        teclado.close();
    }

}
```

#### Resumen

- `if (condicion) { }` ejecuta un bloque solo si la condición es `true`; `else` cubre el caso contrario.
- `else if` encadena varias opciones: se ejecuta **solo la primera** que se cumple, así que el orden importa.
- Usa siempre llaves y no pongas `;` tras el paréntesis del `if`.
- `switch` compara una variable con valores concretos; necesita `break` para no "caer" en el siguiente `case`.
- La forma con flecha (`->`) es más corta y no necesita `break`.
- `if` para rangos y condiciones; `switch` para opciones concretas.

#### Ejercicios

En esta misma carpeta tienes **13 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio13.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 7: Bucles

> **🎯 En este tema aprenderás:**
>
> - A repetir instrucciones con `while`, `do-while` y `for`.
> - A elegir el bucle adecuado para cada situación.
> - A usar `break` y `continue`.
> - Los patrones de bucle que se repiten en casi todos los programas: contador, acumulador, búsqueda, máximo/mínimo y validación de datos.
> - A evitar los errores típicos: bucles infinitos y errores "por uno".

Un **bucle** repite un bloque de instrucciones mientras se cumpla una condición. Sin bucles, para mostrar los números del 1 al 100 tendrías que escribir cien `println`.

#### `while`: repetir mientras se cumpla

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

#### `do-while`: al menos una vez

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

#### `for`: repetir un número conocido de veces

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

##### ¿Cuál elijo?

| Bucle | Úsalo cuando... |
|---|---|
| `for` | sabes cuántas vueltas hay (recorrer del 1 al 10, recorrer un array) |
| `while` | repites **mientras** pase algo, sin saber cuántas veces (leer hasta que el usuario diga basta) |
| `do-while` | el bloque debe ejecutarse **al menos una vez** (menús, validar una entrada) |

> **💡 Consejo:** la variable `i` del `for` solo existe dentro del bucle (ámbito, tema 3). Por convención, los contadores se llaman `i`, `j`, `k`.

#### `break` y `continue`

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

#### Bucles anidados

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

#### Patrones típicos de bucle

Casi todos los problemas con bucles son variaciones de unas pocas ideas. Aprendértelas es "pensamiento lógico" puro.

##### Patrón 1: contador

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

##### Patrón 2: acumulador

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

##### Patrón 3: máximo y mínimo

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

##### Patrón 4: búsqueda con "bandera"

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

##### Patrón 5: validar una entrada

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

##### Patrón 6: centinela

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

#### Traza de un bucle

Para entender un bucle, ejecútalo **a mano** con una tabla. Para el acumulador `suma += i` con `i` de 1 a 4:

| Vuelta | `i` | `suma` antes | `suma` después |
|---|---|---|---|
| 1 | 1 | 0 | 1 |
| 2 | 2 | 1 | 3 |
| 3 | 3 | 3 | 6 |
| 4 | 4 | 6 | 10 |
| (sale: `i` vale 5, `5 <= 4` es falso) | | | |

#### Errores típicos

> **⚠️ Ojo:**
>
> - **Bucle infinito:** olvidas actualizar la variable de la condición. (`Ctrl + C` para pararlo).
> - **Error "por uno":** el bucle da una vuelta de más o de menos por confundir `<` con `<=`. Haz una traza con valores pequeños. `for (i = 0; i < 5; i++)` da **5** vueltas (0 a 4); `for (i = 1; i <= 5; i++)` también da 5 (1 a 5).
> - **`;` tras el paréntesis:** `for (int i = 0; i < 5; i++);` deja el bucle con un cuerpo vacío, y el bloque de abajo se ejecuta una sola vez.
> - **No inicializar el acumulador o el contador** (o inicializarlo *dentro* del bucle, con lo que se reinicia en cada vuelta).

#### Resumen

- `while`: repite mientras la condición sea verdadera (puede no ejecutarse ni una vez).
- `do-while`: comprueba al final, así que se ejecuta **al menos una vez** (menús, validación).
- `for`: ideal cuando se sabe el número de vueltas.
- `break` sale del bucle; `continue` pasa a la siguiente vuelta.
- Patrones: **contador**, **acumulador**, **máximo/mínimo**, **bandera**, **validación** y **centinela**.
- Cuando un bucle no hace lo que esperas, **haz una traza** en papel.

#### Ejercicios

En esta misma carpeta tienes **18 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio18.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 8: Métodos

> **🎯 En este tema aprenderás:**
>
> - Qué es un método y por qué dividir un programa en métodos.
> - A declarar métodos con parámetros y valor de retorno.
> - Cómo se pasan los datos a un método (por valor).
> - A sobrecargar métodos.
> - Por qué compartir variables entre métodos es peligroso.
> - A escribir un `main` que se lea como el índice del programa.

#### Qué es un método

Un **método** (en otros lenguajes, *función*) es un trozo de código **con nombre** que realiza una tarea concreta y al que se puede llamar cuantas veces haga falta. Opcionalmente **recibe datos** (parámetros) y **devuelve un resultado**.

Ya has usado métodos sin saberlo: `System.out.println(...)`, `Math.sqrt(...)`, `teclado.nextInt()`. Ahora aprenderás a crear los tuyos.

##### ¿Cuándo crear un método?

Hay una regla sencilla: **si copias y pegas código en varios sitios, necesitas un método.** Además:

- Un método debería hacer **una sola cosa** y hacerla bien.
- Debería **caber en la pantalla** (unas 30 líneas como máximo). Si es más largo, divídelo.
- Dividir el programa en métodos con nombres claros lo hace más fácil de leer, de probar y de modificar (si hay que cambiar algo, lo cambias en un solo sitio).

#### Anatomía de un método

```text
 static   double   calcularMedia ( int a , int b ) {
 └──┬──┘  └──┬───┘ └─────┬──────┘ └─────┬──────┘
 (por ahora  tipo de      nombre     parámetros
  siempre)   retorno
     double resultado = (a + b) / 2.0;
     return resultado;           ← devuelve el valor
 }
```

- **Tipo de retorno:** el tipo del valor que devuelve (`int`, `double`, `boolean`, `String`...). Si **no devuelve nada**, se escribe `void`.
- **Nombre:** en `lowerCamelCase` y, mejor, un **verbo**: `calcularMedia`, `mostrarMenu`, `esPrimo`.
- **Parámetros:** los datos que recibe, cada uno con su tipo, separados por comas. Puede no tener ninguno: `()`.
- **`return`:** devuelve el valor y termina el método.
- **`static`:** de momento escríbelo siempre (hasta el tema 18 no sabrás exactamente qué significa). Los métodos van **dentro de la clase**, pero fuera de otros métodos.

```java
// Metodos.java
public class Metodos {

    // Recibe dos enteros y devuelve un double
    static double calcularMedia(int a, int b) {
        double resultado = (a + b) / 2.0;
        return resultado;
    }

    // No devuelve nada (void): solo hace algo
    static void saludar(String nombre) {
        System.out.println("Hola, " + nombre);
    }

    // Devuelve un boolean
    static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        saludar("Ana");

        double media = calcularMedia(7, 4);
        System.out.println("Media: " + media);              // 5.5

        if (esPar(10)) {
            System.out.println("10 es par");
        }
        System.out.println(calcularMedia(2, 3));            // se puede usar directamente
    }

}
```

> **📌 Importante:** en Java **el orden en que escribes los métodos da igual**. Puedes llamar a un método que está más abajo en el archivo.

##### Llamar a un método

Al llamarlo, los **argumentos** (los valores que pasas) se asignan **en orden** a los **parámetros**:

```java
calcularMedia(7, 4);      // a = 7, b = 4
```

Los tipos tienen que encajar: no puedes pasar un `String` donde se espera un `int`. Y si el método devuelve algo, **usa o guarda el resultado**; si no, se pierde.

##### El `return`

- Un método con tipo de retorno **debe devolver un valor en todos los caminos posibles**; si no, no compila.
- En cuanto se ejecuta un `return`, el método termina.

Se recomienda, siempre que sea razonable, declarar una variable para el resultado y hacer un único `return` al final:

```java
static String clasificar(double nota) {
    String resultado;
    if (nota < 5) {
        resultado = "Suspenso";
    } else if (nota < 9) {
        resultado = "Aprobado";
    } else {
        resultado = "Sobresaliente";
    }
    return resultado;
}
```

(Hay quien prefiere devolver pronto con varios `return` y evitar anidar; ambas formas son válidas, pero elige una y sé coherente.)

#### Los parámetros se pasan por valor

Cuando llamas a un método con una variable, **el método recibe una copia del valor**. Si modifica el parámetro, **la variable original no cambia**:

```java
// PorValor.java
public class PorValor {

    static void intentarCambiar(int numero) {
        numero = 99;                         // modifica SOLO la copia local
        System.out.println("Dentro: " + numero);
    }

    public static void main(String[] args) {
        int x = 5;
        intentarCambiar(x);
        System.out.println("Fuera: " + x);   // sigue siendo 5
    }

}
```

```text
Dentro: 99
Fuera: 5
```

Si quieres que un método "cambie" un valor, **devuélvelo** y asígnalo:

```java
static int duplicar(int numero) {
    return numero * 2;
}

x = duplicar(x);        // ahora x vale 10
```

> **💡 Consejo:** con los arrays y los objetos (temas 9 y siguientes) pasa algo distinto, porque lo que se copia es la *referencia*. Lo veremos allí.

Las variables que declaras dentro de un método (y sus parámetros) son **locales**: solo existen mientras el método se ejecuta (ámbito, tema 3). Dos métodos distintos pueden usar el mismo nombre de variable sin que se afecten.

#### Sobrecarga de métodos

En Java puedes tener **varios métodos con el mismo nombre** siempre que se diferencien en **el número o el tipo de sus parámetros**. Java elige el adecuado según los argumentos de la llamada:

```java
// Sobrecarga.java
public class Sobrecarga {

    static int sumar(int a, int b) {
        return a + b;
    }

    static int sumar(int a, int b, int c) {
        return a + b + c;
    }

    static double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(sumar(1, 2));          // 3     → sumar(int, int)
        System.out.println(sumar(1, 2, 3));       // 6     → sumar(int, int, int)
        System.out.println(sumar(1.5, 2.5));      // 4.0   → sumar(double, double)
    }

}
```

(`System.out.println` es justo un método sobrecargado: acepta enteros, textos, booleanos...) Solo cambiar el tipo de retorno **no** basta para sobrecargar.

#### El peligro de compartir variables

En Java no hay variables globales, pero se puede imitar el problema declarando una variable `static` fuera de los métodos. Observa qué ocurre:

```java
// ProblemaGlobal.java
public class ProblemaGlobal {

    static int contador = 10;           // compartida por todos los métodos

    static void cuentaAtras() {
        while (contador > 0) {
            System.out.print(contador + " ");
            contador--;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        cuentaAtras();      // Muestra: 10 9 8 7 6 5 4 3 2 1
        cuentaAtras();      // ¡No muestra nada!
    }

}
```

La misma llamada, con los mismos parámetros (ninguno), **se comporta de forma distinta** según *cuándo* se haga, porque el método depende de una variable que alguien más modificó. Esto se llama un **efecto colateral** y es una de las mayores fuentes de errores difíciles de encontrar.

La solución es que **el método reciba lo que necesita como parámetro**:

```java
// SinProblema.java
public class SinProblema {

    static void cuentaAtras(int desde) {
        for (int i = desde; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        cuentaAtras(10);      // 10 9 8 7 6 5 4 3 2 1
        cuentaAtras(10);      // 10 9 8 7 6 5 4 3 2 1  (siempre igual)
    }

}
```

> **📌 Importante:** un buen método **depende solo de sus parámetros** y **devuelve su resultado**: con los mismos datos, siempre hace lo mismo. Las únicas "variables compartidas" aceptables son las **constantes** (`static final`).

#### El `main` como índice del programa

Hay que evitar dos extremos: poner **todo** el código en el `main`, o dejar un `main` con una sola llamada a un método que lo hace todo (`principal();`). Un buen `main` se lee como el índice de un libro, y deja claro el flujo del programa:

```java
// ParIndice.java
import java.util.Scanner;

public class ParIndice {

    static int leerNumero(Scanner teclado) {
        System.out.print("Escribe un número: ");
        return teclado.nextInt();
    }

    static void procesar(int n) {
        System.out.println("El doble de " + n + " es " + (n * 2));
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n = leerNumero(teclado);

        if (n < 0) {
            System.err.println("Error: no puede ser negativo");
        } else {
            procesar(n);
        }
        teclado.close();
    }

}
```

Con solo mirar el `main` ya sabes qué hace el programa: lee un número, comprueba que no es negativo, y lo procesa.

#### Probar los métodos por separado

Cada método nuevo debe **probarse con varios valores** antes de pasar al siguiente (tema 1). Recuerda la división del tema 1: un primer intento sería:

```java
static double dividir(int a, int b) {
    return a / b;            // ¡Dos errores!
}
```

Dos errores: `a / b` es una **división entera** (`dividir(3, 4)` da `0.0`) y **`b` puede ser 0**. Una versión correcta:

```java
// Dividir.java
public class Dividir {

    static double dividir(int a, int b) {
        double resultado = 0;
        if (b != 0) {
            resultado = (double) a / b;
        } else {
            System.err.println("Error: ¡no se permiten divisiones por cero!");
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(dividir(3, 4));      // 0.75
        System.out.println(dividir(-6, 3));     // -2.0
        System.out.println(dividir(5, 0));      // Error + 0.0
    }

}
```

(En el tema 13 verás una forma mejor de gestionar el caso de error, con **excepciones**.)

#### 🚀 Ampliación: recursión

Un método puede **llamarse a sí mismo**. Se llama **recursión** y sirve para problemas que se descomponen en versiones más pequeñas de sí mismos. Necesita siempre un **caso base** que detenga las llamadas:

```java
// Recursion.java
public class Recursion {

    static long factorial(int n) {
        if (n <= 1) {                   // caso base: no hay más llamadas
            return 1;
        }
        return n * factorial(n - 1);    // 5! = 5 * 4!
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));    // 120
    }

}
```

No te preocupes si cuesta al principio: todo lo que se hace con recursión se puede hacer con un bucle.

#### Resumen

- Un **método** agrupa código reutilizable con un nombre: `static tipoRetorno nombre(parámetros) { ... }`.
- Si **copias y pegas** código, necesitas un método. Un método, **una tarea**, unas 30 líneas como máximo.
- Los parámetros se pasan **por valor** (se copian); para cambiar un valor, **devuélvelo**.
- La **sobrecarga** permite varios métodos con el mismo nombre y distintos parámetros.
- Evita variables compartidas entre métodos: causan **efectos colaterales**.
- El `main` debe leerse como el **índice** del programa.
- Prueba cada método por separado con casos normales, límite e inválidos.

#### Ejercicios

En esta misma carpeta tienes **12 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio12.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** varios ejercicios te piden escribir **más de un método** en el mismo archivo (por ejemplo, un método auxiliar y otro que lo usa). Las pruebas comprueban cada uno por separado.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 9: Arrays y matrices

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

#### Declarar y crear un array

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

#### Acceder a los elementos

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

##### Salirse de los límites

Usar un índice que no existe provoca un error en **tiempo de ejecución**:

```java
int[] numeros = {1, 3, 5, 2, 5, 6, 1, 2};   // índices válidos: 0 a 7
numeros[8] = 3;      // ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
numeros[-1] = 3;     // también error
```

> **⚠️ Ojo:** el último índice válido es **`length - 1`**. Equivocarse con `<=` en lugar de `<` en el `for` es el error más frecuente con arrays.

#### Recorrer un array

##### Con `for` (cuando necesitas el índice)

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

##### Con `for-each` (cuando solo necesitas los valores)

Es más corto y no se puede salir de límites. Se lee "para cada número en numeros":

```java
for (int numero : numeros) {
    System.out.println(numero);
}
```

No sirve para **modificar** el array (la variable `numero` es una copia) ni si necesitas saber la posición.

#### Algoritmos típicos con arrays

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

#### Utilidades: la clase `Arrays`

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

#### Copiar arrays y la "trampa" de la asignación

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

#### Arrays y métodos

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

#### Matrices: arrays de dos dimensiones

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

#### Argumentos del programa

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

#### Limitaciones de los arrays

El tamaño **fijo** es el gran inconveniente. Si no sabes cuántos elementos tendrás (por ejemplo, una lista de la compra a la que se añaden y quitan productos), necesitas una estructura que crezca sola: el **`ArrayList`** del tema 11.

#### Resumen

- Un array guarda **valores del mismo tipo**, con **tamaño fijo** y acceso por **índice desde 0**.
- `new int[5]` crea el array; `{1, 2, 3}` lo crea con valores; `v.length` da su tamaño.
- Salirse de límites provoca `ArrayIndexOutOfBoundsException`. El último índice es `length - 1`.
- Recorre con `for` (si necesitas el índice) o `for-each` (si solo los valores).
- `Arrays.toString`, `Arrays.sort`, `Arrays.copyOf` y `Arrays.equals` ahorran mucho trabajo.
- **`=` no copia un array**: copia la referencia. Un método que recibe un array **sí puede modificarlo**.
- Una matriz es un array de arrays: `matriz[fila][columna]`.
- `String[] args` recoge los argumentos con los que se ejecuta el programa.

#### Ejercicios

En esta misma carpeta tienes **16 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio16.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** si un ejercicio dice «devuelve un array **nuevo**», no modifiques el array que recibes; si dice «modifica el array», hazlo directamente sobre el parámetro (los arrays se pasan por referencia).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 10: Cadenas de texto (`String`)

> **🎯 En este tema aprenderás:**
>
> - Qué es un `String` y por qué es inmutable.
> - Los métodos más importantes para manipular texto.
> - Por qué los textos se comparan con `equals` y **nunca con `==`**.
> - A recorrer un texto carácter a carácter y a separarlo en palabras.
> - A convertir entre texto y números.

La mayoría de los programas trabajan con **datos textuales**: mostrar un mensaje, leer el nombre de un cliente, procesar un fichero... En Java el texto se representa con la clase **`String`**.

> **💡 Consejo:** en el tema 3 dijimos que `String` no es un tipo primitivo, sino una **clase**. Una variable de tipo `String` es un **objeto**, y sus funciones se llaman **métodos**. Los objetos se explican a fondo en la Parte 2; por ahora, solo necesitas saber que se usan con un punto: `texto.length()`.

#### Declarar y mostrar un `String`

```java
String vacio = "";                      // texto vacío (0 caracteres)
String saludo = "Hola";
String frase = "Hola a todo el mundo";
final String DESPEDIDA = "Adiós";       // constante

System.out.println(frase);
```

Los textos se unen (**concatenan**) con `+`:

```java
String cad1 = "Hola";
String cad2 = "mundo";
String cad3 = cad1 + ", " + cad2 + "!";     // "Hola, mundo!"
String conNumero = "Tengo " + 25 + " años"; // "Tengo 25 años"
```

Cada carácter ocupa una **posición**, y se empieza a contar desde **0**:

```text
   H   o   l   a       m   u   n   d   o
   0   1   2   3   4   5   6   7   8   9
```

#### `String` es inmutable

Una vez creado, un `String` **no se puede modificar**. Todos los métodos que parecen "cambiarlo" en realidad **devuelven un `String` nuevo** y dejan el original intacto. Si quieres quedarte con el cambio, tienes que **asignar el resultado**:

```java
// Inmutable.java
public class Inmutable {

    public static void main(String[] args) {
        String texto = "hola";

        texto.toUpperCase();                    // ¡No hace nada visible! El resultado se pierde
        System.out.println(texto);              // hola

        texto = texto.toUpperCase();            // ahora sí: guardamos el nuevo String
        System.out.println(texto);              // HOLA
    }

}
```

> **⚠️ Ojo:** olvidar asignar el resultado es un error clásico. Ningún método de `String` modifica el texto original.

#### Comparar textos: `equals`, no `==`

> **📌 Importante:** para comparar dos `String` hay que usar **`equals`**. El operador `==` **no compara el contenido**, sino si son *el mismo objeto*, y puede dar resultados incorrectos.

```java
// CompararTextos.java
import java.util.Scanner;

public class CompararTextos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("¿Cuál es la capital de Francia? ");
        String respuesta = teclado.nextLine();

        if (respuesta.equals("París")) {                    // ✅ correcto
            System.out.println("¡Correcto!");
        }
        if (respuesta.equalsIgnoreCase("paris")) {          // ignora mayúsculas/minúsculas
            System.out.println("Casi: te faltó la tilde, pero vale");
        }
        // if (respuesta == "París") { ... }                // ❌ NUNCA: no compara el contenido

        teclado.close();
    }

}
```

Para **ordenar alfabéticamente** se usa `compareTo`, que devuelve un entero:

| Resultado de `a.compareTo(b)` | Significa |
|---|---|
| `0` | `a` y `b` son iguales |
| un número **negativo** | `a` va **antes** que `b` |
| un número **positivo** | `a` va **después** que `b` |

```java
String a = "casa";
String b = "perro";

if (a.compareTo(b) < 0) {
    System.out.println(a + " va antes que " + b);
} else if (a.compareTo(b) > 0) {
    System.out.println(a + " va después que " + b);
} else {
    System.out.println("Son iguales");
}
```

(Las mayúsculas van **antes** que las minúsculas en la ordenación. `"Zorro".compareTo("abeja")` es negativo.)

#### Métodos principales

Con `texto = "Hay una taza en esta cocina con tazas"`:

| Método | Qué hace | Ejemplo |
|---|---|---|
| `length()` | número de caracteres | `"hola".length()` → `4` |
| `charAt(i)` | el carácter en la posición `i` | `"hola".charAt(1)` → `'o'` |
| `isEmpty()` | ¿no tiene caracteres? | `"".isEmpty()` → `true` |
| `indexOf(x)` | posición de la **primera** aparición de `x`, o **`-1`** si no está | `texto.indexOf("taza")` → `8` |
| `indexOf(x, desde)` | igual, empezando a buscar en `desde` | `texto.indexOf("taza", 9)` → `32` |
| `lastIndexOf(x)` | posición de la **última** aparición | `"hola".lastIndexOf('a')` → `3` |
| `contains(x)` | ¿contiene el texto `x`? | `"hola".contains("ol")` → `true` |
| `startsWith(x)` / `endsWith(x)` | ¿empieza / termina por `x`? | `"hola".startsWith("ho")` → `true` |
| `substring(ini, fin)` | trozo desde `ini` **hasta `fin` sin incluirlo** | `"hola mundo".substring(2, 6)` → `"la m"` |
| `substring(ini)` | trozo desde `ini` hasta el final | `"hola mundo".substring(5)` → `"mundo"` |
| `replace(a, b)` | cambia **todas** las apariciones de `a` por `b` | `"casa".replace("a", "o")` → `"coso"` |
| `toUpperCase()` / `toLowerCase()` | pasa a mayúsculas / minúsculas | `"Hola".toUpperCase()` → `"HOLA"` |
| `trim()` / `strip()` | quita espacios al principio y al final | `"  hola ".trim()` → `"hola"` |
| `repeat(n)` | repite el texto `n` veces | `"ab".repeat(3)` → `"ababab"` |
| `split(sep)` | trocea en un array de `String` | `"a b c".split(" ")` → `{"a","b","c"}` |

> **⚠️ Ojo con `substring`:** el **segundo** parámetro es la posición **final (no incluida)**, no la cantidad de caracteres. `"hola mundo".substring(2, 6)` toma las posiciones 2, 3, 4 y 5. Su longitud es `fin - ini`.

> **⚠️ Ojo con `charAt` y `substring`:** si usas una posición que no existe (`"hola".charAt(10)`), el programa se rompe con una `StringIndexOutOfBoundsException`. Comprueba siempre contra `length()`.

##### Quitar, insertar y reemplazar

Como un `String` es inmutable, "borrar" o "insertar" significa **construir uno nuevo** combinando trozos:

```java
// Modificar.java
public class Modificar {

    public static void main(String[] args) {
        String cad = "Hola a todo el mundo";

        // Quitar los caracteres de la posición 4 a la 13 (nos quedamos con el trozo antes y el de después)
        String sinTrozo = cad.substring(0, 4) + cad.substring(14);
        System.out.println(sinTrozo);                   // Hola mundo

        // Reemplazar "todo el" por "vosotros"
        String reemplazado = cad.replace("todo el", "vosotros");
        System.out.println(reemplazado);                // Hola a vosotros mundo

        // Insertar "querido " antes de "mundo"
        int pos = cad.indexOf("mundo");
        String insertado = cad.substring(0, pos) + "querido " + cad.substring(pos);
        System.out.println(insertado);                  // Hola a todo el querido mundo
    }

}
```

##### Buscar todas las apariciones

Combinando `indexOf` con un bucle `while` (tema 7):

```java
// BuscarTodas.java
public class BuscarTodas {

    public static void main(String[] args) {
        String texto = "Hay una taza en esta cocina con tazas";
        String buscada = "taza";

        int posicion = texto.indexOf(buscada);
        while (posicion != -1) {
            System.out.println("Encontrada en la posición " + posicion);
            posicion = texto.indexOf(buscada, posicion + buscada.length());   // seguir buscando después
        }
    }

}
```

```text
Encontrada en la posición 8
Encontrada en la posición 32
```

#### Recorrer un texto carácter a carácter

Un `String` se puede recorrer con un `for` y `charAt`, igual que un array:

```java
// RecorrerTexto.java
public class RecorrerTexto {

    public static void main(String[] args) {
        String frase = "Programar en Java";
        int vocales = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            System.out.println(c);

            if ("aeiouAEIOU".indexOf(c) != -1) {      // ¿está c entre las vocales?
                vocales++;
            }
        }
        System.out.println("Vocales: " + vocales);
    }

}
```

No se puede hacer `frase[0]` ni `frase.charAt(0) = 'X'` (el texto es inmutable). Si quieres modificar caracteres sueltos, conviértelo en un array de caracteres con `toCharArray()`, o usa `StringBuilder` (más abajo).

Los **`char`** tienen sus propias utilidades en la clase `Character`:

| Método | Qué comprueba |
|---|---|
| `Character.isDigit(c)` | ¿es una cifra (`'0'`–`'9'`)? |
| `Character.isLetter(c)` | ¿es una letra? |
| `Character.isUpperCase(c)` / `isLowerCase(c)` | ¿mayúscula / minúscula? |
| `Character.toUpperCase(c)` / `toLowerCase(c)` | convierte el carácter |

#### Extraer palabras: `split`

Dada una frase, `split` la divide en trozos usando un separador y devuelve un **array de `String`**. Con `"\\s+"` se separa por uno o más espacios en blanco (espacios, tabuladores, saltos de línea):

```java
// Palabras.java
public class Palabras {

    public static void main(String[] args) {
        String frase = "Hola mundo cruel 1 32 2.3";
        String[] palabras = frase.split("\\s+");

        System.out.println("Hay " + palabras.length + " palabras");
        for (String palabra : palabras) {
            System.out.println("Palabra: " + palabra);
        }
    }

}
```

También puedes separar por cualquier otro carácter: `"ana,luis,pepe".split(",")` da `{"ana", "luis", "pepe"}`. Esto es muy útil para leer ficheros de datos separados por comas (tema 14).

#### Conversión entre texto y números

Un `String` `"123"` **no es un número**: es texto con tres caracteres. Para operar con él hay que **convertirlo**:

| Conversión | Código | Ejemplo |
|---|---|---|
| Texto → `int` | `Integer.parseInt(texto)` | `Integer.parseInt("100")` → `100` |
| Texto → `double` | `Double.parseDouble(texto)` | `Double.parseDouble("10.5")` → `10.5` |
| Número → texto | `String.valueOf(n)` | `String.valueOf(100)` → `"100"` |
| Número → texto (truco) | `"" + n` | `"" + 100` → `"100"` |

```java
// Conversiones.java
public class Conversiones {

    public static void main(String[] args) {
        String cad1 = "100";
        int n1 = Integer.parseInt(cad1);
        System.out.println(n1 + 1);               // 101  (suma de números)
        System.out.println(cad1 + 1);             // 1001 (concatenación de texto)

        String cad2 = "10.5";
        double n2 = Double.parseDouble(cad2);
        System.out.println(n2 * 2);               // 21.0

        int edad = 40;
        String texto = String.valueOf(edad);
        System.out.println(texto.length());       // 2
    }

}
```

> **⚠️ Ojo:** si el texto no es un número válido, `Integer.parseInt("hola")` rompe el programa con una `NumberFormatException`. En el tema 13 aprenderás a controlarlo con `try/catch`.

Los números de `Double.parseDouble` se escriben **con punto** (`"10.5"`), no con coma.

#### `StringBuilder`: construir texto grande

Como cada concatenación crea un `String` nuevo, **construir un texto largo dentro de un bucle** con `+` es lento. Para esos casos existe `StringBuilder`, un texto **modificable**:

```java
// Constructor.java
public class Constructor {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= 5; i++) {
            sb.append(i);                // añade al final
            sb.append(", ");
        }
        sb.append("fin");

        System.out.println(sb.toString());             // 1, 2, 3, 4, 5, fin

        sb.insert(0, ">> ");                           // inserta al principio
        sb.reverse();                                  // le da la vuelta
        String resultado = sb.toString();              // convertir de nuevo a String
        System.out.println(resultado);
    }

}
```

Otros métodos: `deleteCharAt(i)`, `replace(ini, fin, texto)`, `setCharAt(i, c)`, `length()`.

#### Ejemplos completos

##### ¿Es un palíndromo?

Un **palíndromo** se lee igual al derecho y al revés (`"reconocer"`, `"anilina"`):

```java
// Palindromo.java
public class Palindromo {

    static boolean esPalindromo(String texto) {
        String limpio = texto.toLowerCase().replace(" ", "");
        boolean resultado = true;
        int i = 0;
        int j = limpio.length() - 1;

        while (i < j && resultado) {
            if (limpio.charAt(i) != limpio.charAt(j)) {
                resultado = false;
            }
            i++;
            j--;
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(esPalindromo("Anilina"));                // true
        System.out.println(esPalindromo("Isaac no ronca así"));     // false (por la tilde)
        System.out.println(esPalindromo("hola"));                   // false
    }

}
```

##### Contar palabras y mostrarlas en mayúsculas

```java
// ContarPalabras.java
import java.util.Scanner;

public class ContarPalabras {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Escribe una frase: ");
        String frase = teclado.nextLine().trim();

        if (frase.isEmpty()) {
            System.out.println("No has escrito nada");
        } else {
            String[] palabras = frase.split("\\s+");
            System.out.println("Número de palabras: " + palabras.length);
            for (String palabra : palabras) {
                System.out.println(palabra.toUpperCase() + " (" + palabra.length() + " letras)");
            }
        }
        teclado.close();
    }

}
```

#### Resumen

- `String` es una **clase** de texto **inmutable**: sus métodos devuelven un texto nuevo, hay que **asignarlo**.
- **Compara con `equals`** (o `equalsIgnoreCase`), jamás con `==`. Ordena con `compareTo`.
- Las posiciones empiezan en 0. `indexOf` devuelve `-1` si no encuentra nada. `substring(ini, fin)` **no incluye** `fin`.
- Recorre con `for` y `charAt(i)`; trocea con `split`.
- `Integer.parseInt`, `Double.parseDouble` y `String.valueOf` convierten entre texto y números.
- Para construir textos grandes, `StringBuilder`.

#### Ejercicios

En esta misma carpeta tienes **15 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio15.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** recuerda que los `String` son **inmutables**: los métodos como `toUpperCase()` o `replace()` no cambian el texto original, **devuelven uno nuevo**. Y para comparar textos usa siempre `.equals(...)`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 11: Listas dinámicas (`ArrayList`)

> **🎯 En este tema aprenderás:**
>
> - Por qué los arrays no siempre bastan y qué es un `ArrayList`.
> - A añadir, consultar, modificar y eliminar elementos de una lista.
> - A recorrer una lista y a evitar los errores típicos.
> - Cuándo usar un array y cuándo un `ArrayList`.
> - 🚀 Una primera idea de los diccionarios (`HashMap`).

Un array tiene **tamaño fijo**. Si estás guardando las tareas pendientes de un usuario, no sabes cuántas habrá: puede añadir y borrar cuando quiera. Para eso existe el **`ArrayList`**: una lista que **cambia de tamaño automáticamente** al añadir o eliminar elementos, y a la vez permite acceder a cualquier elemento por su posición, igual que un array.

#### Crear una lista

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

#### Operaciones básicas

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

##### Salirse de los límites

Igual que con los arrays, usar una posición inexistente (`get(10)` en una lista de 3) lanza una **`IndexOutOfBoundsException`**. Las posiciones válidas van de `0` a `size() - 1`.

##### La trampa de `remove` con números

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

#### Recorrer una lista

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

##### Eliminar mientras se recorre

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

#### Utilidades: la clase `Collections`

Con `import java.util.Collections;` tienes métodos que trabajan con listas completas:

```java
Collections.sort(numeros);                  // ordena de menor a mayor
Collections.reverse(numeros);               // da la vuelta
int maximo = Collections.max(numeros);      // el mayor
int minimo = Collections.min(numeros);      // el menor
```

#### Listas como parámetros

Igual que con los arrays, al pasar una lista a un método **se comparte la lista** (se copia la referencia): si el método añade o elimina elementos, **el cambio se ve fuera**.

```java
static void agregarTresNumeros(ArrayList<Integer> lista) {
    lista.add(1);
    lista.add(2);
    lista.add(3);
}
```

#### ¿Array o `ArrayList`?

| | Array | `ArrayList` |
|---|---|---|
| Tamaño | **fijo** | **variable** |
| Tipos primitivos (`int`, `double`) | ✅ directamente | ❌ usa `Integer`, `Double`... |
| Acceso a un elemento | `v[i]` | `l.get(i)` |
| Tamaño | `v.length` | `l.size()` |
| Añadir / quitar | ❌ | ✅ `add`, `remove` |
| Mejor para... | datos de tamaño conocido, matrices | cantidad de datos que cambia |

> **💡 Consejo:** si no sabes cuántos elementos habrá, usa un `ArrayList`. Si el tamaño es fijo y conocido (días de la semana, un tablero 3×3), usa un array.

#### Ejemplo completo: lista de tareas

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

#### 🚀 Ampliación: diccionarios (`HashMap`)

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

#### Resumen

- `ArrayList<Tipo>` es una lista que **crece y decrece sola**; hay que importarla (`java.util.ArrayList`).
- Entre `< >` van **clases** (`Integer`, `Double`, `String`...), no primitivos.
- Métodos clave: `add`, `get`, `set`, `remove`, `size`, `contains`, `indexOf`, `isEmpty`, `clear`.
- En arrays `length` y `[i]`; en listas `size()` y `get(i)`.
- `remove(int)` elimina por **posición**; para eliminar un valor numérico usa `Integer.valueOf(...)`.
- Para eliminar mientras recorres, recorre **de atrás hacia delante**.
- Un `HashMap` guarda pares clave → valor y se busca por la clave.

#### Ejercicios

En esta misma carpeta tienes **15 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio15.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** las pruebas crean las listas por ti. Fíjate en si el enunciado pide **modificar** la lista recibida (`void`) o **devolver una nueva**: es la diferencia más importante de este tema.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 12: Enumerados (`enum`)

> **🎯 En este tema aprenderás:**
>
> - Qué es un enumerado y qué problema resuelve.
> - A declararlo, usarlo en variables y compararlo.
> - A usarlo con `switch` y a recorrer todos sus valores.

A veces una variable solo puede tomar **un conjunto cerrado de valores**: los días de la semana, los palos de una baraja, los estados de un semáforo. Podríamos usar números (`0` = lunes, `1` = martes...) o textos (`"lunes"`), pero ambos son propensos a errores:

```java
int dia = 7;                  // ¿7 es domingo? ¿o es que no existe el día 7?
String estado = "VERDRE";     // una errata que Java no detecta
```

Un **enumerado** (`enum`) define un tipo nuevo con **exactamente los valores permitidos**, cada uno con un nombre. Los valores se llaman **enumeradores** y se escriben en `MAYÚSCULAS`.

#### Declarar y usar un enum

```java
// Semaforo.java
public class Semaforo {

    enum Color {
        ROJO, AMARILLO, VERDE
    }

    public static void main(String[] args) {
        Color actual = Color.ROJO;               // se usa Tipo.VALOR

        if (actual == Color.VERDE) {             // se compara con ==
            System.out.println("Puedes pasar");
        } else {
            System.out.println("Detente");
        }
    }

}
```

- Se declara con `enum NombreDelTipo { VALOR1, VALOR2, ... }`.
- Se usa escribiendo el **nombre del tipo, un punto y el valor**: `Color.ROJO`.
- Con enumerados **sí se puede** usar `==` sin problemas.
- Una variable de tipo `Color` **solo puede valer** `ROJO`, `AMARILLO`, `VERDE` (o `null`): si te equivocas (`Color.VERDRE`), **no compila**.

> **📌 Importante:** a diferencia de lenguajes como C++, **un enum de Java no es un número disfrazado**. No puedes comparar `actual == 0` ni asignar `actual = 2`. El compilador te protege de esos errores.

Se pueden declarar dentro de la clase (como arriba) o en su propio archivo (`Color.java`) cuando los usen varias clases.

#### Enum con `switch`

Los enumerados y el `switch` se llevan muy bien. Dentro de los `case` **se escribe solo el nombre del valor**, sin `Color.`:

```java
// SemaforoSwitch.java
public class SemaforoSwitch {

    enum Color {
        ROJO, AMARILLO, VERDE
    }

    static String accion(Color color) {
        String resultado;
        switch (color) {
            case ROJO:
                resultado = "Detente";
                break;
            case AMARILLO:
                resultado = "Precaución";
                break;
            case VERDE:
                resultado = "Avanza";
                break;
            default:
                resultado = "?";
                break;
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(accion(Color.AMARILLO));     // Precaución
    }

}
```

#### Métodos útiles de un enum

| Método | Qué hace | Ejemplo con `Color.VERDE` |
|---|---|---|
| `values()` | array con **todos** los valores | `Color.values()` → `{ROJO, AMARILLO, VERDE}` |
| `name()` | el nombre como `String` | `"VERDE"` |
| `ordinal()` | la **posición** (empieza en 0) | `2` |
| `valueOf(texto)` | convierte un texto en su valor | `Color.valueOf("VERDE")` |
| `toString()` | igual que `name()` (es lo que muestra `println`) | `"VERDE"` |

```java
// RecorrerEnum.java
public class RecorrerEnum {

    enum Dia {
        LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
    }

    public static void main(String[] args) {
        // Recorrer todos los valores
        for (Dia dia : Dia.values()) {
            System.out.println(dia.ordinal() + ": " + dia);
        }

        // Convertir un texto en enum
        Dia d = Dia.valueOf("SABADO");
        boolean finDeSemana = (d == Dia.SABADO || d == Dia.DOMINGO);
        System.out.println(d + " fin de semana: " + finDeSemana);
    }

}
```

> **⚠️ Ojo:** `Dia.valueOf("Sabado")` (con minúsculas) lanza una `IllegalArgumentException`: el texto tiene que coincidir **exactamente** con el nombre.

Internamente, cada valor tiene un número (su `ordinal()`, la posición en la que lo declaraste), pero **solo para uso interno**: nunca deberías basar tu lógica en él.

#### 🚀 Un adelanto: enumerados con datos

Un `enum` en Java puede además tener atributos y métodos. Lo entenderás completamente en la Parte 2, pero te sirve para ver su potencia:

```java
// Planetas.java
public class Planetas {

    enum Planeta {
        MERCURIO(0.38), TIERRA(1.00), JUPITER(2.53);

        private final double gravedad;

        Planeta(double gravedad) {
            this.gravedad = gravedad;
        }

        double pesoEn(double pesoEnTierra) {
            return pesoEnTierra * gravedad;
        }
    }

    public static void main(String[] args) {
        for (Planeta p : Planeta.values()) {
            System.out.printf("Pesarías %.1f kg en %s%n", p.pesoEn(70), p);
        }
    }

}
```

#### Resumen

- Un **enum** es un tipo con un **conjunto cerrado** de valores: `enum Color { ROJO, VERDE }`.
- Se usa con `Tipo.VALOR`, se compara con `==` y funciona con `switch`.
- Evita los errores de usar números o textos "mágicos": el compilador rechaza valores inexistentes.
- `values()` recorre todos los valores; `valueOf(texto)` convierte un texto en un valor.
- Un enum **no se convierte** a número ni se compara con uno.

#### Ejercicios

En esta misma carpeta tienes **8 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio08.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** en cada archivo, el `enum` ya está declarado **encima de la clase** (en uno de los ejercicios tendrás que escribirlo tú). Las pruebas usan sus valores directamente.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 13: Errores y excepciones

> **🎯 En este tema aprenderás:**
>
> - Qué es una excepción y cómo leer el mensaje que muestra Java.
> - A capturar errores con `try`, `catch` y `finally`.
> - A lanzar tus propias excepciones con `throw`.
> - Cuándo conviene usar excepciones y cuándo un simple `if`.
> - A pedir datos al usuario sin que el programa se rompa.

Hasta ahora, cuando algo salía mal (dividir entre cero, escribir `hola` donde se esperaba un número, salirse de un array), **el programa se rompía**. Java lo hace mostrando una **excepción**. En este tema aprenderás a leerlas y, sobre todo, a **controlarlas** para que tu programa reaccione con elegancia.

#### Qué es una excepción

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

##### Las excepciones más comunes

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

#### `try` / `catch`: capturar una excepción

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

##### Varios `catch`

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

##### `finally`: lo que se hace siempre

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

##### Capturar cualquier error

`Exception` es la excepción "madre" de casi todas: `catch (Exception e)` captura **cualquier** excepción. Es cómodo, pero **es mejor capturar el tipo concreto** que esperas, para no esconder errores que no esperabas.

#### Ejemplo: pedir un número sin que el programa se rompa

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

#### Lanzar excepciones: `throw`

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

##### ¿Por qué lanzar una excepción en vez de mostrar un mensaje?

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

##### ¿Excepción o `if`?

| Usa un `if` si... | Usa una excepción si... |
|---|---|
| quien detecta el problema **sabe resolverlo** (por ejemplo, pedir de nuevo un dato) | quien detecta el problema **no sabe qué hacer** y debe avisar a quien le llamó |
| el caso es **normal y esperable** | el caso es **excepcional**: "esto no debería pasar así" |

#### Excepciones comprobadas: `throws`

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

#### Resumen

- Una **excepción** es un error en tiempo de ejecución; si no se controla, el programa termina.
- Para leerla: mira el **tipo y el mensaje** (primera línea) y **la primera línea con tu archivo**.
- `try { ... } catch (Tipo e) { ... }` captura la excepción; `finally` se ejecuta siempre.
- Captura el **tipo concreto** que esperas, no `Exception` a ciegas.
- `throw new IllegalArgumentException("...")` lanza una excepción cuando detectas un dato inválido.
- Patrón recurrente: **leer con `nextLine()`, convertir con `parseInt` dentro de un `try`, y repetir en un bucle** hasta que sea válido.

#### Ejercicios

En esta misma carpeta tienes **10 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio10.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** unos ejercicios te piden **capturar** una excepción (`try`/`catch`) y otros **lanzarla** (`throw`). Las pruebas comprueban que se lanza exactamente el tipo de excepción que se pide.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 14: Ficheros de texto

> **🎯 En este tema aprenderás:**
>
> - Por qué hacen falta los ficheros y qué es el acceso secuencial.
> - A leer un fichero de texto línea a línea y palabra a palabra.
> - A escribir en un fichero, sobrescribiéndolo o añadiendo al final.
> - A gestionar los errores típicos (fichero inexistente) y a cerrar los ficheros con `try-with-resources`.

#### Por qué necesitamos ficheros

Todos los datos con los que hemos trabajado hasta ahora viven en la **memoria RAM**. Es muy rápida, pero **volátil**: cuando el programa termina, los datos desaparecen. Si queremos que la lista de tareas, las notas de los alumnos o la partida guardada **sobrevivan**, hay que guardarlas en el **disco**, dentro de **ficheros**.

Un fichero de texto guarda la información como **secuencias de caracteres**, tal como se verían en pantalla (el número `19` se guarda como los caracteres `'1'` y `'9'`). Son ficheros de texto: el código fuente `.java` que escribes, una página web `.html`, un fichero de configuración o un `.csv`. Se pueden abrir con cualquier editor de texto.

El modo de acceso más habitual es el **acceso secuencial**: se lee o se escribe **en orden**, empezando por el principio y uno detrás de otro.

> **💡 Consejo:** hay otros ficheros, llamados *binarios* (imágenes, música, programas), que no son legibles como texto. No los veremos en esta masterclass.

#### Dónde está mi fichero: las rutas

Cuando escribes `"datos.txt"`, Java lo busca en la **carpeta desde donde ejecutas el programa** (la carpeta de trabajo de tu terminal). Esa es una **ruta relativa**. También hay **rutas absolutas** (`/home/ana/datos.txt` o `C:\Users\ana\datos.txt`), pero hacen que tu programa solo funcione en tu ordenador: **prefiere rutas relativas**.

Para el resto del tema crea, junto a tu programa, un archivo llamado `datos.txt` con este contenido:

```text
hola 123 1024
mundo 43 23
```

#### Leer un fichero

Hay que importar `java.io.File` y `java.io.FileNotFoundException`, además de `java.util.Scanner`. La idea es la misma que leer del teclado, pero conectando el `Scanner` a un `File` en lugar de a `System.in`:

```java
// LeerLineas.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeerLineas {

    public static void main(String[] args) {
        try (Scanner lector = new Scanner(new File("datos.txt"))) {

            while (lector.hasNextLine()) {              // ¿queda alguna línea?
                String linea = lector.nextLine();
                System.out.println("Leída: " + linea);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: no se puede abrir datos.txt");
        }
    }

}
```

Para un `datos.txt` con el contenido anterior, muestra:

```text
Leída: hola 123 1024
Leída: mundo 43 23
```

Veamos las novedades:

- **`new File("datos.txt")`** representa el fichero real en el disco.
- **`FileNotFoundException`** es una **excepción comprobada** (tema 13): Java te **obliga** a tratar el caso de que el fichero no exista, con `try/catch`. Es el equivalente a "comprobar que se ha abierto bien".
- **`while (lector.hasNextLine())`** repite mientras **quede** otra línea por leer. Así nunca nos pasamos del final del fichero.

##### `try-with-resources`: cerrar el fichero solo

Un fichero abierto es un **recurso** que hay que **cerrar** al terminar (si no, puede quedar bloqueado o perderse datos). Los paréntesis detrás del `try` (**`try (Scanner lector = ...)`**) hacen que Java **lo cierre automáticamente** al acabar el bloque, ocurra lo que ocurra. Úsalo siempre que abras un fichero.

##### Los métodos de lectura

`Scanner` lee de un fichero **igual que del teclado** (tema 5), y los métodos `hasNext...()` indican si queda algo del tipo correspondiente:

| Pregunta | Lectura |
|---|---|
| `hasNextLine()` | `nextLine()`: una **línea** completa |
| `hasNext()` | `next()`: una **palabra** (se saltan espacios y saltos de línea) |
| `hasNextInt()` | `nextInt()`: un **entero** |
| `hasNextDouble()` | `nextDouble()`: un **real** |

Leer **palabra a palabra con tipos**, para un fichero que tiene en cada línea un texto y dos enteros (`hola 123 1024`):

```java
// LeerTipos.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeerTipos {

    public static void main(String[] args) {
        try (Scanner lector = new Scanner(new File("datos.txt"))) {

            while (lector.hasNext()) {
                String s = lector.next();
                int i = lector.nextInt();
                int j = lector.nextInt();
                System.out.println("Leído: " + s + ", " + i + ", " + j);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: no se puede abrir el fichero");
        }
    }

}
```

Otro formato frecuente: primero un número que indica **cuántos datos vienen detrás**, y luego los datos. Por ejemplo, un fichero `nombres.txt` con `3 pedro antonio jordi`:

```java
// LeerNombres.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeerNombres {

    public static void main(String[] args) {
        try (Scanner lector = new Scanner(new File("nombres.txt"))) {

            int cuantos = lector.nextInt();
            for (int i = 0; i < cuantos; i++) {
                String nombre = lector.next();
                System.out.println("Nombre(" + (i + 1) + ") = " + nombre);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: no se puede abrir nombres.txt");
        }
    }

}
```

Lo primero es leer el número para saber **cuántas veces** repetir el bucle.

> **⚠️ Ojo:** si mezclas `nextInt()` o `next()` con `nextLine()` en el fichero, te encontrarás con el mismo problema del tema 5. Elige un estilo: o palabra a palabra, o línea a línea.

##### Fichero de datos separados por comas (CSV)

Lo más práctico suele ser **leer línea a línea** y trocear cada línea con `split` (tema 10). Un fichero `alumnos.csv` así:

```text
Ana,8.5,2
Luis,6.0,1
Marta,9.25,3
```

```java
// LeerCSV.java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LeerCSV {

    public static void main(String[] args) {
        ArrayList<String> nombres = new ArrayList<String>();
        ArrayList<Double> notas = new ArrayList<Double>();

        try (Scanner lector = new Scanner(new File("alumnos.csv"))) {

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                if (!linea.isBlank()) {                        // ignora líneas vacías
                    String[] campos = linea.split(",");
                    nombres.add(campos[0]);
                    notas.add(Double.parseDouble(campos[1]));
                }
            }

        } catch (FileNotFoundException e) {
            System.err.println("Error: no se puede abrir alumnos.csv");
        }

        for (int i = 0; i < nombres.size(); i++) {
            System.out.println(nombres.get(i) + " → " + notas.get(i));
        }
    }

}
```

##### 🚀 Leer todo de golpe

Para ficheros pequeños, hay una forma aún más corta, con la clase `Files`:

```java
// LeerTodo.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LeerTodo {

    public static void main(String[] args) {
        try {
            List<String> lineas = Files.readAllLines(Path.of("datos.txt"));
            for (String linea : lineas) {
                System.out.println(linea);
            }
            String contenido = Files.readString(Path.of("datos.txt"));   // todo en un único String
            System.out.println(contenido.length() + " caracteres");
        } catch (IOException e) {
            System.err.println("Error al leer el fichero: " + e.getMessage());
        }
    }

}
```

#### Escribir en un fichero

Para escribir se usa **`PrintWriter`**, que funciona **exactamente igual que `System.out`**: tiene `println`, `print` y `printf`. Se conecta a un fichero con un `FileWriter`:

```java
// Escribir.java
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Escribir {

    public static void main(String[] args) {
        try (PrintWriter escritor = new PrintWriter(new FileWriter("salida.txt"))) {

            escritor.println("Primera línea");
            escritor.println("Segunda línea");
            escritor.printf("El número es %d y el real %.2f%n", 42, 3.14159);

        } catch (IOException e) {
            System.err.println("Error al escribir: " + e.getMessage());
        }
    }

}
```

Si `salida.txt` no existe, **se crea**.

> **⚠️ Ojo:** al abrir un fichero que **ya existe** para escribir, **se borra todo su contenido anterior**. Es el fallo más doloroso con ficheros: asegúrate de no sobrescribir lo que querías conservar.

##### Modos de apertura

| Quiero... | Cómo se abre | Qué pasa si ya existe |
|---|---|---|
| **Leer** | `new Scanner(new File("x.txt"))` | Se lee desde el principio; si no existe, `FileNotFoundException` |
| **Escribir desde cero** | `new FileWriter("x.txt")` | Se **borra** el contenido y se escribe de nuevo |
| **Añadir al final** | `new FileWriter("x.txt", true)` | Se **conserva** el contenido y se escribe a continuación |

```java
// Anadir.java
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Anadir {

    public static void main(String[] args) {
        // El segundo parámetro true = modo "append" (añadir)
        try (PrintWriter escritor = new PrintWriter(new FileWriter("registro.txt", true))) {
            escritor.println("Nueva entrada del registro");
        } catch (IOException e) {
            System.err.println("Error al escribir: " + e.getMessage());
        }
    }

}
```

Cada vez que ejecutes este programa, `registro.txt` **crecerá** en una línea.

#### Ejemplo completo: guardar y cargar una lista

Combinando listas (tema 11) y ficheros: un programa que **guarda** su lista de nombres al salir y la **recupera** al arrancar.

```java
// Agenda.java
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Agenda {

    static final String FICHERO = "agenda.txt";

    static ArrayList<String> cargar() {
        ArrayList<String> contactos = new ArrayList<String>();
        File fichero = new File(FICHERO);

        if (fichero.exists()) {                                 // la primera vez no existirá
            try (Scanner lector = new Scanner(fichero)) {
                while (lector.hasNextLine()) {
                    contactos.add(lector.nextLine());
                }
            } catch (FileNotFoundException e) {
                System.err.println("No se pudo leer " + FICHERO);
            }
        }
        return contactos;
    }

    static void guardar(ArrayList<String> contactos) {
        try (PrintWriter escritor = new PrintWriter(new FileWriter(FICHERO))) {
            for (String contacto : contactos) {
                escritor.println(contacto);
            }
        } catch (IOException e) {
            System.err.println("No se pudo guardar: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> contactos = cargar();
        System.out.println("Contactos guardados: " + contactos.size());

        System.out.print("Nuevo contacto (vacío para no añadir): ");
        String nuevo = teclado.nextLine().trim();
        if (!nuevo.isEmpty()) {
            contactos.add(nuevo);
        }

        guardar(contactos);
        System.out.println(contactos);
        teclado.close();
    }

}
```

Ejecútalo varias veces: los contactos **se conservan entre ejecuciones**.

#### Errores típicos

> **⚠️ Ojo:**
>
> - **`FileNotFoundException`:** el nombre está mal escrito, o ejecutas el programa desde otra carpeta. Muestra `new File("datos.txt").getAbsolutePath()` para ver dónde lo busca realmente.
> - **Sobrescribir sin querer:** usar `new FileWriter("x.txt")` en vez de `new FileWriter("x.txt", true)`.
> - **Leer con `nextInt()` un campo que no es un número:** `InputMismatchException`. Si el fichero no es fiable, lee líneas y convierte dentro de un `try/catch`.
> - **No cerrar el fichero:** con `try-with-resources` ya no ocurre.
> - **Tildes y `ñ` rotas:** guarda y lee siempre en **UTF-8**, la codificación estándar de los ficheros de texto. Las versiones modernas de Java ya la usan por defecto.

#### Resumen

- Los ficheros permiten que los datos **sobrevivan** al programa. Se accede de forma **secuencial**.
- Lectura: `Scanner` + `File`, con `hasNextLine()`/`nextLine()` o `hasNext()`/`next()`; escritura: `PrintWriter` + `FileWriter`.
- Abrir un fichero puede fallar: hay que tratar `FileNotFoundException` / `IOException` con `try/catch`.
- **`try (recurso) { ... }`** (`try-with-resources`) cierra el fichero automáticamente.
- Escribir "desde cero" **borra** lo que hubiera; para **añadir**, `new FileWriter(nombre, true)`.
- Para formatos con separadores (CSV): lee la línea y trocéala con `split`.

#### Ejercicios

En esta misma carpeta tienes **11 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio11.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** los métodos reciben la **ruta** del fichero como parámetro. Las pruebas crean ficheros temporales con el contenido que necesitan y después leen lo que ha escrito tu método, así que **no tienes que crear ningún fichero a mano** (puedes hacerlo para probar en la «zona libre»).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 15: Depurar, probar y resolver problemas

> **🎯 En este tema aprenderás:**
>
> - A encontrar un error con una estrategia, en vez de a ciegas.
> - A depurar con `println` y con el depurador del editor.
> - A probar tus métodos con casos de prueba automáticos sencillos.
> - A resolver un problema completo siguiendo todo el proceso, de los requerimientos a las pruebas.
> - Un resumen de las buenas prácticas de la Parte 1.

Este tema cierra la primera parte. Reúne todo lo anterior en una forma de trabajar: **cómo enfrentarte a un problema, cómo comprobar que tu solución funciona y qué hacer cuando no funciona**.

#### Depurar: encontrar un bug

Al error de un programa se le llama **bug** ("bicho", "insecto"). El término viene de 1947: una polilla se coló en un circuito de uno de los primeros ordenadores y provocó fallos; cuando la encontraron, la pegaron con cinta en el cuaderno de incidencias y anotaron: *"First actual case of bug being found"* (primer caso real de un bicho encontrado). **Depurar** (*debugging*) es el proceso de encontrar y eliminar esos bichos.

##### Estrategia general

Cuando algo no funciona, **no cambies cosas al azar**. Sigue este orden:

1. **Reproduce el error** de forma fiable: ¿con qué datos ocurre? ¿Siempre?
2. **Lee el mensaje** si hay excepción (tema 13): tipo, motivo y línea.
3. **Acota dónde está el problema**: ¿antes de qué línea todo va bien?
4. **Formula una hipótesis** ("creo que `i` vale 5 cuando debería valer 4") y **compruébala**.
5. **Corrige una cosa cada vez** y vuelve a probar.

> **💡 Consejo:** explica el problema, en voz alta, a un compañero (o a un patito de goma). Muchas veces, al contarlo, **encuentras el error tú solo**. Es un método de depuración con nombre propio: *rubber duck debugging*.

##### Técnica 1: mostrar valores con `println`

La forma más sencilla: imprimir el valor de las variables en puntos clave para **ver qué está pasando de verdad**.

```java
// DepurarPrint.java
public class DepurarPrint {

    static int sumaHasta(int n) {
        int suma = 0;
        for (int i = 1; i < n; i++) {                      // ¿hay un error aquí?
            suma += i;
            System.err.println("DEBUG i=" + i + " suma=" + suma);
        }
        return suma;
    }

    public static void main(String[] args) {
        System.out.println(sumaHasta(4));     // esperábamos 10, sale 6
    }

}
```

```text
DEBUG i=1 suma=1
DEBUG i=2 suma=3
DEBUG i=3 suma=6
6
```

Al ver que `i` nunca llega a 4, descubres el error: la condición debía ser `i <= n`. Usa `System.err` para los mensajes de depuración, así los distingues de la salida real, y **bórralos cuando termines**.

##### Técnica 2: el depurador del editor

Los editores (VS Code, IntelliJ...) incluyen un **depurador** que permite **detener el programa en una línea y examinarlo** sin modificar el código. Las ideas básicas:

| Concepto | Qué hace |
|---|---|
| **Punto de interrupción** (*breakpoint*) | Marca una línea (haciendo clic junto al número de línea) donde el programa **se detendrá** |
| **Ver variables** | Mientras está detenido, ves el valor actual de cada variable |
| **Paso a paso** (*step over*) | Ejecuta **la siguiente línea** y se vuelve a detener |
| **Entrar** (*step into*) | Si la línea llama a un método, **entra** dentro de él |
| **Salir** (*step out*) | Ejecuta hasta terminar el método actual |
| **Continuar** | Sigue la ejecución hasta el siguiente punto de interrupción |

Es como hacer la **tabla de traza** del tema 1, pero automáticamente y con tus datos reales. Merece la pena dedicar una hora a aprender a usarlo en tu editor: te ahorrará cientos.

#### Probar: ¿funciona en todos los casos?

Como vimos en el tema 1, que el programa funcione con **un ejemplo** no significa que sea correcto. Hay que pensar en **todos los casos**: normales, límite, extremos e inválidos.

##### Pruebas automáticas muy sencillas

En lugar de ejecutar a mano y mirar la pantalla cada vez que cambias algo, escribe un pequeño programa que **compruebe las respuestas por ti**. Basta un método que compare lo **esperado** con lo **obtenido**:

```java
// ProbarMetodos.java
public class ProbarMetodos {

    // El método que queremos probar
    static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
    }

    // Método de ayuda: compara y avisa
    static void comprobar(String nombre, boolean esperado, boolean obtenido) {
        if (esperado == obtenido) {
            System.out.println("✔ " + nombre);
        } else {
            System.out.println("✘ " + nombre + ": esperado " + esperado + " pero salió " + obtenido);
        }
    }

    public static void main(String[] args) {
        comprobar("2024 es bisiesto", true, esBisiesto(2024));
        comprobar("2023 no lo es", false, esBisiesto(2023));
        comprobar("1900 no lo es (múltiplo de 100)", false, esBisiesto(1900));
        comprobar("2000 sí lo es (múltiplo de 400)", true, esBisiesto(2000));
        comprobar("4 sí lo es (caso límite)", true, esBisiesto(4));
    }

}
```

```text
✔ 2024 es bisiesto
✔ 2023 no lo es
✔ 1900 no lo es (múltiplo de 100)
✔ 2000 sí lo es (múltiplo de 400)
✔ 4 sí lo es (caso límite)
```

Cada vez que **arregles o cambies** algo, ejecutas las pruebas: si todo sigue en verde, no has roto nada. (Más adelante conocerás herramientas profesionales como JUnit que hacen esto mismo, pero la idea es idéntica.)

##### Probar con entrada desde fichero

Para programas que leen del teclado, no tienes por qué escribir los datos cada vez. Guárdalos en un fichero y redirige la entrada (tema 5):

```bash
java Programa.java < prueba1.txt
java Programa.java < prueba2.txt > resultado2.txt
```

#### Caso práctico completo: adivina el número

Vamos a resolver un problema **de principio a fin**, aplicando todo el método.

##### 1. Requerimientos

*"El ordenador piensa un número secreto entre 1 y 100. El usuario intenta adivinarlo. Tras cada intento, el programa dice si el número secreto es **mayor** o **menor**. Al acertar, se muestra el número de intentos."*

Preguntas a decidir: ¿qué pasa si el usuario escribe un texto o un número fuera de rango? → Mostraremos un error y **no contará como intento**.

##### 2. Diseño

Datos: `secreto` (entero), `intentos` (contador), `intento` (lo que escribe el usuario).

```text
secreto ← número aleatorio entre 1 y 100
intentos ← 0
REPETIR
    intento ← PEDIR número entre 1 y 100 (validado)
    intentos ← intentos + 1
    SI intento < secreto  → "El número es mayor"
    SI intento > secreto  → "El número es menor"
HASTA QUE intento = secreto
ESCRIBIR "¡Acertaste en " intentos " intentos!"
```

División en métodos: `pedirNumero` (lee y valida; reutiliza la idea del tema 13) y `main` (la lógica del juego).

##### 3. Código

```java
// Adivina.java
import java.util.Random;
import java.util.Scanner;

public class Adivina {

    static final int MINIMO = 1;
    static final int MAXIMO = 100;

    // Pide un número hasta que sea válido y esté en rango
    static int pedirNumero(Scanner teclado) {
        int numero = 0;
        boolean valido = false;

        while (!valido) {
            System.out.print("Tu número (" + MINIMO + "-" + MAXIMO + "): ");
            try {
                numero = Integer.parseInt(teclado.nextLine().trim());
                if (numero >= MINIMO && numero <= MAXIMO) {
                    valido = true;
                } else {
                    System.err.println("Debe estar entre " + MINIMO + " y " + MAXIMO);
                }
            } catch (NumberFormatException e) {
                System.err.println("Eso no es un número entero");
            }
        }
        return numero;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        int secreto = aleatorio.nextInt(MAXIMO - MINIMO + 1) + MINIMO;   // de 1 a 100
        int intentos = 0;
        int intento;

        System.out.println("He pensado un número. ¡Adivínalo!");
        do {
            intento = pedirNumero(teclado);
            intentos++;

            if (intento < secreto) {
                System.out.println("El número secreto es MAYOR");
            } else if (intento > secreto) {
                System.out.println("El número secreto es MENOR");
            }
        } while (intento != secreto);

        System.out.println("¡Acertaste en " + intentos + " intentos!");
        teclado.close();
    }

}
```

`new Random()` crea un generador de números aleatorios; `nextInt(n)` devuelve un entero entre `0` y `n - 1`, así que `nextInt(100) + 1` da de 1 a 100.

##### 4. Pruebas

| Caso | Entrada | Esperado |
|---|---|---|
| Normal | un número menor/mayor que el secreto | indica "MAYOR"/"MENOR" |
| Límite | `1` y `100` | los acepta |
| Fuera de rango | `0`, `101`, `-5` | error, no cuenta intento |
| Texto | `hola`, `3.5`, (vacío) | error, no se rompe |
| Acierto a la primera | el número secreto | "¡Acertaste en 1 intentos!" |

> **🧠 Piensa:** el programa dice "1 intentos". ¿Cómo lo mejorarías? ¿Y cómo harías que el usuario tenga un **máximo de 7 intentos**? Pista: cambia la condición del `do-while`. Modifica el programa y pruébalo.

#### Checklist de buenas prácticas (Parte 1)

- Estudia el problema y **diseña en papel** antes de programar.
- **Divide** en métodos pequeños (≈ 30 líneas, una tarea cada uno) y evita código repetido.
- El `main` debe leerse como el **índice** del programa.
- Usa **nombres significativos** y constantes en lugar de "números mágicos".
- **Inicializa** las variables y declara cada una con el **ámbito más pequeño** posible.
- Usa `equals` para los textos y `.length`/`.size()` para recorrer, **nunca** `==` ni números fijos.
- **Valida** las entradas del usuario y captura las excepciones esperadas.
- **Cierra** los ficheros (`try-with-resources`).
- **Escribe y prueba por partes**; no esperes a tener todo el programa.
- Cuando algo falle: reproduce, acota, formula una hipótesis, y arregla **una cosa cada vez**.

#### Resumen

- **Depurar** es encontrar la causa de un error con método: reproducir, acotar, hipótesis, corregir.
- Dos herramientas: **`println` temporales** y el **depurador** del editor (puntos de interrupción, paso a paso).
- **Probar** es pensar en casos normales, límite, extremos e inválidos; un método `comprobar` sirve para automatizarlo.
- Un problema se resuelve siguiendo siempre **requerimientos → diseño → código → pruebas**.

¡Enhorabuena! Ya sabes **programar**. En la Parte 2 aprenderás a organizar programas grandes mediante clases y objetos.

#### Ejercicios

En esta misma carpeta tienes **13 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio13.java`) para practicar la depuración: cada archivo explica **qué debería hacer** el método y trae una versión **con un error** que tienes que encontrar y corregir.

> **💡 Consejo:** en este tema **el código ya está escrito, pero tiene un error**. Tu trabajo es el de un detective: ejecuta las pruebas, mira **qué valores fallan**, deduce dónde está el fallo y arréglalo. Los símbolos `✘`, `!` y `∞` te dan pistas: respuesta equivocada, excepción y bucle infinito.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.


---

## Parte 2 · Programación orientada a objetos


### Tema 16: Clases y objetos

> **🎯 En este tema aprenderás:**
>
> - Qué es el paradigma orientado a objetos y por qué se usa.
> - La diferencia entre **clase** y **objeto**.
> - A crear tus propias clases con **atributos** y **métodos**.
> - A crear objetos con `new` y a entender las **referencias** y `null`.
> - A representar una clase con un diagrama UML.

¡Empieza la Parte 2! Ya sabes programar con variables, condicionales, bucles, métodos, arrays y ficheros. Ahora vamos a organizar el código de una forma que permite crear programas grandes sin perderse: la **programación orientada a objetos** (POO).

#### Dos formas de organizar un programa

**Paradigma procedimental** (el que has usado hasta ahora): un programa es una **colección de métodos** que se llaman unos a otros. Los datos y los métodos que los manipulan están **separados**.

```java
// El dato (un array) y los métodos (ordenar, sumar...) van por separado
int[] notas = {7, 5, 9};
int total = sumar(notas);
```

**Paradigma orientado a objetos:** un programa es una **colección de objetos** que se comunican entre sí. Cada objeto **junta en una misma pieza sus datos y los métodos que los manejan**.

```java
// El objeto lleva sus datos y sabe hacer cosas con ellos
ArrayList<Integer> notas = new ArrayList<Integer>();
notas.add(7);
int cuantas = notas.size();
```

De hecho, **ya has estado usando objetos** sin llamarles así: `String`, `Scanner`, `ArrayList`, `File`... Todos son **clases**, y las variables que creaste con ellas son **objetos**. Ahora aprenderás a crear los tuyos.

#### Clase y objeto

Una **clase** es **el molde** (o plano): define **qué características** (datos) y **qué comportamientos** (métodos) tendrán todos los objetos de ese tipo. Un **objeto** (o **instancia**) es **una pieza concreta fabricada con ese molde**.

| Clase (el molde) | Objetos (las piezas) |
|---|---|
| `Coche` | mi coche rojo, el coche azul de mi vecino |
| `Alumno` | Ana (dni 123, nota 8,5), Luis (dni 456, nota 6) |
| `String` | `"hola"`, `"adiós"` |

Todos los objetos de una clase tienen **los mismos atributos y métodos**, pero **valores distintos** en sus atributos.

- **Atributos** (o *campos*): las **variables** que guarda cada objeto. Son sus datos y definen su **estado**.
- **Métodos**: las **acciones** que sabe hacer. Son su **comportamiento**.

##### Abstracción: decidir qué importa

Al diseñar una clase hay que decidir **qué datos y comportamientos son relevantes** para tu programa y **descartar el resto**. Esto se llama **abstracción**. La altura de un contribuyente no es importante para una aplicación de gestión de impuestos, pero sí puede serlo en una aplicación de dietética. No se modela "la realidad", sino **lo que necesita tu programa**.

#### Del registro a la clase

Un **registro** (en otros lenguajes, `struct`) agrupa datos de distintos tipos. En Java, la forma más sencilla de lograrlo es una clase con solo atributos:

```java
// Registro.java
public class Registro {

    public static void main(String[] args) {
        Alumno a = new Alumno();       // crea un objeto Alumno

        a.dni = 123133;                // accedemos a los atributos con el punto
        a.nota = 7.5;
        a.nombre = "Ana";
        a.turno = 1;

        System.out.println(a.nombre + " tiene un " + a.nota);
    }

}

class Alumno {          // la clase: el molde
    int dni;
    double nota;
    String nombre;
    int turno;
}
```

Puntos clave:

- **`class Alumno { ... }`** define la clase. Su nombre va en `UpperCamelCase` (mayúscula inicial).
- Dentro, los **atributos** se declaran como variables normales.
- **`new Alumno()`** crea un objeto nuevo a partir del molde. Cada `new` fabrica un objeto distinto.
- Se accede a los atributos con **`objeto.atributo`**.

> **💡 Consejo:** por ahora ponemos varias clases en el mismo archivo para simplificar. En proyectos reales (tema 22), **cada clase va en su propio archivo** con su mismo nombre (`Alumno.java`).

Una de las ventajas de agrupar datos: en lugar de pasar a un método cuatro parámetros sueltos (`int dni, double nota, String nombre, int turno`), pasas **un solo objeto** `Alumno`.

#### Objetos con comportamiento: métodos de instancia

Una clase **también contiene métodos**. Un método dentro de una clase puede usar **directamente los atributos del objeto** sobre el que se llama, sin pasárselos como parámetros. Fíjate en que **no llevan `static`**:

```java
// Rectangulos.java
public class Rectangulos {

    public static void main(String[] args) {
        Rect r1 = new Rect();
        r1.x1 = 10;
        r1.y1 = 20;
        r1.x2 = 40;
        r1.y2 = 50;

        Rect r2 = new Rect();
        r2.x1 = 0;
        r2.y1 = 0;
        r2.x2 = 5;
        r2.y2 = 4;

        System.out.println("Área de r1: " + r1.area());     // 900
        System.out.println("Área de r2: " + r2.area());     // 20
    }

}

class Rect {
    int x1, y1, x2, y2;           // esquina superior izquierda e inferior derecha

    int base() {
        return x2 - x1;
    }

    int altura() {
        return y2 - y1;
    }

    int area() {
        return base() * altura();       // un método puede llamar a otros de su clase
    }
}
```

Cada objeto **usa sus propios datos**: `r1.area()` calcula con los atributos de `r1`; `r2.area()`, con los de `r2`.

> **📌 Importante:** `static` significa "pertenece a la clase" y no se necesita ningún objeto. Sin `static`, el método **pertenece a cada objeto** y solo se puede llamar a través de uno (`r1.area()`). Verás la diferencia a fondo en el tema 18.

#### Referencias: qué hay realmente en la variable

Aquí hay una idea fundamental. Una variable de tipo **primitivo** (`int`, `double`...) **contiene el valor**. Una variable de tipo **clase** (`Alumno`, `String`, `int[]`...) **no contiene el objeto: contiene una *referencia* hacia él** (algo parecido a una dirección, o al mando a distancia de una tele).

```text
 int x = 5;                      Alumno a = new Alumno();

 x ┌───┐                         a ┌───────┐        ┌──────────────┐
   │ 5 │                           │  ●────┼──────▶ │ nombre: "Ana"│
   └───┘                           └───────┘        │ nota:   7.5  │
 (el valor)                      (la referencia)    └──────────────┘
                                                     (el objeto, en otro lugar)
```

Consecuencia directa: **asignar una variable-objeto a otra copia la referencia, no el objeto**. Los dos nombres apuntan al **mismo** objeto:

```java
// Referencias.java
public class Referencias {

    public static void main(String[] args) {
        Alumno a = new Alumno();
        a.nombre = "Ana";

        Alumno b = a;                  // NO crea otro alumno: b apunta al mismo objeto
        b.nombre = "Beatriz";

        System.out.println(a.nombre);  // Beatriz  ← ¡a también cambió!

        Alumno c = new Alumno();       // este SÍ es un objeto distinto
        c.nombre = "Carlos";
        System.out.println(a.nombre);  // Beatriz
    }

}

class Alumno {
    String nombre;
}
```

```text
 a ──┐
     ├──▶ [ nombre: "Beatriz" ]       c ───▶ [ nombre: "Carlos" ]
 b ──┘
```

Es lo mismo que ya viste con los arrays en el tema 9. Y también explica por qué **`==` compara referencias** (¿son *el mismo* objeto?) y no el contenido, tal como te pasaba con los `String`.

##### `null`: ninguna referencia

Una variable de tipo clase puede **no apuntar a ningún objeto**; entonces vale `null`. Si intentas usar algo de un objeto `null`, el programa se rompe con la famosa **`NullPointerException`**:

```java
Alumno a = null;                  // no apunta a nada
System.out.println(a.nombre);     // NullPointerException: no hay objeto del que leer "nombre"

if (a != null) {                  // la comprobación habitual
    System.out.println(a.nombre);
}
```

Los atributos de un objeto recién creado **no contienen basura**: Java los inicializa solos con `0`, `0.0`, `false` o `null` según su tipo. Por eso, en un `Alumno` recién creado, `nombre` vale `null` hasta que se le asigne algo.

> **⚠️ Ojo:** `NullPointerException` es el error número uno en Java. Casi siempre significa "esta variable no apunta a ningún objeto: olvidé el `new`, o algo devolvió `null`".

#### Colecciones de objetos

Al agrupar datos en objetos, las colecciones del tema 9 y 11 se vuelven mucho más potentes:

```java
// ListaAlumnos.java
import java.util.ArrayList;

public class ListaAlumnos {

    public static void main(String[] args) {
        ArrayList<Alumno> clase = new ArrayList<Alumno>();

        Alumno a1 = new Alumno();
        a1.nombre = "Ana";
        a1.nota = 8.5;
        clase.add(a1);

        Alumno a2 = new Alumno();
        a2.nombre = "Luis";
        a2.nota = 4.0;
        clase.add(a2);

        double suma = 0;
        for (Alumno alumno : clase) {
            suma += alumno.nota;
        }
        System.out.println("Media de la clase: " + suma / clase.size());   // 6.25
    }

}

class Alumno {
    String nombre;
    double nota;
}
```

> **⚠️ Ojo con los arrays de objetos:** `Alumno[] clase = new Alumno[30];` crea 30 **huecos vacíos** (todos `null`), **no** 30 alumnos. Hay que crear cada objeto con `new` antes de usarlo, o te encuentras un `NullPointerException`.

#### Representar una clase: UML

**UML** es un lenguaje gráfico para dibujar el diseño de un programa antes de escribirlo. Una clase se dibuja como una caja de tres partes: **nombre**, **atributos** y **métodos**.

```text
┌─────────────────────┐
│         Rect        │   ← nombre de la clase
├─────────────────────┤
│ x1: int             │   ← atributos (nombre: tipo)
│ y1: int             │
│ x2: int             │
│ y2: int             │
├─────────────────────┤
│ base(): int         │   ← métodos (nombre(parámetros): retorno)
│ altura(): int       │
│ area(): int         │
└─────────────────────┘
```

Pensar y dibujar las clases **antes** de programar es la fase de **diseño** del tema 1 aplicada a la POO. Una técnica sencilla para empezar: los **sustantivos** del enunciado suelen ser clases o atributos, y los **verbos**, métodos.

#### Resumen

- La POO organiza el programa en **objetos** que juntan **datos (atributos)** y **comportamiento (métodos)**.
- Una **clase** es el molde; un **objeto** (instancia) es una pieza creada con `new`.
- Se accede a atributos y métodos con **`objeto.nombre`**.
- Las variables de tipo clase guardan **referencias**: `b = a` hace que ambas apunten al **mismo** objeto.
- `null` significa "sin objeto"; usarlo provoca `NullPointerException`.
- La **abstracción** consiste en modelar solo lo relevante para tu programa.
- **UML** dibuja las clases como cajas de nombre, atributos y métodos.

#### Ejercicios

En esta misma carpeta tienes **11 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio11.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** a partir de este tema **escribes clases enteras**. En cada archivo encontrarás un hueco marcado con `TODO` (a veces con alguna clase ya escrita para que la uses). Las pruebas buscan tus clases, atributos y métodos **por su nombre exacto**: respeta mayúsculas y minúsculas tal y como pide el enunciado.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 17: Encapsulación y constructores

> **🎯 En este tema aprenderás:**
>
> - Qué es la encapsulación y por qué los atributos deben ser `private`.
> - A usar `getters` y `setters` que validen los datos.
> - A crear objetos con **constructores** y a sobrecargarlos.
> - Para qué sirve `this`.
> - A hacer que un constructor rechace datos inválidos con excepciones.
> - Cómo copiar objetos con un constructor de copia.

#### El problema de los atributos abiertos

En el tema 16 accedíamos a los atributos directamente (`a.nota = 7.5`). Es cómodo, pero **peligroso**: cualquiera puede dejar al objeto en un estado imposible.

```java
Alumno a = new Alumno();
a.nota = -300;           // ¿una nota de -300? Java no se queja
a.nombre = null;         // ¿un alumno sin nombre?
```

Además, si algún día cambias cómo guardas un dato (por ejemplo, la edad como `int` o como fecha de nacimiento), tendrías que **modificar todo el código** que lo usa.

#### Encapsulación

La **encapsulación** consiste en **ocultar los datos de un objeto** y obligar a que se acceda a ellos **solo a través de sus métodos**. La clase se divide en dos partes:

- **Parte pública (la interfaz):** lo que el resto del programa **puede** usar.
- **Parte privada (la implementación):** los detalles internos, que **nadie de fuera** toca.

Es como un coche: tú usas el volante y los pedales (la interfaz), no tocas directamente el motor (la implementación). El fabricante puede **cambiar el motor** sin que tengas que aprender a conducir otra vez.

> **📌 Importante:** mientras la **interfaz** no cambie, puedes modificar el interior de la clase sin tocar el código que la usa. Esto se llama **ocultación de información**.

##### `private` y `public`

| Modificador | Quién puede acceder |
|---|---|
| `private` | **solo** el código de **la propia clase** |
| `public` | **cualquiera** |

La regla de oro es: **los atributos, `private`; los métodos que forman parte de la interfaz, `public`.**

##### Getters y setters (accesores)

Como los atributos están ocultos, se ofrecen métodos para consultarlos y modificarlos, llamados **accesores**:

- **`getXxx()`** (*getter*): devuelve el valor. Para los `boolean` se suele llamar **`isXxx()`**.
- **`setXxx(valor)`** (*setter*): modifica el valor.

La ventaja: el *setter* puede **comprobar que el nuevo valor es válido** antes de aceptarlo.

```java
// Alumnos.java
public class Alumnos {

    public static void main(String[] args) {
        Alumno a = new Alumno();
        a.setNombre("Ana");
        a.setNota(8.5);
        a.setNota(-300);                    // rechazada: se mantiene 8.5

        System.out.println(a.getNombre() + ": " + a.getNota());    // Ana: 8.5
        // a.nota = 5;                      // ERROR de compilación: nota es private
    }

}

class Alumno {
    private String nombre;
    private double nota;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {          // validación
            this.nota = nota;
        }
    }
}
```

> **💡 Consejo:** los editores generan getters y setters automáticamente (en VS Code o IntelliJ: botón derecho → *Generar* / *Generate*). Pero **no crees un setter si el valor no debería cambiar**: menos setters, más control.

#### La palabra `this`

Fíjate en `setNombre`: el parámetro se llama igual que el atributo. Dentro del método, **el nombre más cercano gana**, así que `nombre` se refiere al **parámetro**. Para referirte al **atributo del objeto**, usas **`this`**: "este objeto".

```java
public void setNombre(String nombre) {
    this.nombre = nombre;      // atributo del objeto = parámetro
}
```

Sin `this` (`nombre = nombre;`) estarías asignando el parámetro a sí mismo, y el atributo nunca cambiaría. No daría error, ¡solo un fallo de lógica!

`this` es una referencia al objeto sobre el que se está ejecutando el método. Es necesario solo cuando hay **ambigüedad** entre un parámetro (o variable local) y un atributo con el mismo nombre. En el resto de casos puedes omitirlo.

#### Constructores

Crear un objeto y luego ir llamando a un `set` para cada dato es incómodo y **peligroso** (¿y si se te olvida uno?). Un **constructor** es un método especial que se ejecuta **automáticamente al crear el objeto con `new`**, y se encarga de **dejarlo en un estado válido** desde el principio.

Reglas de un constructor:

- Tiene **el mismo nombre que la clase**.
- **No** tiene tipo de retorno (ni siquiera `void`).
- Se ejecuta **una sola vez**, cuando se hace `new`.

```java
// Rectangulo.java
public class Rectangulo {

    public static void main(String[] args) {
        Rect r = new Rect(10, 20, 40, 50);      // el constructor recibe los datos
        System.out.println(r.area());           // 900
    }

}

class Rect {
    private int x1, y1, x2, y2;

    public Rect(int ax, int ay, int bx, int by) {      // constructor
        x1 = ax;
        y1 = ay;
        x2 = bx;
        y2 = by;
    }

    public int base() {
        return x2 - x1;
    }

    public int altura() {
        return y2 - y1;
    }

    public int area() {
        return base() * altura();
    }
}
```

Observa que, en un constructor con parámetros, **ya no se puede crear un `Rect` sin datos** (`new Rect()` no compilaría): la clase **obliga** a dar la información mínima.

> **📌 Importante:** si no escribes **ningún** constructor, Java crea uno **vacío, sin parámetros**. En cuanto escribes uno, Java **deja de crear** el vacío.

Los atributos que el constructor no inicialice valen `0`, `0.0`, `false` o `null` (no hay "basura" como en otros lenguajes).

##### Sobrecarga de constructores

Una clase puede tener **varios constructores**, siempre que se diferencien en los parámetros. Java elige el adecuado según los argumentos del `new`. Para **no repetir código**, un constructor puede llamar a otro con **`this(...)`** (debe ser la **primera línea**):

```java
// Fechas.java
public class Fechas {

    public static void main(String[] args) {
        Fecha f1 = new Fecha();                  // 1/1/1900
        Fecha f2 = new Fecha(10, 2, 2010);       // 10/2/2010
        Fecha f3 = new Fecha(10);                // 10/1/1900

        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha() {
        this(1, 1, 1900);                // llama al constructor de tres parámetros
    }

    public Fecha(int dia) {
        this(dia, 1, 1900);
    }

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
```

(La parte de `toString()` la explicamos en el tema 18: sirve para que `println` sepa mostrar el objeto.) Otros lenguajes tienen "parámetros por defecto"; en Java se consigue con la **sobrecarga**.

##### Validar en el constructor: excepciones

¿Qué pasa si los datos del constructor no son válidos? El constructor **detecta** el problema pero **no sabe qué hacer** con él (tema 13). La solución es **lanzar una excepción**: el objeto **no se llega a crear**, y quien llamó decide cómo reaccionar.

```java
// Coordenadas.java
public class Coordenadas {

    public static void main(String[] args) {
        try {
            Coordenada c = new Coordenada(-2, 4);      // lanza excepción: no se crea
            System.out.println("Creada: " + c.getX());
        } catch (IllegalArgumentException e) {
            System.out.println("Coordenada incorrecta: " + e.getMessage());
        }
    }

}

class Coordenada {
    private int x;
    private int y;

    public Coordenada(int x, int y) {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("x e y no pueden ser negativas");
        }
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
```

Esto garantiza algo valiosísimo: **si existe un objeto `Coordenada`, es válido**. Para mantenerlo, el *setter* debería hacer la misma comprobación.

#### Constructor de copia

A veces necesitas **un objeto nuevo con los mismos datos que otro**. Recuerda que `Fecha b = a;` **no copia** (comparte referencia). Un **constructor de copia** recibe otro objeto de la misma clase y copia sus atributos:

```java
// Copia.java
public class Copia {

    public static void main(String[] args) {
        Fecha f1 = new Fecha(10, 2, 2011);
        Fecha f2 = new Fecha(f1);          // copia: es un objeto DISTINTO con los mismos datos

        f2.setDia(25);
        System.out.println(f1);            // 10/2/2011  (no cambió)
        System.out.println(f2);            // 25/2/2011
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public Fecha(Fecha otra) {             // constructor de copia
        this.dia = otra.dia;               // dentro de la clase, podemos leer los private de otro objeto
        this.mes = otra.mes;
        this.anio = otra.anio;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
```

Dentro de una clase, **se pueden leer los atributos privados de *otro objeto de la misma clase*** (`otra.dia`).

> **💡 Consejo:** si un atributo es a su vez un objeto (por ejemplo, un `ArrayList`), el constructor de copia debe copiarlo también (`new ArrayList<...>(otra.lista)`); si no, ambos objetos compartirían la misma lista.

#### ¿Y los destructores?

En otros lenguajes hay que "destruir" los objetos y liberar su memoria a mano. **En Java no**: cuando ningún nombre apunta a un objeto, el **recolector de basura** lo elimina automáticamente. Tú solo creas objetos con `new`.

#### Ejemplo completo: una nave espacial

```java
// Viaje.java
public class Viaje {

    public static void main(String[] args) {
        SpaceShip nave = new SpaceShip(300, "Halcón");
        System.out.println(nave.getName() + " tarda " + nave.trip(1500) + " horas en recorrer 1500 km");
    }

}

class SpaceShip {
    private int maxSpeed;
    private String name;

    public SpaceShip(int maxSpeed, String name) {
        if (maxSpeed <= 0) {
            throw new IllegalArgumentException("La velocidad debe ser positiva");
        }
        this.maxSpeed = maxSpeed;
        this.name = name;
    }

    public int trip(int distance) {
        return distance / maxSpeed;
    }

    public String getName() {
        return name;
    }
}
```

#### Resumen

- **Encapsulación**: atributos `private`, métodos de la interfaz `public`. Cambiar el interior no afecta a quien usa la clase.
- **Getters/setters** dan acceso controlado y permiten **validar**.
- **`this`** es el objeto actual; distingue atributo y parámetro con el mismo nombre.
- Un **constructor** (mismo nombre que la clase, sin retorno) deja el objeto en un estado válido; se puede **sobrecargar** y encadenar con `this(...)`.
- Lanza una **excepción** en el constructor si los datos no son válidos.
- El **constructor de copia** crea un objeto distinto con los mismos datos.
- En Java no hay destructores: la memoria se libera sola.

#### Ejercicios

En esta misma carpeta tienes **8 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio08.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** las pruebas comprueban hasta que los atributos sean realmente `private` y que los constructores y *setters* lancen la excepción adecuada ante datos inválidos.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 18: Miembros `static`, `toString` y `equals`

> **🎯 En este tema aprenderás:**
>
> - La diferencia entre atributos y métodos **de objeto** y **de clase** (`static`).
> - A definir constantes de clase con `static final`.
> - A hacer que tus objetos se muestren bien con `toString()`.
> - A comparar objetos por contenido con `equals()`.
> - Qué ocurre al pasar objetos a métodos.
> - 🚀 Cómo `record` ahorra código.

#### Miembros de objeto y miembros de clase

Hasta ahora, cada objeto tiene **sus propios** atributos: si creas dos `Alumno`, hay dos `nombre` distintos. A veces necesitamos algo que **pertenece a la clase entera**, compartido por todos los objetos. Para eso se usa **`static`**.

| | De objeto (sin `static`) | De clase (`static`) |
|---|---|---|
| ¿Cuántas copias hay? | una **por cada objeto** | **una sola**, compartida |
| Se usa con... | `objeto.miembro` | `Clase.miembro` |
| Existe... | mientras exista el objeto | desde que se carga el programa |
| En UML | normal | **subrayado** |

##### Atributos estáticos

```java
// Contador.java
public class Contador {

    public static void main(String[] args) {
        Cliente c1 = new Cliente("Ana");
        Cliente c2 = new Cliente("Luis");
        Cliente c3 = new Cliente("Marta");

        System.out.println(c1.getNumero());                  // 1
        System.out.println(c3.getNumero());                  // 3
        System.out.println(Cliente.getTotalClientes());      // 3   (se llama con el nombre de la clase)
    }

}

class Cliente {
    private static int totalClientes = 0;      // UNA sola variable, compartida por todos
    private int numero;                        // una por cada cliente
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
        totalClientes++;                       // cada objeto nuevo suma 1 al contador común
        this.numero = totalClientes;
    }

    public int getNumero() {
        return numero;
    }

    public static int getTotalClientes() {
        return totalClientes;
    }
}
```

##### Métodos estáticos

Un método `static` **no necesita ningún objeto** y, por eso, **no puede usar los atributos ni los métodos de objeto** (no sabría de qué objeto). Solo accede a miembros `static`. Ya has usado muchos: `Math.sqrt`, `Integer.parseInt`, `Arrays.sort`... y el propio `main`, que es `static` porque Java lo ejecuta antes de que exista ningún objeto.

```java
Math.sqrt(16);            // método de clase: no hace falta crear un objeto Math
Integer.parseInt("5");    // idem
```

##### Constantes de clase: `static final`

Un valor que nunca cambia y es **igual para todos los objetos** se declara `static final`, en `MAYUSCULAS`. Es la forma de crear las constantes del tema 3 a nivel de clase:

```java
// Calendario.java
public class Calendario {

    public static void main(String[] args) {
        System.out.println(Fecha.DIAS_POR_ANIO);                   // 365
        System.out.println(Fecha.SEMANAS_POR_ANIO * Fecha.DIAS_POR_SEMANA);   // 364: ¡un año tiene 365 días!
        System.out.println(Fecha.getFormato());                    // dd/mm/aaaa
    }

}

class Fecha {
    public static final int SEMANAS_POR_ANIO = 52;     // públicas: son constantes, no hay riesgo
    public static final int DIAS_POR_SEMANA = 7;
    public static final int DIAS_POR_ANIO = 365;

    private static String formato = "dd/mm/aaaa";

    public static String getFormato() {
        return formato;
    }
}
```

> **💡 Consejo:** las constantes `static final` sí se suelen hacer `public`: como no pueden modificarse, no rompen la encapsulación.

> **⚠️ Ojo:** un atributo `static` **no constante** es, en la práctica, una **variable global** disfrazada. Evítalo salvo casos como el contador anterior, porque trae los mismos efectos colaterales que vimos en el tema 8.

#### Mostrar un objeto: `toString()`

Si haces `System.out.println(unObjeto)` con una clase tuya, sale algo ilegible como `Fecha@1b6d3586`. Java sabe mostrar un `int` o un `String`, pero no sabe cómo mostrar *tu* objeto. La solución: definir un método **`toString()`** que devuelva un `String` con la representación que quieras. Java lo llama automáticamente al mostrarlo o al concatenarlo con `+`.

```java
// MostrarObjeto.java
public class MostrarObjeto {

    public static void main(String[] args) {
        Fecha f = new Fecha(10, 2, 2011);
        System.out.println(f);                       // 10/2/2011
        System.out.println("Hoy es " + f);           // Hoy es 10/2/2011
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
```

La anotación **`@Override`** indica "estoy reemplazando un método que ya existía" (todo objeto en Java tiene un `toString()` por defecto, el ilegible). Es opcional, pero **muy recomendable**: si te equivocas al escribir el nombre, Java te avisa. La entenderás del todo en el tema 20.

#### Comparar objetos: `equals()`

Como viste, `==` entre objetos pregunta "¿son **el mismo** objeto?" y no "¿tienen **los mismos datos**?":

```java
Fecha a = new Fecha(10, 2, 2011);
Fecha b = new Fecha(10, 2, 2011);

System.out.println(a == b);          // false: son dos objetos distintos
```

Para decidir cuándo dos objetos "son iguales" **según tu criterio**, se define un método **`equals`**:

```java
// IgualdadObjetos.java
public class IgualdadObjetos {

    public static void main(String[] args) {
        Fecha a = new Fecha(10, 2, 2011);
        Fecha b = new Fecha(10, 2, 2011);
        Fecha c = new Fecha(11, 2, 2011);

        System.out.println(a == b);          // false  (objetos distintos)
        System.out.println(a.equals(b));     // true   (mismo contenido)
        System.out.println(a.equals(c));     // false
        System.out.println(a.equals(null));  // false
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;                              // es literalmente el mismo objeto
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;                             // null o de otra clase
        }
        Fecha f = (Fecha) otro;                       // casting a nuestra clase
        return dia == f.dia && mes == f.mes && anio == f.anio;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(dia, mes, anio);
    }
}
```

La firma es siempre **`public boolean equals(Object otro)`**, y el patrón es el mismo: ¿es el mismo?, ¿es `null` o de otra clase?, ¿coinciden todos los atributos relevantes?

Cuando se redefine `equals`, **hay que redefinir también `hashCode()`** con los mismos atributos (es lo que necesitan estructuras como `HashMap`). Por ahora, cópialo siguiendo el modelo. Los editores generan ambos métodos automáticamente.

Con ello, métodos de las colecciones como `contains` e `indexOf` (tema 11) **funcionan con tus objetos**, porque usan `equals` por dentro.

#### Objetos como parámetros

Al pasar un objeto a un método, **se copia la referencia** (igual que con los arrays): el método trabaja con **el mismo objeto**, y los cambios que haga **se ven fuera**.

```java
// ParametroObjeto.java
public class ParametroObjeto {

    static void felicitar(Alumno alumno) {
        alumno.setNota(alumno.getNota() + 1);     // modifica el objeto original
    }

    static void reasignar(Alumno alumno) {
        alumno = new Alumno("Otro", 0);           // solo cambia la copia de la referencia
    }

    public static void main(String[] args) {
        Alumno ana = new Alumno("Ana", 7);

        felicitar(ana);
        System.out.println(ana.getNota());        // 8.0  ← cambió

        reasignar(ana);
        System.out.println(ana.getNombre());      // Ana  ← sigue apuntando al mismo
    }

}

class Alumno {
    private String nombre;
    private double nota;

    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
```

- **Modificar el objeto** a través de la referencia (`alumno.setNota(...)`) **sí** afecta al original.
- **Reasignar la variable** (`alumno = new ...`) **no**: solo cambia la copia local de la referencia.

> **💡 Consejo:** si un método no debe modificar un objeto, que no llame a *setters* sobre él. Java no tiene `const`; la forma de proteger un objeto es **diseñarlo inmutable**: atributos `private final` y **ningún setter**. (Tal como es `String`.)

#### 🚀 Ampliación: `record`

Una clase que solo guarda datos (un "registro") requiere mucho código repetitivo: atributos, constructor, getters, `toString`, `equals`, `hashCode`. Desde Java 16, un **`record`** genera todo eso en **una línea**:

```java
// Registros.java
public class Registros {

    record Punto(int x, int y) { }

    public static void main(String[] args) {
        Punto p1 = new Punto(3, 4);
        Punto p2 = new Punto(3, 4);

        System.out.println(p1);                    // Punto[x=3, y=4]
        System.out.println(p1.x());                // 3   (el getter se llama igual que el atributo)
        System.out.println(p1.equals(p2));         // true
    }

}
```

Los atributos de un `record` son siempre `final` (inmutables). Es ideal para datos simples; para clases con comportamiento y estado cambiante, la clase normal.

#### Resumen

- Lo **`static`** pertenece a **la clase** (una sola copia); lo no estático, a **cada objeto**.
- Los métodos `static` no pueden usar atributos de objeto. `static final` define **constantes de clase**.
- **`toString()`** controla cómo se muestra un objeto; **`equals()`** define cuándo dos objetos son "iguales" (y se acompaña de `hashCode()`).
- `==` compara **referencias**; `equals` compara **contenido** (si lo has definido).
- Al pasar un objeto a un método, el método **puede modificarlo**; reasignar el parámetro no afecta al original.
- Un **`record`** crea clases de datos inmutables con una sola línea.

#### Ejercicios

En esta misma carpeta tienes **11 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio11.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** las pruebas llaman a tus métodos `static` por el nombre de la clase y comprueban `toString()` y `equals()` como lo haría `System.out.println` o un `if`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 19: Relaciones entre clases

> **🎯 En este tema aprenderás:**
>
> - Los tipos de relación entre clases: asociación, agregación, composición y uso.
> - Qué es la cardinalidad y la navegabilidad.
> - A distinguir cuándo una clase "tiene" a otra y cuándo solo la "usa".
> - A implementar cada relación en Java.
> - A representarlas en un diagrama UML.

Casi ningún programa tiene una única clase. Un programa real es un conjunto de objetos **que se conocen y colaboran** entre sí: un `Pedido` tiene `Productos`, un `Coche` reposta en una `Gasolinera`... Estas **relaciones** son la base del diseño orientado a objetos.

#### Cardinalidad

La **cardinalidad** indica **cuántos objetos** pueden participar en cada lado de una relación:

| Notación | Significado |
|---|---|
| `1` | exactamente uno |
| `0..1` | cero o uno (opcional) |
| `*` | cero o más |
| `1..*` | uno o más |
| `m` (ej. `3`) | un número fijo |

#### Resumen visual de las relaciones

| Relación | Idea | Se lee... | UML |
|---|---|---|---|
| **Asociación** | Los objetos se conocen | "A está vinculado a B" | `A ───── B` |
| **Agregación** | Todo-parte **débil**: la parte vive sin el todo | "A tiene B, pero B es independiente" | `A ◇──── B` |
| **Composición** | Todo-parte **fuerte**: la parte depende del todo | "A está formado por B" | `A ◆──── B` |
| **Uso** | Contacto puntual y temporal | "A usa B" | `A - - -▶ B` |
| **Generalización** | "es un" (herencia, tema 20) | "A es un tipo de B" | `A ────▷ B` |

#### Asociación

La **asociación** es la relación más general: dos clases están conectadas porque **un objeto necesita conocer a otro**. Por ejemplo: un trabajador está vinculado a **uno o más** proyectos, y en un proyecto trabajan **cero o más** trabajadores:

```text
 ┌──────────────┐ 1..*                         * ┌──────────────┐
 │  Trabajador  │────────────────────────────────│   Proyecto   │
 └──────────────┘           trabaja en           └──────────────┘
```

Se implementa con **atributos que guardan referencias** (un objeto, o una lista si la cardinalidad es mayor que 1):

```java
// Asociacion.java
import java.util.ArrayList;

public class Asociacion {

    public static void main(String[] args) {
        Trabajador ana = new Trabajador("Ana");
        Trabajador luis = new Trabajador("Luis");
        Proyecto web = new Proyecto("Web");
        Proyecto app = new Proyecto("App");

        web.asignar(ana);
        web.asignar(luis);
        app.asignar(ana);

        System.out.println(ana);     // Ana trabaja en: [Web, App]
        System.out.println(web);     // Proyecto Web con: [Ana, Luis]
    }

}

class Trabajador {
    private String nombre;
    private ArrayList<Proyecto> proyectos = new ArrayList<Proyecto>();

    public Trabajador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void anadirProyecto(Proyecto proyecto) {
        if (!proyectos.contains(proyecto)) {
            proyectos.add(proyecto);
        }
    }

    @Override
    public String toString() {
        ArrayList<String> nombres = new ArrayList<String>();
        for (Proyecto p : proyectos) {
            nombres.add(p.getNombre());
        }
        return nombre + " trabaja en: " + nombres;
    }
}

class Proyecto {
    private String nombre;
    private ArrayList<Trabajador> equipo = new ArrayList<Trabajador>();

    public Proyecto(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void asignar(Trabajador trabajador) {
        if (!equipo.contains(trabajador)) {
            equipo.add(trabajador);
            trabajador.anadirProyecto(this);           // mantiene el otro extremo coherente
        }
    }

    @Override
    public String toString() {
        ArrayList<String> nombres = new ArrayList<String>();
        for (Trabajador t : equipo) {
            nombres.add(t.getNombre());
        }
        return "Proyecto " + nombre + " con: " + nombres;
    }
}
```

El sentido en que se puede "navegar" la relación se llama **navegabilidad**. Aquí es **bidireccional**: desde el trabajador llegas a sus proyectos y desde el proyecto, a sus trabajadores. Si solo hiciera falta una dirección, bastaría con **una de las dos listas** (más sencillo y menos propenso a incoherencias).

> **⚠️ Ojo:** en una relación bidireccional hay que **mantener ambos lados coherentes** (por eso `asignar` actualiza también al trabajador). Y en `toString` no imprimas al otro objeto completo, o se llamarán el uno al otro **sin fin**. Por eso solo mostramos sus nombres.

#### Agregación y composición: todo y partes

Ambas son relaciones **todo-parte**: un objeto (el **todo**) está formado por otros (las **partes**). A diferencia de la asociación, **son asimétricas**: el todo "tiene" las partes, no al revés. La diferencia entre ellas es **la fuerza del vínculo**:

| | Agregación (◇) | Composición (◆) |
|---|---|---|
| ¿Puede existir la parte sin el todo? | **Sí** | **No** (no tiene sentido fuera) |
| ¿Quién crea la parte? | **Se crea fuera** y se le entrega al todo | **La crea el propio todo** |
| ¿Se comparte la parte? | puede estar en otros sitios | **es exclusiva** del todo |
| Ejemplo | `Equipo` ◇ `Jugador` | `Avion` ◆ `Ala` |

##### Agregación: Equipo y Jugadores

Podemos disolver un equipo, pero los jugadores **siguen existiendo** y pueden fichar por otro:

```java
// Agregacion.java
import java.util.ArrayList;

public class Agregacion {

    public static void main(String[] args) {
        Jugador pedro = new Jugador("Pedro");     // los jugadores se crean FUERA del equipo
        Jugador sara = new Jugador("Sara");

        Equipo rojos = new Equipo("Rojos");
        rojos.fichar(pedro);
        rojos.fichar(sara);
        System.out.println(rojos);                // Equipo Rojos: [Pedro, Sara]

        rojos = null;                             // el equipo desaparece...
        System.out.println(pedro.getNombre() + " sigue existiendo");

        Equipo azules = new Equipo("Azules");
        azules.fichar(pedro);                     // ...y Pedro ficha por otro equipo
        System.out.println(azules);
    }

}

class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

class Equipo {
    private String nombre;
    private ArrayList<Jugador> plantilla = new ArrayList<Jugador>();

    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    public void fichar(Jugador jugador) {          // la parte llega "de fuera"
        plantilla.add(jugador);
    }

    @Override
    public String toString() {
        return "Equipo " + nombre + ": " + plantilla;
    }
}
```

##### Composición: Avión y Alas

Un ala **solo tiene sentido como parte de su avión**. Por eso es el **propio avión quien crea sus alas** en el constructor, y **nadie más tiene acceso a ellas**:

```java
// Composicion.java
import java.util.ArrayList;

public class Composicion {

    public static void main(String[] args) {
        Avion avion = new Avion("Boeing 747", 4);
        System.out.println(avion);                 // Boeing 747 con 2 alas y 4 motores
    }

}

class Avion {
    private String modelo;
    private Ala izquierda;                         // cardinalidad 1
    private Ala derecha;                           // cardinalidad 1
    private ArrayList<Motor> motores;              // cardinalidad 1..*

    public Avion(String modelo, int numMotores) {
        this.modelo = modelo;
        this.izquierda = new Ala();                // el avión CREA sus partes
        this.derecha = new Ala();
        this.motores = new ArrayList<Motor>();
        for (int i = 0; i < numMotores; i++) {
            motores.add(new Motor());
        }
    }

    @Override
    public String toString() {
        return modelo + " con 2 alas y " + motores.size() + " motores";
    }
}

class Ala { }

class Motor { }
```

En Java no hay "borrado manual": cuando nadie más apunta a un `Avion`, el recolector de basura lo elimina **y también sus alas y motores**, porque nadie más podía llegar a ellos. Esa es la esencia de la composición: **la vida de las partes está atada a la del todo**.

> **💡 Consejo:** la **composición** es la relación que más usarás. Si dudas entre agregación y composición, hazte la pregunta: *"¿tiene sentido la parte si desaparece el todo?"*. Si no, composición. Muchas relaciones pueden considerarse de un tipo u otro según la aplicación (por ejemplo, bicicleta y rueda).

##### Casos con cardinalidad opcional

Si la parte es opcional (`0..1`), el atributo puede valer `null` cuando no existe:

```java
class Persona {
    private Coche coche;                 // 0..1: puede no tener coche → null

    public boolean tieneCoche() {
        return coche != null;
    }
}
```

#### Uso (dependencia)

El **uso** es la relación **más débil**: una clase usa a otra **solo de forma momentánea**, y tras ello se termina todo contacto. A **usa** a B cuando:

- **recibe un objeto de B como parámetro** de alguno de sus métodos, o
- **crea o llama a** métodos de un objeto B **dentro de un método**, pero **no lo guarda** en un atributo.

```java
// Uso.java
public class Uso {

    public static void main(String[] args) {
        Gasolinera repsol = new Gasolinera(1.60);
        Coche coche = new Coche("Gasolina");

        double importe = coche.repostar(repsol, 30);
        System.out.printf("Has pagado %.2f € y llevas %.0f litros%n", importe, coche.getLitros());
    }

}

class Gasolinera {
    private double precioLitro;

    public Gasolinera(double precioLitro) {
        this.precioLitro = precioLitro;
    }

    public double dispensar(double litros) {
        return litros * precioLitro;
    }
}

class Coche {
    private String combustible;
    private double litros = 0;

    public Coche(String combustible) {
        this.combustible = combustible;
    }

    // Coche USA Gasolinera: la recibe como parámetro, pero no la guarda
    public double repostar(Gasolinera gasolinera, double litrosPedidos) {
        double importe = gasolinera.dispensar(litrosPedidos);
        litros += litrosPedidos;
        return importe;
    }

    public double getLitros() {
        return litros;
    }
}
```

`Coche` **no tiene** una `Gasolinera` como atributo: solo la usa al repostar. Si la guardara en un atributo (`private Gasolinera habitual;`) pasaríamos a una **asociación**.

#### ¿Qué relación elijo?

```text
¿Un objeto GUARDA a otro en un atributo?
├── No → ¿lo recibe/usa en un método?  →  USO
└── Sí → ¿son "todo y parte"?
         ├── No → ASOCIACIÓN
         └── Sí → ¿la parte puede vivir sin el todo / se comparte?
                  ├── Sí → AGREGACIÓN
                  └── No → COMPOSICIÓN
```

Y recuerda que, para decidir entre **"tiene un"** (relaciones de este tema) y **"es un"** (herencia, tema 20), basta con pronunciar la frase: "un coche **tiene** un motor", "un perro **es** un animal".

#### Resumen

- Las **relaciones** describen cómo colaboran los objetos. La **cardinalidad** cuenta cuántos (`1`, `0..1`, `*`, `1..*`).
- **Asociación**: se conocen (atributo con referencia). Con navegabilidad en uno o en ambos sentidos.
- **Agregación**: todo-parte débil; la parte **se crea fuera** y puede sobrevivir al todo.
- **Composición**: todo-parte fuerte; **el todo crea las partes** y su vida depende de él. Es la más habitual.
- **Uso**: contacto puntual; recibir un objeto como parámetro sin guardarlo.
- En Java, todas se implementan con **referencias** (atributos, listas o parámetros).

#### Ejercicios

En esta misma carpeta tienes **7 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio07.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** en cada ejercicio algunas clases ya están escritas y tú completas la que falta. Fíjate bien en el tipo de relación que pide el enunciado (asociación, agregación, composición o uso).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 20: Herencia

> **🎯 En este tema aprenderás:**
>
> - Qué es la herencia y cuándo usarla ("es un").
> - A crear subclases con `extends`.
> - A llamar al constructor de la clase padre con `super`.
> - A sobrescribir métodos con `@Override`.
> - La diferencia entre `private`, `protected` y `public`.
> - Que todas las clases heredan de `Object`.

#### La idea: clasificar y reutilizar

Las clases pueden formar una **jerarquía de clasificación**, igual que en biología. Un **perro** y un **gato** son **mamíferos**; un mamífero es un **animal**. Lo que tienen en común (nombre, edad, comer) se escribe **una vez** en la clase general, y las clases más específicas **lo heredan** y añaden lo suyo.

```text
                ┌──────────┐
                │  Animal  │   ← superclase (clase base, "padre")
                └────△─────┘
                     │  "es un"
          ┌──────────┴──────────┐
     ┌────┴─────┐          ┌────┴─────┐
     │  Perro   │          │   Gato   │   ← subclases (clases derivadas, "hijas")
     └──────────┘          └──────────┘
```

- **Superclase** (o clase base): la clase general, de la que se hereda.
- **Subclase** (o clase derivada): la clase especializada, que hereda.
- Un objeto de la subclase **es también** un objeto de la superclase: un `Perro` **es un** `Animal` y puede tratarse como tal.

> **📌 Importante:** la herencia se usa cuando se cumple la relación **"es un"**: un coche **es un** vehículo, un perro **es un** animal. Si la relación es "**tiene un**" (un coche *tiene* un motor), no es herencia sino composición (tema 19).

La herencia **evita repetir código** y organiza la información en distintos niveles de abstracción.

#### Sintaxis: `extends`

```java
class Subclase extends Superclase {
    // atributos y métodos adicionales
}
```

```java
// Herencia1.java
public class Herencia1 {

    public static void main(String[] args) {
        Perro rex = new Perro("Rex", 3);
        Gato misi = new Gato("Misi", 5);

        rex.comer();                     // heredado de Animal
        rex.ladrar();                    // propio de Perro
        misi.comer();                    // heredado de Animal
        misi.maullar();                  // propio de Gato

        System.out.println(rex.getNombre() + " tiene " + rex.getEdad() + " años");
    }

}

class Animal {
    private String nombre;
    private int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void comer() {
        System.out.println(nombre + " está comiendo");
    }
}

class Perro extends Animal {

    public Perro(String nombre, int edad) {
        super(nombre, edad);                 // llama al constructor de Animal
    }

    public void ladrar() {
        System.out.println(getNombre() + " dice: ¡Guau!");
    }
}

class Gato extends Animal {

    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    public void maullar() {
        System.out.println(getNombre() + " dice: ¡Miau!");
    }
}
```

`Perro` **no declara** `comer()`, `getNombre()` ni `getEdad()`, pero **los tiene**, porque los hereda de `Animal`.

#### `super`: hablar con la superclase

##### Constructores

Un objeto `Perro` contiene **un `Animal` dentro**, y ese `Animal` también hay que construirlo. Por eso el constructor de la subclase **tiene que llamar al de la superclase** con **`super(...)`**, y debe ser **la primera línea**:

```java
public Perro(String nombre, int edad) {
    super(nombre, edad);       // primero se construye la parte "Animal"
    // después, lo propio de Perro
}
```

Si no escribes `super(...)`, Java llama automáticamente al constructor **sin parámetros** de la superclase. Si la superclase **no tiene** uno, el programa no compila: tienes que llamar tú al que sí existe.

El orden de ejecución es **de arriba a abajo en la jerarquía**: primero el constructor de la superclase, luego el de la subclase.

##### Métodos

`super.metodo()` llama a la versión **de la superclase**, útil cuando redefines un método pero quieres aprovechar el original (ver más abajo).

#### Sobrescribir métodos: `@Override`

Una subclase puede **cambiar el comportamiento** de un método heredado definiendo **otro con exactamente la misma firma** (nombre y parámetros). Es lo que se llama **sobrescritura** (*override*). Se marca con `@Override`:

```java
// Sobrescritura.java
public class Sobrescritura {

    public static void main(String[] args) {
        Vehiculo v = new Vehiculo("Genérico");
        Coche c = new Coche("Seat", 4);
        Moto m = new Moto("Yamaha");

        v.desplazar();         // Vehículo Genérico se mueve
        c.desplazar();         // El coche Seat rueda con 4 ruedas
        m.desplazar();         // La moto Yamaha avanza sobre dos ruedas
    }

}

class Vehiculo {
    protected String marca;

    public Vehiculo(String marca) {
        this.marca = marca;
    }

    public void desplazar() {
        System.out.println("Vehículo " + marca + " se mueve");
    }
}

class Coche extends Vehiculo {
    private int ruedas;

    public Coche(String marca, int ruedas) {
        super(marca);
        this.ruedas = ruedas;
    }

    @Override
    public void desplazar() {
        System.out.println("El coche " + marca + " rueda con " + ruedas + " ruedas");
    }
}

class Moto extends Vehiculo {

    public Moto(String marca) {
        super(marca);
    }

    @Override
    public void desplazar() {
        System.out.println("La moto " + marca + " avanza sobre dos ruedas");
    }
}
```

El mismo mensaje (`desplazar()`) produce **comportamientos distintos** según el tipo de objeto: es la base del **polimorfismo** (tema 21).

`@Override` es opcional, pero **siempre** debes ponerlo: si te equivocas al escribir el nombre o los parámetros, Java te avisa con un error en vez de crear un método nuevo sin darte cuenta.

Para **ampliar** (no sustituir) el comportamiento, se llama al método original con `super`:

```java
@Override
public String toString() {
    return super.toString() + " [con ruedas]";
}
```

> **⚠️ Ojo:** **sobrescribir** (misma firma en la subclase) no es lo mismo que **sobrecargar** (mismo nombre con distintos parámetros en la misma clase, tema 8).

#### Visibilidad: `private`, `protected`, `public`

¿Qué ve la subclase de lo que hay en la superclase?

| Modificador | La propia clase | Subclases | Resto |
|---|---|---|---|
| `private` | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ❌ (salvo mismo paquete) |
| `public` | ✅ | ✅ | ✅ |

- Una subclase **hereda** los miembros `private` (existen en el objeto), pero **no puede acceder a ellos directamente**: debe usar los métodos públicos de la superclase (como `getNombre()` en `Perro`).
- Los miembros **`protected`** son visibles para las subclases, pero no para el exterior.

Un ejemplo con `protected`, donde la subclase calcula el área usando atributos de la superclase:

```java
// Figuras1.java
public class Figuras1 {

    public static void main(String[] args) {
        Rectangulo rect = new Rectangulo();

        rect.setAncho(5);              // método de la superclase
        rect.setAlto(7);
        System.out.println("Área: " + rect.getArea());     // 35
    }

}

class Forma {
    protected int ancho;               // visibles en las subclases, no fuera
    protected int alto;

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }
}

class Rectangulo extends Forma {

    public int getArea() {
        return ancho * alto;           // accede directamente a los protected
    }
}
```

> **💡 Consejo:** `protected` rompe un poco la encapsulación (la subclase depende de los detalles internos del padre). Prefiere atributos **`private`** con *getters*, y reserva `protected` para cuando sea realmente necesario.

#### La clase `Object`: la madre de todas

**Todas las clases en Java heredan, directa o indirectamente, de `Object`**, incluso si no escribes `extends`. Por eso **cualquier objeto** tiene ya métodos como `toString()`, `equals(Object)` y `hashCode()`: son los que sobrescribiste en el tema 18.

```text
              Object
                │
             Animal
           ┌────┴────┐
        Perro      Gato
```

#### Herencia simple

En Java **una clase solo puede heredar de otra clase** (herencia simple). Otros lenguajes permiten la herencia múltiple, pero trae complicaciones. Java ofrece **interfaces** (tema 21) para conseguir una flexibilidad parecida de forma más limpia.

Además, con **`final`** puedes impedir que una clase se herede (`final class X`) o que un método se sobrescriba (`final void m()`).

#### ¿Herencia o composición?

Es una tentación usar herencia solo para reutilizar código. **No lo hagas** si no hay una relación "es un":

| Mal diseño (herencia incorrecta) | Buen diseño |
|---|---|
| `class Pila extends ArrayList` (una pila **no es** una lista: expone métodos que la rompen) | `class Pila { private ArrayList lista; }` (composición) |
| `class Coche extends Motor` (un coche **no es** un motor) | `class Coche { private Motor motor; }` |

Una regla práctica: **"favorece la composición sobre la herencia"**. Usa herencia cuando de verdad modelas una **jerarquía de tipos**.

#### Resumen

- La **herencia** (`extends`) permite que una **subclase** reutilice y especialice a una **superclase**. Se cumple la relación **"es un"**.
- El constructor de la subclase debe llamar al de la superclase con **`super(...)`** (primera línea).
- **`@Override`** sobrescribe un método con la misma firma; `super.metodo()` invoca la versión original.
- `private` no se ve desde la subclase; `protected` sí; `public`, desde todas partes.
- Toda clase hereda de **`Object`** (`toString`, `equals`, `hashCode`).
- Java solo permite herencia **simple**; favorece la **composición** cuando no hay relación "es un".

#### Ejercicios

En esta misma carpeta tienes **9 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio09.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** las pruebas comprueban que tus clases **heredan realmente** de la clase indicada (`extends`) y que los métodos sobrescritos devuelven lo que pide el enunciado.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 21: Polimorfismo, clases abstractas e interfaces

> **🎯 En este tema aprenderás:**
>
> - Qué es el polimorfismo y por qué es tan potente.
> - A usar una variable de la superclase para guardar objetos de cualquier subclase.
> - A crear clases abstractas y métodos abstractos.
> - A definir e implementar interfaces.
> - A crear tus propias excepciones.

> **🚀 Ampliación:** este tema no estaba en el libro original (que solo menciona el polimorfismo como concepto), pero en Java es la pieza que da sentido a la herencia.

#### Polimorfismo

**Polimorfismo** significa "muchas formas": **la misma instrucción produce resultados distintos según el objeto sobre el que se ejecuta**. El método `desplazar()` puede hacer cosas diferentes si el objeto es un coche o una moto, pero **se llama igual**: comportamientos diferentes comparten un mismo nombre.

Hay dos grandes formas:

1. **Sobrecarga** (tema 8): varios métodos con el mismo nombre y distintos parámetros. Java decide cuál ejecutar **al compilar**.
2. **Polimorfismo de subtipos** (el más importante): un método sobrescrito (tema 20) se ejecuta de forma distinta según el objeto real. Java decide **mientras se ejecuta**.

##### Variables polimórficas

Como un `Perro` **es un** `Animal`, una variable de tipo `Animal` **puede apuntar a un `Perro`, a un `Gato`** o a cualquier otra subclase:

```java
Animal a = new Perro("Rex");        // correcto: un Perro es un Animal
a = new Gato("Misi");               // la misma variable, ahora apunta a un Gato
a = new Animal("Bicho");
```

Lo interesante es lo que ocurre al llamar a un método sobrescrito: **Java ejecuta la versión del objeto real**, no la del tipo de la variable. Esto se llama **enlace dinámico**.

```java
// Zoo.java
import java.util.ArrayList;

public class Zoo {

    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<Animal>();     // una lista de Animal...
        animales.add(new Perro("Rex"));                           // ...que guarda subclases distintas
        animales.add(new Gato("Misi"));
        animales.add(new Vaca("Paca"));
        animales.add(new Animal("Bicho"));

        for (Animal a : animales) {
            System.out.println(a.getNombre() + " dice: " + a.hacerSonido());   // ¡polimorfismo!
        }
    }

}

class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String hacerSonido() {
        return "...";
    }
}

class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "¡Guau!";
    }

    public void traerPelota() {
        System.out.println(getNombre() + " trae la pelota");
    }
}

class Gato extends Animal {

    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "¡Miau!";
    }
}

class Vaca extends Animal {

    public Vaca(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "¡Muuu!";
    }
}
```

```text
Rex dice: ¡Guau!
Misi dice: ¡Miau!
Paca dice: ¡Muuu!
Bicho dice: ...
```

El bucle **no sabe qué animal es cada uno**, y **no le hace falta**: simplemente le pide que haga un sonido. Si mañana añades un `Pato`, **el bucle no cambia ni una línea**. Esa es la gran ventaja: código que funciona con **tipos que todavía no existen**.

> **📌 Importante:** el **tipo de la variable** (`Animal`) decide **qué métodos se pueden llamar**; el **tipo del objeto real** (`Perro`) decide **qué versión se ejecuta**.

##### Acceder a lo específico: `instanceof` y casting

Con una variable `Animal` solo se pueden llamar los métodos declarados en `Animal`, aunque el objeto sea un `Perro`:

```java
Animal a = new Perro("Rex");
a.hacerSonido();        // ✅
a.traerPelota();        // ❌ ERROR de compilación: Animal no tiene ese método
```

Si necesitas lo específico de la subclase, puedes **comprobar el tipo real** con `instanceof` y hacer un *casting*:

```java
for (Animal a : animales) {
    if (a instanceof Perro) {
        Perro p = (Perro) a;           // "trata este Animal como un Perro"
        p.traerPelota();
    }
}
```

Hacer el casting a la clase equivocada lanza una `ClassCastException`: **comprueba siempre con `instanceof` antes**. Y si te encuentras haciendo mucho `instanceof`, probablemente falta un método polimórfico en la superclase.

#### Clases abstractas

¿Tiene sentido crear un objeto `Animal` genérico? ¿Qué sonido hace un "animal a secas"? Seguramente ninguno: `Animal` **solo existe para agrupar** a los animales concretos. Una **clase abstracta** es una clase **que no se puede instanciar** y que sirve de **base** para otras. Se marca con `abstract`.

Puede tener **métodos abstractos**: métodos **sin cuerpo** (solo la firma) que **obligan a cada subclase** a implementarlos.

```java
// Figuras.java
import java.util.ArrayList;

public class Figuras {

    public static void main(String[] args) {
        // Figura f = new Figura("x");              // ERROR: Figura es abstracta

        ArrayList<Figura> figuras = new ArrayList<Figura>();
        figuras.add(new Circulo(2));
        figuras.add(new Rectangulo(3, 4));
        figuras.add(new Circulo(1));

        double total = 0;
        for (Figura f : figuras) {
            System.out.println(f);                  // llama a toString() de cada una
            total += f.area();
        }
        System.out.printf("Área total: %.2f%n", total);
    }

}

abstract class Figura {
    private String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double area();                  // SIN cuerpo: cada figura la calcula a su manera

    @Override
    public String toString() {
        return String.format("%s (área %.2f)", nombre, area());     // usa el método abstracto
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}
```

Reglas:

- Una clase con **algún método abstracto** debe ser `abstract`.
- No se pueden crear objetos de una clase abstracta (`new Figura(...)` no compila), **pero sí variables** de ese tipo.
- Una subclase **concreta** debe implementar **todos** los métodos abstractos, o también será abstracta.
- Una clase abstracta **puede tener** atributos, constructores y métodos normales (aquí, `toString`).

#### Interfaces

Una **interfaz** es un **contrato**: lista **qué métodos** debe tener una clase, **sin decir cómo** se implementan. Describe **una capacidad** ("sé volar", "sé comparar"), no lo que *es* el objeto. Se declara con `interface`, y las clases la cumplen con **`implements`**:

```java
// Capacidades.java
import java.util.ArrayList;

public class Capacidades {

    public static void main(String[] args) {
        ArrayList<Volador> voladores = new ArrayList<Volador>();
        voladores.add(new Pato("Donald"));
        voladores.add(new Avion("Boeing"));

        for (Volador v : voladores) {            // el bucle no sabe si es un pato o un avión
            v.volar();
        }

        Pato pato = new Pato("Lucas");
        pato.nadar();
    }

}

interface Volador {
    void volar();                                // implícitamente public y abstract
}

interface Nadador {
    void nadar();
}

class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Pato extends Animal implements Volador, Nadador {     // hereda de UNA clase, implementa VARIAS interfaces

    public Pato(String nombre) {
        super(nombre);
    }

    @Override
    public void volar() {
        System.out.println(getNombre() + " bate las alas y vuela");
    }

    @Override
    public void nadar() {
        System.out.println(getNombre() + " nada en el estanque");
    }
}

class Avion implements Volador {
    private String modelo;

    public Avion(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void volar() {
        System.out.println("El " + modelo + " despega con sus motores");
    }
}
```

Un `Pato` (animal) y un `Avion` (máquina) **no tienen nada que ver en la jerarquía**, pero ambos **saben volar**, así que se pueden tratar como `Volador`. Es **polimorfismo sin herencia**.

- Una clase puede **heredar de una sola clase**, pero **implementar todas las interfaces** que quiera. Así Java resuelve lo que otros lenguajes consiguen con herencia múltiple.
- Una clase que implementa una interfaz **debe implementar todos sus métodos** (con `public`).
- No se pueden crear objetos de una interfaz, pero sí variables (`Volador v = new Pato("Donald");`).

##### ¿Clase abstracta o interfaz?

| | Clase abstracta | Interfaz |
|---|---|---|
| Expresa... | **qué es** el objeto (relación "es un") | **qué sabe hacer** (una capacidad) |
| Atributos y constructores | ✅ | ❌ (solo constantes) |
| Métodos con cuerpo | ✅ | ❌ (salvo `default`) |
| Herencia | solo **una** | se pueden implementar **varias** |
| Usar cuando... | las subclases **comparten código y estado** | clases **sin relación** comparten una capacidad |

#### Tus propias excepciones

Como las excepciones son clases, **puedes crear las tuyas por herencia**: basta con extender `Exception`. Tu código será mucho más expresivo (`SaldoInsuficienteException` dice más que `IllegalArgumentException`):

```java
// Banco.java
public class Banco {

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(100);

        try {
            cuenta.retirar(30);
            cuenta.retirar(200);               // lanza la excepción
        } catch (SaldoInsuficienteException e) {
            System.err.println("Operación rechazada: " + e.getMessage());
        }
        System.out.println("Saldo final: " + cuenta.getSaldo());     // 70.0
    }

}

class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);                        // pasa el mensaje a Exception
    }
}

class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void retirar(double cantidad) throws SaldoInsuficienteException {
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException("Intentas retirar " + cantidad + " y solo tienes " + saldo);
        }
        saldo -= cantidad;
    }

    public double getSaldo() {
        return saldo;
    }
}
```

Al heredar de `Exception`, la excepción es **comprobada** (tema 13): el método que la lanza debe declarar `throws`, y quien lo llame **debe capturarla** o declararla también. (Si heredas de `RuntimeException`, no es comprobada.)

#### Resumen

- **Polimorfismo**: la misma llamada se comporta distinto según el **objeto real**. Una variable de la superclase puede guardar cualquier subclase.
- El **tipo de la variable** decide qué métodos puedes llamar; el **objeto real** decide cuál se ejecuta (enlace dinámico).
- `instanceof` + casting permite acceder a lo específico de una subclase (úsalo poco).
- Una **clase abstracta** no se puede instanciar; sus **métodos abstractos** obligan a las subclases a implementarlos.
- Una **interfaz** es un contrato de capacidades: se implementan con `implements` y **se pueden combinar varias**.
- Se pueden crear **excepciones propias** heredando de `Exception`.

#### Ejercicios

En esta misma carpeta tienes **9 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio09.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** fíjate en que, en los métodos de los ejercicios, tu código solo conoce el **tipo general** (`Animal`, `Figura`, `Volador`...), pero las pruebas le pasan objetos de las clases concretas: ese es el polimorfismo en acción.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.

### Tema 22: Diseño modular y proyecto final

> **🎯 En este tema aprenderás:**
>
> - Qué es la modularidad, la cohesión y el acoplamiento.
> - A organizar un programa en varios archivos y paquetes.
> - Los cuatro niveles de visibilidad de Java.
> - A diseñar un programa orientado a objetos paso a paso, desde los requerimientos.
> - Los conceptos clave de la POO, a modo de repaso.

#### Modularidad

La **modularidad** es la propiedad de **dividir una aplicación en partes más pequeñas (módulos) tan independientes como sea posible**. Generalmente, **cada clase es un módulo**, aunque clases muy relacionadas pueden vivir juntas.

Un buen diseño modular persigue dos cosas:

- **Alta cohesión:** cada módulo **hace una sola cosa** y todo lo que contiene está relacionado. (Una clase `Alumno` guarda datos de alumnos; no se encarga también de imprimir facturas.)
- **Bajo acoplamiento:** los módulos **dependen poco unos de otros**, y lo hacen a través de interfaces claras. Así, un cambio en una funcionalidad **afecta a pocas clases**, no a todo el programa.

> **📌 Importante:** esto es lo que hace la POO tan útil en proyectos grandes: puedes cambiar **cómo** funciona una clase por dentro sin tocar al resto (gracias a la encapsulación, tema 17).

#### Una clase, un archivo

Hasta ahora metíamos varias clases en el mismo archivo para simplificar. En un proyecto real, la norma es:

- **Cada clase en su propio archivo**, con **el mismo nombre que la clase**: `Libro` → `Libro.java`.
- Dentro del archivo solo hay **una clase `public`**.
- Todos los archivos del proyecto suelen estar **en una misma carpeta** (o en carpetas por paquetes).

Una ventaja respecto a otros lenguajes: en Java **no hay archivos de cabecera**, ni prototipos, ni hace falta indicar el orden de compilación. Java averigua solo qué archivos necesita.

##### Cómo se ejecuta un proyecto con varios archivos

Pon todos los `.java` en una carpeta y ejecuta **el archivo que contiene el `main`**. Java encuentra y compila las demás clases que necesite de esa misma carpeta (Java 22 o superior):

```text
biblioteca/
├── Main.java          ← contiene main
├── Libro.java
└── Biblioteca.java
```

```bash
cd biblioteca
java Main.java
```

> **💡 Consejo:** en un IDE como VS Code o IntelliJ basta con pulsar el botón *Run* sobre el `main`. Cuando tus proyectos crezcan (con librerías externas, pruebas, etc.), se usan **herramientas de construcción** como **Maven** o **Gradle**, que se encargan de compilar, empaquetar y descargar dependencias automáticamente.

#### Paquetes

Un **paquete** agrupa clases relacionadas en una carpeta, como los directorios agrupan ficheros. Evita choques de nombres y organiza proyectos grandes. Ya has usado paquetes de Java: `java.util` (`Scanner`, `ArrayList`), `java.io` (`File`).

```text
src/
└── com/miempresa/biblioteca/
    ├── modelo/
    │   ├── Libro.java           ← package com.miempresa.biblioteca.modelo;
    │   └── Socio.java
    └── Main.java                ← package com.miempresa.biblioteca;
```

- La primera línea de cada archivo declara su paquete: `package com.miempresa.biblioteca.modelo;`
- La estructura de carpetas **debe coincidir** con el nombre del paquete.
- Para usar una clase de **otro paquete** hay que importarla: `import com.miempresa.biblioteca.modelo.Libro;`

Para tus primeros proyectos puedes **no usar paquetes** (todo en la misma carpeta). Úsalos cuando el proyecto empiece a tener decenas de clases.

#### Los cuatro niveles de visibilidad

| Modificador | Misma clase | Mismo paquete | Subclase (otro paquete) | Resto |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(ninguno)* | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

> **💡 Consejo:** empieza siempre por **lo más restrictivo** (`private`) y **abre solo lo que haga falta**. Cada elemento `public` es una promesa que no podrás cambiar sin afectar a otros.

#### Diseñar un proyecto OO paso a paso

Vamos a aplicar **todo el proceso** (tema 1) a un ejemplo con varias clases.

##### 1. Requerimientos

*"Una biblioteca tiene libros. Se pueden añadir libros al catálogo (con su código, título y autor). Un libro puede estar disponible o prestado. Se puede prestar un libro si está disponible, y devolverlo. Se puede listar los libros disponibles. No puede haber dos libros con el mismo código."*

##### 2. Encontrar las clases

Subraya los **sustantivos** (candidatos a clases/atributos) y los **verbos** (candidatos a métodos):

- Sustantivos: **biblioteca**, **libro** (código, título, autor, disponible), catálogo.
- Verbos: añadir, prestar, devolver, listar.

Clases: `Libro` y `Biblioteca`. Relación: una `Biblioteca` **está compuesta** por **0..\*** `Libro` (composición: el catálogo no se entiende sin ella).

##### 3. Diagrama UML

```text
┌──────────────────────────┐ 1       0..* ┌────────────────────────────┐
│        Biblioteca        ◆─────────────│           Libro            │
├──────────────────────────┤              ├────────────────────────────┤
│ - catalogo: ArrayList    │              │ - codigo: String           │
├──────────────────────────┤              │ - titulo: String           │
│ + anadir(titulo, ...)    │              │ - autor: String            │
│ + prestar(codigo)        │              │ - prestado: boolean        │
│ + devolver(codigo)       │              ├────────────────────────────┤
│ + listarDisponibles()    │              │ + prestar() / devolver()   │
└──────────────────────────┘              │ + isPrestado(): boolean    │
                                          └────────────────────────────┘

   (-  privado      +  público)
```

##### 4. Código

Cada clase, en su archivo. Primero `Libro`, con sus datos encapsulados y una pequeña **regla de negocio** (no se puede prestar dos veces):

```java
// biblioteca/Libro.java
public class Libro {

    private String codigo;
    private String titulo;
    private String autor;
    private boolean prestado;

    public Libro(String codigo, String titulo, String autor) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.prestado = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void prestar() {
        if (prestado) {
            throw new IllegalStateException("El libro '" + titulo + "' ya está prestado");
        }
        prestado = true;
    }

    public void devolver() {
        prestado = false;
    }

    @Override
    public String toString() {
        return "[" + codigo + "] " + titulo + " (" + autor + ")" + (prestado ? " - PRESTADO" : "");
    }
}
```

`Biblioteca` guarda los libros (composición) y **decide qué hacer** con ellos:

```java
// biblioteca/Biblioteca.java
import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Libro> catalogo = new ArrayList<Libro>();

    private Libro buscar(String codigo) {                 // método privado: ayuda interna
        Libro encontrado = null;
        for (int i = 0; i < catalogo.size() && encontrado == null; i++) {
            if (catalogo.get(i).getCodigo().equals(codigo)) {
                encontrado = catalogo.get(i);
            }
        }
        return encontrado;
    }

    public void anadir(String codigo, String titulo, String autor) {
        if (buscar(codigo) != null) {
            throw new IllegalArgumentException("Ya existe un libro con el código " + codigo);
        }
        catalogo.add(new Libro(codigo, titulo, autor));    // la biblioteca CREA sus libros
    }

    public void prestar(String codigo) {
        Libro libro = buscar(codigo);
        if (libro == null) {
            throw new IllegalArgumentException("No existe el libro " + codigo);
        }
        libro.prestar();
    }

    public void devolver(String codigo) {
        Libro libro = buscar(codigo);
        if (libro == null) {
            throw new IllegalArgumentException("No existe el libro " + codigo);
        }
        libro.devolver();
    }

    public void listarDisponibles() {
        for (Libro libro : catalogo) {
            if (!libro.isPrestado()) {
                System.out.println(libro);
            }
        }
    }
}
```

Y un `Main` que **se lee como el índice del programa** (tema 8), manejando los errores con excepciones (tema 13):

```java
// biblioteca/Main.java
public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.anadir("L1", "El Quijote", "Cervantes");
        biblioteca.anadir("L2", "Rayuela", "Cortázar");
        biblioteca.anadir("L3", "Platero y yo", "Jiménez");

        System.out.println("--- Disponibles ---");
        biblioteca.listarDisponibles();

        biblioteca.prestar("L2");
        try {
            biblioteca.prestar("L2");                       // ya prestado
        } catch (IllegalStateException e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println("--- Tras prestar L2 ---");
        biblioteca.listarDisponibles();

        biblioteca.devolver("L2");
        System.out.println("--- Tras devolver L2 ---");
        biblioteca.listarDisponibles();
    }

}
```

Para ejecutarlo: `cd biblioteca` y `java Main.java`.

##### 5. Pruebas y mejoras

Casos a probar: prestar un libro inexistente, añadir un código repetido, prestar dos veces, listar con el catálogo vacío. **Mejoras para practicar:**

- Añadir una clase `Socio` y que cada préstamo sepa **quién** tiene el libro (¿asociación o uso?).
- Leer y guardar el catálogo en un **fichero** (tema 14).
- Un menú interactivo con `Scanner` en el `Main`.
- Distinguir `Libro` de `Revista` con **herencia** o una **interfaz** `Prestable` (tema 21).

#### Repaso: los conceptos clave de la POO

| Concepto | En una frase | Tema |
|---|---|---|
| **Abstracción** | Modelar solo lo relevante para el programa | 16 |
| **Encapsulación** | Ocultar los datos y exponer solo una interfaz | 17 |
| **Modularidad** | Dividir en módulos cohesionados y poco acoplados | 22 |
| **Herencia** | Especializar una clase reutilizando otra ("es un") | 20 |
| **Polimorfismo** | La misma llamada, comportamientos distintos según el objeto | 21 |

#### Cierre de la masterclass

Has recorrido el camino completo: desde **pensar un algoritmo** hasta **diseñar un programa con varias clases** que colaboran. Lo que sigue es lo más importante: **practicar**. Programa pequeños proyectos propios (una agenda, un juego, un gestor de gastos), equivócate, depura y vuelve a empezar. Así se aprende a programar.

#### Resumen

- **Modularidad**: dividir en módulos con **alta cohesión** y **bajo acoplamiento**.
- **Una clase por archivo**, con el mismo nombre; los **paquetes** agrupan clases relacionadas.
- Visibilidad: `private` < *(ninguno)* < `protected` < `public`; empieza por lo más restrictivo.
- Proceso de diseño: requerimientos → **clases** (sustantivos) y **métodos** (verbos) → **UML** → código → pruebas.
- La POO se apoya en **abstracción, encapsulación, modularidad, herencia y polimorfismo**.

#### Ejercicios

En esta misma carpeta tienes **5 mini-proyectos** independientes (`Ejercicio01.java` … `Ejercicio05.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** cada ejercicio es un **mini-proyecto** con varias clases. Antes de escribir código, haz un pequeño diagrama (qué clases hay y qué se dicen entre ellas) como vimos en el tema. Programa y prueba **clase a clase**, no todo de golpe: `java Pruebas.java 3` te enseña solo ese proyecto.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.


---


## Apéndice: qué se ha adaptado respecto al libro original

El libro de partida es *Programación 2* (Universidad de Alicante), escrito para C++. Esta masterclass mantiene su orden pedagógico y sus ideas, pero cambia el lenguaje y quita lo que en Java moderno no hace falta. Este apéndice sirve para saber **qué pasó con cada parte del original**.

### Contenido del libro que se ha eliminado

| Contenido original (C++) | Por qué no está |
|---|---|
| Memoria dinámica, punteros, `new`/`delete`, zonas de memoria (Tema 4) | Java gestiona la memoria solo (recolector de basura). Solo conservamos la idea de **referencia**. |
| Compilación con `g++`, opciones `-Wall -g -o`, enlazado, `make` y *makefiles* | Se ejecuta con `java Archivo.java`. Los gestores de proyectos (Maven, Gradle) quedan para más adelante. |
| Depuradores Valgrind y GDB | Se sustituyen por el depurador del IDE y por *prints* de depuración (tema 15). |
| Ficheros de cabecera `.h`, prototipos de funciones, `#include`, `using namespace` | Java no tiene cabeceras: una clase = un archivo, y el orden de los métodos da igual. |
| `typedef`, `struct`, `unsigned`, `size_t` | Java no los tiene. Los registros pasan a ser clases (tema 16). |
| Cadenas estilo C (`char[]`, `strlen`, `strcpy`, `\0`) | Solo existe `String`. |
| Ficheros binarios y posición en el fichero | Se cubren solo los ficheros de texto, que son los más útiles al empezar. |
| Paso por referencia (`&`), `const` en parámetros | En Java los tipos básicos siempre se pasan por valor y los objetos mediante su referencia. |
| Destructores, operador de asignación, métodos `const`, funciones `inline` | No existen o no son necesarios en Java. |
| Funciones amigas (`friend`) y sobrecarga de `<<` y `>>` | Se sustituyen por `toString()` y por `getters` (temas 17 y 18). |
| Herencia múltiple | Java solo permite heredar de una clase, pero se pueden implementar varias interfaces. |
| Variables globales (prohibidas en el libro) | Java no tiene variables globales. La lección sobre los efectos colaterales se conserva en el tema 8. |

### Equivalencias principales C++ → Java

| C++ | Java |
|---|---|
| `cout << x << endl;` | `System.out.println(x);` |
| `cin >> n;` | `int n = teclado.nextInt();` (con `Scanner`) |
| `string` | `String` (inmutable) |
| `vector<int>` | `ArrayList<Integer>` |
| `s.find("x")` → `string::npos` | `s.indexOf("x")` → `-1` |
| `s.substr(pos, tam)` | `s.substring(inicio, fin)` (**¡cambia el significado del segundo parámetro!**) |
| `stoi(s)` | `Integer.parseInt(s)` |
| `ifstream` / `ofstream` | `Scanner` + `File` / `PrintWriter` |
| `try { } catch(...) { }` | `try { } catch (Exception e) { }` |
| `enum colores {...}` | `enum Colores {...}` (más estricto: no se convierte a entero) |
| `argv[0]` es el nombre del programa | `args[0]` es el **primer argumento** |
| `class A : public B` | `class A extends B` |
| `Animal *a = new Perro;` | `Animal a = new Perro();` |
| `static const int X = 5;` | `static final int X = 5;` |

### Contenido nuevo que no estaba en el libro

Estos temas se añaden porque en Java son parte esencial del lenguaje o porque ayudan a quien empieza desde cero:

- **Tema 1 y 15:** estrategias de pensamiento lógico (pseudocódigo, trazas, casos de prueba, resolución de un problema de principio a fin).
- **Tema 7:** patrones típicos de bucles (contador, acumulador, bandera, máximo y mínimo, centinela).
- **Tema 11:** `ArrayList` en profundidad y una introducción a `HashMap`.
- **Tema 12:** enumerados como tema propio.
- **Tema 21:** polimorfismo en la práctica, clases abstractas e interfaces.
- **Tema 22:** diseño de un proyecto con varias clases y paquetes.
