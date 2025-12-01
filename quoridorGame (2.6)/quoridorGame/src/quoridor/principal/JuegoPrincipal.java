package quoridor.principal;

import quoridor.controlador.juegoControlador;

public class JuegoPrincipal {
    public static void main(String[] args) {

        juegoControlador juego = new juegoControlador();
        juego.iniciar();
    }
}

