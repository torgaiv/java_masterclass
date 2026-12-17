# Apéndice: qué se ha adaptado respecto al libro original

El libro de partida es *Programación 2* (Universidad de Alicante), escrito para C++. Esta masterclass mantiene su orden pedagógico y sus ideas, pero cambia el lenguaje y quita lo que en Java moderno no hace falta. Este apéndice sirve para saber **qué pasó con cada parte del original**.

## Contenido del libro que se ha eliminado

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

## Equivalencias principales C++ → Java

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

## Contenido nuevo que no estaba en el libro

Estos temas se añaden porque en Java son parte esencial del lenguaje o porque ayudan a quien empieza desde cero:

- **Tema 1 y 15:** estrategias de pensamiento lógico (pseudocódigo, trazas, casos de prueba, resolución de un problema de principio a fin).
- **Tema 7:** patrones típicos de bucles (contador, acumulador, bandera, máximo y mínimo, centinela).
- **Tema 11:** `ArrayList` en profundidad y una introducción a `HashMap`.
- **Tema 12:** enumerados como tema propio.
- **Tema 21:** polimorfismo en la práctica, clases abstractas e interfaces.
- **Tema 22:** diseño de un proyecto con varias clases y paquetes.
