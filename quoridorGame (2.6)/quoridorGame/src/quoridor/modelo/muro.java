package quoridor.modelo;

public class muro  {
    public int fila; 
    public int columna; 
    public char tipo; // 'H' horizontal, 'V' vertical
    public muro siguiente; 

    public muro (int fila, int columna, char tipo) {
        this.fila = fila;
        this.columna = columna; 
        this.tipo = tipo; 
        this.siguiente = null;
    }
}