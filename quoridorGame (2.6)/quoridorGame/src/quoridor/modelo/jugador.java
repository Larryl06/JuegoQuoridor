package quoridor.modelo; 

public class jugador {
    private int fila;
    private int columna; 
    private int muros;

    public jugador(int fila, int columna, int muros) {//Constructor inicial del jugador (inicialJ1 y inicialJ2 )
        this.fila = fila;
        this.columna = columna; 
        this.muros = muros;
    }

        public jugador(jugador activo) {//Constructor para jugadores activos (jugador1 y jugador2)
        this.fila = activo.fila;
        this.columna = activo.columna; 
        this.muros = activo.muros;
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }

    public void moverA(int nuevaFila, int nuevaColumna) {
        this.fila = nuevaFila;
        this.columna = nuevaColumna;
    }

    public int getMuros() { return muros; }

    public void usarMuro () {
        if (muros > 0)
        muros--; 
    }
}