# java_so_long

Port a Java (Swing) de **so_long**, un pequeño juego 2D por casillas escrito originalmente en C con MLX42.
Controlas a un delfín que debe comerse todos los peces del mapa y después llegar a la salida (la puerta de madera).

## Requisitos

- **JDK 25 o superior** (`java`, `javac` y `jar` en el `PATH`). Compruébalo con `java -version`.
- `make` (opcional: también puedes usar `run.sh`).
- Un entorno gráfico. Sin pantalla (modo *headless*) el juego solo valida el mapa y lo imprime por consola.

No hace falta tener Maven instalado: el `Makefile` y `run.sh` compilan directamente con el JDK, y el
proyecto incluye el Maven Wrapper (`./mvnw`) para quien prefiera Maven. Funciona en Linux y macOS.

## Inicio rápido

```bash
./run.sh                  # compila si hace falta y lanza maps/map.ber
./run.sh maps/maze.ber    # lanza otro mapa
```

o con `make`:

```bash
make run                  # compila si hace falta y lanza maps/map.ber
make run MAP=maps/maze.ber
```

## Construir

| Comando | Qué hace |
|---|---|
| `make` / `make build` | Compila las fuentes y genera `target/j_so_long.jar` |
| `make run [MAP=...]` | Compila si hay cambios y lanza el juego (por defecto `MAP=maps/map.ber`) |
| `make test` | Compila y pasa los tests JUnit |
| `make maps` | Lista los mapas disponibles |
| `make clean` | Borra `target/` |
| `make re` | Recompila desde cero |
| `make help` | Muestra la ayuda |

`run.sh` hace lo mismo en un solo paso: recompila si no existe el jar o si algún `.java` es más nuevo,
y después lanza el juego. Usa `./run.sh --rebuild [mapa]` para forzar la recompilación.

Para compilar con otra versión de Java: `make JAVA_RELEASE=26` o `JAVA_RELEASE=26 ./run.sh`.

## Tests

```bash
make test
```

Compila los tests de `src/test/java` y los pasa con JUnit 6. La primera vez descarga
`junit-platform-console-standalone` de Maven Central a `lib/` (necesita `curl` y red) y comprueba su
SHA-256 con `sha256sum` (Linux) o `shasum -a 256` (macOS). Cubren la validación de todos los mapas de `maps/` con los mismos mensajes que el C,
el movimiento del jugador, la carga de texturas y el dibujado de la escena.

Con Maven: `./mvnw test`.

### Con Maven o un IDE

El `pom.xml` está configurado para generar el mismo jar ejecutable. El Maven Wrapper descarga
Maven 3.9.16 la primera vez (en `~/.m2/wrapper`) y comprueba su SHA-256, así que no hace falta
instalarlo:

```bash
./mvnw package          # en Windows: mvnw.cmd package
java -jar target/j_so_long.jar maps/map.ber
```

Si tienes Maven instalado, `mvn package` hace lo mismo.

## Integración continua

`.github/workflows/ci.yml` ejecuta en GitHub Actions, en Linux y macOS, `make build`, `make test` y
`./mvnw -B verify` en cada push a `develop` o `main` y en cada pull request.

## Publicar una versión

`.github/workflows/release.yml` crea una Release de GitHub con el juego listo para descargar:

- `java_so_long-vX.Y.zip`: el jar, los mapas y este README; se juega con
  `java -jar j_so_long.jar maps/map.ber` dentro de la carpeta descomprimida;
- `j_so_long-vX.Y.jar`: solo el jar;
- `SHA256SUMS`: los checksums de los dos ficheros.

Se lanza solo al subir un tag `v*` que contenga el workflow:

```bash
git tag -a v0.2 -m "Versión 0.2"
git push origin v0.2
```

Para un tag anterior al workflow, como `v0.1`: *Actions → Release → Run workflow* e indicar el tag.
Antes de cada versión conviene actualizar `<version>` en `pom.xml`.

