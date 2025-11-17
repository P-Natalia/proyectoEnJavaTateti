//autor del proyecto: Natalia Peña, numero 242466
// DiagonalX.java - Detector de 3 letras "X" diagonales

package dominio;

import java.util.ArrayList;
import java.util.List;

public class DiagonalX {

    /**
     * Busca y retorna la lista de 6 celdas que forman 3 letras "X" diagonales.
     *  La firma del método ahora devuelve List<Coordenada>.
     */
    public static List<Coordenada> buscarLineaDiagonalX(Tablero tablero) {
        List<Coordenada> resultado = new ArrayList<>();

        int filas = tablero.getFilas();
        int columnas = tablero.getColumnas();

        // --- Diagonales descendentes (\) ---
        for (int r = 0; r <= filas - 3; r++) {
            for (int c = 0; c <= columnas - 4; c++) {
                boolean ok = true;
                //  Lista temporal de tipo List<Coordenada>
                List<Coordenada> temp = new ArrayList<>();
                
                for (int i = 0; i < 3; i++) {
                    int rf = r + i;
                    int c1 = c + i;
                    int c2 = c1 + 1;
                    
                    if (!tablero.esPosicionValida(rf, c2) || !LetraX.formanLetraX(tablero, rf, c1, rf, c2)) {
                        ok = false;
                        break;
                    }
                    //  Se añaden objetos Coordenada
                    temp.add(new Coordenada(rf, c1));
                    temp.add(new Coordenada(rf, c2));
                }
                if (ok) return temp;
            }
        }

        // --- Diagonales ascendentes (/) ---
        for (int r = 0; r <= filas - 3; r++) {
            for (int c = 2; c <= columnas - 2; c++) {
                boolean ok = true;
                //  Lista temporal de tipo List<Coordenada>
                List<Coordenada> temp = new ArrayList<>();
                
                for (int i = 0; i < 3; i++) {
                    int rf = r + i;
                    int c1 = c - i;
                    int c2 = c1 + 1;
                    
                    if (!tablero.esPosicionValida(rf, c2) || !LetraX.formanLetraX(tablero, rf, c1, rf, c2)) {
                        ok = false;
                        break;
                    }
                    // Se añaden objetos Coordenada
                    temp.add(new Coordenada(rf, c1));
                    temp.add(new Coordenada(rf, c2));
                }
                if (ok) return temp;
            }
        }

        return resultado;
    }
}

/*
Clase: DiagonalX
Propósito: Detectar 3 letras "X" consecutivas en línea diagonal.

Métodos:

buscarLineaDiagonalX(Tablero tablero): Busca línea ganadora diagonal de "X" en las 6 diagonales definidas.
*/