<!-- resumen: Operadores aritméticos, relacionales y lógicos, precedencia y la clase Math. -->
# Tema 4: Operadores y expresiones

> **🎯 En este tema aprenderás:**
>
> - A hacer cálculos con operadores aritméticos, incluida la división entera y el resto.
> - A usar `++`, `--` y las asignaciones compuestas.
> - A comparar valores y combinar condiciones con `&&`, `||` y `!`.
> - Qué es la evaluación en cortocircuito.
> - A usar la clase `Math` para cálculos habituales.

Una **expresión** es una combinación de **operandos** (valores o variables) y **operadores** (signos que realizan una operación) que se evalúa y da **un resultado**. Por ejemplo, en `10 + 12` los operandos son `10` y `12`, y el operador es `+`.

## Operadores aritméticos

| Operador | Operación | Ejemplo | Resultado |
|---|---|---|---|
| `+` | Suma | `5 + 2` | `7` |
| `-` | Resta | `5 - 2` | `3` |
| `*` | Multiplicación | `5 * 2` | `10` |
| `/` | División | `5 / 2` | `2` (¡ojo!) |
| `%` | Resto (módulo) | `5 % 2` | `1` |

### La división entera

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

### El operador resto `%`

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

### Dividir entre cero

- Con **enteros**, dividir entre cero **rompe el programa** (`ArithmeticException: / by zero`).
- Con **reales** no se rompe: da `Infinity` o `NaN` ("no es un número").

Por eso, siempre que un divisor pueda ser cero, **compruébalo antes** con un `if` (tema 6).

### Precedencia de los operadores

Igual que en matemáticas, `*`, `/` y `%` se calculan **antes** que `+` y `-`:

```java
int num = 2 + 3 * 2;       // 8, no 10: primero 3*2, luego 2+6
int num2 = (2 + 3) * 2;    // 10: los paréntesis mandan
```

> **💡 Consejo:** ante cualquier duda, **usa paréntesis**. No gastes energía en recordar la tabla de precedencia; hacen el código más claro. `(a + b) / 2` es siempre mejor que confiar en recordar el orden.

### Operaciones con `char`

Un `char` en operaciones aritméticas se convierte en su **código numérico** (la tabla Unicode: `'A'` = 65, `'a'` = 97, `'0'` = 48):

```java
int i = 'a' + 3;                // 100
char c = (char) ('A' + 3);      // 'D' (hay que hacer el casting a char)
```

## Asignaciones compuestas e incremento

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

### `++` y `--` antes o después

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

## Operadores relacionales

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

### No se encadenan comparaciones

En matemáticas escribimos `3 < x < 10`. En Java **no se puede**: hay que dividirlo en dos comparaciones unidas con `&&`:

```java
if (3 < x && x < 10) {
    // x está entre 3 y 10 (sin incluirlos)
}
```

## Operadores lógicos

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

### Evaluación en cortocircuito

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

## La clase `Math`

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

## Resumen

- `/` entre enteros da un **entero**; para decimales convierte un operando a `double`.
- `%` da el **resto** y sirve para saber si un número es par, múltiplo de otro, etc.
- Los operadores relacionales devuelven `boolean`; `=` guarda y `==` compara.
- `&&` (y), `||` (o) y `!` (no) combinan condiciones y **se evalúan en cortocircuito**.
- Usa **paréntesis** en caso de duda y no mezcles `++`/`--` con otras operaciones.
- `Math` te da raíz, potencia, valor absoluto, máximo, mínimo y redondeos.

## Ejercicios

En esta misma carpeta tienes **15 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio15.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** todavía no hemos estudiado los métodos (tema 8). Por ahora basta con saber que **los datos que necesitas llegan en los parámetros** del método y que `return` **devuelve la respuesta**. Tú solo escribes el código dentro, en el hueco marcado con `TODO`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
