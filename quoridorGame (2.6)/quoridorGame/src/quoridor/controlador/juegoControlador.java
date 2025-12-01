package quoridor.controlador;

import quoridor.modelo.*;
import quoridor.vista.VistaJuego;

public class juegoControlador {

    private Tablero tablero;
    private jugador inicialJ1;
    private jugador inicialJ2;
    private jugador jugador1;
    private jugador jugador2;
    private VistaJuego vista;

    public juegoControlador() {
        tablero = new Tablero();
        vista = new VistaJuego();

        // posiciones iniciales
        inicialJ1 = new jugador(0, 4, 10);
        inicialJ2 = new jugador(8, 4, 10);
        jugador1 = new jugador(inicialJ1);
        jugador2 = new jugador(inicialJ2);
    }

    public void iniciar() {

        boolean turnoJ1 = true;
        boolean accionRealizada = false;

        while (true) {

            vista.mostrarTablero(tablero, jugador1, jugador2);

            jugador actual = turnoJ1 ? jugador1 : jugador2;
            String nombre  = turnoJ1 ? "Jugador 1" : "Jugador 2";

            vista.mostrarMensaje("Turno de " + nombre + " (Muros: " + actual.getMuros() + ")");
            String comando = vista.leer(
                nombre + " → Escribe 'w,a,s,d' para mover | 'm' para muro | 'Exit' para salir: "
            );

            accionRealizada = false;

            // ---------------- SALIR ----------------
            if (comando.equalsIgnoreCase("Exit")) {
                vista.mostrarMensaje("La partida ha sido terminada.");
                vista.posicionInicial(inicialJ1, inicialJ2);
                break;
            }

            // ------------- COLOCAR MURO -------------
            else if (comando.equalsIgnoreCase("m")) {

                if (actual.getMuros() <= 0) {
                    vista.mostrarMensaje("¡No te quedan muros!");
                } else {
                    try {
                        String filaStr = vista.leer("Ingrese el número de FILA (1-9): ");
                        int f = Integer.parseInt(filaStr) - 1;

                        String colStr  = vista.leer("Ingrese el número de COLUMNA (1-9): ");
                        int c = Integer.parseInt(colStr) - 1;

                        String tipoStr = vista.leer("Ingrese la ORIENTACIÓN (h = horizontal, v = vertical): ");
                        char t = tipoStr.toLowerCase().charAt(0);

                        // Rango básico
                        if (f < 0 || f >= 9 || c < 0 || c >= 9) {
                            vista.mostrarMensaje("Posición fuera de rango (recuerda que el muro ocupa 2 espacios).");
                        }
                        // primero: que no pise otro muro
                        else if (!tablero.puedeColocarMuro(f, c, t)) {
                            vista.mostrarMensaje("¡Ese muro pisa o se cruza con otro muro!");
                        }
                        else {
                            // colocación temporal
                            tablero.agregarMuro(f, c, t);

                            // validar que NO bloquee todos los caminos
                            if (!tablero.hayCamino(jugador1, jugador2)) {
                                tablero.removerMuro(f, c, t);
                                vista.mostrarMensaje(
                                    "Ese muro bloquearía todos los caminos. Movimiento inválido."
                                );
                            } else {
                                actual.usarMuro();
                                accionRealizada = true;
                                vista.mostrarMensaje("Muro colocado correctamente.");
                            }
                        }

                    } catch (Exception e) {
                        vista.mostrarMensaje(
                            "Error: Debes ingresar números para fila/columna y 'h' o 'v' para orientación."
                        );
                    }
                }
            }

            // ------------- MOVIMIENTO -------------
            else if (comando.equals("w") || comando.equals("s") ||
                     comando.equals("a") || comando.equals("d")) {

                int nuevaFila = actual.getFila();
                int nuevaCol  = actual.getColumna();

                if (comando.equals("w")) nuevaFila--;
                if (comando.equals("s")) nuevaFila++;
                if (comando.equals("a")) nuevaCol--;
                if (comando.equals("d")) nuevaCol++;

                if (tablero.puedeMover(actual, nuevaFila, nuevaCol)) {
                    actual.moverA(nuevaFila, nuevaCol);
                    accionRealizada = true;
                } else {
                    vista.mostrarMensaje("Movimiento inválido.");
                }

                // Victoria jugador 1
                if (actual == jugador1 && actual.getFila() == 8) {
                    vista.mostrarTablero(tablero, jugador1, jugador2);
                    vista.mostrarMensaje("¡JUGADOR 1 HA GANADO!");
                    break;
                }
                // Victoria jugador 2
                if (actual == jugador2 && actual.getFila() == 0) {
                    vista.mostrarTablero(tablero, jugador1, jugador2);
                    vista.mostrarMensaje("¡JUGADOR 2 HA GANADO!");
                    break;
                }
            }

            // ------------- COMANDO DESCONOCIDO -------------
            else {
                vista.mostrarMensaje("Comando no reconocido.");
            }

            // Cambio de turno solo si se hizo algo válido
            if (accionRealizada) {
                turnoJ1 = !turnoJ1;
            }
        }
    }
}
