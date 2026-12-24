# java_so_long

Port a Java (Swing) de **so_long**, un pequeño juego 2D por casillas escrito originalmente en C con MLX42.
Controlas a un delfín que debe comerse todos los peces del mapa y después llegar a la salida (la bandera).

## Requisitos

- **JDK 25 o superior** (`java`, `javac` y `jar` en el `PATH`). Compruébalo con `java -version`.
- `make` (opcional: también puedes usar `run.sh`).
- Un entorno gráfico. Sin pantalla (modo *headless*) el juego solo valida el mapa y lo imprime por consola.

No hace falta Maven: el `Makefile` y `run.sh` compilan directamente con el JDK.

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
| `make maps` | Lista los mapas disponibles |
| `make clean` | Borra `target/` |
| `make re` | Recompila desde cero |
| `make help` | Muestra la ayuda |

`run.sh` hace lo mismo en un solo paso: recompila si no existe el jar o si algún `.java` es más nuevo,
y después lanza el juego. Usa `./run.sh --rebuild [mapa]` para forzar la recompilación.

Para compilar con otra versión de Java: `make JAVA_RELEASE=26` o `JAVA_RELEASE=26 ./run.sh`.

### Con Maven o un IDE

El `pom.xml` está configurado para generar el mismo jar ejecutable:

```bash
mvn package
java -jar target/j_so_long.jar maps/map.ber
```

En IntelliJ IDEA basta con abrir el proyecto y ejecutar `org.sirantar.Main` pasando la ruta del mapa
como argumento del programa, con la raíz del proyecto como directorio de trabajo.

## Lanzar el jar a mano

```bash
java -jar target/j_so_long.jar ruta/al/mapa.ber
```

> Lánzalo desde la raíz del proyecto: `AssetManager` busca las texturas en `./textures/`,
> relativo al directorio actual.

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
- está rodeado de muros;
- tiene exactamente un jugador, exactamente una salida y al menos un pez;
- no contiene otros caracteres;
- todos los peces y la salida son alcanzables desde el jugador.

Si el mapa no es válido, el programa imprime `Error` y el motivo.

### Mapas incluidos

- Jugables (del proyecto C): `map.ber`, `map0.ber`, `map1.ber`, `map2.ber`, `map-test.ber`, `map.is_correct.ber`.
- Jugables (nuevos): `maze.ber` (laberinto), `islands.ber` (islas de muros), `ocean-big.ber` (mapa amplio).
- Inválidos, para probar la validación: `error-*.ber`, `map.ber.wrong` y `map.ger`.
  Nuevos: `error-fish-unreachable.ber` y `error-only-walls.ber`.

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
maps/                         mapas .ber
textures/                     texturas PNG de 64×64 (copiadas del proyecto C)
```

## Problemas conocidos

- `error-fish-blocked-3.ber` y `error-fish-blocked-4.ber`, que el juego en C rechaza, son aceptados por
  el port en Java (la validación de caminos todavía no es idéntica).
- Las texturas de `textures/` todavía no se usan: `AssetManager` existe pero el renderizado actual
  dibuja casillas de colores con Java2D.
- Ante un error de mapa el programa termina con código de salida `0`, no distinto de cero como en C.
