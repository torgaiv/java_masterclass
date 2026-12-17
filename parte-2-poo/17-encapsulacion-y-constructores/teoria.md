<!-- resumen: Proteger los datos con private, getters y setters, y crear objetos válidos con constructores. -->
# Tema 17: Encapsulación y constructores

> **🎯 En este tema aprenderás:**
>
> - Qué es la encapsulación y por qué los atributos deben ser `private`.
> - A usar `getters` y `setters` que validen los datos.
> - A crear objetos con **constructores** y a sobrecargarlos.
> - Para qué sirve `this`.
> - A hacer que un constructor rechace datos inválidos con excepciones.
> - Cómo copiar objetos con un constructor de copia.

## El problema de los atributos abiertos

En el tema 16 accedíamos a los atributos directamente (`a.nota = 7.5`). Es cómodo, pero **peligroso**: cualquiera puede dejar al objeto en un estado imposible.

```java
Alumno a = new Alumno();
a.nota = -300;           // ¿una nota de -300? Java no se queja
a.nombre = null;         // ¿un alumno sin nombre?
```

Además, si algún día cambias cómo guardas un dato (por ejemplo, la edad como `int` o como fecha de nacimiento), tendrías que **modificar todo el código** que lo usa.

## Encapsulación

La **encapsulación** consiste en **ocultar los datos de un objeto** y obligar a que se acceda a ellos **solo a través de sus métodos**. La clase se divide en dos partes:

- **Parte pública (la interfaz):** lo que el resto del programa **puede** usar.
- **Parte privada (la implementación):** los detalles internos, que **nadie de fuera** toca.

Es como un coche: tú usas el volante y los pedales (la interfaz), no tocas directamente el motor (la implementación). El fabricante puede **cambiar el motor** sin que tengas que aprender a conducir otra vez.

> **📌 Importante:** mientras la **interfaz** no cambie, puedes modificar el interior de la clase sin tocar el código que la usa. Esto se llama **ocultación de información**.

### `private` y `public`

| Modificador | Quién puede acceder |
|---|---|
| `private` | **solo** el código de **la propia clase** |
| `public` | **cualquiera** |

La regla de oro es: **los atributos, `private`; los métodos que forman parte de la interfaz, `public`.**

### Getters y setters (accesores)

Como los atributos están ocultos, se ofrecen métodos para consultarlos y modificarlos, llamados **accesores**:

- **`getXxx()`** (*getter*): devuelve el valor. Para los `boolean` se suele llamar **`isXxx()`**.
- **`setXxx(valor)`** (*setter*): modifica el valor.

La ventaja: el *setter* puede **comprobar que el nuevo valor es válido** antes de aceptarlo.

```java
// Alumnos.java
public class Alumnos {

    public static void main(String[] args) {
        Alumno a = new Alumno();
        a.setNombre("Ana");
        a.setNota(8.5);
        a.setNota(-300);                    // rechazada: se mantiene 8.5

        System.out.println(a.getNombre() + ": " + a.getNota());    // Ana: 8.5
        // a.nota = 5;                      // ERROR de compilación: nota es private
    }

}

class Alumno {
    private String nombre;
    private double nota;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        if (nota >= 0 && nota <= 10) {          // validación
            this.nota = nota;
        }
    }
}
```

> **💡 Consejo:** los editores generan getters y setters automáticamente (en VS Code o IntelliJ: botón derecho → *Generar* / *Generate*). Pero **no crees un setter si el valor no debería cambiar**: menos setters, más control.

## La palabra `this`

Fíjate en `setNombre`: el parámetro se llama igual que el atributo. Dentro del método, **el nombre más cercano gana**, así que `nombre` se refiere al **parámetro**. Para referirte al **atributo del objeto**, usas **`this`**: "este objeto".

```java
public void setNombre(String nombre) {
    this.nombre = nombre;      // atributo del objeto = parámetro
}
```

Sin `this` (`nombre = nombre;`) estarías asignando el parámetro a sí mismo, y el atributo nunca cambiaría. No daría error, ¡solo un fallo de lógica!

`this` es una referencia al objeto sobre el que se está ejecutando el método. Es necesario solo cuando hay **ambigüedad** entre un parámetro (o variable local) y un atributo con el mismo nombre. En el resto de casos puedes omitirlo.

## Constructores

Crear un objeto y luego ir llamando a un `set` para cada dato es incómodo y **peligroso** (¿y si se te olvida uno?). Un **constructor** es un método especial que se ejecuta **automáticamente al crear el objeto con `new`**, y se encarga de **dejarlo en un estado válido** desde el principio.

Reglas de un constructor:

- Tiene **el mismo nombre que la clase**.
- **No** tiene tipo de retorno (ni siquiera `void`).
- Se ejecuta **una sola vez**, cuando se hace `new`.

```java
// Rectangulo.java
public class Rectangulo {

    public static void main(String[] args) {
        Rect r = new Rect(10, 20, 40, 50);      // el constructor recibe los datos
        System.out.println(r.area());           // 900
    }

}

class Rect {
    private int x1, y1, x2, y2;

    public Rect(int ax, int ay, int bx, int by) {      // constructor
        x1 = ax;
        y1 = ay;
        x2 = bx;
        y2 = by;
    }

    public int base() {
        return x2 - x1;
    }

    public int altura() {
        return y2 - y1;
    }

    public int area() {
        return base() * altura();
    }
}
```

Observa que, en un constructor con parámetros, **ya no se puede crear un `Rect` sin datos** (`new Rect()` no compilaría): la clase **obliga** a dar la información mínima.

