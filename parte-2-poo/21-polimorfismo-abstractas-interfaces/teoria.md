<!-- resumen: Polimorfismo, clases abstractas e interfaces: tratar objetos distintos de forma uniforme. -->
# Tema 21: Polimorfismo, clases abstractas e interfaces

> **🎯 En este tema aprenderás:**
>
> - Qué es el polimorfismo y por qué es tan potente.
> - A usar una variable de la superclase para guardar objetos de cualquier subclase.
> - A crear clases abstractas y métodos abstractos.
> - A definir e implementar interfaces.
> - A crear tus propias excepciones.

> **🚀 Ampliación:** este tema no estaba en el libro original (que solo menciona el polimorfismo como concepto), pero en Java es la pieza que da sentido a la herencia.

## Polimorfismo

**Polimorfismo** significa "muchas formas": **la misma instrucción produce resultados distintos según el objeto sobre el que se ejecuta**. El método `desplazar()` puede hacer cosas diferentes si el objeto es un coche o una moto, pero **se llama igual**: comportamientos diferentes comparten un mismo nombre.

Hay dos grandes formas:

1. **Sobrecarga** (tema 8): varios métodos con el mismo nombre y distintos parámetros. Java decide cuál ejecutar **al compilar**.
2. **Polimorfismo de subtipos** (el más importante): un método sobrescrito (tema 20) se ejecuta de forma distinta según el objeto real. Java decide **mientras se ejecuta**.

### Variables polimórficas

Como un `Perro` **es un** `Animal`, una variable de tipo `Animal` **puede apuntar a un `Perro`, a un `Gato`** o a cualquier otra subclase:

```java
Animal a = new Perro("Rex");        // correcto: un Perro es un Animal
a = new Gato("Misi");               // la misma variable, ahora apunta a un Gato
a = new Animal("Bicho");
```

Lo interesante es lo que ocurre al llamar a un método sobrescrito: **Java ejecuta la versión del objeto real**, no la del tipo de la variable. Esto se llama **enlace dinámico**.

```java
// Zoo.java
import java.util.ArrayList;

public class Zoo {

    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<Animal>();     // una lista de Animal...
        animales.add(new Perro("Rex"));                           // ...que guarda subclases distintas
        animales.add(new Gato("Misi"));
        animales.add(new Vaca("Paca"));
        animales.add(new Animal("Bicho"));

        for (Animal a : animales) {
            System.out.println(a.getNombre() + " dice: " + a.hacerSonido());   // ¡polimorfismo!
        }
    }

}

class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String hacerSonido() {
        return "...";
    }
}

class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "¡Guau!";
    }

    public void traerPelota() {
        System.out.println(getNombre() + " trae la pelota");
    }
}

class Gato extends Animal {

    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "¡Miau!";
    }
}

class Vaca extends Animal {

    public Vaca(String nombre) {
        super(nombre);
    }

    @Override
    public String hacerSonido() {
        return "¡Muuu!";
    }
}
```

```text
Rex dice: ¡Guau!
Misi dice: ¡Miau!
Paca dice: ¡Muuu!
Bicho dice: ...
```

El bucle **no sabe qué animal es cada uno**, y **no le hace falta**: simplemente le pide que haga un sonido. Si mañana añades un `Pato`, **el bucle no cambia ni una línea**. Esa es la gran ventaja: código que funciona con **tipos que todavía no existen**.

> **📌 Importante:** el **tipo de la variable** (`Animal`) decide **qué métodos se pueden llamar**; el **tipo del objeto real** (`Perro`) decide **qué versión se ejecuta**.

### Acceder a lo específico: `instanceof` y casting

Con una variable `Animal` solo se pueden llamar los métodos declarados en `Animal`, aunque el objeto sea un `Perro`:

```java
Animal a = new Perro("Rex");
a.hacerSonido();        // ✅
a.traerPelota();        // ❌ ERROR de compilación: Animal no tiene ese método
```

Si necesitas lo específico de la subclase, puedes **comprobar el tipo real** con `instanceof` y hacer un *casting*:

```java
for (Animal a : animales) {
    if (a instanceof Perro) {
        Perro p = (Perro) a;           // "trata este Animal como un Perro"
        p.traerPelota();
    }
}
```

Hacer el casting a la clase equivocada lanza una `ClassCastException`: **comprueba siempre con `instanceof` antes**. Y si te encuentras haciendo mucho `instanceof`, probablemente falta un método polimórfico en la superclase.

## Clases abstractas

¿Tiene sentido crear un objeto `Animal` genérico? ¿Qué sonido hace un "animal a secas"? Seguramente ninguno: `Animal` **solo existe para agrupar** a los animales concretos. Una **clase abstracta** es una clase **que no se puede instanciar** y que sirve de **base** para otras. Se marca con `abstract`.

Puede tener **métodos abstractos**: métodos **sin cuerpo** (solo la firma) que **obligan a cada subclase** a implementarlos.

```java
// Figuras.java
import java.util.ArrayList;

public class Figuras {

    public static void main(String[] args) {
        // Figura f = new Figura("x");              // ERROR: Figura es abstracta

        ArrayList<Figura> figuras = new ArrayList<Figura>();
        figuras.add(new Circulo(2));
        figuras.add(new Rectangulo(3, 4));
        figuras.add(new Circulo(1));

        double total = 0;
        for (Figura f : figuras) {
            System.out.println(f);                  // llama a toString() de cada una
            total += f.area();
        }
        System.out.printf("Área total: %.2f%n", total);
    }

}

abstract class Figura {
    private String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double area();                  // SIN cuerpo: cada figura la calcula a su manera

    @Override
    public String toString() {
        return String.format("%s (área %.2f)", nombre, area());     // usa el método abstracto
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }
}

class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }
}
```

