package quoridor.modelo;

import java.util.LinkedList;
import java.util.Queue;

public class Tablero {

    private final int TAMANO = 9;
    private muro cabeza = null; // lista enlazada de muros

    public int getTamano() {
        return TAMANO;
    }

    // =======================================
    //           GESTIÓN DE MUROS
    // =======================================
    public void agregarMuro(int fila, int columna, char tipo) {
        muro nuevo = new muro(fila, columna, tipo);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    public boolean existeMuro(int fila, int columna, char tipo) {
        muro actual = cabeza;
        while (actual != null) {
            if (actual.fila == fila &&
                actual.columna == columna &&
                actual.tipo == tipo)
                return true;
            actual = actual.siguiente;
        }
        return false;
    }

    // ===========================
    // VALIDACION REAL DE MUROS
    // ===========================
    public boolean puedeColocarMuro(int f, int c, char t) {

        t = Character.toLowerCase(t);

        if (f < 0 || c < 0 || f >= TAMANO || c >= TAMANO)
            return false;

        // ---------------------------
        // MURO VERTICAL
        // ---------------------------
        if (t == 'v') {

            // Ocupa (f,c) y (f+1,c)
            if (f + 1 >= TAMANO)
                return false;

            // Ninguna mitad debe existir
            if (existeMuro(f, c, 'v')) return false;
            if (existeMuro(f + 1, c, 'v')) return false;

            return true;
        }

        // ---------------------------
        // MURO HORIZONTAL
        // ---------------------------
        if (t == 'h') {

            // Ocupa (f,c) y (f,c+1)
            if (c + 1 >= TAMANO)
                return false;

            if (existeMuro(f, c, 'h')) return false;
            if (existeMuro(f, c + 1, 'h')) return false;

            return true;
        }

        return false;
    }



    public void removerMuro(int fila, int columna, char tipo) {

        if (cabeza == null)
            return;

        if (cabeza.fila == fila &&
            cabeza.columna == columna &&
            cabeza.tipo == tipo) {

            cabeza = cabeza.siguiente;
            return;
        }

        muro actual = cabeza;

        while (actual.siguiente != null) {
            if (actual.siguiente.fila == fila &&
                actual.siguiente.columna == columna &&
                actual.siguiente.tipo == tipo) {

                actual.siguiente = actual.siguiente.siguiente;
                return;
            }
            actual = actual.siguiente;
        }
    }


    // =======================================
    //     MOVIMIENTO Y BLOQUEO POR MUROS
    // =======================================

    public boolean puedeMover(jugador j, int nuevaFila, int nuevaCol) {

        if (nuevaFila < 0 || nuevaFila >= TAMANO ||
            nuevaCol < 0 || nuevaCol >= TAMANO)
            return false;

        int df = Math.abs(j.getFila() - nuevaFila);
        int dc = Math.abs(j.getColumna() - nuevaCol);

        if (df + dc != 1)
            return false;

        return !hayBloqueo(
                j.getFila(),
                j.getColumna(),
                nuevaFila,
                nuevaCol
        );
    }


    public boolean hayBloqueo(int fOrig, int cOrig, int fDest, int cDest) {

        // MOVIMIENTO VERTICAL
        if (fOrig != fDest) {

            int filaMuro = Math.min(fOrig, fDest);

            return existeMuro(filaMuro, cOrig, 'h') ||
                existeMuro(filaMuro, cOrig - 1, 'h');
        }

        // MOVIMIENTO HORIZONTAL
        if (cOrig != cDest) {

            int colMuro = Math.min(cOrig, cDest);

            return existeMuro(fOrig, colMuro, 'v') ||
                existeMuro(fOrig - 1, colMuro, 'v');
        }

        return false;
    }


    // =======================================
    //       VALIDACIÓN DE CAMINO (BFS)
    // =======================================

    public boolean hayCamino(jugador j1, jugador j2) {
        return bfs(j1, 8) && bfs(j2, 0);
    }

    private boolean bfs(jugador j, int metaFila) {

        boolean[][] visitado = new boolean[TAMANO][TAMANO];
        Queue<int[]> cola = new LinkedList<>();

        cola.add(new int[]{j.getFila(), j.getColumna()});
        visitado[j.getFila()][j.getColumna()] = true;

        while (!cola.isEmpty()) {

            int[] pos = cola.poll();
            int f = pos[0];
            int c = pos[1];

            if (f == metaFila)
                return true;

            int[][] movs = {
                    {-1, 0},
                    {1, 0},
                    {0, -1},
                    {0, 1}
            };

            for (int[] m : movs) {

                int nf = f + m[0];
                int nc = c + m[1];

                if (nf < 0 || nf >= TAMANO ||
                    nc < 0 || nc >= TAMANO)
                    continue;

                if (!visitado[nf][nc]) {

                    if (!hayBloqueo(f, c, nf, nc)) {

                        visitado[nf][nc] = true;
                        cola.add(new int[]{nf, nc});
                    }
                }
            }
        }

        return false;
    }
}
