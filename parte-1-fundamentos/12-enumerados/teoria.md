<!-- resumen: Enumerados: tipos con un conjunto cerrado de valores posibles. -->
# Tema 12: Enumerados (`enum`)

> **🎯 En este tema aprenderás:**
>
> - Qué es un enumerado y qué problema resuelve.
> - A declararlo, usarlo en variables y compararlo.
> - A usarlo con `switch` y a recorrer todos sus valores.

A veces una variable solo puede tomar **un conjunto cerrado de valores**: los días de la semana, los palos de una baraja, los estados de un semáforo. Podríamos usar números (`0` = lunes, `1` = martes...) o textos (`"lunes"`), pero ambos son propensos a errores:

```java
int dia = 7;                  // ¿7 es domingo? ¿o es que no existe el día 7?
String estado = "VERDRE";     // una errata que Java no detecta
```

Un **enumerado** (`enum`) define un tipo nuevo con **exactamente los valores permitidos**, cada uno con un nombre. Los valores se llaman **enumeradores** y se escriben en `MAYÚSCULAS`.

## Declarar y usar un enum

```java
// Semaforo.java
public class Semaforo {

    enum Color {
        ROJO, AMARILLO, VERDE
    }

    public static void main(String[] args) {
        Color actual = Color.ROJO;               // se usa Tipo.VALOR

        if (actual == Color.VERDE) {             // se compara con ==
            System.out.println("Puedes pasar");
        } else {
            System.out.println("Detente");
        }
    }

}
```

- Se declara con `enum NombreDelTipo { VALOR1, VALOR2, ... }`.
- Se usa escribiendo el **nombre del tipo, un punto y el valor**: `Color.ROJO`.
- Con enumerados **sí se puede** usar `==` sin problemas.
- Una variable de tipo `Color` **solo puede valer** `ROJO`, `AMARILLO`, `VERDE` (o `null`): si te equivocas (`Color.VERDRE`), **no compila**.

> **📌 Importante:** a diferencia de lenguajes como C++, **un enum de Java no es un número disfrazado**. No puedes comparar `actual == 0` ni asignar `actual = 2`. El compilador te protege de esos errores.

Se pueden declarar dentro de la clase (como arriba) o en su propio archivo (`Color.java`) cuando los usen varias clases.

## Enum con `switch`

Los enumerados y el `switch` se llevan muy bien. Dentro de los `case` **se escribe solo el nombre del valor**, sin `Color.`:

```java
// SemaforoSwitch.java
public class SemaforoSwitch {

    enum Color {
        ROJO, AMARILLO, VERDE
    }

    static String accion(Color color) {
        String resultado;
        switch (color) {
            case ROJO:
                resultado = "Detente";
                break;
            case AMARILLO:
                resultado = "Precaución";
                break;
            case VERDE:
                resultado = "Avanza";
                break;
            default:
                resultado = "?";
                break;
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println(accion(Color.AMARILLO));     // Precaución
    }

}
```

## Métodos útiles de un enum

| Método | Qué hace | Ejemplo con `Color.VERDE` |
|---|---|---|
| `values()` | array con **todos** los valores | `Color.values()` → `{ROJO, AMARILLO, VERDE}` |
| `name()` | el nombre como `String` | `"VERDE"` |
| `ordinal()` | la **posición** (empieza en 0) | `2` |
| `valueOf(texto)` | convierte un texto en su valor | `Color.valueOf("VERDE")` |
| `toString()` | igual que `name()` (es lo que muestra `println`) | `"VERDE"` |

```java
// RecorrerEnum.java
public class RecorrerEnum {

    enum Dia {
        LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO
    }

    public static void main(String[] args) {
        // Recorrer todos los valores
        for (Dia dia : Dia.values()) {
            System.out.println(dia.ordinal() + ": " + dia);
        }

        // Convertir un texto en enum
        Dia d = Dia.valueOf("SABADO");
        boolean finDeSemana = (d == Dia.SABADO || d == Dia.DOMINGO);
        System.out.println(d + " fin de semana: " + finDeSemana);
    }

}
```

> **⚠️ Ojo:** `Dia.valueOf("Sabado")` (con minúsculas) lanza una `IllegalArgumentException`: el texto tiene que coincidir **exactamente** con el nombre.

Internamente, cada valor tiene un número (su `ordinal()`, la posición en la que lo declaraste), pero **solo para uso interno**: nunca deberías basar tu lógica en él.

## 🚀 Un adelanto: enumerados con datos

Un `enum` en Java puede además tener atributos y métodos. Lo entenderás completamente en la Parte 2, pero te sirve para ver su potencia:

```java
// Planetas.java
public class Planetas {

    enum Planeta {
        MERCURIO(0.38), TIERRA(1.00), JUPITER(2.53);

        private final double gravedad;

        Planeta(double gravedad) {
            this.gravedad = gravedad;
        }

        double pesoEn(double pesoEnTierra) {
            return pesoEnTierra * gravedad;
        }
    }

    public static void main(String[] args) {
        for (Planeta p : Planeta.values()) {
            System.out.printf("Pesarías %.1f kg en %s%n", p.pesoEn(70), p);
        }
    }

}
```

## Resumen

- Un **enum** es un tipo con un **conjunto cerrado** de valores: `enum Color { ROJO, VERDE }`.
- Se usa con `Tipo.VALOR`, se compara con `==` y funciona con `switch`.
- Evita los errores de usar números o textos "mágicos": el compilador rechaza valores inexistentes.
- `values()` recorre todos los valores; `valueOf(texto)` convierte un texto en un valor.
- Un enum **no se convierte** a número ni se compara con uno.

## Ejercicios

En esta misma carpeta tienes **8 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio08.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un método vacío que tienes que completar.

> **💡 Consejo:** en cada archivo, el `enum` ya está declarado **encima de la clase** (en uno de los ejercicios tendrás que escribirlo tú). Las pruebas usan sus valores directamente.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
