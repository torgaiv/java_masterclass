<!-- resumen: Herencia con extends: reutilizar y especializar clases, super, protected y @Override. -->
# Tema 20: Herencia

> **🎯 En este tema aprenderás:**
>
> - Qué es la herencia y cuándo usarla ("es un").
> - A crear subclases con `extends`.
> - A llamar al constructor de la clase padre con `super`.
> - A sobrescribir métodos con `@Override`.
> - La diferencia entre `private`, `protected` y `public`.
> - Que todas las clases heredan de `Object`.

## La idea: clasificar y reutilizar

Las clases pueden formar una **jerarquía de clasificación**, igual que en biología. Un **perro** y un **gato** son **mamíferos**; un mamífero es un **animal**. Lo que tienen en común (nombre, edad, comer) se escribe **una vez** en la clase general, y las clases más específicas **lo heredan** y añaden lo suyo.

```text
                ┌──────────┐
                │  Animal  │   ← superclase (clase base, "padre")
                └────△─────┘
                     │  "es un"
          ┌──────────┴──────────┐
     ┌────┴─────┐          ┌────┴─────┐
     │  Perro   │          │   Gato   │   ← subclases (clases derivadas, "hijas")
     └──────────┘          └──────────┘
```

- **Superclase** (o clase base): la clase general, de la que se hereda.
- **Subclase** (o clase derivada): la clase especializada, que hereda.
- Un objeto de la subclase **es también** un objeto de la superclase: un `Perro` **es un** `Animal` y puede tratarse como tal.

> **📌 Importante:** la herencia se usa cuando se cumple la relación **"es un"**: un coche **es un** vehículo, un perro **es un** animal. Si la relación es "**tiene un**" (un coche *tiene* un motor), no es herencia sino composición (tema 19).

La herencia **evita repetir código** y organiza la información en distintos niveles de abstracción.

## Sintaxis: `extends`

```java
class Subclase extends Superclase {
    // atributos y métodos adicionales
}
```

```java
// Herencia1.java
public class Herencia1 {

    public static void main(String[] args) {
        Perro rex = new Perro("Rex", 3);
        Gato misi = new Gato("Misi", 5);

        rex.comer();                     // heredado de Animal
        rex.ladrar();                    // propio de Perro
        misi.comer();                    // heredado de Animal
        misi.maullar();                  // propio de Gato

        System.out.println(rex.getNombre() + " tiene " + rex.getEdad() + " años");
    }

}

class Animal {
    private String nombre;
    private int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void comer() {
        System.out.println(nombre + " está comiendo");
    }
}

class Perro extends Animal {

    public Perro(String nombre, int edad) {
        super(nombre, edad);                 // llama al constructor de Animal
    }

    public void ladrar() {
        System.out.println(getNombre() + " dice: ¡Guau!");
    }
}

class Gato extends Animal {

    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    public void maullar() {
        System.out.println(getNombre() + " dice: ¡Miau!");
    }
}
```

`Perro` **no declara** `comer()`, `getNombre()` ni `getEdad()`, pero **los tiene**, porque los hereda de `Animal`.

## `super`: hablar con la superclase

### Constructores

Un objeto `Perro` contiene **un `Animal` dentro**, y ese `Animal` también hay que construirlo. Por eso el constructor de la subclase **tiene que llamar al de la superclase** con **`super(...)`**, y debe ser **la primera línea**:

```java
public Perro(String nombre, int edad) {
    super(nombre, edad);       // primero se construye la parte "Animal"
    // después, lo propio de Perro
}
```

Si no escribes `super(...)`, Java llama automáticamente al constructor **sin parámetros** de la superclase. Si la superclase **no tiene** uno, el programa no compila: tienes que llamar tú al que sí existe.

El orden de ejecución es **de arriba a abajo en la jerarquía**: primero el constructor de la superclase, luego el de la subclase.

### Métodos

`super.metodo()` llama a la versión **de la superclase**, útil cuando redefines un método pero quieres aprovechar el original (ver más abajo).

## Sobrescribir métodos: `@Override`

Una subclase puede **cambiar el comportamiento** de un método heredado definiendo **otro con exactamente la misma firma** (nombre y parámetros). Es lo que se llama **sobrescritura** (*override*). Se marca con `@Override`:

```java
// Sobrescritura.java
public class Sobrescritura {

    public static void main(String[] args) {
        Vehiculo v = new Vehiculo("Genérico");
        Coche c = new Coche("Seat", 4);
        Moto m = new Moto("Yamaha");

        v.desplazar();         // Vehículo Genérico se mueve
        c.desplazar();         // El coche Seat rueda con 4 ruedas
        m.desplazar();         // La moto Yamaha avanza sobre dos ruedas
    }

}

class Vehiculo {
    protected String marca;

    public Vehiculo(String marca) {
        this.marca = marca;
    }

    public void desplazar() {
        System.out.println("Vehículo " + marca + " se mueve");
    }
}

class Coche extends Vehiculo {
    private int ruedas;

    public Coche(String marca, int ruedas) {
        super(marca);
        this.ruedas = ruedas;
    }

    @Override
    public void desplazar() {
        System.out.println("El coche " + marca + " rueda con " + ruedas + " ruedas");
    }
}

class Moto extends Vehiculo {

    public Moto(String marca) {
        super(marca);
    }

    @Override
    public void desplazar() {
        System.out.println("La moto " + marca + " avanza sobre dos ruedas");
    }
}
```

