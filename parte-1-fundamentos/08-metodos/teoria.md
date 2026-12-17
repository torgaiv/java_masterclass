<!-- resumen: Dividir un programa en métodos: parámetros, retorno, sobrecarga y buenas prácticas. -->
# Tema 8: Métodos

> **🎯 En este tema aprenderás:**
>
> - Qué es un método y por qué dividir un programa en métodos.
> - A declarar métodos con parámetros y valor de retorno.
> - Cómo se pasan los datos a un método (por valor).
> - A sobrecargar métodos.
> - Por qué compartir variables entre métodos es peligroso.
> - A escribir un `main` que se lea como el índice del programa.

## Qué es un método

Un **método** (en otros lenguajes, *función*) es un trozo de código **con nombre** que realiza una tarea concreta y al que se puede llamar cuantas veces haga falta. Opcionalmente **recibe datos** (parámetros) y **devuelve un resultado**.

Ya has usado métodos sin saberlo: `System.out.println(...)`, `Math.sqrt(...)`, `teclado.nextInt()`. Ahora aprenderás a crear los tuyos.

### ¿Cuándo crear un método?

Hay una regla sencilla: **si copias y pegas código en varios sitios, necesitas un método.** Además:

- Un método debería hacer **una sola cosa** y hacerla bien.
- Debería **caber en la pantalla** (unas 30 líneas como máximo). Si es más largo, divídelo.
- Dividir el programa en métodos con nombres claros lo hace más fácil de leer, de probar y de modificar (si hay que cambiar algo, lo cambias en un solo sitio).

## Anatomía de un método

```text
 static   double   calcularMedia ( int a , int b ) {
 └──┬──┘  └──┬───┘ └─────┬──────┘ └─────┬──────┘
 (por ahora  tipo de      nombre     parámetros
  siempre)   retorno
     double resultado = (a + b) / 2.0;
     return resultado;           ← devuelve el valor
 }
```

- **Tipo de retorno:** el tipo del valor que devuelve (`int`, `double`, `boolean`, `String`...). Si **no devuelve nada**, se escribe `void`.
- **Nombre:** en `lowerCamelCase` y, mejor, un **verbo**: `calcularMedia`, `mostrarMenu`, `esPrimo`.
- **Parámetros:** los datos que recibe, cada uno con su tipo, separados por comas. Puede no tener ninguno: `()`.
- **`return`:** devuelve el valor y termina el método.
- **`static`:** de momento escríbelo siempre (hasta el tema 18 no sabrás exactamente qué significa). Los métodos van **dentro de la clase**, pero fuera de otros métodos.

```java
// Metodos.java
public class Metodos {

    // Recibe dos enteros y devuelve un double
    static double calcularMedia(int a, int b) {
        double resultado = (a + b) / 2.0;
        return resultado;
    }

    // No devuelve nada (void): solo hace algo
    static void saludar(String nombre) {
        System.out.println("Hola, " + nombre);
    }

    // Devuelve un boolean
    static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        saludar("Ana");

        double media = calcularMedia(7, 4);
        System.out.println("Media: " + media);              // 5.5

        if (esPar(10)) {
            System.out.println("10 es par");
        }
        System.out.println(calcularMedia(2, 3));            // se puede usar directamente
    }

}
```

> **📌 Importante:** en Java **el orden en que escribes los métodos da igual**. Puedes llamar a un método que está más abajo en el archivo.

### Llamar a un método

Al llamarlo, los **argumentos** (los valores que pasas) se asignan **en orden** a los **parámetros**:

```java
calcularMedia(7, 4);      // a = 7, b = 4
```

Los tipos tienen que encajar: no puedes pasar un `String` donde se espera un `int`. Y si el método devuelve algo, **usa o guarda el resultado**; si no, se pierde.

### El `return`

- Un método con tipo de retorno **debe devolver un valor en todos los caminos posibles**; si no, no compila.
- En cuanto se ejecuta un `return`, el método termina.

Se recomienda, siempre que sea razonable, declarar una variable para el resultado y hacer un único `return` al final:

```java
static String clasificar(double nota) {
    String resultado;
    if (nota < 5) {
        resultado = "Suspenso";
    } else if (nota < 9) {
        resultado = "Aprobado";
    } else {
        resultado = "Sobresaliente";
    }
    return resultado;
}
```

(Hay quien prefiere devolver pronto con varios `return` y evitar anidar; ambas formas son válidas, pero elige una y sé coherente.)

## Los parámetros se pasan por valor

Cuando llamas a un método con una variable, **el método recibe una copia del valor**. Si modifica el parámetro, **la variable original no cambia**:

```java
// PorValor.java
public class PorValor {

    static void intentarCambiar(int numero) {
        numero = 99;                         // modifica SOLO la copia local
        System.out.println("Dentro: " + numero);
    }

    public static void main(String[] args) {
        int x = 5;
        intentarCambiar(x);
        System.out.println("Fuera: " + x);   // sigue siendo 5
    }

}
```

```text
Dentro: 99
Fuera: 5
```

Si quieres que un método "cambie" un valor, **devuélvelo** y asígnalo:

```java
static int duplicar(int numero) {
    return numero * 2;
}

x = duplicar(x);        // ahora x vale 10
```

> **💡 Consejo:** con los arrays y los objetos (temas 9 y siguientes) pasa algo distinto, porque lo que se copia es la *referencia*. Lo veremos allí.

Las variables que declaras dentro de un método (y sus parámetros) son **locales**: solo existen mientras el método se ejecuta (ámbito, tema 3). Dos métodos distintos pueden usar el mismo nombre de variable sin que se afecten.

