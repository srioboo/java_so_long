# TODO

Problemas pendientes del port de C a Java.

## Hecho

- [x] Texturas conectadas: `AssetManager` carga las PNG desde el jar (`src/main/resources/textures/`)
  y `SceneRenderer` dibuja océano, muros, salida, peces y jugador como en `so_scene.c`.
- [x] Validación igualada con el C: mismo orden de comprobaciones y mismos mensajes, todo el océano
  tiene que ser alcanzable, el fichero tiene que terminar en salto de línea y los errores salen con
  código `1`.
- [x] Dos `P` en la misma fila: se mantiene el comportamiento del port (se rechaza el mapa), con el
  mapa `error-two-players-same-row.ber`.
- [x] `error-fish-blocked-3/4.ber` renombrados a `fish-next-to-player.ber` y `fish-behind-exit.ber`:
  son válidos en C y en Java (la salida se puede cruzar mientras queden peces).
- [x] Tests JUnit (`make test`, `./mvnw test`).
- [x] Maven Wrapper (`./mvnw`), alternativa `shasum -a 256` para macOS en `make test` y CI en
  GitHub Actions (Linux y macOS).
- [x] Quitados los `.c` de `validations/` y el código del port que no se usaba.

## Pendiente

- [ ] Mostrar el contador de movimientos como el C (`mlx_put_string` arriba a la izquierda) y revisar
  si se usa `dolphin_64_flop.png` para girar el delfín.
- [ ] Simplificar `Main` con el `main` de instancia de Java 25 (JEP 512):
  `void main(String[] args)` sin `public static`. A tener en cuenta:
  - quitar el constructor `private Main() { }`: el lanzador necesita uno no privado sin argumentos;
  - no se puede convertir en *compact source file* (fichero sin `class`): esos ficheros van en el
    paquete sin nombre y `Main` está en `org.sirantar`; tampoco se gana `IO.println` ni el import
    automático de `java.base`, que son solo de esos ficheros;
  - obliga a ejecutar con Java 25 o superior: compila también con `--release 21`, pero un JVM
    anterior no lo reconoce como punto de entrada y falla al lanzar el jar;
  - IDEs o herramientas antiguas pueden no reconocerlo como punto de entrada.
