<!-- resumen: Encontrar y arreglar errores, probar tus programas y resolver un problema de principio a fin. -->
# Tema 15: Depurar, probar y resolver problemas

> **🎯 En este tema aprenderás:**
>
> - A encontrar un error con una estrategia, en vez de a ciegas.
> - A depurar con `println` y con el depurador del editor.
> - A probar tus métodos con casos de prueba automáticos sencillos.
> - A resolver un problema completo siguiendo todo el proceso, de los requerimientos a las pruebas.
> - Un resumen de las buenas prácticas de la Parte 1.

Este tema cierra la primera parte. Reúne todo lo anterior en una forma de trabajar: **cómo enfrentarte a un problema, cómo comprobar que tu solución funciona y qué hacer cuando no funciona**.

## Depurar: encontrar un bug

Al error de un programa se le llama **bug** ("bicho", "insecto"). El término viene de 1947: una polilla se coló en un circuito de uno de los primeros ordenadores y provocó fallos; cuando la encontraron, la pegaron con cinta en el cuaderno de incidencias y anotaron: *"First actual case of bug being found"* (primer caso real de un bicho encontrado). **Depurar** (*debugging*) es el proceso de encontrar y eliminar esos bichos.

### Estrategia general

Cuando algo no funciona, **no cambies cosas al azar**. Sigue este orden:

1. **Reproduce el error** de forma fiable: ¿con qué datos ocurre? ¿Siempre?
2. **Lee el mensaje** si hay excepción (tema 13): tipo, motivo y línea.
3. **Acota dónde está el problema**: ¿antes de qué línea todo va bien?
4. **Formula una hipótesis** ("creo que `i` vale 5 cuando debería valer 4") y **compruébala**.
5. **Corrige una cosa cada vez** y vuelve a probar.

> **💡 Consejo:** explica el problema, en voz alta, a un compañero (o a un patito de goma). Muchas veces, al contarlo, **encuentras el error tú solo**. Es un método de depuración con nombre propio: *rubber duck debugging*.

### Técnica 1: mostrar valores con `println`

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

### Técnica 2: el depurador del editor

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

## Probar: ¿funciona en todos los casos?

Como vimos en el tema 1, que el programa funcione con **un ejemplo** no significa que sea correcto. Hay que pensar en **todos los casos**: normales, límite, extremos e inválidos.

### Pruebas automáticas muy sencillas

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

### Probar con entrada desde fichero

Para programas que leen del teclado, no tienes por qué escribir los datos cada vez. Guárdalos en un fichero y redirige la entrada (tema 5):

```bash
java Programa.java < prueba1.txt
java Programa.java < prueba2.txt > resultado2.txt
```

## Caso práctico completo: adivina el número

Vamos a resolver un problema **de principio a fin**, aplicando todo el método.

### 1. Requerimientos

*"El ordenador piensa un número secreto entre 1 y 100. El usuario intenta adivinarlo. Tras cada intento, el programa dice si el número secreto es **mayor** o **menor**. Al acertar, se muestra el número de intentos."*

Preguntas a decidir: ¿qué pasa si el usuario escribe un texto o un número fuera de rango? → Mostraremos un error y **no contará como intento**.

### 2. Diseño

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

### 3. Código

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

### 4. Pruebas

| Caso | Entrada | Esperado |
|---|---|---|
| Normal | un número menor/mayor que el secreto | indica "MAYOR"/"MENOR" |
| Límite | `1` y `100` | los acepta |
| Fuera de rango | `0`, `101`, `-5` | error, no cuenta intento |
| Texto | `hola`, `3.5`, (vacío) | error, no se rompe |
| Acierto a la primera | el número secreto | "¡Acertaste en 1 intentos!" |

> **🧠 Piensa:** el programa dice "1 intentos". ¿Cómo lo mejorarías? ¿Y cómo harías que el usuario tenga un **máximo de 7 intentos**? Pista: cambia la condición del `do-while`. Modifica el programa y pruébalo.

## Checklist de buenas prácticas (Parte 1)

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

## Resumen

- **Depurar** es encontrar la causa de un error con método: reproducir, acotar, hipótesis, corregir.
- Dos herramientas: **`println` temporales** y el **depurador** del editor (puntos de interrupción, paso a paso).
- **Probar** es pensar en casos normales, límite, extremos e inválidos; un método `comprobar` sirve para automatizarlo.
- Un problema se resuelve siguiendo siempre **requerimientos → diseño → código → pruebas**.

¡Enhorabuena! Ya sabes **programar**. En la Parte 2 aprenderás a organizar programas grandes mediante clases y objetos.

## Ejercicios

En esta misma carpeta tienes **13 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio13.java`) para practicar la depuración: cada archivo explica **qué debería hacer** el método y trae una versión **con un error** que tienes que encontrar y corregir.

> **💡 Consejo:** en este tema **el código ya está escrito, pero tiene un error**. Tu trabajo es el de un detective: ejecuta las pruebas, mira **qué valores fallan**, deduce dónde está el fallo y arréglalo. Los símbolos `✘`, `!` y `∞` te dan pistas: respuesta equivocada, excepción y bucle infinito.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
