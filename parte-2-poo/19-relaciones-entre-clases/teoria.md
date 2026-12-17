<!-- resumen: Cómo se relacionan los objetos: asociación, agregación, composición y uso. -->
# Tema 19: Relaciones entre clases

> **🎯 En este tema aprenderás:**
>
> - Los tipos de relación entre clases: asociación, agregación, composición y uso.
> - Qué es la cardinalidad y la navegabilidad.
> - A distinguir cuándo una clase "tiene" a otra y cuándo solo la "usa".
> - A implementar cada relación en Java.
> - A representarlas en un diagrama UML.

Casi ningún programa tiene una única clase. Un programa real es un conjunto de objetos **que se conocen y colaboran** entre sí: un `Pedido` tiene `Productos`, un `Coche` reposta en una `Gasolinera`... Estas **relaciones** son la base del diseño orientado a objetos.

## Cardinalidad

La **cardinalidad** indica **cuántos objetos** pueden participar en cada lado de una relación:

| Notación | Significado |
|---|---|
| `1` | exactamente uno |
| `0..1` | cero o uno (opcional) |
| `*` | cero o más |
| `1..*` | uno o más |
| `m` (ej. `3`) | un número fijo |

## Resumen visual de las relaciones

| Relación | Idea | Se lee... | UML |
|---|---|---|---|
| **Asociación** | Los objetos se conocen | "A está vinculado a B" | `A ───── B` |
| **Agregación** | Todo-parte **débil**: la parte vive sin el todo | "A tiene B, pero B es independiente" | `A ◇──── B` |
| **Composición** | Todo-parte **fuerte**: la parte depende del todo | "A está formado por B" | `A ◆──── B` |
| **Uso** | Contacto puntual y temporal | "A usa B" | `A - - -▶ B` |
| **Generalización** | "es un" (herencia, tema 20) | "A es un tipo de B" | `A ────▷ B` |

## Asociación

La **asociación** es la relación más general: dos clases están conectadas porque **un objeto necesita conocer a otro**. Por ejemplo: un trabajador está vinculado a **uno o más** proyectos, y en un proyecto trabajan **cero o más** trabajadores:

```text
 ┌──────────────┐ 1..*                         * ┌──────────────┐
 │  Trabajador  │────────────────────────────────│   Proyecto   │
 └──────────────┘           trabaja en           └──────────────┘
```

Se implementa con **atributos que guardan referencias** (un objeto, o una lista si la cardinalidad es mayor que 1):

```java
// Asociacion.java
import java.util.ArrayList;

public class Asociacion {

    public static void main(String[] args) {
        Trabajador ana = new Trabajador("Ana");
        Trabajador luis = new Trabajador("Luis");
        Proyecto web = new Proyecto("Web");
        Proyecto app = new Proyecto("App");

        web.asignar(ana);
        web.asignar(luis);
        app.asignar(ana);

        System.out.println(ana);     // Ana trabaja en: [Web, App]
        System.out.println(web);     // Proyecto Web con: [Ana, Luis]
    }

}

class Trabajador {
    private String nombre;
    private ArrayList<Proyecto> proyectos = new ArrayList<Proyecto>();

    public Trabajador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void anadirProyecto(Proyecto proyecto) {
        if (!proyectos.contains(proyecto)) {
            proyectos.add(proyecto);
        }
    }

    @Override
    public String toString() {
        ArrayList<String> nombres = new ArrayList<String>();
        for (Proyecto p : proyectos) {
            nombres.add(p.getNombre());
        }
        return nombre + " trabaja en: " + nombres;
    }
}

class Proyecto {
    private String nombre;
    private ArrayList<Trabajador> equipo = new ArrayList<Trabajador>();

    public Proyecto(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void asignar(Trabajador trabajador) {
        if (!equipo.contains(trabajador)) {
            equipo.add(trabajador);
            trabajador.anadirProyecto(this);           // mantiene el otro extremo coherente
        }
    }

    @Override
    public String toString() {
        ArrayList<String> nombres = new ArrayList<String>();
        for (Trabajador t : equipo) {
            nombres.add(t.getNombre());
        }
        return "Proyecto " + nombre + " con: " + nombres;
    }
}
```