> **📌 Importante:** si no escribes **ningún** constructor, Java crea uno **vacío, sin parámetros**. En cuanto escribes uno, Java **deja de crear** el vacío.

Los atributos que el constructor no inicialice valen `0`, `0.0`, `false` o `null` (no hay "basura" como en otros lenguajes).

### Sobrecarga de constructores

Una clase puede tener **varios constructores**, siempre que se diferencien en los parámetros. Java elige el adecuado según los argumentos del `new`. Para **no repetir código**, un constructor puede llamar a otro con **`this(...)`** (debe ser la **primera línea**):

```java
// Fechas.java
public class Fechas {

    public static void main(String[] args) {
        Fecha f1 = new Fecha();                  // 1/1/1900
        Fecha f2 = new Fecha(10, 2, 2010);       // 10/2/2010
        Fecha f3 = new Fecha(10);                // 10/1/1900

        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);
    }

}

class Fecha {
    private int dia;
    private int mes;
    private int anio;

    public Fecha() {
        this(1, 1, 1900);                // llama al constructor de tres parámetros
    }

    public Fecha(int dia) {
        this(dia, 1, 1900);
    }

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

(La parte de `toString()` la explicamos en el tema 18: sirve para que `println` sepa mostrar el objeto.) Otros lenguajes tienen "parámetros por defecto"; en Java se consigue con la **sobrecarga**.

### Validar en el constructor: excepciones

¿Qué pasa si los datos del constructor no son válidos? El constructor **detecta** el problema pero **no sabe qué hacer** con él (tema 13). La solución es **lanzar una excepción**: el objeto **no se llega a crear**, y quien llamó decide cómo reaccionar.

```java
// Coordenadas.java
public class Coordenadas {

    public static void main(String[] args) {
        try {
            Coordenada c = new Coordenada(-2, 4);      // lanza excepción: no se crea
            System.out.println("Creada: " + c.getX());
        } catch (IllegalArgumentException e) {
            System.out.println("Coordenada incorrecta: " + e.getMessage());
        }
    }

}

class Coordenada {
    private int x;
    private int y;

    public Coordenada(int x, int y) {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("x e y no pueden ser negativas");
        }
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
```

Esto garantiza algo valiosísimo: **si existe un objeto `Coordenada`, es válido**. Para mantenerlo, el *setter* debería hacer la misma comprobación.

## Constructor de copia

A veces necesitas **un objeto nuevo con los mismos datos que otro**. Recuerda que `Fecha b = a;` **no copia** (comparte referencia). Un **constructor de copia** recibe otro objeto de la misma clase y copia sus atributos:

```java
// Copia.java
public class Copia {

    public static void main(String[] args) {
        Fecha f1 = new Fecha(10, 2, 2011);
        Fecha f2 = new Fecha(f1);          // copia: es un objeto DISTINTO con los mismos datos

        f2.setDia(25);
        System.out.println(f1);            // 10/2/2011  (no cambió)
        System.out.println(f2);            // 25/2/2011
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

    public Fecha(Fecha otra) {             // constructor de copia
        this.dia = otra.dia;               // dentro de la clase, podemos leer los private de otro objeto
        this.mes = otra.mes;
        this.anio = otra.anio;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    @Override
    public String toString() {
        return dia + "/" + mes + "/" + anio;
    }
}
```

Dentro de una clase, **se pueden leer los atributos privados de *otro objeto de la misma clase*** (`otra.dia`).

> **💡 Consejo:** si un atributo es a su vez un objeto (por ejemplo, un `ArrayList`), el constructor de copia debe copiarlo también (`new ArrayList<...>(otra.lista)`); si no, ambos objetos compartirían la misma lista.

## ¿Y los destructores?

En otros lenguajes hay que "destruir" los objetos y liberar su memoria a mano. **En Java no**: cuando ningún nombre apunta a un objeto, el **recolector de basura** lo elimina automáticamente. Tú solo creas objetos con `new`.

## Ejemplo completo: una nave espacial

```java
// Viaje.java
public class Viaje {

    public static void main(String[] args) {
        SpaceShip nave = new SpaceShip(300, "Halcón");
        System.out.println(nave.getName() + " tarda " + nave.trip(1500) + " horas en recorrer 1500 km");
    }

}

class SpaceShip {
    private int maxSpeed;
    private String name;

    public SpaceShip(int maxSpeed, String name) {
        if (maxSpeed <= 0) {
            throw new IllegalArgumentException("La velocidad debe ser positiva");
        }
        this.maxSpeed = maxSpeed;
        this.name = name;
    }

    public int trip(int distance) {
        return distance / maxSpeed;
    }

    public String getName() {
        return name;
    }
}
```

## Resumen

- **Encapsulación**: atributos `private`, métodos de la interfaz `public`. Cambiar el interior no afecta a quien usa la clase.
- **Getters/setters** dan acceso controlado y permiten **validar**.
- **`this`** es el objeto actual; distingue atributo y parámetro con el mismo nombre.
- Un **constructor** (mismo nombre que la clase, sin retorno) deja el objeto en un estado válido; se puede **sobrecargar** y encadenar con `this(...)`.
- Lanza una **excepción** en el constructor si los datos no son válidos.
- El **constructor de copia** crea un objeto distinto con los mismos datos.
- En Java no hay destructores: la memoria se libera sola.

## Ejercicios

En esta misma carpeta tienes **8 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio08.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** las pruebas comprueban hasta que los atributos sean realmente `private` y que los constructores y *setters* lancen la excepción adecuada ante datos inválidos.

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
