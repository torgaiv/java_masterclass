# Presentación

Este material es una **masterclass de programación en Java pensada para empezar desde cero**. Está adaptada a partir de los apuntes de *Programación 2* de la Universidad de Alicante (originalmente en C++), pero reescrita y simplificada: no necesitas saber nada de programación para seguirla.

## Cómo está organizada

El material avanza **de lo sencillo a lo complejo**, y cada tema se apoya en los anteriores:

- **Parte 1 · Fundamentos de programación (temas 1–15).** Aquí aprendes *a programar*: pensar un algoritmo, usar variables, tomar decisiones con condicionales, repetir con bucles, dividir el trabajo en métodos, guardar colecciones de datos, leer y escribir ficheros y encontrar tus propios errores. Casi todo lo que aprendas aquí sirve igual en cualquier otro lenguaje.
- **Parte 2 · Programación orientada a objetos (temas 16–22).** Con la base anterior, aprendes a organizar programas grandes en *clases* y *objetos*: encapsulación, relaciones, herencia, polimorfismo e interfaces.

La programación orientada a objetos va **al final a propósito**: es mucho más fácil de entender cuando ya dominas variables, condicionales, bucles y métodos.

## Cómo estudiar cada tema

1. **Lee la teoría** sin prisa y **escribe tú mismo cada ejemplo**. Copiar y pegar no sirve: tus dedos tienen que aprender.
2. **Ejecuta** el código y cambia cosas para ver qué pasa. Romper un programa a propósito es una de las mejores formas de entenderlo.
3. **Antes de ver la solución** de un bloque marcado con 🧠, piensa y prueba tu propia respuesta.
4. No avances al siguiente tema hasta que puedas **explicar con tus palabras** el actual.

## Convenciones del material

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

## Qué necesitas

- **Java (JDK) 22 o superior** instalado. Para comprobarlo: `java -version`.
- **Un editor de código.** Recomendado: Visual Studio Code con la extensión *Extension Pack for Java*, o IntelliJ IDEA Community. En VS Code, abre el curso con **Archivo → Abrir área de trabajo desde archivo…** → `masterclass.code-workspace`: así *Run Java* (clic derecho) ejecuta solo el ejercicio que tienes abierto, y sobre `Pruebas.java` prueba todos los de ese tema.
- Una **terminal** (en VS Code y en IntelliJ ya viene integrada).
