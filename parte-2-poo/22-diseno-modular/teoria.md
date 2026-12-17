<!-- resumen: Organizar un proyecto con varias clases, archivos y paquetes, y diseñarlo antes de programarlo. -->
# Tema 22: Diseño modular y proyecto final

> **🎯 En este tema aprenderás:**
>
> - Qué es la modularidad, la cohesión y el acoplamiento.
> - A organizar un programa en varios archivos y paquetes.
> - Los cuatro niveles de visibilidad de Java.
> - A diseñar un programa orientado a objetos paso a paso, desde los requerimientos.
> - Los conceptos clave de la POO, a modo de repaso.

## Modularidad

La **modularidad** es la propiedad de **dividir una aplicación en partes más pequeñas (módulos) tan independientes como sea posible**. Generalmente, **cada clase es un módulo**, aunque clases muy relacionadas pueden vivir juntas.

Un buen diseño modular persigue dos cosas:

- **Alta cohesión:** cada módulo **hace una sola cosa** y todo lo que contiene está relacionado. (Una clase `Alumno` guarda datos de alumnos; no se encarga también de imprimir facturas.)
- **Bajo acoplamiento:** los módulos **dependen poco unos de otros**, y lo hacen a través de interfaces claras. Así, un cambio en una funcionalidad **afecta a pocas clases**, no a todo el programa.

> **📌 Importante:** esto es lo que hace la POO tan útil en proyectos grandes: puedes cambiar **cómo** funciona una clase por dentro sin tocar al resto (gracias a la encapsulación, tema 17).

## Una clase, un archivo

Hasta ahora metíamos varias clases en el mismo archivo para simplificar. En un proyecto real, la norma es:

- **Cada clase en su propio archivo**, con **el mismo nombre que la clase**: `Libro` → `Libro.java`.
- Dentro del archivo solo hay **una clase `public`**.
- Todos los archivos del proyecto suelen estar **en una misma carpeta** (o en carpetas por paquetes).

Una ventaja respecto a otros lenguajes: en Java **no hay archivos de cabecera**, ni prototipos, ni hace falta indicar el orden de compilación. Java averigua solo qué archivos necesita.

### Cómo se ejecuta un proyecto con varios archivos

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

## Paquetes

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

## Los cuatro niveles de visibilidad

| Modificador | Misma clase | Mismo paquete | Subclase (otro paquete) | Resto |
|---|---|---|---|---|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(ninguno)* | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

> **💡 Consejo:** empieza siempre por **lo más restrictivo** (`private`) y **abre solo lo que haga falta**. Cada elemento `public` es una promesa que no podrás cambiar sin afectar a otros.

## Diseñar un proyecto OO paso a paso

Vamos a aplicar **todo el proceso** (tema 1) a un ejemplo con varias clases.

### 1. Requerimientos

*"Una biblioteca tiene libros. Se pueden añadir libros al catálogo (con su código, título y autor). Un libro puede estar disponible o prestado. Se puede prestar un libro si está disponible, y devolverlo. Se puede listar los libros disponibles. No puede haber dos libros con el mismo código."*

### 2. Encontrar las clases

Subraya los **sustantivos** (candidatos a clases/atributos) y los **verbos** (candidatos a métodos):

- Sustantivos: **biblioteca**, **libro** (código, título, autor, disponible), catálogo.
- Verbos: añadir, prestar, devolver, listar.

Clases: `Libro` y `Biblioteca`. Relación: una `Biblioteca` **está compuesta** por **0..\*** `Libro` (composición: el catálogo no se entiende sin ella).

### 3. Diagrama UML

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

### 4. Código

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

### 5. Pruebas y mejoras

Casos a probar: prestar un libro inexistente, añadir un código repetido, prestar dos veces, listar con el catálogo vacío. **Mejoras para practicar:**

- Añadir una clase `Socio` y que cada préstamo sepa **quién** tiene el libro (¿asociación o uso?).
- Leer y guardar el catálogo en un **fichero** (tema 14).
- Un menú interactivo con `Scanner` en el `Main`.
- Distinguir `Libro` de `Revista` con **herencia** o una **interfaz** `Prestable` (tema 21).

## Repaso: los conceptos clave de la POO

| Concepto | En una frase | Tema |
|---|---|---|
| **Abstracción** | Modelar solo lo relevante para el programa | 16 |
| **Encapsulación** | Ocultar los datos y exponer solo una interfaz | 17 |
| **Modularidad** | Dividir en módulos cohesionados y poco acoplados | 22 |
| **Herencia** | Especializar una clase reutilizando otra ("es un") | 20 |
| **Polimorfismo** | La misma llamada, comportamientos distintos según el objeto | 21 |

## Cierre de la masterclass

Has recorrido el camino completo: desde **pensar un algoritmo** hasta **diseñar un programa con varias clases** que colaboran. Lo que sigue es lo más importante: **practicar**. Programa pequeños proyectos propios (una agenda, un juego, un gestor de gastos), equivócate, depura y vuelve a empezar. Así se aprende a programar.

## Resumen

- **Modularidad**: dividir en módulos con **alta cohesión** y **bajo acoplamiento**.
- **Una clase por archivo**, con el mismo nombre; los **paquetes** agrupan clases relacionadas.
- Visibilidad: `private` < *(ninguno)* < `protected` < `public`; empieza por lo más restrictivo.
- Proceso de diseño: requerimientos → **clases** (sustantivos) y **métodos** (verbos) → **UML** → código → pruebas.
- La POO se apoya en **abstracción, encapsulación, modularidad, herencia y polimorfismo**.

## Ejercicios

En esta misma carpeta tienes **5 mini-proyectos** independientes (`Ejercicio01.java` … `Ejercicio05.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** cada ejercicio es un **mini-proyecto** con varias clases. Antes de escribir código, haz un pequeño diagrama (qué clases hay y qué se dicen entre ellas) como vimos en el tema. Programa y prueba **clase a clase**, no todo de golpe: `java Pruebas.java 3` te enseña solo ese proyecto.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
