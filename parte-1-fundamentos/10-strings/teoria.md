<!-- resumen: Trabajar con texto: la clase String, sus métodos, comparación y conversión entre texto y números. -->
# Tema 10: Cadenas de texto (`String`)

> **🎯 En este tema aprenderás:**
>
> - Qué es un `String` y por qué es inmutable.
> - Los métodos más importantes para manipular texto.
> - Por qué los textos se comparan con `equals` y **nunca con `==`**.
> - A recorrer un texto carácter a carácter y a separarlo en palabras.
> - A convertir entre texto y números.

La mayoría de los programas trabajan con **datos textuales**: mostrar un mensaje, leer el nombre de un cliente, procesar un fichero... En Java el texto se representa con la clase **`String`**.

> **💡 Consejo:** en el tema 3 dijimos que `String` no es un tipo primitivo, sino una **clase**. Una variable de tipo `String` es un **objeto**, y sus funciones se llaman **métodos**. Los objetos se explican a fondo en la Parte 2; por ahora, solo necesitas saber que se usan con un punto: `texto.length()`.

## Declarar y mostrar un `String`

```java
String vacio = "";                      // texto vacío (0 caracteres)
String saludo = "Hola";
String frase = "Hola a todo el mundo";
final String DESPEDIDA = "Adiós";       // constante

System.out.println(frase);
```

Los textos se unen (**concatenan**) con `+`:

```java
String cad1 = "Hola";
String cad2 = "mundo";
String cad3 = cad1 + ", " + cad2 + "!";     // "Hola, mundo!"
String conNumero = "Tengo " + 25 + " años"; // "Tengo 25 años"
```

Cada carácter ocupa una **posición**, y se empieza a contar desde **0**:

```text
   H   o   l   a       m   u   n   d   o
   0   1   2   3   4   5   6   7   8   9
```

## `String` es inmutable

Una vez creado, un `String` **no se puede modificar**. Todos los métodos que parecen "cambiarlo" en realidad **devuelven un `String` nuevo** y dejan el original intacto. Si quieres quedarte con el cambio, tienes que **asignar el resultado**:

```java
// Inmutable.java
public class Inmutable {

    public static void main(String[] args) {
        String texto = "hola";

        texto.toUpperCase();                    // ¡No hace nada visible! El resultado se pierde
        System.out.println(texto);              // hola

        texto = texto.toUpperCase();            // ahora sí: guardamos el nuevo String
        System.out.println(texto);              // HOLA
    }

}
```

> **⚠️ Ojo:** olvidar asignar el resultado es un error clásico. Ningún método de `String` modifica el texto original.

## Comparar textos: `equals`, no `==`

> **📌 Importante:** para comparar dos `String` hay que usar **`equals`**. El operador `==` **no compara el contenido**, sino si son *el mismo objeto*, y puede dar resultados incorrectos.

```java
// CompararTextos.java
import java.util.Scanner;

public class CompararTextos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("¿Cuál es la capital de Francia? ");
        String respuesta = teclado.nextLine();

        if (respuesta.equals("París")) {                    // ✅ correcto
            System.out.println("¡Correcto!");
        }
        if (respuesta.equalsIgnoreCase("paris")) {          // ignora mayúsculas/minúsculas
            System.out.println("Casi: te faltó la tilde, pero vale");
        }
        // if (respuesta == "París") { ... }                // ❌ NUNCA: no compara el contenido

        teclado.close();
    }

}
```

Para **ordenar alfabéticamente** se usa `compareTo`, que devuelve un entero:

| Resultado de `a.compareTo(b)` | Significa |
|---|---|
| `0` | `a` y `b` son iguales |
| un número **negativo** | `a` va **antes** que `b` |
| un número **positivo** | `a` va **después** que `b` |

```java
String a = "casa";
String b = "perro";

if (a.compareTo(b) < 0) {
    System.out.println(a + " va antes que " + b);
} else if (a.compareTo(b) > 0) {
    System.out.println(a + " va después que " + b);
} else {
    System.out.println("Son iguales");
}
```

(Las mayúsculas van **antes** que las minúsculas en la ordenación. `"Zorro".compareTo("abeja")` es negativo.)

## Métodos principales

Con `texto = "Hay una taza en esta cocina con tazas"`:

