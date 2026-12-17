<!-- resumen: Tomar decisiones con if, else if, else y switch. -->
# Tema 6: Condicionales

> **🎯 En este tema aprenderás:**
>
> - A hacer que el programa tome decisiones con `if`, `else if` y `else`.
> - A combinar condiciones y evitar errores de lógica típicos.
> - A elegir entre varias opciones con `switch`.
> - A decidir cuándo usar `if` y cuándo `switch`.

Hasta ahora, nuestros programas ejecutaban siempre las mismas instrucciones, en el mismo orden. El **control de flujo** permite que el programa ejecute unas instrucciones **solo si se cumple una condición**.

## `if`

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

### `if` / `else`

Con `else` indicamos qué hacer **cuando la condición no se cumple**:

```java
if (nota >= 5) {
    System.out.println("Aprobado");
} else {
    System.out.println("Suspenso");
}
```

Solo se ejecuta **uno** de los dos bloques, nunca los dos ni ninguno.

### `else if`: varias opciones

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

### Reglas de estilo

- **Usa siempre llaves `{ }`**, aunque el bloque tenga una sola línea. Sin ellas, es muy fácil añadir una segunda línea creyendo que forma parte del `if` cuando en realidad no.
- Sangra (indenta) el contenido de cada bloque.
- Un `;` justo después del paréntesis (`if (x > 3);`) es un error: el `if` queda con un cuerpo vacío y el bloque siguiente **se ejecuta siempre**.

```java
if (edad >= 18) {
    System.out.println("Eres mayor de edad");
}
```

### Condiciones compuestas y anidadas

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

### Ejemplo para pensar: año bisiesto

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

### 🚀 El operador ternario

Para elegir entre **dos valores** según una condición existe una forma abreviada de `if/else`:

```java
String resultado = (nota >= 5) ? "Aprobado" : "Suspenso";
//                  condición     si true      si false
```

Úsalo solo para casos simples y cortos, como el de arriba.

## `switch`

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

### Agrupar casos (fall-through a propósito)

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

### 🚀 `switch` moderno (con flecha)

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

### ¿`if` o `switch`?

| Usa... | Cuando... |
|---|---|
| `if / else if` | comparas **rangos o condiciones complejas** (`nota < 5`, `edad >= 18 && ...`) |
| `switch` | comparas **una variable con valores concretos** (opciones de un menú, días, letras) |

## Ejemplo completo: calculadora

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

## Resumen

- `if (condicion) { }` ejecuta un bloque solo si la condición es `true`; `else` cubre el caso contrario.
- `else if` encadena varias opciones: se ejecuta **solo la primera** que se cumple, así que el orden importa.
- Usa siempre llaves y no pongas `;` tras el paréntesis del `if`.
- `switch` compara una variable con valores concretos; necesita `break` para no "caer" en el siguiente `case`.
- La forma con flecha (`->`) es más corta y no necesita `break`.
- `if` para rangos y condiciones; `switch` para opciones concretas.

## Ejercicios

En esta misma carpeta tienes **13 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio13.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
