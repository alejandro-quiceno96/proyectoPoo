# Páramo: El Guardián del Frailejón

Videojuego de escritorio en Java y Swing, desarrollado para la materia de Programación Orientada a Objetos. El jugador controla un oso de anteojos que recorre el páramo, esquiva obstáculos y recoge gotas de agua para descontaminar zonas.

## Cómo ejecutar el juego

1. Abre la carpeta `ProyectoPOO` en IntelliJ IDEA.
2. En **File → Project Structure → Project**, selecciona **JDK 26**, la versión configurada y verificada para este proyecto.
3. Abre [Main.java](src/Vistas/Main.java) y ejecuta `Vistas.Main` con el botón verde junto al método `main`.
4. En la pantalla de bienvenida, selecciona **Iniciar**. También puedes consultar **Instrucciones** o abrir **Zonas**.

## Controles

| Tecla | Acción |
|---|---|
| `W`, `↑` o `Espacio` | Saltar. Pulsa de nuevo en el aire para hacer un doble salto. En modo cóndor, estas teclas sirven para subir. |
| `S` o `↓` | Agacharse. En modo cóndor, sirven para bajar. |
| `M` | Activar o desactivar la música. |

### Control de PS5 (DualSense)

El juego también se puede jugar con el control de PS5 por Bluetooth o por cable. Se usa la librería [Jamepad](https://github.com/libgdx/Jamepad), que ya está en la carpeta `lib` y agregada al módulo de IntelliJ.

Para conectarlo por Bluetooth: mantén presionados **PS + Create** hasta que la barra de luz parpadee y elige *DualSense Wireless Controller* en los ajustes de Bluetooth del computador. Conéctalo antes de abrir el juego.

| Botón | Acción |
|---|---|
| `X` o flecha arriba | Saltar / doble salto. En modo cóndor, subir. |
| Flecha abajo | Agacharse. En modo cóndor, bajar. |
| `Options` | Activar o desactivar la música. |
| Menú: `X` / `Triángulo` / `Cuadrado` | Iniciar / Instrucciones / Zonas. |
| Fin de partida: `X` / `Cuadrado` / `Círculo` | Reintentar / Zonas / Menú. |
| Instrucciones y Zonas: `Círculo` | Volver. |

El control vibra cuando el oso recibe un golpe. Si no hay control conectado, el juego funciona normal con el teclado.

## Mecánicas

- Empiezas con **3 vidas**. El frailejón recupera una vida hasta un máximo de **5**.
- Esquiva bolsas, trampas y nubes de humo. Las bolsas reducen temporalmente la velocidad del oso.
- Cada gota añade **10 puntos**. La distancia recorrida también suma al puntaje.
- La pluma transforma al oso en cóndor por un tiempo limitado. El escudo de niebla ralentiza las nubes de humo y protege frente a sus impactos y los de las trampas.
- En **Zonas**, usa las gotas acumuladas durante las partidas para descontaminar lugares del páramo.
- Al perder todas las vidas, puedes ingresar tu nombre para guardar el puntaje. La pantalla final muestra el **Top 3** y permite reintentar.

## Estructura del proyecto

| Carpeta | Contenido |
|---|---|
| [`src/Modelo`](src/Modelo) | Jugadores, obstáculos, recolectables, sprites y zonas contaminadas. |
| [`src/Vistas`](src/Vistas) | Ventana principal, paneles, controles y animaciones del protagonista. |
| [`src/Controlador`](src/Controlador) | Audio, control de PS5, historial de puntajes y progreso de las zonas. |
| [`src/resources`](src/resources) | Imágenes, fuentes y archivos de sonido. |

El juego usa un `Timer` de Swing para actualizar la partida y hilos de Java para reproducir audio. Los puntajes se guardan localmente en `puntajes.txt`. El saldo de gotas y el progreso de descontaminación se guardan en `zonas.txt`.

## Integrantes

- Michel Dahiana Rivera Cardona
- Jacobo Castañeda Alarcon
- Diego Alejandro Quiceno Hernandez