Reglas:

- Una clase con **algún método abstracto** debe ser `abstract`.
- No se pueden crear objetos de una clase abstracta (`new Figura(...)` no compila), **pero sí variables** de ese tipo.
- Una subclase **concreta** debe implementar **todos** los métodos abstractos, o también será abstracta.
- Una clase abstracta **puede tener** atributos, constructores y métodos normales (aquí, `toString`).

## Interfaces

Una **interfaz** es un **contrato**: lista **qué métodos** debe tener una clase, **sin decir cómo** se implementan. Describe **una capacidad** ("sé volar", "sé comparar"), no lo que *es* el objeto. Se declara con `interface`, y las clases la cumplen con **`implements`**:

```java
// Capacidades.java
import java.util.ArrayList;

public class Capacidades {

    public static void main(String[] args) {
        ArrayList<Volador> voladores = new ArrayList<Volador>();
        voladores.add(new Pato("Donald"));
        voladores.add(new Avion("Boeing"));

        for (Volador v : voladores) {            // el bucle no sabe si es un pato o un avión
            v.volar();
        }

        Pato pato = new Pato("Lucas");
        pato.nadar();
    }

}

interface Volador {
    void volar();                                // implícitamente public y abstract
}

interface Nadador {
    void nadar();
}

class Animal {
    private String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Pato extends Animal implements Volador, Nadador {     // hereda de UNA clase, implementa VARIAS interfaces

    public Pato(String nombre) {
        super(nombre);
    }

    @Override
    public void volar() {
        System.out.println(getNombre() + " bate las alas y vuela");
    }

    @Override
    public void nadar() {
        System.out.println(getNombre() + " nada en el estanque");
    }
}

class Avion implements Volador {
    private String modelo;

    public Avion(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void volar() {
        System.out.println("El " + modelo + " despega con sus motores");
    }
}
```

Un `Pato` (animal) y un `Avion` (máquina) **no tienen nada que ver en la jerarquía**, pero ambos **saben volar**, así que se pueden tratar como `Volador`. Es **polimorfismo sin herencia**.

- Una clase puede **heredar de una sola clase**, pero **implementar todas las interfaces** que quiera. Así Java resuelve lo que otros lenguajes consiguen con herencia múltiple.
- Una clase que implementa una interfaz **debe implementar todos sus métodos** (con `public`).
- No se pueden crear objetos de una interfaz, pero sí variables (`Volador v = new Pato("Donald");`).

### ¿Clase abstracta o interfaz?

| | Clase abstracta | Interfaz |
|---|---|---|
| Expresa... | **qué es** el objeto (relación "es un") | **qué sabe hacer** (una capacidad) |
| Atributos y constructores | ✅ | ❌ (solo constantes) |
| Métodos con cuerpo | ✅ | ❌ (salvo `default`) |
| Herencia | solo **una** | se pueden implementar **varias** |
| Usar cuando... | las subclases **comparten código y estado** | clases **sin relación** comparten una capacidad |

## Tus propias excepciones

Como las excepciones son clases, **puedes crear las tuyas por herencia**: basta con extender `Exception`. Tu código será mucho más expresivo (`SaldoInsuficienteException` dice más que `IllegalArgumentException`):

```java
// Banco.java
public class Banco {

    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta(100);

        try {
            cuenta.retirar(30);
            cuenta.retirar(200);               // lanza la excepción
        } catch (SaldoInsuficienteException e) {
            System.err.println("Operación rechazada: " + e.getMessage());
        }
        System.out.println("Saldo final: " + cuenta.getSaldo());     // 70.0
    }

}

class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);                        // pasa el mensaje a Exception
    }
}

class Cuenta {
    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void retirar(double cantidad) throws SaldoInsuficienteException {
        if (cantidad > saldo) {
            throw new SaldoInsuficienteException("Intentas retirar " + cantidad + " y solo tienes " + saldo);
        }
        saldo -= cantidad;
    }

    public double getSaldo() {
        return saldo;
    }
}
```

Al heredar de `Exception`, la excepción es **comprobada** (tema 13): el método que la lanza debe declarar `throws`, y quien lo llame **debe capturarla** o declararla también. (Si heredas de `RuntimeException`, no es comprobada.)

## Resumen

- **Polimorfismo**: la misma llamada se comporta distinto según el **objeto real**. Una variable de la superclase puede guardar cualquier subclase.
- El **tipo de la variable** decide qué métodos puedes llamar; el **objeto real** decide cuál se ejecuta (enlace dinámico).
- `instanceof` + casting permite acceder a lo específico de una subclase (úsalo poco).
- Una **clase abstracta** no se puede instanciar; sus **métodos abstractos** obligan a las subclases a implementarlos.
- Una **interfaz** es un contrato de capacidades: se implementan con `implements` y **se pueden combinar varias**.
- Se pueden crear **excepciones propias** heredando de `Exception`.

## Ejercicios

En esta misma carpeta tienes **9 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio09.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** fíjate en que, en los métodos de los ejercicios, tu código solo conoce el **tipo general** (`Animal`, `Figura`, `Volador`...), pero las pruebas le pasan objetos de las clases concretas: ese es el polimorfismo en acción.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
