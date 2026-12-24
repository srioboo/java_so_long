# Mejoras propuestas

Ideas para hacer crecer el juego a partir de la versión `v0.1` (port básico del so_long en C).
Cada propuesta indica el esfuerzo aproximado (**bajo**, **medio** o **alto**) y sus riesgos.
Las tareas concretas y cortas están en [TODO.md](TODO.md).

## Punto de partida (v0.1)

- Swing + Java2D, sin bucle de juego: solo se repinta al pulsar una tecla.
- Casillas fijas de 64 px; la ventana mide lo que mide el mapa.
- El jugador salta de casilla en casilla, sin animación.
- Cinco PNG de 64×64, cargadas por separado desde el jar. Desde `v0.1.1` la salida es una puerta
  de madera propia (`wooden_door_64.png`) en lugar de la imagen con derechos de autor de la `v0.1`.
- Lo que se puede reutilizar tal cual en cualquier cambio: formato `.ber`, `MapLoader`,
  `MapValidator`/`BlockedValidator`, los mapas de `maps/` y sus tests.

## 1. Framework

| Opción | Ventajas | Inconvenientes | Esfuerzo |
|---|---|---|---|
| **Seguir con Swing/Java2D** | Sin dependencias, ya funciona, basta con el JDK | Sin aceleración gráfica fiable, sin audio ni animaciones de serie; todo a mano | bajo |
| **JavaFX** (OpenJFX) | Escena con nodos, animaciones y transiciones integradas, CSS, buen soporte HiDPI | Dependencia aparte del JDK; pensado para aplicaciones más que para juegos | medio |
| **FXGL** (motor sobre JavaFX) | Bucle de juego, entidades, físicas, audio y mapas por casillas listos | Comunidad más pequeña; atado a JavaFX | medio |
| **libGDX** (sobre LWJGL3/OpenGL) | Motor de juegos maduro: bucle, sprites, atlas, audio, cámaras, mapas Tiled; también 3D; escritorio, Android e iOS | Más estructura de proyecto (Gradle es lo habitual); hay que aprender su API | medio–alto |
| **jMonkeyEngine** | Motor 3D completo en Java (escena, luces, físicas) | Excesivo para un juego 2D; curva de aprendizaje | alto |

**Recomendación:** para seguir en 2D y aprender poco a poco, **libGDX**: es el estándar de facto para
juegos en Java y deja abierta la puerta al 3D y a móvil. Si se prefiere no salir del ecosistema del JDK
y dar prioridad a la interfaz (menús, pantallas), **JavaFX/FXGL**.

**Riesgo común:** cambiar de framework afecta a `graphics/`, `logic/GameSession` y `utils/Utils`
(teclado). Para limitarlo, separar antes la lógica (mapa, validación, movimiento) del dibujado,
de forma que la lógica no dependa de Swing (ver *Otros*).

## 2. 3D

De menor a mayor coste:

1. **2.5D isométrico** (esfuerzo medio): misma lógica de casillas, dibujado en rombos con sprites
   isométricos. Aporta profundidad sin motor 3D; se puede hacer en Swing o libGDX.
2. **3D con libGDX** (esfuerzo alto): muros como cubos con textura, océano como plano con un shader
   de olas, delfín y peces como modelos sencillos, cámara cenital o en tercera persona.
3. **3D con jMonkeyEngine** (esfuerzo alto): más herramientas (luces, sombras, físicas) a cambio de
   un proyecto más pesado.

En todos los casos el mapa `.ber` sigue siendo la fuente: cada carácter se convierte en un bloque.
**Riesgo:** necesita modelos 3D y hace que las texturas actuales dejen de servir tal cual.

## 3. Movimiento

- **Paso animado entre casillas** (medio): interpolar la posición durante ~150 ms en vez de saltar.
  Requiere un bucle de juego (ver siguiente punto).
- **Bucle de juego con tiempo fijo** (medio): actualizar y dibujar a 60 fps con un `Timer` de Swing
  o el bucle del framework. Es la base para animaciones, enemigos y efectos.
- **Tecla mantenida con cadencia controlada** (bajo): hoy depende de la repetición del sistema
  operativo; mejor mover una casilla cada X ms mientras la tecla esté pulsada.
- **Girar el delfín según la dirección** (bajo): usar `dolphin_64_flop.png` del proyecto C, o
  voltear la imagen al dibujarla. Ya está en [TODO.md](TODO.md).
- **Deshacer movimiento** y **reiniciar mapa** (bajo), útiles en mapas tipo puzle.
- **Retos nuevos** (medio–alto): enemigos que patrullan (tiburones), corrientes que empujan, peces
  que se mueven, límite de movimientos. El C no los tenía; habría que ampliar el formato `.ber`
  con caracteres nuevos y su validación.

## 4. Visualización en pantalla

- **Pantalla de victoria y de derrota** (bajo): hoy la ventana se cierra en cuanto se gana, así que
  el texto "YOU WIN!" que dibuja `SceneRenderer` nunca llega a verse.
- **Mapas más grandes que la pantalla** (medio): ahora la ventana crece con el mapa y puede salirse
  del monitor (el C limitaba a 1920 px de ancho). Opciones: cámara que sigue al jugador o escalar
  las casillas para que el mapa quepa.
- **Ventana redimensionable con escalado** (medio), conservando la proporción.
- **Contador de movimientos legible** (bajo): con fondo o sombra, en lugar del texto simple de
  ahora. Ya está en [TODO.md](TODO.md).
- **Menú y selección de mapa** (medio): elegir el mapa desde el juego en vez de pasarlo por la línea
  de comandos; pausa con `Esc`; récord de movimientos por mapa guardado en disco.

## 5. Texturas y PNG

- **Atlas de sprites** (medio): una sola imagen con todas las piezas en lugar de cinco ficheros;
  menos cargas y más fácil de ampliar. libGDX trae herramientas para generarlo.
- **Animaciones por fotogramas** (medio): agua que se mueve, pez que nada, delfín que salta.
- **Escalado nítido y HiDPI** (bajo): interpolación de vecino más cercano al escalar y texturas a
  128 px para pantallas de alta densidad.
- **Transiciones muro–agua** (medio): piezas de borde para que el mapa no se vea a cuadros.
- **Formato homogéneo** (bajo): `wall_64.png` es de paleta indexada y las demás RGBA; unificar en RGBA.
- **Derechos de las imágenes** (importante si se distribuye): la imagen de la salida, que tenía
  derechos de autor, ya está sustituida por una puerta propia. Falta revisar el origen y la licencia de las otras cuatro imágenes
  (muro, océano, pez y delfín, de la carpeta `orig/` del proyecto C) o cambiarlas por arte propio.

## 6. Otros

- **Separar lógica y dibujado** (medio): mover mapa, validación y movimiento a un módulo sin Swing.
  Facilita los tests y cualquier cambio de framework; es el primer paso recomendado antes de 1 y 2.
- **Sonido** (bajo–medio): al comer un pez, al ganar y música de fondo.
- **Niveles encadenados** (bajo): pasar al siguiente mapa al ganar.
- **Editor de mapas** (medio): crear y validar `.ber` desde el juego.
- **Licencia** (bajo): el repositorio no tiene `LICENSE`; elegir una antes de publicarlo.

## Orden sugerido

1. Pantalla de victoria, contador legible y giro del delfín (rápidas y visibles).
2. Separar lógica y dibujado.
3. Bucle de juego y movimiento animado.
4. Decidir framework (libGDX o JavaFX/FXGL) y migrar el dibujado.
5. Atlas, animaciones y arte propio para el resto de texturas.
6. Retos nuevos, menús y, si interesa, 3D.
