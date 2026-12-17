<!-- resumen: Qué es un algoritmo, las fases para crear un programa y cómo razonar una solución antes de escribir código. -->
# Tema 1: Pensar como un programador

> **🎯 En este tema aprenderás:**
>
> - Qué es un programa y qué es un algoritmo.
> - Las fases para construir un programa, de la idea a las pruebas.
> - A escribir una solución en pseudocódigo antes de tocar el teclado.
> - A "ejecutar a mano" un algoritmo con una tabla de traza.
> - A pensar en casos de prueba, incluidos los que hacen fallar tu programa.

Este tema no tiene casi código, y es **el más importante del curso**. Un programa no es más que una solución a un problema, escrita de forma que un ordenador pueda ejecutarla. Si no sabes resolver el problema, no hay lenguaje que te salve.

## Programa y algoritmo

Un **algoritmo** es una lista finita de pasos ordenados que resuelve un problema. Una receta de cocina es un algoritmo: ingredientes (datos de entrada), pasos (instrucciones) y un plato (resultado).

Un **programa** es un algoritmo escrito en un **lenguaje de programación** (en nuestro caso, Java) para que lo ejecute el ordenador. El ordenador es muy rápido pero muy literal: hace **exactamente** lo que le dices, no lo que querías decir.

> **📌 Importante:** programar es, sobre todo, **pensar**. Escribir el código es la parte fácil, y sale casi solo cuando el algoritmo está claro.

## Las fases para crear un programa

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

## 1. Requerimientos: ¿qué debe hacer?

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

## 2. Diseño: ¿cómo lo hago?

En la fase de diseño pensamos "cómo" lo vamos a resolver. Se hace mejor **en papel**, con tres preguntas:

1. **¿Qué datos tengo?** (entradas) Tres notas.
2. **¿Qué quiero obtener?** (salida) Su media.
3. **¿Qué pasos llevan de unos a otros?** (proceso) Sumar y dividir entre 3.

### Pseudocódigo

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

### Diagrama de flujo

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

### Dividir para vencer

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

## 3. Ejecutar a mano: la tabla de traza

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

## 4. Probar: los casos de prueba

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

## 5. Metodología recomendada

Un resumen de consejos que te ahorrarán muchas horas:

- **Estudia el problema** con detenimiento antes de buscar una solución.
- **Diseña el algoritmo en papel.** El papel y el lápiz son dos de las principales herramientas de un ingeniero.
- Haz **muchos métodos con poco código** (unas 30 líneas como máximo cada uno).
- **Evita el código repetido**: si copias y pegas un trozo de código, necesitas un método.
- El programa principal (`main`) debe leerse **como el índice de un libro**.
- **Escribe y prueba por partes**; no esperes a tener todo el programa para empezar a probar.
- Cuando algo falle, **no cambies cosas al azar**: entiende primero por qué falla (lo veremos en el tema 15).

## Resumen

- Un **algoritmo** es una lista de pasos que resuelve un problema; un **programa** es un algoritmo escrito en un lenguaje.
- Las fases son: requerimientos, diseño, código, corrección de errores, ejecución y pruebas, y se repiten en bucle.
- Se piensa con **pseudocódigo**, diagramas de flujo y **trazas** antes de escribir código.
- Todo algoritmo se construye con **secuencia, selección y repetición**.
- Probar es pensar en **casos normales, límite, extremos e inválidos**.