El mismo mensaje (`desplazar()`) produce **comportamientos distintos** según el tipo de objeto: es la base del **polimorfismo** (tema 21).

`@Override` es opcional, pero **siempre** debes ponerlo: si te equivocas al escribir el nombre o los parámetros, Java te avisa con un error en vez de crear un método nuevo sin darte cuenta.

Para **ampliar** (no sustituir) el comportamiento, se llama al método original con `super`:

```java
@Override
public String toString() {
    return super.toString() + " [con ruedas]";
}
```

> **⚠️ Ojo:** **sobrescribir** (misma firma en la subclase) no es lo mismo que **sobrecargar** (mismo nombre con distintos parámetros en la misma clase, tema 8).

## Visibilidad: `private`, `protected`, `public`

¿Qué ve la subclase de lo que hay en la superclase?

| Modificador | La propia clase | Subclases | Resto |
|---|---|---|---|
| `private` | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ❌ (salvo mismo paquete) |
| `public` | ✅ | ✅ | ✅ |

- Una subclase **hereda** los miembros `private` (existen en el objeto), pero **no puede acceder a ellos directamente**: debe usar los métodos públicos de la superclase (como `getNombre()` en `Perro`).
- Los miembros **`protected`** son visibles para las subclases, pero no para el exterior.

Un ejemplo con `protected`, donde la subclase calcula el área usando atributos de la superclase:

```java
// Figuras1.java
public class Figuras1 {

    public static void main(String[] args) {
        Rectangulo rect = new Rectangulo();

        rect.setAncho(5);              // método de la superclase
        rect.setAlto(7);
        System.out.println("Área: " + rect.getArea());     // 35
    }

}

class Forma {
    protected int ancho;               // visibles en las subclases, no fuera
    protected int alto;

    public void setAncho(int ancho) {
        this.ancho = ancho;
    }

    public void setAlto(int alto) {
        this.alto = alto;
    }
}

class Rectangulo extends Forma {

    public int getArea() {
        return ancho * alto;           // accede directamente a los protected
    }
}
```

> **💡 Consejo:** `protected` rompe un poco la encapsulación (la subclase depende de los detalles internos del padre). Prefiere atributos **`private`** con *getters*, y reserva `protected` para cuando sea realmente necesario.

## La clase `Object`: la madre de todas

**Todas las clases en Java heredan, directa o indirectamente, de `Object`**, incluso si no escribes `extends`. Por eso **cualquier objeto** tiene ya métodos como `toString()`, `equals(Object)` y `hashCode()`: son los que sobrescribiste en el tema 18.

```text
              Object
                │
             Animal
           ┌────┴────┐
        Perro      Gato
```

## Herencia simple

En Java **una clase solo puede heredar de otra clase** (herencia simple). Otros lenguajes permiten la herencia múltiple, pero trae complicaciones. Java ofrece **interfaces** (tema 21) para conseguir una flexibilidad parecida de forma más limpia.

Además, con **`final`** puedes impedir que una clase se herede (`final class X`) o que un método se sobrescriba (`final void m()`).

## ¿Herencia o composición?

Es una tentación usar herencia solo para reutilizar código. **No lo hagas** si no hay una relación "es un":

| Mal diseño (herencia incorrecta) | Buen diseño |
|---|---|
| `class Pila extends ArrayList` (una pila **no es** una lista: expone métodos que la rompen) | `class Pila { private ArrayList lista; }` (composición) |
| `class Coche extends Motor` (un coche **no es** un motor) | `class Coche { private Motor motor; }` |

Una regla práctica: **"favorece la composición sobre la herencia"**. Usa herencia cuando de verdad modelas una **jerarquía de tipos**.

## Resumen

- La **herencia** (`extends`) permite que una **subclase** reutilice y especialice a una **superclase**. Se cumple la relación **"es un"**.
- El constructor de la subclase debe llamar al de la superclase con **`super(...)`** (primera línea).
- **`@Override`** sobrescribe un método con la misma firma; `super.metodo()` invoca la versión original.
- `private` no se ve desde la subclase; `protected` sí; `public`, desde todas partes.
- Toda clase hereda de **`Object`** (`toString`, `equals`, `hashCode`).
- Java solo permite herencia **simple**; favorece la **composición** cuando no hay relación "es un".

## Ejercicios

En esta misma carpeta tienes **9 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio09.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** las pruebas comprueban que tus clases **heredan realmente** de la clase indicada (`extends`) y que los métodos sobrescritos devuelven lo que pide el enunciado.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