| Método | Qué hace | Ejemplo |
|---|---|---|
| `length()` | número de caracteres | `"hola".length()` → `4` |
| `charAt(i)` | el carácter en la posición `i` | `"hola".charAt(1)` → `'o'` |
| `isEmpty()` | ¿no tiene caracteres? | `"".isEmpty()` → `true` |
| `indexOf(x)` | posición de la **primera** aparición de `x`, o **`-1`** si no está | `texto.indexOf("taza")` → `8` |
| `indexOf(x, desde)` | igual, empezando a buscar en `desde` | `texto.indexOf("taza", 9)` → `32` |
| `lastIndexOf(x)` | posición de la **última** aparición | `"hola".lastIndexOf('a')` → `3` |
| `contains(x)` | ¿contiene el texto `x`? | `"hola".contains("ol")` → `true` |
| `startsWith(x)` / `endsWith(x)` | ¿empieza / termina por `x`? | `"hola".startsWith("ho")` → `true` |
| `substring(ini, fin)` | trozo desde `ini` **hasta `fin` sin incluirlo** | `"hola mundo".substring(2, 6)` → `"la m"` |
| `substring(ini)` | trozo desde `ini` hasta el final | `"hola mundo".substring(5)` → `"mundo"` |
| `replace(a, b)` | cambia **todas** las apariciones de `a` por `b` | `"casa".replace("a", "o")` → `"coso"` |
| `toUpperCase()` / `toLowerCase()` | pasa a mayúsculas / minúsculas | `"Hola".toUpperCase()` → `"HOLA"` |
| `trim()` / `strip()` | quita espacios al principio y al final | `"  hola ".trim()` → `"hola"` |
| `repeat(n)` | repite el texto `n` veces | `"ab".repeat(3)` → `"ababab"` |
| `split(sep)` | trocea en un array de `String` | `"a b c".split(" ")` → `{"a","b","c"}` |

> **⚠️ Ojo con `substring`:** el **segundo** parámetro es la posición **final (no incluida)**, no la cantidad de caracteres. `"hola mundo".substring(2, 6)` toma las posiciones 2, 3, 4 y 5. Su longitud es `fin - ini`.

> **⚠️ Ojo con `charAt` y `substring`:** si usas una posición que no existe (`"hola".charAt(10)`), el programa se rompe con una `StringIndexOutOfBoundsException`. Comprueba siempre contra `length()`.

### Quitar, insertar y reemplazar

Como un `String` es inmutable, "borrar" o "insertar" significa **construir uno nuevo** combinando trozos:

```java
// Modificar.java
public class Modificar {

    public static void main(String[] args) {
        String cad = "Hola a todo el mundo";

        // Quitar los caracteres de la posición 4 a la 13 (nos quedamos con el trozo antes y el de después)
        String sinTrozo = cad.substring(0, 4) + cad.substring(14);
        System.out.println(sinTrozo);                   // Hola mundo

        // Reemplazar "todo el" por "vosotros"
        String reemplazado = cad.replace("todo el", "vosotros");
        System.out.println(reemplazado);                // Hola a vosotros mundo

        // Insertar "querido " antes de "mundo"
        int pos = cad.indexOf("mundo");
        String insertado = cad.substring(0, pos) + "querido " + cad.substring(pos);
        System.out.println(insertado);                  // Hola a todo el querido mundo
    }

}
```

### Buscar todas las apariciones

Combinando `indexOf` con un bucle `while` (tema 7):

```java
// BuscarTodas.java
public class BuscarTodas {

    public static void main(String[] args) {
        String texto = "Hay una taza en esta cocina con tazas";
        String buscada = "taza";

        int posicion = texto.indexOf(buscada);
        while (posicion != -1) {
            System.out.println("Encontrada en la posición " + posicion);
            posicion = texto.indexOf(buscada, posicion + buscada.length());   // seguir buscando después
        }
    }

}
```

```text
Encontrada en la posición 8
Encontrada en la posición 32
```

## Recorrer un texto carácter a carácter

Un `String` se puede recorrer con un `for` y `charAt`, igual que un array:

```java
// RecorrerTexto.java
public class RecorrerTexto {

    public static void main(String[] args) {
        String frase = "Programar en Java";
        int vocales = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            System.out.println(c);

            if ("aeiouAEIOU".indexOf(c) != -1) {      // ¿está c entre las vocales?
                vocales++;
            }
        }
        System.out.println("Vocales: " + vocales);
    }

}
```

No se puede hacer `frase[0]` ni `frase.charAt(0) = 'X'` (el texto es inmutable). Si quieres modificar caracteres sueltos, conviértelo en un array de caracteres con `toCharArray()`, o usa `StringBuilder` (más abajo).

Los **`char`** tienen sus propias utilidades en la clase `Character`:

| Método | Qué comprueba |
|---|---|
| `Character.isDigit(c)` | ¿es una cifra (`'0'`–`'9'`)? |
| `Character.isLetter(c)` | ¿es una letra? |
| `Character.isUpperCase(c)` / `isLowerCase(c)` | ¿mayúscula / minúscula? |
| `Character.toUpperCase(c)` / `toLowerCase(c)` | convierte el carácter |

## Extraer palabras: `split`

Dada una frase, `split` la divide en trozos usando un separador y devuelve un **array de `String`**. Con `"\\s+"` se separa por uno o más espacios en blanco (espacios, tabuladores, saltos de línea):

```java
// Palabras.java
public class Palabras {

    public static void main(String[] args) {
        String frase = "Hola mundo cruel 1 32 2.3";
        String[] palabras = frase.split("\\s+");

        System.out.println("Hay " + palabras.length + " palabras");
        for (String palabra : palabras) {
            System.out.println("Palabra: " + palabra);
        }
    }

}
```

