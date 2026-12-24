# TODO

Problemas conocidos del port de C a Java.

## Usar las texturas

- [ ] Conectar `AssetManager` con el renderizado. Ahora no se llama desde ningún sitio y
  `GameObjects` dibuja casillas de colores con Java2D.
- [ ] Dibujar muro, océano, salida, pez y jugador con las PNG de `textures/`
  (`wall_64.png`, `ocean_64.png`, `luffys_flag_64.png`, `clown-fish_64.png`, `dolphin_64.png`).
- [ ] Cargar las texturas como recursos del classpath (`src/main/resources`) para que el jar
  funcione desde cualquier directorio y no solo desde la raíz del proyecto.

## Igualar la validación de mapas con el C original

- [ ] `maps/error-fish-blocked-3.ber` y `maps/error-fish-blocked-4.ber` los rechaza el C, pero los
  acepta el port. Revisar `BlockedValidator` / `MapUtils` frente a `so_validate_blocked.c` y
  `so_validate_maps.c` (posiblemente el C no deja pasar por la salida `E` al buscar los peces).

## Código de salida

- [ ] `Utils.error` solo imprime el mensaje y el programa termina con código `0`. Debería salir con
  un código distinto de cero, como el C, para poder usarlo en scripts y tests.

## Otros

- [ ] Añadir tests (JUnit) que recorran `maps/` y comprueben qué mapas son válidos y cuáles no.
- [ ] Quitar `so_validate_blocked.c` y `so_validate_maps.c` de `src/main/java/.../validations/`
  cuando la validación esté portada del todo.
- [ ] Actualizar "Problemas conocidos" en `README.md` a medida que se resuelvan.
