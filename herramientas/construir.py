#!/usr/bin/env python3
"""Construye todo lo derivado de los apuntes a partir de los `teoria.md`.

  - parte-X/NN-tema/teoria.html   (una página por tema, autocontenida)
  - index.html                    (portada con todos los temas)
  - docs/libro-java.md            (todos los temas en un único Markdown)
  - parte-X/NN-tema/Motor.java    (copia del motor de pruebas, en cada carpeta con Pruebas.java)

Uso (desde la raíz del proyecto):
    python3 -m venv .venv && .venv/bin/pip install markdown pygments   # solo la 1ª vez
    .venv/bin/python herramientas/construir.py

Convenciones de los teoria.md:
  - La 1ª línea puede ser  <!-- resumen: frase corta -->  (se usa en la portada).
  - Después, un único  # Tema N: Título.
  - Los bloques ```java que son programas completos empiezan con  // Nombre.java
    (así herramientas/verificar.py puede compilarlos).
"""
import html
import re
import shutil
import sys
from pathlib import Path

import markdown
from pygments.formatters import HtmlFormatter

RAIZ = Path(__file__).resolve().parent.parent
PARTES = {
    "parte-1-fundamentos": "Parte 1 · Fundamentos de programación",
    "parte-2-poo": "Parte 2 · Programación orientada a objetos",
}
TITULO_LIBRO = "Programación en Java desde cero"

CALLOUTS = {  # emoji inicial -> clase css
    "🎯": "objetivos",
    "📌": "importante",
    "💡": "consejo",
    "⚠": "ojo",
    "🚀": "ampliacion",
    "🧠": "piensa",
}


# --------------------------------------------------------------------------- datos
def descubrir_temas():
    temas = []
    for carpeta_parte, nombre_parte in PARTES.items():
        for md in sorted((RAIZ / carpeta_parte).glob("*/teoria.md")):
            texto = md.read_text(encoding="utf-8")
            m = re.search(r"^#\s+(.+)$", texto, re.M)
            r = re.match(r"\s*<!--\s*resumen:\s*(.*?)\s*-->", texto, re.S)
            temas.append({
                "parte": carpeta_parte,
                "nombre_parte": nombre_parte,
                "carpeta": md.parent,
                "md": md,
                "texto": texto,
                "titulo": m.group(1).strip().replace("`", "") if m else md.parent.name,
                "resumen": r.group(1) if r else "",
            })
    return temas


# --------------------------------------------------------------------------- html
def pygments_css():
    claro = HtmlFormatter(style="default").get_style_defs(".codehilite")
    oscuro = HtmlFormatter(style="monokai").get_style_defs(".codehilite")
    return claro + "\n@media (prefers-color-scheme: dark){\n" + oscuro + "\n}\n"


