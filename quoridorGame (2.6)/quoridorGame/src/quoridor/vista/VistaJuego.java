package quoridor.vista;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import quoridor.modelo.jugador;
import quoridor.modelo.Tablero;

public class VistaJuego {

    private BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public void mostrarTablero(Tablero tablero, jugador j1, jugador j2) {

        System.out.println("\n============= TABLERO =============");
        System.out.println("   1   2   3   4   5   6   7   8   "); // Guía de columnas superior

        for (int f = 0; f < tablero.getTamano(); f++) {
            System.out.print((f + 1) + " "); // Número de fila a la izquierda
            
            // --- FILA DE CASILLAS Y MUROS VERTICALES ---
            for (int c = 0; c < tablero.getTamano(); c++) {
                
                // 1. Lógica de Jugadores
                boolean j1Casilla = j1.getFila() == f && j1.getColumna() == c;
                boolean j2Casilla = j2.getFila() == f && j2.getColumna() == c;

                if (j1Casilla && j2Casilla) {
                    System.out.print("R/B");
                } else if (j1Casilla) {
                    System.out.print(" R ");
                } else if (j2Casilla) {
                    System.out.print(" B ");
                } else {
                    System.out.print(" . ");
                }

                // 2. DIBUJAR MUROS VERTICALES (|)
                // ESTO DEBE IR DENTRO DEL BUCLE 'for (int c...)'
                boolean muroVAqui = tablero.existeMuro(f, c, 'v');
                boolean muroVArriba = tablero.existeMuro(f - 1, c, 'v');

                if (muroVAqui || muroVArriba) {
                    System.out.print("|");
                } else {
                    System.out.print(" "); // Espacio si no hay muro
                }
            } // <--- AQUÍ SE CIERRA EL BUCLE DE COLUMNAS (c)
            
            System.out.println(); // Salto de línea al terminar la fila

            // --- FILA DE MUROS HORIZONTALES ---
            if (f < tablero.getTamano() - 1) { // No dibujar debajo de la última fila
                System.out.print("  "); // Espacio para alinear con los números
                for (int c = 0; c < tablero.getTamano(); c++) {

                    boolean muroHAqui = tablero.existeMuro(f, c, 'h');
                    boolean muroHIzquierda = tablero.existeMuro(f, c - 1, 'h');

                    if (muroHAqui || muroHIzquierda) {
                        System.out.print("--- ");
                    } else {
                        System.out.print("    "); 
                    }
                }
                System.out.println(); // Salto de línea tras los muros horizontales
            }
        }
        System.out.println();
    }

    public String leer(String mensaje) {
        System.out.print(mensaje);
        try {
            return br.readLine();
        } catch (IOException e) {
            System.out.println("Error leyendo entrada.");
            return "";
        }
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void posicionInicial(jugador inicialJ1, jugador inicialJ2) {
        // Corrección visual (+1) para coincidir con el tablero 1-9
        System.out.println("Posicion Inicial del Jugador1: " + (inicialJ1.getFila() + 1) + "," + (inicialJ1.getColumna() + 1));
        System.out.println("Posicion Inicial del Jugador2: " + (inicialJ2.getFila() + 1) + "," + (inicialJ2.getColumna() + 1));
    }
}