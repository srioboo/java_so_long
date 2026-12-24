#!/usr/bin/env bash
# Compila (si hace falta) y lanza java_so_long.
# Uso: ./run.sh [ruta/al/mapa.ber]   (por defecto maps/map.ber)
#      ./run.sh --rebuild [mapa]     fuerza la recompilación
set -euo pipefail

cd "$(dirname "$0")"

JAVA_RELEASE="${JAVA_RELEASE:-25}"
JAR="target/j_so_long.jar"
CLASSES="target/classes"

rebuild=false
if [[ "${1:-}" == "--rebuild" ]]; then
    rebuild=true
    shift
fi
MAP="${1:-maps/map.ber}"

for tool in java javac jar; do
    command -v "$tool" >/dev/null || { echo "Error: no se encuentra '$tool'. Instala un JDK $JAVA_RELEASE o superior." >&2; exit 1; }
done

# Recompila si no hay jar o si algún fuente es más nuevo que él.
if $rebuild || [[ ! -f "$JAR" ]] || [[ -n "$(find src/main/java src/main/resources -type f -newer "$JAR" -print -quit)" ]]; then
    echo "Compilando..."
    rm -rf "$CLASSES"
    mkdir -p "$CLASSES"
    cp -r src/main/resources/. "$CLASSES"/
    find src/main/java -name '*.java' -print0 | xargs -0 javac --release "$JAVA_RELEASE" -encoding UTF-8 -d "$CLASSES"
    jar --create --file "$JAR" --main-class org.sirantar.Main -C "$CLASSES" .
fi

exec java -jar "$JAR" "$MAP"