También puedes separar por cualquier otro carácter: `"ana,luis,pepe".split(",")` da `{"ana", "luis", "pepe"}`. Esto es muy útil para leer ficheros de datos separados por comas (tema 14).

## Conversión entre texto y números

Un `String` `"123"` **no es un número**: es texto con tres caracteres. Para operar con él hay que **convertirlo**:

| Conversión | Código | Ejemplo |
|---|---|---|
| Texto → `int` | `Integer.parseInt(texto)` | `Integer.parseInt("100")` → `100` |
| Texto → `double` | `Double.parseDouble(texto)` | `Double.parseDouble("10.5")` → `10.5` |
| Número → texto | `String.valueOf(n)` | `String.valueOf(100)` → `"100"` |
| Número → texto (truco) | `"" + n` | `"" + 100` → `"100"` |

```java
// Conversiones.java
public class Conversiones {

    public static void main(String[] args) {
        String cad1 = "100";
        int n1 = Integer.parseInt(cad1);
        System.out.println(n1 + 1);               // 101  (suma de números)
        System.out.println(cad1 + 1);             // 1001 (concatenación de texto)

        String cad2 = "10.5";
        double n2 = Double.parseDouble(cad2);
        System.out.println(n2 * 2);               // 21.0

        int edad = 40;
        String texto = String.valueOf(edad);
        System.out.println(texto.length());       // 2
    }

}
```

> **⚠️ Ojo:** si el texto no es un número válido, `Integer.parseInt("hola")` rompe el programa con una `NumberFormatException`. En el tema 13 aprenderás a controlarlo con `try/catch`.

Los números de `Double.parseDouble` se escriben **con punto** (`"10.5"`), no con coma.

## `StringBuilder`: construir texto grande

Como cada concatenación crea un `String` nuevo, **construir un texto largo dentro de un bucle** con `+` es lento. Para esos casos existe `StringBuilder`, un texto **modificable**:

```java
// Constructor.java
public class Constructor {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= 5; i++) {
            sb.append(i);                // añade al final
            sb.append(", ");
        }
        sb.append("fin");

        System.out.println(sb.toString());             // 1, 2, 3, 4, 5, fin

        sb.insert(0, ">> ");                           // inserta al principio
        sb.reverse();                                  // le da la vuelta
        String resultado = sb.toString();              // convertir de nuevo a String
        System.out.println(resultado);
    }

}
```

Otros métodos: `deleteCharAt(i)`, `replace(ini, fin, texto)`, `setCharAt(i, c)`, `length()`.

## Ejemplos completos

### ¿Es un palíndromo?

Un **palíndromo** se lee igual al derecho y al revés (`"reconocer"`, `"anilina"`):

```java
// Palindromo.java
public class Palindromo {

    static boolean esPalindromo(String texto) {
        String limpio = texto.toLowerCase().replace(" ", "");
        boolean resultado = true;
        int i = 0;
        int j = limpio.length() - 1;

        while (i < j && resultado) {
            if (limpio.charAt(i) != limpio.charAt(j)) {
                resultado = false;
            }
            i++;
            j--;
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(esPalindromo("Anilina"));                // true
        System.out.println(esPalindromo("Isaac no ronca así"));     // false (por la tilde)
        System.out.println(esPalindromo("hola"));                   // false
    }

}
```

### Contar palabras y mostrarlas en mayúsculas

```java
// ContarPalabras.java
import java.util.Scanner;

public class ContarPalabras {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Escribe una frase: ");
        String frase = teclado.nextLine().trim();

        if (frase.isEmpty()) {
            System.out.println("No has escrito nada");
        } else {
            String[] palabras = frase.split("\\s+");
            System.out.println("Número de palabras: " + palabras.length);
            for (String palabra : palabras) {
                System.out.println(palabra.toUpperCase() + " (" + palabra.length() + " letras)");
            }
        }
        teclado.close();
    }

}
```

## Resumen

- `String` es una **clase** de texto **inmutable**: sus métodos devuelven un texto nuevo, hay que **asignarlo**.
- **Compara con `equals`** (o `equalsIgnoreCase`), jamás con `==`. Ordena con `compareTo`.
- Las posiciones empiezan en 0. `indexOf` devuelve `-1` si no encuentra nada. `substring(ini, fin)` **no incluye** `fin`.
- Recorre con `for` y `charAt(i)`; trocea con `split`.
- `Integer.parseInt`, `Double.parseDouble` y `String.valueOf` convierten entre texto y números.
- Para construir textos grandes, `StringBuilder`.

## Ejercicios

En esta misma carpeta tienes **15 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio15.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** recuerda que los `String` son **inmutables**: los métodos como `toUpperCase()` o `replace()` no cambian el texto original, **devuelven uno nuevo**. Y para comparar textos usa siempre `.equals(...)`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