CSS = """
:root{--bg:#fff;--fg:#1f2430;--muted:#5c6370;--accent:#c2410c;--line:#e5e7eb;--side:#faf7f2;
--code-bg:#f6f8fa;--code-fg:#1f2430;--inline:#f1ece4;}
@media (prefers-color-scheme: dark){:root{--bg:#16181d;--fg:#e6e6e6;--muted:#9aa3b2;--accent:#fb923c;
--line:#2c313a;--side:#1b1e24;--code-bg:#1f2229;--code-fg:#e6e6e6;--inline:#2a2e37;}}
*{box-sizing:border-box}
html{scroll-behavior:smooth}
body{margin:0;background:var(--bg);color:var(--fg);font:17px/1.65 system-ui,-apple-system,"Segoe UI",Roboto,sans-serif;
display:flex;min-height:100vh}
nav.lateral{width:300px;flex:none;background:var(--side);border-right:1px solid var(--line);padding:1.2rem 1rem;
position:sticky;top:0;height:100vh;overflow-y:auto;font-size:.9rem;line-height:1.4}
nav.lateral h2{font-size:.72rem;letter-spacing:.08em;text-transform:uppercase;color:var(--muted);margin:1.4rem 0 .4rem}
nav.lateral a{color:var(--fg);text-decoration:none;display:block;padding:.28rem .5rem;border-radius:6px}
nav.lateral a:hover{background:var(--inline)}
nav.lateral a.actual{background:var(--accent);color:#fff;font-weight:600}
nav.lateral .sub a{font-size:.82rem;color:var(--muted);padding:.12rem .5rem .12rem 1.4rem}
nav.lateral .inicio{font-weight:700;font-size:1rem;margin-bottom:.3rem}
main{flex:1;min-width:0;padding:2.5rem 3rem 4rem}
article{max-width:820px;margin:0 auto}
h1{font-size:2.1rem;line-height:1.2;margin:.2rem 0 1.4rem;border-bottom:3px solid var(--accent);padding-bottom:.5rem}
h2{font-size:1.5rem;margin:2.6rem 0 .8rem;padding-top:.4rem;border-top:1px solid var(--line)}
h3{font-size:1.18rem;margin:1.8rem 0 .5rem;color:var(--accent)}
h4{margin:1.4rem 0 .4rem}
p,li{overflow-wrap:break-word}
a{color:var(--accent)}
code{font:.88em/1.4 ui-monospace,"Cascadia Code",Consolas,monospace;background:var(--inline);padding:.1em .35em;border-radius:4px}
.codehilite{background:var(--code-bg);border:1px solid var(--line);border-radius:10px;padding:.9rem 1.1rem;margin:1rem 0;overflow-x:auto}
.codehilite pre{margin:0;line-height:1.5}
.codehilite code{background:none;padding:0;font-size:.88rem}
table{border-collapse:collapse;margin:1.2rem 0;display:block;overflow-x:auto}
th,td{border:1px solid var(--line);padding:.45rem .8rem;text-align:left}
th{background:var(--side)}
blockquote{margin:1.3rem 0;padding:.7rem 1.1rem;border-left:5px solid var(--muted);background:var(--side);border-radius:0 8px 8px 0}
blockquote p{margin:.4rem 0}blockquote ul{margin:.3rem 0}
blockquote.objetivos{border-color:#2563eb}
blockquote.importante{border-color:#7c3aed}
blockquote.consejo{border-color:#16a34a}
blockquote.ojo{border-color:#dc2626}
blockquote.ampliacion{border-color:#0891b2;border-style:dashed}
blockquote.piensa{border-color:#d97706}
details{margin:.5rem 0}summary{cursor:pointer;color:var(--accent);font-weight:600}
.pie{display:flex;justify-content:space-between;gap:1rem;margin-top:4rem;padding-top:1.2rem;border-top:1px solid var(--line)}
.pie a{text-decoration:none;border:1px solid var(--line);border-radius:8px;padding:.6rem 1rem;max-width:48%}
.pie a:hover{border-color:var(--accent)}
.pie small{display:block;color:var(--muted)}
.tarjetas{display:grid;grid-template-columns:repeat(auto-fill,minmax(260px,1fr));gap:1rem;margin:1rem 0 2rem}
.tarjeta{display:block;border:1px solid var(--line);border-radius:10px;padding:.9rem 1.1rem;text-decoration:none;color:var(--fg);background:var(--side)}
.tarjeta:hover{border-color:var(--accent)}
.tarjeta b{display:block;color:var(--accent)}
.tarjeta span{font-size:.88rem;color:var(--muted)}
@media (max-width:900px){body{display:block}nav.lateral{position:static;width:auto;height:auto;border-right:0;border-bottom:1px solid var(--line)}
main{padding:1.5rem 1.1rem 3rem}}
@media print{nav.lateral,.pie{display:none}main{padding:0}}
"""


def md_a_html(texto):
    texto = re.sub(r"\A\s*<!--.*?-->\s*", "", texto, count=1, flags=re.S)
    # python-markdown fusiona citas separadas por una línea en blanco; un comentario HTML las separa.
    texto = re.sub(r"(\n>[^\n]*)\n\n(?=>)", r"\1\n\n<!-- -->\n\n", texto)
    md = markdown.Markdown(
        extensions=["fenced_code", "tables", "toc", "codehilite", "sane_lists"],
        extension_configs={
            "codehilite": {"guess_lang": False, "css_class": "codehilite"},
            "toc": {"toc_depth": "2"},
        },
    )
    cuerpo = md.convert(texto)

    def callout(m):
        for emoji, clase in CALLOUTS.items():
            if m.group(1).startswith(emoji):
                return f'<blockquote class="{clase}">\n<p><strong>{m.group(1)}'
        return m.group(0)

    cuerpo = re.sub(r"<blockquote>\s*<p><strong>([^<]*)", callout, cuerpo)
    # En tablas, python-markdown deja `\|` literal dentro de <code>; lo normalizamos.
    cuerpo = re.sub(r"<(td|th)>(.*?)</\1>", lambda m: f"<{m.group(1)}>{m.group(2).replace(chr(92) + '|', '|')}</{m.group(1)}>",
                    cuerpo, flags=re.S)
    return cuerpo, md.toc_tokens


def sidebar(temas, actual, prefijo):
    """prefijo: ruta relativa desde la página actual hasta la raíz del proyecto."""
    out = [f'<nav class="lateral"><a class="inicio" href="{prefijo}index.html">📚 {TITULO_LIBRO}</a>']
    parte_previa = None
    for t in temas:
        if t["parte"] != parte_previa:
            out.append(f'<h2>{html.escape(t["nombre_parte"])}</h2>')
            parte_previa = t["parte"]
        href = f'{prefijo}{t["parte"]}/{t["carpeta"].name}/teoria.html'
        clase = ' class="actual"' if t is actual else ""
        out.append(f'<a{clase} href="{href}">{html.escape(t["titulo"])}</a>')
        if t is actual and t.get("toc"):
            out.append('<div class="sub">')
            for h in t["toc"]:
                out.append(f'<a href="#{h["id"]}">{html.escape(re.sub(r"<[^>]+>", "", h["name"]))}</a>')
            out.append("</div>")
    out.append("</nav>")
    return "\n".join(out)


