// Motor.java  ·  Motor de pruebas de la masterclass (NO hace falta leerlo ni tocarlo)
//
// Esta es la ÚNICA copia original. Se copia a cada carpeta de ejercicios con
//     python3 herramientas/construir.py
// Si quieres cambiarlo, cámbialo aquí y vuelve a ejecutar ese comando.
//
// Qué hace: compila cada EjercicioNN.java POR SEPARADO (un error de sintaxis en uno no afecta
// a los demás), ejecuta las comprobaciones de Pruebas.java sobre cada uno con un límite de
// tiempo (por si hay un bucle infinito) y muestra un resultado visual.

import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.ToolProvider;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Motor {

    /** Nombre bonito de cada ejercicio. Se pone encima de cada método ejercicioNN() de Pruebas. */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    public @interface Titulo {
        String value();
    }

    // =====================================================================================
    //  API para escribir pruebas (la usa Pruebas.java)
    // =====================================================================================

    /** Inicio del mensaje que lanza la línea «throw» de un ejercicio que aún no se ha hecho. */
    static final String SIN_HACER = "EJERCICIO SIN HACER";

    /** ¿Es la excepción del esqueleto de un ejercicio sin hacer? ("TODO" era el mensaje antiguo). */
    private static boolean sinHacer(Throwable t) {
        if (!(t instanceof UnsupportedOperationException) || t.getMessage() == null) {
            return false;
        }
        return t.getMessage().startsWith(SIN_HACER) || t.getMessage().equals("TODO");
    }

    /** Llama a un método del ejercicio actual y devuelve lo que devuelve. */
    protected static Object llamar(String metodo, Object... args) {
        Estado e = estado();
        e.ultimaLlamada = metodo.equals("main") ? "Al ejecutar el programa" : metodo + "(" + describirArgs(args) + ")";
        Method m = buscar(e.clase, metodo, args);
        if (m == null) {
            throw new Fallo("No encuentro el método " + metodo + " con " + args.length
                    + " parámetro(s) en " + e.clase.getSimpleName()
                    + ".java. ¿Has cambiado su nombre, sus parámetros o has borrado algo?");
        }
        if (!Modifier.isStatic(m.getModifiers())) {
            throw new Fallo("El método " + metodo + " debe ser static (escribe: static ... " + metodo + "(...)).");
        }
        try {
            m.setAccessible(true);
            return m.invoke(null, args);
        } catch (InvocationTargetException ex) {
            Throwable causa = ex.getCause();
            if (sinHacer(causa)) {
                throw new Pendiente();
            }
            throw new Lanzada(causa);
        } catch (IllegalAccessException | IllegalArgumentException ex) {
            throw new Fallo("No he podido llamar a " + e.ultimaLlamada + ": " + ex.getMessage());
        }
    }

    /** Llama a un método que IMPRIME por pantalla y devuelve el texto que ha imprimido. */
    protected static String salida(String metodo, Object... args) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        CAPTURA.set(buffer);
        try {
            llamar(metodo, args);
        } catch (Pendiente p) {
            if (buffer.size() > 0) {   // ya escribe algo, pero la línea «throw» del esqueleto sigue ahí
                throw new ThrowSinBorrar();
            }
            throw p;
        } finally {
            CAPTURA.remove();
        }
        return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
    }

    /** Crea un Scanner que "teclea" el texto indicado (para probar métodos que leen datos). */
    protected static Scanner teclado(String texto) {
        Scanner s = new Scanner(texto);
        TECLADOS.put(s, texto);
        return s;
    }

    /** Comprueba que lo obtenido es igual a lo esperado (números, textos, arrays...). */
    protected static void igual(Object esperado, Object obtenido) {
        Estado e = estado();
        e.total++;
        if (iguales(esperado, obtenido)) {
            e.aciertos++;
        } else {
            e.detalles.add(e.ultimaLlamada + "  →  esperado " + mostrar(esperado) + ", obtenido " + mostrar(obtenido));
        }
    }

    /** Como igual, pero para textos impresos: ignora espacios sobrantes al final de línea y del texto. */
    protected static void igualTexto(String esperado, String obtenido) {
        Estado e = estado();
        e.total++;
        if (normalizar(esperado).equals(normalizar(obtenido))) {
            e.aciertos++;
        } else {
            e.detalles.add(e.ultimaLlamada + "  →  debía imprimir " + mostrar(normalizar(esperado))
                    + " pero imprime " + mostrar(normalizar(obtenido)));
        }
    }

    protected static void verdadero(Object obtenido) {
        igual(true, obtenido);
    }

    protected static void falso(Object obtenido) {
        igual(false, obtenido);
    }

    /** Comprueba que el método lanza una excepción del tipo indicado. */
    protected static void lanza(Class<? extends Throwable> tipo, String metodo, Object... args) {
        Estado e = estado();
        e.total++;
        try {
            llamar(metodo, args);
            e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo.getSimpleName() + " y no lanzó nada");
        } catch (Lanzada ex) {
            if (tipo.isInstance(ex.causa)) {
                e.aciertos++;
            } else {
                e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo.getSimpleName()
                        + " pero lanzó " + ex.causa.getClass().getSimpleName());
            }
        }
    }


    /** Texto de un tipo de valor ("Integer", "Double", "String"...). Sirve para comprobar sobrecargas. */
    protected static String tipo(Object o) {
        return o == null ? "null" : o.getClass().getSimpleName();
    }

    /** Devuelve un valor de un enumerado declarado en el ejercicio: enumerado("Semaforo", "ROJO"). */
    protected static Object enumerado(String tipoEnum, String valor) {
        Class<?> c = cargar(tipoEnum);
        for (Object constante : c.getEnumConstants()) {
            if (((Enum<?>) constante).name().equals(valor)) {
                return constante;
            }
        }
        throw new Fallo("El enumerado " + tipoEnum + " no tiene el valor " + valor + ".");
    }

    /** Crea un fichero temporal con ese contenido y devuelve su ruta (para probar métodos que leen ficheros). */
    protected static String temporal(String contenido) {
        try {
            Path f = Files.createTempFile(estado().directorio, "datos", ".txt");
            Files.writeString(f, contenido, StandardCharsets.UTF_8);
            return f.toString();
        } catch (IOException ex) {
            throw new Fallo("No puedo crear un fichero temporal: " + ex.getMessage());
        }
    }

    /** Ruta de un fichero temporal que todavía no existe (para probar métodos que escriben ficheros). */
    protected static String rutaNueva() {
        return estado().directorio.resolve("nuevo" + System.nanoTime() + ".txt").toString();
    }

    /** Lee el contenido de un fichero (para comprobar lo que ha escrito el alumno). */
    protected static String leerFichero(String ruta) {
        estado().ultimaLlamada = "contenido del fichero";
        try {
            return Files.readString(Path.of(ruta), StandardCharsets.UTF_8);
        } catch (IOException ex) {
            return "(el fichero no existe o no se puede leer)";
        }
    }

    // ---------------------------------------------------------------- objetos (Parte 2)

    /** Crea un objeto de una clase declarada en el ejercicio: crear("Rectangulo", 10, 20). */
    protected static Object crear(String clase, Object... args) {
        Estado e = estado();
        Class<?> c = cargar(clase);
        e.ultimaLlamada = "new " + clase + "(" + describirArgs(args) + ")";
        Constructor<?> k = buscarConstructor(c, args);
        if (k == null) {
            throw new Fallo("No encuentro un constructor de " + clase + " con " + args.length
                    + " parámetro(s) de esos tipos. ¿Lo has escrito? ¿Tiene los parámetros del enunciado?");
        }
        try {
            k.setAccessible(true);
            Object o = k.newInstance(args);
            DESCRIPCIONES.put(o, e.ultimaLlamada);
            return o;
        } catch (InvocationTargetException ex) {
            if (sinHacer(ex.getCause())) {
                throw new Pendiente();
            }
            throw new Lanzada(ex.getCause());
        } catch (InstantiationException ex) {
            throw new Fallo("No se puede crear un objeto de " + clase + " (¿es abstracta o una interfaz?).");
        } catch (IllegalAccessException | IllegalArgumentException ex) {
            throw new Fallo("No he podido crear " + e.ultimaLlamada + ": " + ex.getMessage());
        }
    }

    /** Comprueba que crear el objeto lanza una excepción del tipo indicado. */
    protected static void lanzaAlCrear(Class<? extends Throwable> tipo, String clase, Object... args) {
        Estado e = estado();
        e.total++;
        try {
            crear(clase, args);
            e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo.getSimpleName() + " y creó el objeto sin quejarse");
        } catch (Lanzada ex) {
            if (tipo.isInstance(ex.causa)) {
                e.aciertos++;
            } else {
                e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo.getSimpleName()
                        + " pero lanzó " + ex.causa.getClass().getSimpleName());
            }
        }
    }

    /** Llama a un método de un objeto: invocar(rect, "area"). */
    protected static Object invocar(Object objeto, String metodo, Object... args) {
        Estado e = estado();
        String quien = DESCRIPCIONES.getOrDefault(objeto, "objeto " + objeto.getClass().getSimpleName());
        e.ultimaLlamada = quien + "." + metodo + "(" + describirArgs(args) + ")";
        Method m = buscar(objeto.getClass(), metodo, args);
        if (m == null) {
            throw new Fallo("No encuentro el método " + metodo + " con " + args.length + " parámetro(s) en la clase "
                    + objeto.getClass().getSimpleName() + ".");
        }
        try {
            m.setAccessible(true);
            return m.invoke(objeto, args);
        } catch (InvocationTargetException ex) {
            if (sinHacer(ex.getCause())) {
                throw new Pendiente();
            }
            throw new Lanzada(ex.getCause());
        } catch (IllegalAccessException | IllegalArgumentException ex) {
            throw new Fallo("No he podido llamar a " + e.ultimaLlamada + ": " + ex.getMessage());
        }
    }

    /** Comprueba que un método de un objeto lanza una excepción del tipo indicado. */
    protected static void lanzaAlInvocar(Class<? extends Throwable> tipo, Object objeto, String metodo, Object... args) {
        Estado e = estado();
        e.total++;
        try {
            invocar(objeto, metodo, args);
            e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo.getSimpleName() + " y no lanzó nada");
        } catch (Lanzada ex) {
            if (tipo.isInstance(ex.causa)) {
                e.aciertos++;
            } else {
                e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo.getSimpleName()
                        + " pero lanzó " + ex.causa.getClass().getSimpleName());
            }
        }
    }

    /** Llama a un método static de OTRA clase del ejercicio: llamarDe("Cliente", "getTotalClientes"). */
    protected static Object llamarDe(String clase, String metodo, Object... args) {
        Estado e = estado();
        Class<?> c = cargar(clase);
        e.ultimaLlamada = clase + "." + metodo + "(" + describirArgs(args) + ")";
        Method m = buscar(c, metodo, args);
        if (m == null || !Modifier.isStatic(m.getModifiers())) {
            throw new Fallo("No encuentro el método static " + metodo + " con " + args.length + " parámetro(s) en la clase " + clase + ".");
        }
        try {
            m.setAccessible(true);
            return m.invoke(null, args);
        } catch (InvocationTargetException ex) {
            if (sinHacer(ex.getCause())) {
                throw new Pendiente();
            }
            throw new Lanzada(ex.getCause());
        } catch (IllegalAccessException | IllegalArgumentException ex) {
            throw new Fallo("No he podido llamar a " + e.ultimaLlamada + ": " + ex.getMessage());
        }
    }

    /** toString() de un objeto, para compararlo con igual(...). */
    protected static String texto(Object objeto) {
        Estado e = estado();
        e.ultimaLlamada = DESCRIPCIONES.getOrDefault(objeto, "objeto") + ".toString()";
        return String.valueOf(objeto);
    }

    /** ¿Es privado el atributo de ese objeto? Devuelve false también si el atributo no existe. */
    protected static boolean esPrivado(Object objeto, String atributo) {
        estado().ultimaLlamada = "¿el atributo " + atributo + " de " + objeto.getClass().getSimpleName() + " es private?";
        try {
            Field f = campo(objeto.getClass(), atributo);
            return Modifier.isPrivate(f.getModifiers());
        } catch (NoSuchFieldException ex) {
            return false;
        }
    }

    /** ¿Es la clase (o interfaz) "sub" un subtipo de "sup"? esSubtipo("Perro", "Animal"). */
    protected static boolean esSubtipo(String sub, String sup) {
        estado().ultimaLlamada = "¿" + sub + " es un " + sup + "?";
        return cargar(sup).isAssignableFrom(cargar(sub)) && !sub.equals(sup);
    }

    /** ¿Está declarada como abstract la clase? */
    protected static boolean esAbstracta(String clase) {
        estado().ultimaLlamada = "¿" + clase + " es abstract?";
        return Modifier.isAbstract(cargar(clase).getModifiers());
    }

    /** ¿Es "nombre" una interfaz? */
    protected static boolean esInterfaz(String nombre) {
        estado().ultimaLlamada = "¿" + nombre + " es una interface?";
        return cargar(nombre).isInterface();
    }

    /** Da valor a un atributo de un objeto (aunque sea private): asignar(alumno, "nota", 7.5). */
    protected static void asignar(Object objeto, String atributo, Object valor) {
        estado().ultimaLlamada = "asignar " + atributo + " = " + describirArgs(new Object[] {valor});
        try {
            Field f = campo(objeto.getClass(), atributo);
            f.setAccessible(true);
            f.set(objeto, valor);
        } catch (NoSuchFieldException ex) {
            throw new Fallo("La clase " + objeto.getClass().getSimpleName() + " no tiene un atributo llamado " + atributo + ".");
        } catch (IllegalAccessException | IllegalArgumentException ex) {
            throw new Fallo("No puedo dar el valor " + valor + " al atributo " + atributo + ": ¿tiene el tipo que pide el enunciado?");
        }
    }

    /** Lee el valor de un atributo de un objeto (aunque sea private): valorDe(alumno, "nota"). */
    protected static Object valorDe(Object objeto, String atributo) {
        estado().ultimaLlamada = objeto.getClass().getSimpleName() + "." + atributo;
        try {
            Field f = campo(objeto.getClass(), atributo);
            f.setAccessible(true);
            return f.get(objeto);
        } catch (NoSuchFieldException ex) {
            throw new Fallo("La clase " + objeto.getClass().getSimpleName() + " no tiene un atributo llamado " + atributo + ".");
        } catch (IllegalAccessException ex) {
            throw new Fallo("No puedo leer el atributo " + atributo + ".");
        }
    }

    /** Como lanzaAlInvocar, pero el tipo de excepción se indica por su nombre (para excepciones que escribe el alumno). */
    protected static void lanzaAlInvocar(String tipo, Object objeto, String metodo, Object... args) {
        Estado e = estado();
        e.total++;
        try {
            invocar(objeto, metodo, args);
            e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo + " y no lanzó nada");
        } catch (Lanzada ex) {
            if (esDeTipo(ex.causa, tipo)) {
                e.aciertos++;
            } else {
                e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo + " pero lanzó " + ex.causa.getClass().getSimpleName());
            }
        }
    }

    /** Como lanzaAlCrear, pero el tipo de excepción se indica por su nombre. */
    protected static void lanzaAlCrear(String tipo, String clase, Object... args) {
        Estado e = estado();
        e.total++;
        try {
            crear(clase, args);
            e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo + " y creó el objeto sin quejarse");
        } catch (Lanzada ex) {
            if (esDeTipo(ex.causa, tipo)) {
                e.aciertos++;
            } else {
                e.detalles.add(e.ultimaLlamada + "  →  debía lanzar " + tipo + " pero lanzó " + ex.causa.getClass().getSimpleName());
            }
        }
    }

    /** Llama a un método que debería lanzar una excepción y devuelve el MENSAJE de esa excepción. */
    protected static String mensajeDeError(Object objeto, String metodo, Object... args) {
        try {
            invocar(objeto, metodo, args);
            return "(no lanzó ninguna excepción)";
        } catch (Lanzada ex) {
            return ex.causa.getMessage();
        }
    }

    private static boolean esDeTipo(Throwable t, String nombre) {
        for (Class<?> c = t.getClass(); c != null; c = c.getSuperclass()) {
            if (c.getSimpleName().equals(nombre)) {
                return true;
            }
        }
        return false;
    }

    /** Quita el comentario de enunciado del principio del fichero (que puede nombrar la palabra TODO sin ser un hueco por rellenar). */
    private static String sinCabecera(String fuente) {
        int ini = fuente.indexOf("/*");
        int fin = ini < 0 ? -1 : fuente.indexOf("*/", ini);
        if (fin < 0) {
            return fuente;
        }
        return fuente.substring(0, ini) + fuente.substring(fin + 2);
    }

    private static Class<?> cargar(String nombre) {
        Estado e = estado();
        String[] candidatos = {nombre, "java.lang." + nombre, "java.util." + nombre, "java.io." + nombre};
        for (String candidato : candidatos) {
            try {
                return e.cargador.loadClass(candidato);
            } catch (ClassNotFoundException ex) {
                // se prueba con el siguiente candidato
            }
        }
        throw new Fallo("No encuentro la clase " + nombre + " en " + e.archivo + ". ¿La has escrito con ese nombre exacto?");
    }

    private static Constructor<?> buscarConstructor(Class<?> c, Object[] args) {
        Constructor<?> compatible = null;
        for (Constructor<?> k : c.getDeclaredConstructors()) {
            if (k.getParameterCount() == args.length && compatibles(k.getParameterTypes(), args)) {
                if (exactos(k.getParameterTypes(), args)) {
                    return k;
                }
                if (compatible == null) {
                    compatible = k;
                }
            }
        }
        return compatible;
    }

    // =====================================================================================
    //  Ejecución y presentación
    // =====================================================================================

    protected static void ejecutar(String titulo, Class<?> pruebas, String[] args) {
        Locale.setDefault(Locale.US);   // salidas predecibles: 3.14 (con punto) en cualquier ordenador
        PANTALLA = new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8);
        System.setOut(new PrintStream(new CapturadorPorHilo(), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(OutputStream.nullOutputStream()));

        boolean tty = System.console() != null && System.console().isTerminal();
        color = tty && System.getenv("NO_COLOR") == null;
        boolean detalleCompleto = false;
        List<Integer> seleccion = new ArrayList<Integer>();
        for (String a : args) {
            if (a.equals("--sin-color")) {
                color = false;
            } else if (a.equals("--color")) {
                color = true;
            } else if (a.equals("-v")) {
                detalleCompleto = true;
            } else if (a.matches("\\d+")) {
                seleccion.add(Integer.parseInt(a));
            }
        }
        if (!seleccion.isEmpty()) {
            detalleCompleto = true;
        }

        JavaCompiler compilador = ToolProvider.getSystemJavaCompiler();
        if (compilador == null) {
            linea(rojo("Hace falta un JDK (no solo un JRE) para ejecutar las pruebas."));
            System.exit(2);
        }

        List<Method> metodos = new ArrayList<Method>();
        for (Method m : pruebas.getDeclaredMethods()) {
            if (m.isAnnotationPresent(Titulo.class)) {
                metodos.add(m);
            }
        }
        metodos.sort((a, b) -> a.getName().compareTo(b.getName()));

        Path carpeta = Path.of(System.getProperty("user.dir"));
        Path temporal;
        try {
            temporal = Files.createTempDirectory("pruebas-java");
        } catch (IOException ex) {
            linea(rojo("No puedo crear una carpeta temporal: " + ex.getMessage()));
            System.exit(2);
            return;
        }

        cabecera(titulo);

        int ok = 0, fallos = 0, pendientes = 0, errores = 0, ejecutados = 0;
        for (Method m : metodos) {
            int numero = numeroDe(m.getName());
            if (!seleccion.isEmpty() && !seleccion.contains(numero)) {
                continue;
            }
            ejecutados++;
            Estado e = new Estado();
            e.numero = numero;
            e.titulo = m.getAnnotation(Titulo.class).value();
            e.archivo = String.format("Ejercicio%02d.java", numero);

            prepararYProbar(compilador, carpeta, temporal, m, e);

            switch (e.resultado) {
                case OK -> ok++;
                case FALLOS -> fallos++;
                case PENDIENTE -> pendientes++;
                default -> errores++;
            }
            imprimirEjercicio(e, detalleCompleto);
        }
        if (ejecutados == 0) {
            linea("  " + amarillo("No hay ningún ejercicio con ese número."));
        }
        resumen(ejecutados, ok, fallos, errores, pendientes);
        PANTALLA.flush();
        System.exit(ok == ejecutados && ejecutados > 0 ? 0 : 1);
    }

    // ---------------------------------------------------------------- compilar y probar

    private static void prepararYProbar(JavaCompiler compilador, Path carpeta, Path temporal, Method prueba, Estado e) {
        Path fuente = carpeta.resolve(e.archivo);
        if (!Files.exists(fuente)) {
            e.resultado = Res.ERROR;
            e.etiqueta = "falta el archivo";
            e.detalles.add("No encuentro " + e.archivo + " en " + carpeta + "  (¿ejecutas las pruebas desde la carpeta del tema?)");
            return;
        }

        // 1. Compilar SOLO este ejercicio
        Path salida = temporal.resolve("ej" + e.numero);
        try {
            Files.createDirectories(salida);
            DiagnosticCollector<JavaFileObject> diagnosticos = new DiagnosticCollector<JavaFileObject>();
            boolean compilado;
            try (StandardJavaFileManager gestor = compilador.getStandardFileManager(diagnosticos, null, StandardCharsets.UTF_8)) {
                Iterable<? extends JavaFileObject> unidades = gestor.getJavaFileObjects(fuente);
                compilado = compilador.getTask(null, gestor, diagnosticos,
                        List.of("-d", salida.toString(), "-proc:none"), null, unidades).call();
            }
            if (!compilado) {
                e.resultado = Res.COMPILA;
                e.etiqueta = "no compila";
                for (Diagnostic<? extends JavaFileObject> d : diagnosticos.getDiagnostics()) {
                    if (d.getKind() == Diagnostic.Kind.ERROR) {
                        e.detalles.add(e.archivo + ", línea " + d.getLineNumber() + ": " + d.getMessage(null).split("\n")[0]);
                        List<String> lineasFuente = Files.readAllLines(fuente, StandardCharsets.UTF_8);
                        int n = (int) d.getLineNumber();
                        if (n >= 1 && n <= lineasFuente.size()) {
                            e.detalles.add("   " + n + " │ " + lineasFuente.get(n - 1).strip());
                        }
                        break;
                    }
                }
                return;
            }
            URLClassLoader cargador = new URLClassLoader(new URL[]{salida.toUri().toURL()}, ClassLoader.getPlatformClassLoader());
            e.cargador = cargador;
            e.directorio = salida;
            e.pendienteEnFuente = sinCabecera(Files.readString(fuente, StandardCharsets.UTF_8)).contains("TODO");
            e.clase = cargador.loadClass(e.archivo.replace(".java", ""));
        } catch (Throwable ex) {
            e.resultado = Res.ERROR;
            e.etiqueta = "error al cargar";
            e.detalles.add(ex.toString());
            return;
        }

        // 2. Ejecutar las comprobaciones en un hilo aparte, con límite de tiempo
        Thread hilo = new Thread(null, () -> {
            ESTADO.set(e);
            try {
                prueba.setAccessible(true);
                prueba.invoke(null);
                e.resultado = e.total == 0 ? Res.ERROR : (e.aciertos == e.total ? Res.OK : Res.FALLOS);
            } catch (InvocationTargetException ex) {
                clasificar(e, ex.getCause());
            } catch (Throwable ex) {
                clasificar(e, ex);
            }
        }, "ejercicio-" + e.numero, 64L * 1024 * 1024);
        hilo.setDaemon(true);
        hilo.start();
        try {
            hilo.join(LIMITE_MS);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
        if (hilo.isAlive()) {
            e.resultado = Res.TIEMPO;
            e.etiqueta = "demasiado lento";
            e.detalles.add(e.ultimaLlamada + "  →  tarda más de " + (LIMITE_MS / 1000) + " s. ¿Hay un bucle infinito o la condición nunca se cumple?");
        }
    }

    private static void clasificar(Estado e, Throwable t) {
        if (t instanceof Pendiente) {
            e.resultado = Res.PENDIENTE;
            e.etiqueta = "pendiente";
        } else if (t instanceof ThrowSinBorrar) {
            e.resultado = Res.ERROR;
            e.etiqueta = "falta borrar el throw";
            e.detalles.add("Tu código ya escribe en pantalla, pero sigue ahí la línea  throw new UnsupportedOperationException(...)"
                    + "  que traía el ejercicio: bórrala.");
        } else if (t instanceof Fallo && e.pendienteEnFuente) {
            e.resultado = Res.PENDIENTE;
            e.etiqueta = "pendiente";
        } else if (t instanceof Fallo) {
            e.resultado = Res.ERROR;
            e.etiqueta = "error";
            e.detalles.add(t.getMessage());
        } else if (t instanceof Lanzada l) {
            e.resultado = Res.ERROR;
            e.etiqueta = "error al ejecutar";
            e.detalles.add(e.ultimaLlamada + "  →  lanzó " + l.causa.getClass().getSimpleName()
                    + (l.causa.getMessage() != null ? ": " + l.causa.getMessage() : "") + lugar(e, l.causa));
        } else {
            e.resultado = Res.ERROR;
            e.etiqueta = "error en la prueba";
            e.detalles.add(t.toString());
        }
    }

    /** Busca en la pila el primer punto que pertenece al archivo del alumno. */
    private static String lugar(Estado e, Throwable t) {
        for (StackTraceElement el : t.getStackTrace()) {
            if (e.archivo.equals(el.getFileName())) {
                return "  (" + e.archivo + ", línea " + el.getLineNumber() + ")";
            }
        }
        return "";
    }

    // ---------------------------------------------------------------- presentación

    private static void cabecera(String titulo) {
        int ancho = 64;
        String texto = "  PRUEBAS · " + titulo;
        linea("");
        linea(" " + cian("╔" + "═".repeat(ancho) + "╗"));
        linea(" " + cian("║") + negrita(texto) + " ".repeat(Math.max(0, ancho - texto.length())) + cian("║"));
        linea(" " + cian("╚" + "═".repeat(ancho) + "╝"));
        linea("");
    }

    private static void imprimirEjercicio(Estado e, boolean todo) {
        String simbolo;
        String derecha;
        switch (e.resultado) {
            case OK -> {
                simbolo = verde("✔");
                derecha = verde(barra(e.aciertos, e.total, 10) + " " + e.aciertos + "/" + e.total);
            }
            case FALLOS -> {
                simbolo = rojo("✘");
                derecha = rojo(barra(e.aciertos, e.total, 10) + " " + e.aciertos + "/" + e.total);
            }
            case PENDIENTE -> {
                simbolo = gris("○");
                derecha = gris("pendiente");
            }
            case TIEMPO -> {
                simbolo = amarillo("∞");
                derecha = amarillo(e.etiqueta);
            }
            default -> {
                simbolo = amarillo("!");
                derecha = amarillo(e.etiqueta);
            }
        }
        String nombre = String.format("Ejercicio %02d · %s", e.numero, e.titulo);
        if (nombre.length() > 46) {
            nombre = nombre.substring(0, 45) + "…";
        }
        String relleno = " " + gris(".".repeat(Math.max(1, 47 - nombre.length()))) + " ";
        linea("  " + simbolo + "  " + (e.resultado == Res.PENDIENTE ? gris(nombre) : nombre) + relleno + derecha);

        int maximo = todo ? Integer.MAX_VALUE : 3;
        int n = 0;
        for (String d : e.detalles) {
            if (n++ == maximo) {
                linea("       " + gris("… y " + (e.detalles.size() - maximo) + " fallo(s) más (ejecuta: java Pruebas.java " + e.numero + ")"));
                break;
            }
            linea("       " + gris("↳ ") + d);
        }
    }

    private static void resumen(int total, int ok, int fallos, int errores, int pendientes) {
        linea("");
        linea("  " + gris("─".repeat(66)));
        int porcentaje = total == 0 ? 0 : (int) Math.round(100.0 * ok / total);
        String barra = barra(ok, total, 30);
        String coloreada = ok == total && total > 0 ? verde(barra) : (ok > 0 ? amarillo(barra) : gris(barra));
        linea("  Progreso  " + coloreada + "  " + negrita(porcentaje + "%") + "   (" + ok + " de " + total + " ejercicios)");
        linea("  " + verde("✔ " + ok + " superados") + "   " + rojo("✘ " + fallos + " con fallos") + "   "
                + amarillo("! " + errores + " con error") + "   " + gris("○ " + pendientes + " pendientes"));
        if (ok == total && total > 0) {
            linea("");
            linea("  " + verde(negrita("★ ¡Todos los ejercicios superados! ¡Enhorabuena! ★")));
        } else if (pendientes == total) {
            linea("");
            linea("  " + gris("Aún no has empezado. Abre Ejercicio01.java, escribe tu solución y vuelve a ejecutar:  java Pruebas.java"));
        }
        linea("");
    }

    private static String barra(int parte, int total, int ancho) {
        int llenos = total == 0 ? 0 : (int) Math.round((double) ancho * parte / total);
        return "█".repeat(llenos) + "░".repeat(ancho - llenos);
    }

    private static void linea(String texto) {
        PANTALLA.println(texto);
    }

    // ---------------------------------------------------------------- colores ANSI

    private static boolean color = false;

    private static String ansi(String codigo, String s) {
        return color ? "\u001B[" + codigo + "m" + s + "\u001B[0m" : s;
    }

    private static String verde(String s) { return ansi("32", s); }
    private static String rojo(String s) { return ansi("31", s); }
    private static String amarillo(String s) { return ansi("33", s); }
    private static String cian(String s) { return ansi("36", s); }
    private static String gris(String s) { return ansi("90", s); }
    private static String negrita(String s) { return ansi("1", s); }

    // =====================================================================================
    //  Detalles internos
    // =====================================================================================

    private enum Res { OK, FALLOS, PENDIENTE, ERROR, COMPILA, TIEMPO }

    private static final long LIMITE_MS = 3000;

    private static class Estado {
        int numero;
        String titulo;
        String archivo;
        Class<?> clase;
        ClassLoader cargador;
        Path directorio;
        boolean pendienteEnFuente;
        volatile Res resultado = Res.ERROR;
        volatile String etiqueta = "";
        volatile int aciertos;
        volatile int total;
        volatile String ultimaLlamada = "";
        final List<String> detalles = new CopyOnWriteArrayList<String>();
    }

    private static class Pendiente extends RuntimeException {
        Pendiente() { super(null, null, false, false); }
    }

    private static class ThrowSinBorrar extends RuntimeException {
        ThrowSinBorrar() { super(null, null, false, false); }
    }

    private static class Fallo extends RuntimeException {
        Fallo(String mensaje) { super(mensaje, null, false, false); }
    }

    private static class Lanzada extends RuntimeException {
        final Throwable causa;
        Lanzada(Throwable causa) { super(null, null, false, false); this.causa = causa; }
    }

    private static PrintStream PANTALLA = System.out;
    private static final ThreadLocal<Estado> ESTADO = new ThreadLocal<Estado>();
    private static final ThreadLocal<ByteArrayOutputStream> CAPTURA = new ThreadLocal<ByteArrayOutputStream>();
    private static final Map<Object, String> DESCRIPCIONES = java.util.Collections.synchronizedMap(new IdentityHashMap<Object, String>());
    private static final Map<Scanner, String> TECLADOS = java.util.Collections.synchronizedMap(new IdentityHashMap<Scanner, String>());

    /** Todo lo que el alumno imprime con System.out se guarda en el buffer de su hilo (o se descarta). */
    private static class CapturadorPorHilo extends OutputStream {
        @Override
        public void write(int b) {
            ByteArrayOutputStream buffer = CAPTURA.get();
            if (buffer != null) {
                buffer.write(b);
            }
        }
    }

    private static Estado estado() {
        Estado e = ESTADO.get();
        if (e == null) {
            throw new IllegalStateException("Las comprobaciones solo se pueden usar dentro de un ejercicioNN() de Pruebas.");
        }
        return e;
    }

    private static int numeroDe(String nombreMetodo) {
        Matcher m = Pattern.compile("(\\d+)$").matcher(nombreMetodo);
        return m.find() ? Integer.parseInt(m.group(1)) : 0;
    }

    private static Method buscar(Class<?> clase, String nombre, Object[] args) {
        Method compatible = null;
        // Se recorre la clase y sus superclases (el método puede ser heredado). La más cercana gana.
        for (Class<?> c = clase; c != null; c = c.getSuperclass()) {
            for (Method m : c.getDeclaredMethods()) {
                if (m.getName().equals(nombre) && m.getParameterCount() == args.length && compatibles(m.getParameterTypes(), args)) {
                    if (exactos(m.getParameterTypes(), args)) {
                        return m;          // los tipos coinciden exactamente: es la sobrecarga que buscamos
                    }
                    if (compatible == null) {
                        compatible = m;
                    }
                }
            }
        }
        return compatible;
    }

    private static Field campo(Class<?> clase, String nombre) throws NoSuchFieldException {
        for (Class<?> c = clase; c != null; c = c.getSuperclass()) {
            try {
                return c.getDeclaredField(nombre);
            } catch (NoSuchFieldException ex) {
                // se sigue buscando en la superclase
            }
        }
        throw new NoSuchFieldException(nombre);
    }

    private static boolean exactos(Class<?>[] parametros, Object[] args) {
        for (int i = 0; i < parametros.length; i++) {
            if (args[i] == null) {
                continue;
            }
            Class<?> p = parametros[i];
            Class<?> a = args[i].getClass();
            boolean igual = p == a
                    || (p == int.class && a == Integer.class) || (p == long.class && a == Long.class)
                    || (p == double.class && a == Double.class) || (p == float.class && a == Float.class)
                    || (p == char.class && a == Character.class) || (p == boolean.class && a == Boolean.class)
                    || (p == byte.class && a == Byte.class) || (p == short.class && a == Short.class);
            if (!igual) {
                return false;
            }
        }
        return true;
    }

    private static boolean compatibles(Class<?>[] parametros, Object[] args) {
        for (int i = 0; i < parametros.length; i++) {
            Class<?> p = parametros[i];
            Object a = args[i];
            if (a == null) {
                if (p.isPrimitive()) {
                    return false;
                }
                continue;
            }
            if (p.isPrimitive()) {
                if (!(a instanceof Number || a instanceof Character || a instanceof Boolean)) {
                    return false;
                }
                if (p == boolean.class) {
                    if (!(a instanceof Boolean)) {
                        return false;
                    }
                } else if (a instanceof Boolean) {
                    return false;
                } else if (p != char.class && a instanceof Character) {
                    continue;
                } else if (rango(p) < rango(a.getClass())) {
                    return false;
                }
            } else if (!p.isInstance(a)) {
                return false;
            }
        }
        return true;
    }

    private static int rango(Class<?> c) {
        if (c == byte.class || c == Byte.class) return 1;
        if (c == short.class || c == Short.class || c == char.class || c == Character.class) return 2;
        if (c == int.class || c == Integer.class) return 3;
        if (c == long.class || c == Long.class) return 4;
        if (c == float.class || c == Float.class) return 5;
        return 6;
    }

    // ---------------------------------------------------------------- comparar y mostrar

    private static boolean iguales(Object a, Object b) {
        if (a == null || b == null) {
            return a == b;
        }
        if (a.getClass().isArray() && b.getClass().isArray()) {
            int n = Array.getLength(a);
            if (n != Array.getLength(b)) {
                return false;
            }
            for (int i = 0; i < n; i++) {
                if (!iguales(Array.get(a, i), Array.get(b, i))) {
                    return false;
                }
            }
            return true;
        }
        if (a instanceof String t && b instanceof Enum<?> en) {
            return t.equals(en.name());
        }
        if (a instanceof Enum<?> en && b instanceof String t) {
            return t.equals(en.name());
        }
        if (a instanceof Number x && b instanceof Number y) {
            if (esEntero(x) && esEntero(y)) {
                return x.longValue() == y.longValue();
            }
            double dx = x.doubleValue();
            double dy = y.doubleValue();
            return Math.abs(dx - dy) <= 1e-6 * Math.max(1.0, Math.abs(dx));
        }
        return a.equals(b);
    }

    private static boolean esEntero(Number n) {
        return n instanceof Byte || n instanceof Short || n instanceof Integer || n instanceof Long;
    }

    private static String normalizar(String s) {
        if (s == null) {
            return "";
        }
        String[] lineas = s.replace("\r\n", "\n").replace("\r", "\n").split("\n", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lineas.length; i++) {
            sb.append(lineas[i].stripTrailing());
            if (i < lineas.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString().replaceAll("\\n+$", "");
    }

    private static String mostrar(Object o) {
        if (o == null) {
            return "null";
        }
        if (o instanceof String s) {
            String t = s.replace("\\", "\\\\").replace("\n", "\\n").replace("\t", "\\t").replace("\"", "\\\"");
            return "\"" + (t.length() > 70 ? t.substring(0, 69) + "…" : t) + "\"";
        }
        if (o instanceof Character c) {
            return "'" + c + "'";
        }
        if (o.getClass().isArray()) {
            StringBuilder sb = new StringBuilder("[");
            int n = Array.getLength(o);
            for (int i = 0; i < n; i++) {
                sb.append(i > 0 ? ", " : "").append(mostrar(Array.get(o, i)));
            }
            return sb.append("]").toString();
        }
        String creado = DESCRIPCIONES.get(o);
        if (creado != null && sinToString(o)) {
            return creado;                       // p. ej.  new Punto(3, 4)
        }
        if (sinToString(o)) {
            return "un objeto " + o.getClass().getSimpleName();   // en vez de  Punto@715a349b
        }
        return String.valueOf(o);
    }

    /** ¿La clase del objeto NO define su propio toString()? (entonces saldría algo como Punto@715a349b) */
    private static boolean sinToString(Object o) {
        try {
            return o.getClass().getMethod("toString").getDeclaringClass() == Object.class;
        } catch (NoSuchMethodException ex) {
            return false;
        }
    }

    private static String describirArgs(Object[] args) {
        List<String> partes = new ArrayList<String>();
        for (Object a : args) {
            if (a instanceof Scanner s && TECLADOS.containsKey(s)) {
                partes.add("teclado(" + mostrar(TECLADOS.get(s)) + ")");
            } else {
                partes.add(mostrar(a));
            }
        }
        return String.join(", ", partes);
    }
}
