<!-- resumen: Leer y escribir ficheros de texto de forma segura. -->
# Tema 14: Ficheros de texto

> **🎯 En este tema aprenderás:**
>
> - Por qué hacen falta los ficheros y qué es el acceso secuencial.
> - A leer un fichero de texto línea a línea y palabra a palabra.
> - A escribir en un fichero, sobrescribiéndolo o añadiendo al final.
> - A gestionar los errores típicos (fichero inexistente) y a cerrar los ficheros con `try-with-resources`.

## Por qué necesitamos ficheros

Todos los datos con los que hemos trabajado hasta ahora viven en la **memoria RAM**. Es muy rápida, pero **volátil**: cuando el programa termina, los datos desaparecen. Si queremos que la lista de tareas, las notas de los alumnos o la partida guardada **sobrevivan**, hay que guardarlas en el **disco**, dentro de **ficheros**.

Un fichero de texto guarda la información como **secuencias de caracteres**, tal como se verían en pantalla (el número `19` se guarda como los caracteres `'1'` y `'9'`). Son ficheros de texto: el código fuente `.java` que escribes, una página web `.html`, un fichero de configuración o un `.csv`. Se pueden abrir con cualquier editor de texto.

El modo de acceso más habitual es el **acceso secuencial**: se lee o se escribe **en orden**, empezando por el principio y uno detrás de otro.

> **💡 Consejo:** hay otros ficheros, llamados *binarios* (imágenes, música, programas), que no son legibles como texto. No los veremos en esta masterclass.

## Dónde está mi fichero: las rutas

Cuando escribes `"datos.txt"`, Java lo busca en la **carpeta desde donde ejecutas el programa** (la carpeta de trabajo de tu terminal). Esa es una **ruta relativa**. También hay **rutas absolutas** (`/home/ana/datos.txt` o `C:\Users\ana\datos.txt`), pero hacen que tu programa solo funcione en tu ordenador: **prefiere rutas relativas**.

Para el resto del tema crea, junto a tu programa, un archivo llamado `datos.txt` con este contenido:

```text
hola 123 1024
mundo 43 23
```

## Leer un fichero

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

### `try-with-resources`: cerrar el fichero solo

Un fichero abierto es un **recurso** que hay que **cerrar** al terminar (si no, puede quedar bloqueado o perderse datos). Los paréntesis detrás del `try` (**`try (Scanner lector = ...)`**) hacen que Java **lo cierre automáticamente** al acabar el bloque, ocurra lo que ocurra. Úsalo siempre que abras un fichero.

### Los métodos de lectura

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

### Fichero de datos separados por comas (CSV)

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

### 🚀 Leer todo de golpe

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

## Escribir en un fichero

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

### Modos de apertura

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

## Ejemplo completo: guardar y cargar una lista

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

## Errores típicos

> **⚠️ Ojo:**
>
> - **`FileNotFoundException`:** el nombre está mal escrito, o ejecutas el programa desde otra carpeta. Muestra `new File("datos.txt").getAbsolutePath()` para ver dónde lo busca realmente.
> - **Sobrescribir sin querer:** usar `new FileWriter("x.txt")` en vez de `new FileWriter("x.txt", true)`.
> - **Leer con `nextInt()` un campo que no es un número:** `InputMismatchException`. Si el fichero no es fiable, lee líneas y convierte dentro de un `try/catch`.
> - **No cerrar el fichero:** con `try-with-resources` ya no ocurre.
> - **Tildes y `ñ` rotas:** guarda y lee siempre en **UTF-8**, la codificación estándar de los ficheros de texto. Las versiones modernas de Java ya la usan por defecto.

## Resumen

- Los ficheros permiten que los datos **sobrevivan** al programa. Se accede de forma **secuencial**.
- Lectura: `Scanner` + `File`, con `hasNextLine()`/`nextLine()` o `hasNext()`/`next()`; escritura: `PrintWriter` + `FileWriter`.
- Abrir un fichero puede fallar: hay que tratar `FileNotFoundException` / `IOException` con `try/catch`.
- **`try (recurso) { ... }`** (`try-with-resources`) cierra el fichero automáticamente.
- Escribir "desde cero" **borra** lo que hubiera; para **añadir**, `new FileWriter(nombre, true)`.
- Para formatos con separadores (CSV): lee la línea y trocéala con `split`.

## Ejercicios

En esta misma carpeta tienes **11 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio11.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** los métodos reciben la **ruta** del fichero como parámetro. Las pruebas crean ficheros temporales con el contenido que necesitan y después leen lo que ha escrito tu método, así que **no tienes que crear ningún fichero a mano** (puedes hacerlo para probar en la «zona libre»).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
