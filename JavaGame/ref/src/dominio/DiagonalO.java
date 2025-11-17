//autor del proyecto: Natalia Peña, numero 242466
// DiagonalO.java - Detector de 3 letras "O" diagonales (con patrón adicional)
package dominio;

import java.util.ArrayList;
import java.util.List;

public class DiagonalO {

    // La firma del método cambia a List<Coordenada>
    public static List<Coordenada> buscarLineaDiagonalO(Tablero tablero) {
        List<Coordenada> resultado = new ArrayList<>();

        int filas = tablero.getFilas();
        int columnas = tablero.getColumnas();

        // --- Diagonales descendentes (\) ---
        for (int r = 0; r <= filas - 3; r++) {
            for (int c = 0; c <= columnas - 4; c++) {
                boolean ok = true;
                List<Coordenada> temp = new ArrayList<>();
                
                for (int i = 0; i < 3; i++) {
                    int rf = r + i;
                    int c1 = c + i;
                    int c2 = c1 + 1;
                    
                    // Verificar la posición antes de intentar formar la letra O
                    if (!tablero.esPosicionValida(rf, c2) || !LetraO.formanLetraO(tablero, rf, c1, rf, c2)) {
                        ok = false;
                        break;
                    }
                    // REEMPLAZO CLAVE: Se añaden objetos Coordenada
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
                List<Coordenada> temp = new ArrayList<>();
                
                for (int i = 0; i < 3; i++) {
                    int rf = r + i;
                    int c1 = c - i;
                    int c2 = c1 + 1;
                    
                    if (!tablero.esPosicionValida(rf, c2) || !LetraO.formanLetraO(tablero, rf, c1, rf, c2)) {
                        ok = false;
                        break;
                    }
                    // REEMPLAZO CLAVE: Se añaden objetos Coordenada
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
Clase: DiagonalO
Propósito: Detectar 3 letras "O" consecutivas en línea diagonal.

Métodos:

buscarLineaDiagonalO(Tablero tablero): Busca línea ganadora diagonal de "O" en las 6 diagonales definidas.

*/