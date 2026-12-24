# TODO

Problemas pendientes del port de C a Java. Las mejoras de más alcance están en [MEJORAS.md](MEJORAS.md).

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
- [x] `Main` usa el `main` de instancia de Java 25 (JEP 512): `void main(String[] args)`, sin
  `public static` ni constructor privado. Hace falta ejecutar con Java 25 o superior.
- [x] La salida usa una puerta de madera propia (`wooden_door_64.png`) en lugar de la imagen
  anterior, que tenía derechos de autor.
- [x] Quitados los `.c` de `validations/` y el código del port que no se usaba.

## Pendiente

- [ ] Mostrar el contador de movimientos como el C (`mlx_put_string` arriba a la izquierda) y revisar
  si se usa `dolphin_64_flop.png` para girar el delfín.