## Sobrecarga de métodos

En Java puedes tener **varios métodos con el mismo nombre** siempre que se diferencien en **el número o el tipo de sus parámetros**. Java elige el adecuado según los argumentos de la llamada:

```java
// Sobrecarga.java
public class Sobrecarga {

    static int sumar(int a, int b) {
        return a + b;
    }

    static int sumar(int a, int b, int c) {
        return a + b + c;
    }

    static double sumar(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(sumar(1, 2));          // 3     → sumar(int, int)
        System.out.println(sumar(1, 2, 3));       // 6     → sumar(int, int, int)
        System.out.println(sumar(1.5, 2.5));      // 4.0   → sumar(double, double)
    }

}
```

(`System.out.println` es justo un método sobrecargado: acepta enteros, textos, booleanos...) Solo cambiar el tipo de retorno **no** basta para sobrecargar.

## El peligro de compartir variables

En Java no hay variables globales, pero se puede imitar el problema declarando una variable `static` fuera de los métodos. Observa qué ocurre:

```java
// ProblemaGlobal.java
public class ProblemaGlobal {

    static int contador = 10;           // compartida por todos los métodos

    static void cuentaAtras() {
        while (contador > 0) {
            System.out.print(contador + " ");
            contador--;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        cuentaAtras();      // Muestra: 10 9 8 7 6 5 4 3 2 1
        cuentaAtras();      // ¡No muestra nada!
    }

}
```

La misma llamada, con los mismos parámetros (ninguno), **se comporta de forma distinta** según *cuándo* se haga, porque el método depende de una variable que alguien más modificó. Esto se llama un **efecto colateral** y es una de las mayores fuentes de errores difíciles de encontrar.

La solución es que **el método reciba lo que necesita como parámetro**:

```java
// SinProblema.java
public class SinProblema {

    static void cuentaAtras(int desde) {
        for (int i = desde; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        cuentaAtras(10);      // 10 9 8 7 6 5 4 3 2 1
        cuentaAtras(10);      // 10 9 8 7 6 5 4 3 2 1  (siempre igual)
    }

}
```

> **📌 Importante:** un buen método **depende solo de sus parámetros** y **devuelve su resultado**: con los mismos datos, siempre hace lo mismo. Las únicas "variables compartidas" aceptables son las **constantes** (`static final`).

## El `main` como índice del programa

Hay que evitar dos extremos: poner **todo** el código en el `main`, o dejar un `main` con una sola llamada a un método que lo hace todo (`principal();`). Un buen `main` se lee como el índice de un libro, y deja claro el flujo del programa:

```java
// ParIndice.java
import java.util.Scanner;

public class ParIndice {

    static int leerNumero(Scanner teclado) {
        System.out.print("Escribe un número: ");
        return teclado.nextInt();
    }

    static void procesar(int n) {
        System.out.println("El doble de " + n + " es " + (n * 2));
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int n = leerNumero(teclado);

        if (n < 0) {
            System.err.println("Error: no puede ser negativo");
        } else {
            procesar(n);
        }
        teclado.close();
    }

}
```

Con solo mirar el `main` ya sabes qué hace el programa: lee un número, comprueba que no es negativo, y lo procesa.

## Probar los métodos por separado

Cada método nuevo debe **probarse con varios valores** antes de pasar al siguiente (tema 1). Recuerda la división del tema 1: un primer intento sería:

```java
static double dividir(int a, int b) {
    return a / b;            // ¡Dos errores!
}
```

Dos errores: `a / b` es una **división entera** (`dividir(3, 4)` da `0.0`) y **`b` puede ser 0**. Una versión correcta:

```java
// Dividir.java
public class Dividir {

    static double dividir(int a, int b) {
        double resultado = 0;
        if (b != 0) {
            resultado = (double) a / b;
        } else {
            System.err.println("Error: ¡no se permiten divisiones por cero!");
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(dividir(3, 4));      // 0.75
        System.out.println(dividir(-6, 3));     // -2.0
        System.out.println(dividir(5, 0));      // Error + 0.0
    }

}
```

(En el tema 13 verás una forma mejor de gestionar el caso de error, con **excepciones**.)

## 🚀 Ampliación: recursión

Un método puede **llamarse a sí mismo**. Se llama **recursión** y sirve para problemas que se descomponen en versiones más pequeñas de sí mismos. Necesita siempre un **caso base** que detenga las llamadas:

```java
// Recursion.java
public class Recursion {

    static long factorial(int n) {
        if (n <= 1) {                   // caso base: no hay más llamadas
            return 1;
        }
        return n * factorial(n - 1);    // 5! = 5 * 4!
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));    // 120
    }

}
```

No te preocupes si cuesta al principio: todo lo que se hace con recursión se puede hacer con un bucle.

## Resumen

- Un **método** agrupa código reutilizable con un nombre: `static tipoRetorno nombre(parámetros) { ... }`.
- Si **copias y pegas** código, necesitas un método. Un método, **una tarea**, unas 30 líneas como máximo.
- Los parámetros se pasan **por valor** (se copian); para cambiar un valor, **devuélvelo**.
- La **sobrecarga** permite varios métodos con el mismo nombre y distintos parámetros.
- Evita variables compartidas entre métodos: causan **efectos colaterales**.
- El `main` debe leerse como el **índice** del programa.
- Prueba cada método por separado con casos normales, límite e inválidos.

## Ejercicios

En esta misma carpeta tienes **12 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio12.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** varios ejercicios te piden escribir **más de un método** en el mismo archivo (por ejemplo, un método auxiliar y otro que lo usa). Las pruebas comprueban cada uno por separado.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
