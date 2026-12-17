<!-- resumen: Miembros static, constantes de clase, toString, equals y objetos como parámetros. -->
# Tema 18: Miembros `static`, `toString` y `equals`

> **🎯 En este tema aprenderás:**
>
> - La diferencia entre atributos y métodos **de objeto** y **de clase** (`static`).
> - A definir constantes de clase con `static final`.
> - A hacer que tus objetos se muestren bien con `toString()`.
> - A comparar objetos por contenido con `equals()`.
> - Qué ocurre al pasar objetos a métodos.
> - 🚀 Cómo `record` ahorra código.

## Miembros de objeto y miembros de clase

Hasta ahora, cada objeto tiene **sus propios** atributos: si creas dos `Alumno`, hay dos `nombre` distintos. A veces necesitamos algo que **pertenece a la clase entera**, compartido por todos los objetos. Para eso se usa **`static`**.

| | De objeto (sin `static`) | De clase (`static`) |
|---|---|---|
| ¿Cuántas copias hay? | una **por cada objeto** | **una sola**, compartida |
| Se usa con... | `objeto.miembro` | `Clase.miembro` |
| Existe... | mientras exista el objeto | desde que se carga el programa |
| En UML | normal | **subrayado** |

### Atributos estáticos

```java
// Contador.java
public class Contador {

    public static void main(String[] args) {
        Cliente c1 = new Cliente("Ana");
        Cliente c2 = new Cliente("Luis");
        Cliente c3 = new Cliente("Marta");

        System.out.println(c1.getNumero());                  // 1
        System.out.println(c3.getNumero());                  // 3
        System.out.println(Cliente.getTotalClientes());      // 3   (se llama con el nombre de la clase)
    }

}

class Cliente {
    private static int totalClientes = 0;      // UNA sola variable, compartida por todos
    private int numero;                        // una por cada cliente
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
        totalClientes++;                       // cada objeto nuevo suma 1 al contador común
        this.numero = totalClientes;
    }

    public int getNumero() {
        return numero;
    }

    public static int getTotalClientes() {
        return totalClientes;
    }
}
```

### Métodos estáticos

Un método `static` **no necesita ningún objeto** y, por eso, **no puede usar los atributos ni los métodos de objeto** (no sabría de qué objeto). Solo accede a miembros `static`. Ya has usado muchos: `Math.sqrt`, `Integer.parseInt`, `Arrays.sort`... y el propio `main`, que es `static` porque Java lo ejecuta antes de que exista ningún objeto.

```java
Math.sqrt(16);            // método de clase: no hace falta crear un objeto Math
Integer.parseInt("5");    // idem
```

### Constantes de clase: `static final`

Un valor que nunca cambia y es **igual para todos los objetos** se declara `static final`, en `MAYUSCULAS`. Es la forma de crear las constantes del tema 3 a nivel de clase:

```java
// Calendario.java
public class Calendario {

    public static void main(String[] args) {
        System.out.println(Fecha.DIAS_POR_ANIO);                   // 365
        System.out.println(Fecha.SEMANAS_POR_ANIO * Fecha.DIAS_POR_SEMANA);   // 364: ¡un año tiene 365 días!
        System.out.println(Fecha.getFormato());                    // dd/mm/aaaa
    }

}

class Fecha {
    public static final int SEMANAS_POR_ANIO = 52;     // públicas: son constantes, no hay riesgo
    public static final int DIAS_POR_SEMANA = 7;
    public static final int DIAS_POR_ANIO = 365;

    private static String formato = "dd/mm/aaaa";

    public static String getFormato() {
        return formato;
    }
}
```

> **💡 Consejo:** las constantes `static final` sí se suelen hacer `public`: como no pueden modificarse, no rompen la encapsulación.

> **⚠️ Ojo:** un atributo `static` **no constante** es, en la práctica, una **variable global** disfrazada. Evítalo salvo casos como el contador anterior, porque trae los mismos efectos colaterales que vimos en el tema 8.

## Mostrar un objeto: `toString()`

Si haces `System.out.println(unObjeto)` con una clase tuya, sale algo ilegible como `Fecha@1b6d3586`. Java sabe mostrar un `int` o un `String`, pero no sabe cómo mostrar *tu* objeto. La solución: definir un método **`toString()`** que devuelva un `String` con la representación que quieras. Java lo llama automáticamente al mostrarlo o al concatenarlo con `+`.

```java
// MostrarObjeto.java
public class MostrarObjeto {

    public static void main(String[] args) {
        Fecha f = new Fecha(10, 2, 2011);
        System.out.println(f);                       // 10/2/2011
        System.out.println("Hoy es " + f);           // Hoy es 10/2/2011
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
```

La anotación **`@Override`** indica "estoy reemplazando un método que ya existía" (todo objeto en Java tiene un `toString()` por defecto, el ilegible). Es opcional, pero **muy recomendable**: si te equivocas al escribir el nombre, Java te avisa. La entenderás del todo en el tema 20.