def pagina(titulo, nav, cuerpo, pie=""):
    return f"""<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>{html.escape(titulo)} · {TITULO_LIBRO}</title>
<style>
{pygments_css()}
{CSS}
</style>
</head>
<body>
{nav}
<main><article>
{cuerpo}
{pie}
</article></main>
</body>
</html>
"""


def construir_html(temas):
    for t in temas:
        t["cuerpo"], toc = md_a_html(t["texto"])
        # toc_tokens trae el H1 como único nodo raíz; las secciones (H2) son sus hijos
        t["toc"] = toc[0]["children"] if len(toc) == 1 and toc[0]["level"] == 1 else toc
    for i, t in enumerate(temas):
        nav = sidebar(temas, t, "../../")

        def enlace(otro, etiqueta):
            if otro is None:
                return "<span></span>"
            href = f'../../{otro["parte"]}/{otro["carpeta"].name}/teoria.html'
            return f'<a href="{href}"><small>{etiqueta}</small>{html.escape(otro["titulo"])}</a>'

        pie = '<div class="pie">{}{}</div>'.format(
            enlace(temas[i - 1] if i > 0 else None, "← Anterior"),
            enlace(temas[i + 1] if i + 1 < len(temas) else None, "Siguiente →"),
        )
        (t["carpeta"] / "teoria.html").write_text(pagina(t["titulo"], nav, t["cuerpo"], pie), encoding="utf-8")

    # portada
    partes_html = []
    parte_previa = None
    for t in temas:
        if t["parte"] != parte_previa:
            if parte_previa is not None:
                partes_html.append("</div>")
            partes_html.append(f'<h2>{html.escape(t["nombre_parte"])}</h2><div class="tarjetas">')
            parte_previa = t["parte"]
        href = f'{t["parte"]}/{t["carpeta"].name}/teoria.html'
        partes_html.append(
            f'<a class="tarjeta" href="{href}"><b>{html.escape(t["titulo"])}</b><span>{html.escape(t["resumen"])}</span></a>'
        )
    partes_html.append("</div>")
    portada = f"<h1>{TITULO_LIBRO}</h1>\n" + (RAIZ / "herramientas" / "portada.html").read_text(encoding="utf-8") + "\n".join(partes_html)
    (RAIZ / "index.html").write_text(pagina("Inicio", sidebar(temas, None, ""), portada), encoding="utf-8")


# --------------------------------------------------------------------------- libro .md
def desplazar_titulos(texto, n):
    """Baja n niveles los títulos Markdown, ignorando lo que haya dentro de bloques ```."""
    dentro = False
    salida = []
    for linea in texto.splitlines():
        if linea.lstrip().startswith("```"):
            dentro = not dentro
        elif not dentro and re.match(r"#{1,6}\s", linea):
            hashes, resto = linea.split(" ", 1)
            linea = "#" * min(6, len(hashes) + n) + " " + resto
        salida.append(linea)
    return "\n".join(salida)


def quitar_resumen(texto):
    return re.sub(r"\A\s*<!--.*?-->\s*", "", texto, count=1, flags=re.S)


def construir_libro(temas):
    trozos = [f"# {TITULO_LIBRO}\n"]
    trozos.append(desplazar_titulos((RAIZ / "docs" / "prefacio.md").read_text(encoding="utf-8"), 1))
    parte_previa = None
    for t in temas:
        if t["parte"] != parte_previa:
            trozos.append(f'\n---\n\n## {t["nombre_parte"]}\n')
            parte_previa = t["parte"]
        trozos.append(desplazar_titulos(quitar_resumen(t["texto"]), 2))
    trozos.append("\n---\n")
    trozos.append(desplazar_titulos((RAIZ / "docs" / "apendice-adaptacion.md").read_text(encoding="utf-8"), 1))
    (RAIZ / "docs" / "libro-java.md").write_text("\n\n".join(trozos).rstrip() + "\n", encoding="utf-8")


def copiar_motor():
    """Copia herramientas/Motor.java a cada carpeta de tema que tenga un Pruebas.java."""
    origen = RAIZ / "herramientas" / "Motor.java"
    n = 0
    for pruebas in sorted(RAIZ.glob("parte-*/*/Pruebas.java")):
        destino = pruebas.parent / "Motor.java"
        if not destino.exists() or destino.read_bytes() != origen.read_bytes():
            shutil.copyfile(origen, destino)
        n += 1
    return n


if __name__ == "__main__":
    temas = descubrir_temas()
    if not temas:
        sys.exit("No se ha encontrado ningún teoria.md")
    construir_html(temas)
    construir_libro(temas)
    n_motor = copiar_motor()
    print(f"OK: {len(temas)} temas -> HTML, index.html y docs/libro-java.md; Motor.java en {n_motor} carpeta(s) de ejercicios")
