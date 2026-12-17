# ☕ Programación en Java desde cero

[![Licencia: CC BY-NC-SA 4.0](https://img.shields.io/badge/licencia-CC%20BY--NC--SA%204.0-lightgrey.svg)](LICENSE)
![Java 22+](https://img.shields.io/badge/Java-22%2B-orange.svg)
![Idioma: español](https://img.shields.io/badge/idioma-español-blue.svg)

Un curso completo para **aprender a programar en Java partiendo de cero**: 22 temas de teoría y **233 ejercicios con corrección automática**. No necesitas saber nada de programación para empezar.

- **Primero aprendes a programar** (variables, condiciones, bucles, métodos, arrays…) y, al final, la **programación orientada a objetos**.
- **Cada tema tiene su teoría** con ejemplos que funcionan y **sus ejercicios**, que se corrigen solos: escribes tu solución, ejecutas las pruebas y ves al momento qué está bien y qué falla.
- **Pensado para principiantes:** código explícito y sin atajos (sin `var`, lambdas ni *streams*), explicaciones paso a paso y avisos de los errores típicos.

---

## 🚀 Empezar en 5 minutos

1. **Instala Java 22 o superior** (el JDK, por ejemplo [Eclipse Temurin](https://adoptium.net/)). Para comprobarlo, en una terminal:
   ```bash
   java -version
   ```
2. **Instala [Visual Studio Code](https://code.visualstudio.com/)** con la extensión **Extension Pack for Java**.
3. **Descarga el curso:**
   ```bash
   git clone https://github.com/torgaiv/java_masterclass.git
   ```
   (o *Code → Download ZIP* en esta página y descomprímelo).
4. **Ábrelo en VS Code** con **Archivo → Abrir área de trabajo desde archivo…** y elige `masterclass.code-workspace`. Cada tema aparece como una carpeta.
5. **Empieza por el tema 01** y sigue en orden. En el tema 02 ya ejecutarás tus primeros programas.

> **💡 Importante:** abre siempre `masterclass.code-workspace` y no la carpeta entera. Así, **clic derecho → Run Java** ejecuta solo el archivo que tienes delante. Más detalles en [Trabajar con VS Code](#-trabajar-con-visual-studio-code).

---

## 📖 Cómo leer la teoría

Elige la forma que prefieras:

- **Aquí mismo, en GitHub:** pulsa cualquier tema del [temario](#-temario). Cada carpeta tiene un `teoria.md`.
- **En el navegador, con mejor formato:** abre [`index.html`](index.html) de tu copia del curso. Cada tema es una página `teoria.html` con el código coloreado y un índice lateral.
- **Todo en un solo documento:** [`docs/libro-java.md`](docs/libro-java.md).

---

## 📚 Temario

### Parte 1 · Fundamentos de programación

| # | Tema | Qué se aprende | Ejercicios |
|---|---|---|---|
| 01 | [Pensar como un programador](parte-1-fundamentos/01-pensar-como-programador/teoria.md) | algoritmos, pseudocódigo, trazas, casos de prueba | — |
| 02 | [Tu primer programa](parte-1-fundamentos/02-primer-programa/teoria.md) | `main`, ejecutar, comentarios, tipos de errores | 2 (+ 8 ejemplos resueltos) |
| 03 | [Variables y tipos](parte-1-fundamentos/03-variables-y-tipos/teoria.md) | tipos, constantes, ámbito, casting | 13 |
| 04 | [Operadores y expresiones](parte-1-fundamentos/04-operadores-y-expresiones/teoria.md) | aritmética, lógica, cortocircuito, `Math` | 15 |
| 05 | [Entrada y salida](parte-1-fundamentos/05-entrada-y-salida/teoria.md) | `println`, `printf`, `Scanner` | 12 |
| 06 | [Condicionales](parte-1-fundamentos/06-condicionales/teoria.md) | `if`, `else if`, `switch` | 13 |
| 07 | [Bucles](parte-1-fundamentos/07-bucles/teoria.md) | `while`, `do-while`, `for`, patrones | 18 |
| 08 | [Métodos](parte-1-fundamentos/08-metodos/teoria.md) | parámetros, retorno, sobrecarga | 12 |
| 09 | [Arrays y matrices](parte-1-fundamentos/09-arrays/teoria.md) | arrays, matrices, argumentos del programa | 16 |
| 10 | [Strings](parte-1-fundamentos/10-strings/teoria.md) | métodos de `String`, `equals`, conversiones | 15 |
| 11 | [Listas](parte-1-fundamentos/11-listas/teoria.md) | `ArrayList`, `HashMap` | 15 |
| 12 | [Enumerados](parte-1-fundamentos/12-enumerados/teoria.md) | `enum` | 8 |
| 13 | [Errores y excepciones](parte-1-fundamentos/13-errores-y-excepciones/teoria.md) | `try/catch`, `throw` | 10 |
| 14 | [Ficheros](parte-1-fundamentos/14-ficheros/teoria.md) | leer y escribir texto | 11 |
| 15 | [Depurar y probar](parte-1-fundamentos/15-depurar-y-probar/teoria.md) | depuración, pruebas, caso práctico | 13 |

### Parte 2 · Programación orientada a objetos

| # | Tema | Qué se aprende | Ejercicios |
|---|---|---|---|
| 16 | [Clases y objetos](parte-2-poo/16-clases-y-objetos/teoria.md) | clase, objeto, referencias, UML | 11 |
| 17 | [Encapsulación y constructores](parte-2-poo/17-encapsulacion-y-constructores/teoria.md) | `private`, getters/setters, constructores | 8 |
| 18 | [`static`, `toString` y `equals`](parte-2-poo/18-static-y-metodos-de-objeto/teoria.md) | miembros de clase, igualdad, `record` | 11 |
| 19 | [Relaciones entre clases](parte-2-poo/19-relaciones-entre-clases/teoria.md) | asociación, agregación, composición, uso | 7 |
| 20 | [Herencia](parte-2-poo/20-herencia/teoria.md) | `extends`, `super`, `@Override` | 9 |
| 21 | [Polimorfismo, abstractas e interfaces](parte-2-poo/21-polimorfismo-abstractas-interfaces/teoria.md) | polimorfismo, `abstract`, `interface` | 9 |
| 22 | [Diseño modular y proyecto](parte-2-poo/22-diseno-modular/teoria.md) | paquetes, modularidad, proyecto guiado | 5 |
| | | **Total** | **233** |

Las secciones marcadas con 🚀 son **ampliaciones** opcionales (como `switch` con flechas o `record`): puedes saltártelas la primera vez.

---

## ✍️ Cómo se practica

En la carpeta de cada tema, a partir del 02, hay:

| Archivo | Para qué sirve |
|---|---|
| `Ejercicio01.java`, `Ejercicio02.java`… | Un ejercicio por archivo, **independientes** entre sí. Arriba, en un comentario, tienes el enunciado, ejemplos y una pista; abajo, el hueco donde escribes tu solución. |
| `Pruebas.java` | Comprueba tus ejercicios y te dice cuáles están bien, cuáles fallan y por qué. |
| `Motor.java` | Lo que hace funcionar las pruebas. No hace falta tocarlo. |
| `Ejemplo01.java`… (solo en el tema 02) | Programas **ya resueltos** para ejecutar y modificar antes de empezar. |

### Paso a paso

1. Abre un ejercicio y lee el enunciado.
2. Borra la línea `throw new UnsupportedOperationException("EJERCICIO SIN HACER: …");` y escribe tu código en su lugar.
3. Pruébalo a mano: **clic derecho → Run Java** ejecuta el `main` del ejercicio.
4. Corrígelo: **clic derecho en `Pruebas.java` → Run Java** prueba todos los ejercicios del tema.

También se puede hacer todo desde la terminal, abierta en la carpeta del tema:

```bash
java Ejercicio03.java        # ejecuta el ejercicio 3
java Pruebas.java            # prueba todos los ejercicios del tema
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
java Pruebas.java 3 5 8      # prueba solo esos ejercicios
```

Así se ve el resultado. En este caso, el ejercicio 2 falla porque falta el signo `¡`:

```text
 ╔════════════════════════════════════════════════════════════════╗
 ║  PRUEBAS · TEMA 2 · TU PRIMER PROGRAMA                         ║
 ╚════════════════════════════════════════════════════════════════╝

  ✔  Ejercicio 01 · Tu propio saludo ................ ██████████ 1/1
  ✘  Ejercicio 02 · Tres líneas ..................... ░░░░░░░░░░ 0/1
       ↳ Al ejecutar el programa  →  debía imprimir "Me llamo Java\nEstoy aprendiendo a programar\n¡Allá voy!" pero imprime "Me llamo Java\nEstoy aprendiendo a programar\nAllá voy!"

  ──────────────────────────────────────────────────────────────────
  Progreso  ███████████████░░░░░░░░░░░░░░░  50%   (1 de 2 ejercicios)
  ✔ 1 superados   ✘ 1 con fallos   ! 0 con error   ○ 0 pendientes
```

| Símbolo | Significa |
|---|---|
| ✔ | Superado: todas las comprobaciones son correctas. |
| ✘ | Hay fallos: debajo ves qué valor se esperaba y cuál ha salido. |
| ! | Error: no compila o se rompe al ejecutarse (te dice la línea). |
| ∞ | Tarda demasiado: probablemente un bucle infinito. |
| ○ | Pendiente: todavía no lo has hecho. |

Cada ejercicio se compila y se prueba **por separado**: un error de sintaxis o un bucle infinito en uno no afecta a los demás. Los ejercicios llevan una dificultad de ★☆☆☆☆ a ★★★★★.

### Tipos de ejercicio

- **Primeros programas** (tema 02): escribir `System.out.println` dentro del `main`, casi copiando los ejemplos resueltos.
- **Completar un método** (temas 03–14): el esqueleto trae el método vacío y tú escribes lo de dentro.
- **Encontrar el error** (tema 15): el código ya está escrito pero falla; hay que depurarlo.
- **Escribir clases** (temas 16–22): escribes tus propias clases y las pruebas las crean y usan por su nombre.

> **📌 Sin soluciones:** el repositorio no incluye las soluciones de los ejercicios. Las pruebas son tu corrector: si están en verde, tu solución es buena.

---

## 💻 Trabajar con Visual Studio Code

Abre el curso con **Archivo → Abrir área de trabajo desde archivo…** → `masterclass.code-workspace`. Si abres la carpeta del curso, VS Code te ofrecerá abrir el área de trabajo con un botón. Cada tema aparece como una carpeta independiente, y así:

- **Clic derecho → Run Java** en un `EjercicioNN.java` ejecuta **solo ese ejercicio**.
- **Clic derecho → Run Java** en `Pruebas.java` prueba **todos los ejercicios de esa carpeta**.

¿Por qué no abrir la carpeta entera? Porque todos los temas tienen un `Ejercicio01`, un `Pruebas`… y VS Code los mezclaría: «Run Java» podría ejecutar el ejercicio de otro tema. Por la misma razón, dentro de un tema no hay dos clases con el mismo nombre. Si copias ejemplos de la teoría para probarlos, guárdalos fuera de las carpetas de los temas.

---

## 🗂️ Estructura del repositorio

```text
java_masterclass/
├── README.md
├── masterclass.code-workspace     ← ábrelo con VS Code
├── index.html                     ← portada para leer el curso en el navegador
├── parte-1-fundamentos/
│   ├── 01-pensar-como-programador/
│   │   ├── teoria.md              ← la teoría (se lee en GitHub)
│   │   └── teoria.html            ← la misma teoría, para el navegador
│   ├── 02-primer-programa/        ← + Ejemplo01…08, Ejercicio01…02, Pruebas, Motor
│   └── …                          ← hasta el 15, cada uno con sus ejercicios
├── parte-2-poo/                   ← temas 16 a 22
├── docs/
│   ├── prefacio.md
│   ├── libro-java.md              ← todo el curso en un único documento
│   └── apendice-adaptacion.md     ← qué cambia respecto al libro original
└── herramientas/                  ← generador del HTML, verificador y motor de pruebas
```

---

## 🛠️ Para quien mantiene el curso

Los `teoria.md` son la **única fuente** de la teoría. Los `teoria.html`, `index.html` y `docs/libro-java.md` se generan con:

```bash
python3 -m venv .venv && .venv/bin/pip install markdown pygments   # solo la primera vez
.venv/bin/python herramientas/construir.py
```

Este mismo comando copia `herramientas/Motor.java` a cada carpeta que tiene `Pruebas.java`.

Para comprobar que **todos los programas de la teoría compilan** y que **ningún nombre de clase se repite dentro de un tema** (necesita `javac`):

```bash
python3 herramientas/verificar.py
```

Para añadir ejercicios a un tema:
- Crea el `EjercicioNN.java` siguiendo el formato de los demás.
- Añade su método `ejercicioNN()` con `@Titulo` en `Pruebas.java`.
- Usa nombres de clase que no existan ya en esa carpeta.

---

## 📜 Origen y licencia

Este curso es una **adaptación a Java**, simplificada y ampliada para principiantes, de los apuntes de **Programación 2 de la Universidad de Alicante** (originalmente en C++), de Antonio Pertusa, David Tomás, Carlos Pérez, Jaume Aragonés, Juan Antonio Pérez y Francisco Moreno. El libro original **no se incluye** en este repositorio. Qué se ha quitado y qué se ha cambiado está en el [apéndice de adaptación](docs/apendice-adaptacion.md).

El material de este repositorio se distribuye con la licencia [Creative Commons Atribución-NoComercial-CompartirIgual 4.0 Internacional (CC BY-NC-SA 4.0)](LICENSE): puedes compartirlo y adaptarlo citando la fuente, sin uso comercial y con la misma licencia.
