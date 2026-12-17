#!/usr/bin/env python3
"""Comprueba que los programas de ejemplo de los teoria.md compilan.

Un bloque ```java cuya primera línea es  // Nombre.java  se trata como programa completo.
Si la primera línea es  // carpeta/Nombre.java  los bloques de la misma carpeta (dentro de un
mismo tema) se compilan juntos (proyectos con varias clases).

Además comprueba que, dentro de cada carpeta de tema, ningún nombre de clase se repite entre
archivos: VS Code compila juntos todos los .java de una carpeta, y un nombre repetido haría
que «Run Java» fallara o ejecutara la clase equivocada.

Uso:  python3 herramientas/verificar.py            (todos los temas)
      python3 herramientas/verificar.py 08         (solo temas cuya carpeta contenga "08")
Requiere `javac` en el PATH.
"""
import re
import subprocess
import sys
import tempfile
from pathlib import Path

RAIZ = Path(__file__).resolve().parent.parent
filtro = sys.argv[1] if len(sys.argv) > 1 else ""
CABECERA = re.compile(r"//\s*([\w/]+\.java)\s*$")

fallos = 0
total = 0
for md in sorted(RAIZ.glob("parte-*/*/teoria.md")):
    if filtro not in md.parent.name:
        continue
    bloques = re.findall(r"```java\n(.*?)```", md.read_text(encoding="utf-8"), re.S)
    grupos = {}  # clave: (carpeta virtual, n bloque si es independiente)
    for n, b in enumerate(bloques):
        primera = b.splitlines()[0] if b.strip() else ""
        m = CABECERA.fullmatch(primera.strip())
        if not m:
            continue
        ruta = Path(m.group(1))
        clave = (str(ruta.parent), None if str(ruta.parent) != "." else n)
        grupos.setdefault(clave, []).append((ruta.name, b))
    for (_, _), ficheros in grupos.items():
        total += 1
        with tempfile.TemporaryDirectory() as tmp:
            for nombre, codigo in ficheros:
                (Path(tmp) / nombre).write_text(codigo, encoding="utf-8")
            r = subprocess.run(
                ["javac", "-Xlint:all", "-d", tmp + "/out", *[str(Path(tmp) / f) for f, _ in ficheros]],
                capture_output=True, text=True,
            )
        if r.returncode != 0:
            fallos += 1
            print(f"✗ {md.parent.name}: {', '.join(f for f, _ in ficheros)}\n{r.stderr}")
print(f"{total - fallos}/{total} programas compilan")

# Nombres de clase repetidos dentro de una misma carpeta de tema
TIPO = re.compile(r"^(?:public\s+)?(?:abstract\s+|final\s+)*(?:class|enum|interface|record)\s+(\w+)", re.M)
repetidos = 0
for carpeta in sorted(RAIZ.glob("parte-*/*/")):
    if filtro not in carpeta.name:
        continue
    donde = {}
    for java in sorted(carpeta.glob("*.java")):
        for nombre in TIPO.findall(java.read_text(encoding="utf-8")):
            donde.setdefault(nombre, []).append(java.name)
    for nombre, archivos in donde.items():
        if len(archivos) > 1:
            repetidos += 1
            print(f"✗ {carpeta.name}: la clase {nombre} está en {', '.join(archivos)}")
print("ninguna clase repetida dentro de un tema" if not repetidos else f"{repetidos} nombres de clase repetidos")
sys.exit(1 if fallos or repetidos else 0)
