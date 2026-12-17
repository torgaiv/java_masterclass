<!-- resumen: Qué son las clases y los objetos, atributos, métodos y referencias. -->
# Tema 16: Clases y objetos

> **🎯 En este tema aprenderás:**
>
> - Qué es el paradigma orientado a objetos y por qué se usa.
> - La diferencia entre **clase** y **objeto**.
> - A crear tus propias clases con **atributos** y **métodos**.
> - A crear objetos con `new` y a entender las **referencias** y `null`.
> - A representar una clase con un diagrama UML.

¡Empieza la Parte 2! Ya sabes programar con variables, condicionales, bucles, métodos, arrays y ficheros. Ahora vamos a organizar el código de una forma que permite crear programas grandes sin perderse: la **programación orientada a objetos** (POO).

## Dos formas de organizar un programa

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

## Clase y objeto

Una **clase** es **el molde** (o plano): define **qué características** (datos) y **qué comportamientos** (métodos) tendrán todos los objetos de ese tipo. Un **objeto** (o **instancia**) es **una pieza concreta fabricada con ese molde**.

| Clase (el molde) | Objetos (las piezas) |
|---|---|
| `Coche` | mi coche rojo, el coche azul de mi vecino |
| `Alumno` | Ana (dni 123, nota 8,5), Luis (dni 456, nota 6) |
| `String` | `"hola"`, `"adiós"` |

Todos los objetos de una clase tienen **los mismos atributos y métodos**, pero **valores distintos** en sus atributos.

- **Atributos** (o *campos*): las **variables** que guarda cada objeto. Son sus datos y definen su **estado**.
- **Métodos**: las **acciones** que sabe hacer. Son su **comportamiento**.

### Abstracción: decidir qué importa

Al diseñar una clase hay que decidir **qué datos y comportamientos son relevantes** para tu programa y **descartar el resto**. Esto se llama **abstracción**. La altura de un contribuyente no es importante para una aplicación de gestión de impuestos, pero sí puede serlo en una aplicación de dietética. No se modela "la realidad", sino **lo que necesita tu programa**.

## Del registro a la clase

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

## Objetos con comportamiento: métodos de instancia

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

## Referencias: qué hay realmente en la variable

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

### `null`: ninguna referencia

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

## Colecciones de objetos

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

## Representar una clase: UML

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

## Resumen

- La POO organiza el programa en **objetos** que juntan **datos (atributos)** y **comportamiento (métodos)**.
- Una **clase** es el molde; un **objeto** (instancia) es una pieza creada con `new`.
- Se accede a atributos y métodos con **`objeto.nombre`**.
- Las variables de tipo clase guardan **referencias**: `b = a` hace que ambas apunten al **mismo** objeto.
- `null` significa "sin objeto"; usarlo provoca `NullPointerException`.
- La **abstracción** consiste en modelar solo lo relevante para tu programa.
- **UML** dibuja las clases como cajas de nombre, atributos y métodos.

## Ejercicios

En esta misma carpeta tienes **11 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio11.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** a partir de este tema **escribes clases enteras**. En cada archivo encontrarás un hueco marcado con `TODO` (a veces con alguna clase ya escrita para que la uses). Las pruebas buscan tus clases, atributos y métodos **por su nombre exacto**: respeta mayúsculas y minúsculas tal y como pide el enunciado.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