## Comparar objetos: `equals()`

Como viste, `==` entre objetos pregunta "¿son **el mismo** objeto?" y no "¿tienen **los mismos datos**?":

```java
Fecha a = new Fecha(10, 2, 2011);
Fecha b = new Fecha(10, 2, 2011);

System.out.println(a == b);          // false: son dos objetos distintos
```

Para decidir cuándo dos objetos "son iguales" **según tu criterio**, se define un método **`equals`**:

```java
// IgualdadObjetos.java
public class IgualdadObjetos {

    public static void main(String[] args) {
        Fecha a = new Fecha(10, 2, 2011);
        Fecha b = new Fecha(10, 2, 2011);
        Fecha c = new Fecha(11, 2, 2011);

        System.out.println(a == b);          // false  (objetos distintos)
        System.out.println(a.equals(b));     // true   (mismo contenido)
        System.out.println(a.equals(c));     // false
        System.out.println(a.equals(null));  // false
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) {
            return true;                              // es literalmente el mismo objeto
        }
        if (otro == null || getClass() != otro.getClass()) {
            return false;                             // null o de otra clase
        }
        Fecha f = (Fecha) otro;                       // casting a nuestra clase
        return dia == f.dia && mes == f.mes && anio == f.anio;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(dia, mes, anio);
    }
}
```

La firma es siempre **`public boolean equals(Object otro)`**, y el patrón es el mismo: ¿es el mismo?, ¿es `null` o de otra clase?, ¿coinciden todos los atributos relevantes?

Cuando se redefine `equals`, **hay que redefinir también `hashCode()`** con los mismos atributos (es lo que necesitan estructuras como `HashMap`). Por ahora, cópialo siguiendo el modelo. Los editores generan ambos métodos automáticamente.

Con ello, métodos de las colecciones como `contains` e `indexOf` (tema 11) **funcionan con tus objetos**, porque usan `equals` por dentro.

## Objetos como parámetros

Al pasar un objeto a un método, **se copia la referencia** (igual que con los arrays): el método trabaja con **el mismo objeto**, y los cambios que haga **se ven fuera**.

```java
// ParametroObjeto.java
public class ParametroObjeto {

    static void felicitar(Alumno alumno) {
        alumno.setNota(alumno.getNota() + 1);     // modifica el objeto original
    }

    static void reasignar(Alumno alumno) {
        alumno = new Alumno("Otro", 0);           // solo cambia la copia de la referencia
    }

    public static void main(String[] args) {
        Alumno ana = new Alumno("Ana", 7);

        felicitar(ana);
        System.out.println(ana.getNota());        // 8.0  ← cambió

        reasignar(ana);
        System.out.println(ana.getNombre());      // Ana  ← sigue apuntando al mismo
    }

}

class Alumno {
    private String nombre;
    private double nota;

    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
```

- **Modificar el objeto** a través de la referencia (`alumno.setNota(...)`) **sí** afecta al original.
- **Reasignar la variable** (`alumno = new ...`) **no**: solo cambia la copia local de la referencia.

> **💡 Consejo:** si un método no debe modificar un objeto, que no llame a *setters* sobre él. Java no tiene `const`; la forma de proteger un objeto es **diseñarlo inmutable**: atributos `private final` y **ningún setter**. (Tal como es `String`.)

## 🚀 Ampliación: `record`

Una clase que solo guarda datos (un "registro") requiere mucho código repetitivo: atributos, constructor, getters, `toString`, `equals`, `hashCode`. Desde Java 16, un **`record`** genera todo eso en **una línea**:

```java
// Registros.java
public class Registros {

    record Punto(int x, int y) { }

    public static void main(String[] args) {
        Punto p1 = new Punto(3, 4);
        Punto p2 = new Punto(3, 4);

        System.out.println(p1);                    // Punto[x=3, y=4]
        System.out.println(p1.x());                // 3   (el getter se llama igual que el atributo)
        System.out.println(p1.equals(p2));         // true
    }

}
```

Los atributos de un `record` son siempre `final` (inmutables). Es ideal para datos simples; para clases con comportamiento y estado cambiante, la clase normal.

## Resumen

- Lo **`static`** pertenece a **la clase** (una sola copia); lo no estático, a **cada objeto**.
- Los métodos `static` no pueden usar atributos de objeto. `static final` define **constantes de clase**.
- **`toString()`** controla cómo se muestra un objeto; **`equals()`** define cuándo dos objetos son "iguales" (y se acompaña de `hashCode()`).
- `==` compara **referencias**; `equals` compara **contenido** (si lo has definido).
- Al pasar un objeto a un método, el método **puede modificarlo**; reasignar el parámetro no afecta al original.
- Un **`record`** crea clases de datos inmutables con una sola línea.

## Ejercicios

En esta misma carpeta tienes **11 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio11.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** las pruebas llaman a tus métodos `static` por el nombre de la clase y comprueban `toString()` y `equals()` como lo haría `System.out.println` o un `if`.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
