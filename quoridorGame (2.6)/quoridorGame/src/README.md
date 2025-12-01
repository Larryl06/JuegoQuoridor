# Quoridor - Implementación en Java (MVC)

Este proyecto es una implementación **Simpleficada** del juego de mesa **Quoridor** en *Java*, utilizando la arquitectura **MVC (Modelo - Vista - Controlador)**.

El objetivo es rreproducir la lógica básica del juego:
 - Movimientos de dos jugadores por un tablero *9x9*.
 - Colocación de muros sin que se superpongan.
 - Verificación de caminos válidos mediante un algoritmo *BFS*.
 - Interacción completamente por *consola*.

# Características principales
 - Tablero fijo de 9x9. 
 - Dos jugadores.
 - Movimientos simples:
   - Arriba ('w')
   - Abajo ('s')
   - Izquierda ('a')
   - Derecha ('d')
   - **Sin saltos ni diagonales**
  
 - Sistema de muros:
  - Muros **verticales ('v')**
  - Muros **horizontales ('h')**
  - cada muro ocupa **2 espacios**
 - Validación completa de muros:
  - No se puede colocar encima de otros.
  - No se pueden cruzar.
  - No se permiten muros que bloqueen totalmente el camino de un jugador.
  - Búsqueda de caminos con **BFS** para validar cada muro colocado.
  - control de turnos por consola.
  - Condición de victoria: 
   - Jugador 1 gana al llegar a la **fila 9**.
   - Jugador 2 gana al llegar a la **fila 1**.
  - Opción para salir de la partida escribiendo **Exit**.

  # Estructura del proyecto

  src/
  └── quoridor
      ├── principal
      │   └── JuegoPrincipal.java
      │
      ├── modelo
      │   ├── Tablero.java
      │   ├── jugador.java
      │   └── muro.java
      │
      ├── controlador
      │   └── juegoControlador.java
      │
      └── vista
          └── VistaJuego.java

# Descripción de estructura

## Modelo 

Contiene toda la **lógica del juego**

### Tablero
- Maneja el tablero de 9x9.
- Administra la lista enlazada de muros.
- Valida:
  - Movimientos permitidos.
  - Bloqueos por muros.
  - Colocación legal de muros.
  - Existencia de caminos utilizando BFS.

### Jugador
- Representa a un juador
- Guarda: 
  - Fila actual.
  - Columna actual.
  - Cantidad de muros disponibles.
- Permite mover al jugador y gastar muros.

### Muro
- Nodo de una **Lista enlazadas**
- contiene: 
  - Fila.
  - Columna.
  - Tipo ('h' o 'v').
  - Referenci al siguiente muro.

## Controlador
Coordina las acciones del usuario.

### JuegoControlador
- controla: 
  - Turno de los jugadores.
  - Entrada de comandos ('w','a','s','d','m','Exit').
  - Llamadas al modelo para mover jugadores o colocar muros.
  - Validación de reglas del juego.
  - Comparación de vistoria.

## Vista
Encargada de mostrar información y leer entradas de consola.

### VistaJuego
- Dibuja el tabero en ASCII.
- Muestra la posición de los jugadores.
- Muestra los muros colocados.
- Solicita datos al usuario:
  - Movimientos.
  - Coordenadas de muros.
  - Orientación del muro.

## Controles del juego 
### Mover jugador
W -> Arriba
s -> Abajo
a -> Izquierda
d -> Derecha
### Colocar muro

Luego ingresar:

1. Fila (1 a 9)
2. Columna (1 a 9)
3. Tipo:
   - `h` = horizontal
   - `v` = vertical

Todos los muros son validados:
- No pueden pisar otros muros.
- No pueden bloquear por completo el paso.

###  Salir del juego (Exit)

## Condiciones de victoria

- **Jugador 1** gana al llegar a la **fila 9**.
- **Jugador 2** gana al llegar a la **fila 1**.


## Licencia

Este proyecto es de **uso académico**.
Puede ser modificado, compartido y reutilizado libremente con fines educativos. #Larryl06