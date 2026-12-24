# TODO

Problemas pendientes del port de C a Java.

## Hecho

- [x] Texturas conectadas: `AssetManager` carga las PNG desde el jar (`src/main/resources/textures/`)
  y `SceneRenderer` dibuja océano, muros, salida, peces y jugador como en `so_scene.c`.
- [x] Validación igualada con el C: mismo orden de comprobaciones y mismos mensajes, todo el océano
  tiene que ser alcanzable, el fichero tiene que terminar en salto de línea y los errores salen con
  código `1`. Comprobado mapa a mapa contra la validación compilada del proyecto C.

## Pendiente

- [ ] Dos `P` en la misma fila: el C solo cuenta una `P` por fila y acepta el mapa; el port las
  cuenta todas y lo rechaza ("More than one player is not allowed"). No se ha copiado el fallo del C.
- [ ] Renombrar `error-fish-blocked-3.ber` y `error-fish-blocked-4.ber`: son mapas válidos en C y en Java.
- [ ] Añadir tests (JUnit) que recorran `maps/` y comprueben qué mapas son válidos y cuáles no.
- [ ] Quitar `so_validate_blocked.c` y `so_validate_maps.c` de `src/main/java/.../validations/`.