El sentido en que se puede "navegar" la relación se llama **navegabilidad**. Aquí es **bidireccional**: desde el trabajador llegas a sus proyectos y desde el proyecto, a sus trabajadores. Si solo hiciera falta una dirección, bastaría con **una de las dos listas** (más sencillo y menos propenso a incoherencias).

> **⚠️ Ojo:** en una relación bidireccional hay que **mantener ambos lados coherentes** (por eso `asignar` actualiza también al trabajador). Y en `toString` no imprimas al otro objeto completo, o se llamarán el uno al otro **sin fin**. Por eso solo mostramos sus nombres.

## Agregación y composición: todo y partes

Ambas son relaciones **todo-parte**: un objeto (el **todo**) está formado por otros (las **partes**). A diferencia de la asociación, **son asimétricas**: el todo "tiene" las partes, no al revés. La diferencia entre ellas es **la fuerza del vínculo**:

| | Agregación (◇) | Composición (◆) |
|---|---|---|
| ¿Puede existir la parte sin el todo? | **Sí** | **No** (no tiene sentido fuera) |
| ¿Quién crea la parte? | **Se crea fuera** y se le entrega al todo | **La crea el propio todo** |
| ¿Se comparte la parte? | puede estar en otros sitios | **es exclusiva** del todo |
| Ejemplo | `Equipo` ◇ `Jugador` | `Avion` ◆ `Ala` |

### Agregación: Equipo y Jugadores

Podemos disolver un equipo, pero los jugadores **siguen existiendo** y pueden fichar por otro:

```java
// Agregacion.java
import java.util.ArrayList;

public class Agregacion {

    public static void main(String[] args) {
        Jugador pedro = new Jugador("Pedro");     // los jugadores se crean FUERA del equipo
        Jugador sara = new Jugador("Sara");

        Equipo rojos = new Equipo("Rojos");
        rojos.fichar(pedro);
        rojos.fichar(sara);
        System.out.println(rojos);                // Equipo Rojos: [Pedro, Sara]

        rojos = null;                             // el equipo desaparece...
        System.out.println(pedro.getNombre() + " sigue existiendo");

        Equipo azules = new Equipo("Azules");
        azules.fichar(pedro);                     // ...y Pedro ficha por otro equipo
        System.out.println(azules);
    }

}

class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}

class Equipo {
    private String nombre;
    private ArrayList<Jugador> plantilla = new ArrayList<Jugador>();

    public Equipo(String nombre) {
        this.nombre = nombre;
    }

    public void fichar(Jugador jugador) {          // la parte llega "de fuera"
        plantilla.add(jugador);
    }

    @Override
    public String toString() {
        return "Equipo " + nombre + ": " + plantilla;
    }
}
```

### Composición: Avión y Alas

Un ala **solo tiene sentido como parte de su avión**. Por eso es el **propio avión quien crea sus alas** en el constructor, y **nadie más tiene acceso a ellas**:

```java
// Composicion.java
import java.util.ArrayList;

public class Composicion {

    public static void main(String[] args) {
        Avion avion = new Avion("Boeing 747", 4);
        System.out.println(avion);                 // Boeing 747 con 2 alas y 4 motores
    }

}

class Avion {
    private String modelo;
    private Ala izquierda;                         // cardinalidad 1
    private Ala derecha;                           // cardinalidad 1
    private ArrayList<Motor> motores;              // cardinalidad 1..*

    public Avion(String modelo, int numMotores) {
        this.modelo = modelo;
        this.izquierda = new Ala();                // el avión CREA sus partes
        this.derecha = new Ala();
        this.motores = new ArrayList<Motor>();
        for (int i = 0; i < numMotores; i++) {
            motores.add(new Motor());
        }
    }

    @Override
    public String toString() {
        return modelo + " con 2 alas y " + motores.size() + " motores";
    }
}

class Ala { }

class Motor { }
```

En Java no hay "borrado manual": cuando nadie más apunta a un `Avion`, el recolector de basura lo elimina **y también sus alas y motores**, porque nadie más podía llegar a ellos. Esa es la esencia de la composición: **la vida de las partes está atada a la del todo**.

> **💡 Consejo:** la **composición** es la relación que más usarás. Si dudas entre agregación y composición, hazte la pregunta: *"¿tiene sentido la parte si desaparece el todo?"*. Si no, composición. Muchas relaciones pueden considerarse de un tipo u otro según la aplicación (por ejemplo, bicicleta y rueda).

### Casos con cardinalidad opcional