En IntelliJ IDEA basta con abrir el proyecto y ejecutar `org.sirantar.Main` pasando la ruta del mapa
como argumento del programa, con la raíz del proyecto como directorio de trabajo.

## Lanzar el jar a mano

```bash
java -jar target/j_so_long.jar ruta/al/mapa.ber
```

Las texturas van dentro del jar, así que se puede lanzar desde cualquier directorio.

## Controles

| Tecla | Acción |
|---|---|
| `W` / `↑` | Arriba |
| `A` / `←` | Izquierda |
| `S` / `↓` | Abajo |
| `D` / `→` | Derecha |
| `Esc` o cerrar la ventana | Salir |

## Mapas

Los mapas son ficheros de texto con extensión `.ber`. Cada carácter es una casilla:

| Carácter | Significado |
|---|---|
| `1` | Muro |
| `0` | Océano (espacio libre) |
| `P` | Jugador (posición inicial) |
| `C` | Pez (coleccionable) |
| `E` | Salida |

Ejemplo (`maps/map2.ber`):

```
11111
100C1
1E001
1P001
11111
```

Un mapa es válido si:

- tiene extensión `.ber`, al menos 3 filas y 3 columnas, y es rectangular;
- todas las filas, también la última, terminan en salto de línea (y no hay líneas vacías al final);
- está rodeado de muros;
- tiene exactamente un jugador, exactamente una salida y al menos un pez;
- no contiene otros caracteres;
- el jugador no está rodeado de muros;
- todas las casillas libres (océano, peces y salida) son alcanzables desde el jugador.
  Para comprobarlo se puede pasar por la salida.

Si el mapa no es válido, el programa imprime `Error` y el motivo, y termina con código de salida `1`.
Los mensajes y el orden de las comprobaciones son los mismos que en la versión en C.

### Mapas incluidos

- Jugables (del proyecto C): `map.ber`, `map0.ber`, `map1.ber`, `map2.ber`, `map-test.ber`, `map.is_correct.ber`,
  `fish-next-to-player.ber` y `fish-behind-exit.ber`. Estos dos se llamaban `error-fish-blocked-3.ber` y
  `error-fish-blocked-4.ber` en el proyecto C, pero son válidos: en `fish-behind-exit.ber` se llega al
  último pez cruzando la salida, que solo termina la partida cuando ya no quedan peces.
- Jugables (nuevos): `maze.ber` (laberinto), `islands.ber` (islas de muros), `ocean-big.ber` (mapa amplio).
- Inválidos, para probar la validación: `error-*.ber`, `map.ber.wrong` y `map.ger`.
  Nuevos: `error-fish-unreachable.ber`, `error-ocean-unreachable.ber`, `error-only-walls.ber` y
  `error-two-players-same-row.ber` (el C acepta este último porque solo cuenta una `P` por fila;
  el port lo rechaza a propósito).

Para probar todos los mapas sin abrir ventanas:

```bash
for f in maps/*; do echo "== $f"; java -Djava.awt.headless=true -jar target/j_so_long.jar "$f"; done
```

## Estructura del proyecto

```
src/main/java/org/sirantar/
├── Main.java                 punto de entrada (so_long.c)
├── graphics/                 dibujo de escena, jugador, peces y objetos (so_scene.c, so_player.c, so_fish.c, so_objects.c)
├── logic/                    sesión de juego, estado y texturas (so_manage_game.c, so_manage_images.c)
├── maps/                     carga y utilidades de mapas (so_map.c, so_map_utils.c)
├── utils/                    errores, teclado y utilidades (so_utils.c)
└── validations/              validación de mapas (so_validate_maps.c, so_validate_blocked.c)
src/test/java/org/sirantar/    tests JUnit
maps/                         mapas .ber
src/main/resources/textures/  texturas PNG de 64×64, empaquetadas en el jar (la puerta es propia; el resto, del proyecto C)
```

## Problemas conocidos y mejoras

- Tareas pendientes: [TODO.md](TODO.md).
- Ideas para hacer crecer el juego (framework, 3D, movimiento, pantalla, texturas): [MEJORAS.md](MEJORAS.md).