Si la parte es opcional (`0..1`), el atributo puede valer `null` cuando no existe:

```java
class Persona {
    private Coche coche;                 // 0..1: puede no tener coche → null

    public boolean tieneCoche() {
        return coche != null;
    }
}
```

## Uso (dependencia)

El **uso** es la relación **más débil**: una clase usa a otra **solo de forma momentánea**, y tras ello se termina todo contacto. A **usa** a B cuando:

- **recibe un objeto de B como parámetro** de alguno de sus métodos, o
- **crea o llama a** métodos de un objeto B **dentro de un método**, pero **no lo guarda** en un atributo.

```java
// Uso.java
public class Uso {

    public static void main(String[] args) {
        Gasolinera repsol = new Gasolinera(1.60);
        Coche coche = new Coche("Gasolina");

        double importe = coche.repostar(repsol, 30);
        System.out.printf("Has pagado %.2f € y llevas %.0f litros%n", importe, coche.getLitros());
    }

}

class Gasolinera {
    private double precioLitro;

    public Gasolinera(double precioLitro) {
        this.precioLitro = precioLitro;
    }

    public double dispensar(double litros) {
        return litros * precioLitro;
    }
}

class Coche {
    private String combustible;
    private double litros = 0;

    public Coche(String combustible) {
        this.combustible = combustible;
    }

    // Coche USA Gasolinera: la recibe como parámetro, pero no la guarda
    public double repostar(Gasolinera gasolinera, double litrosPedidos) {
        double importe = gasolinera.dispensar(litrosPedidos);
        litros += litrosPedidos;
        return importe;
    }

    public double getLitros() {
        return litros;
    }
}
```

`Coche` **no tiene** una `Gasolinera` como atributo: solo la usa al repostar. Si la guardara en un atributo (`private Gasolinera habitual;`) pasaríamos a una **asociación**.

## ¿Qué relación elijo?

```text
¿Un objeto GUARDA a otro en un atributo?
├── No → ¿lo recibe/usa en un método?  →  USO
└── Sí → ¿son "todo y parte"?
         ├── No → ASOCIACIÓN
         └── Sí → ¿la parte puede vivir sin el todo / se comparte?
                  ├── Sí → AGREGACIÓN
                  └── No → COMPOSICIÓN
```

Y recuerda que, para decidir entre **"tiene un"** (relaciones de este tema) y **"es un"** (herencia, tema 20), basta con pronunciar la frase: "un coche **tiene** un motor", "un perro **es** un animal".

## Resumen

- Las **relaciones** describen cómo colaboran los objetos. La **cardinalidad** cuenta cuántos (`1`, `0..1`, `*`, `1..*`).
- **Asociación**: se conocen (atributo con referencia). Con navegabilidad en uno o en ambos sentidos.
- **Agregación**: todo-parte débil; la parte **se crea fuera** y puede sobrevivir al todo.
- **Composición**: todo-parte fuerte; **el todo crea las partes** y su vida depende de él. Es la más habitual.
- **Uso**: contacto puntual; recibir un objeto como parámetro sin guardarlo.
- En Java, todas se implementan con **referencias** (atributos, listas o parámetros).

## Ejercicios

En esta misma carpeta tienes **7 ejercicios** independientes (`Ejercicio01.java` … `Ejercicio07.java`), ordenados de menos a más difícil (★☆☆☆☆ a ★★★★★). Cada archivo trae su enunciado, ejemplos y una pista en un comentario, y un hueco donde escribir tu código.

> **💡 Consejo:** en cada ejercicio algunas clases ya están escritas y tú completas la que falta. Fíjate bien en el tipo de relación que pide el enunciado (asociación, agregación, composición o uso).

Para comprobar tu trabajo, abre una terminal **en esta carpeta** y ejecuta:

```bash
java Pruebas.java            # prueba todos los ejercicios
java Pruebas.java 3          # prueba solo el ejercicio 3, con todo el detalle
```

`Pruebas.java` compila y prueba cada ejercicio **por separado**: te muestra una tabla con ✔ (superado), ✘ (respuesta incorrecta), ○ (pendiente), `!` (no compila o se rompe) y ∞ (tarda demasiado: probablemente un bucle infinito), con un resumen final de tu progreso. Si un ejercicio falla, te dice **qué valores ha probado**, qué esperaba y qué ha obtenido.
