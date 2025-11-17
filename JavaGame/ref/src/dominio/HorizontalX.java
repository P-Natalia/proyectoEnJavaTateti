//autor del proyecto: Natalia Peña, numero 242466
// Detector de 3 letras "X" horizontales
package dominio;

import java.util.ArrayList;
import java.util.List;

public class HorizontalX {
    
    public static List<Coordenada> buscarLineaHorizontalX(Tablero tablero) {
        System.out.println("🔍 Buscando 3 letras X horizontales...");
        
        // Para cada fila (A, B, C)
        for (int fila = 0; fila < 3; fila++) {
            // Patrón 1: A1-A2, A3-A4, A5-A6
            List<Coordenada> linea1 = verificarPatronHorizontal(tablero, fila, 0);
            if (!linea1.isEmpty()) {
                System.out.println("✅ Línea X horizontal encontrada en fila " + (char)('A' + fila) + " (patrón 1)");
                return linea1;
            }
            
            // Patrón 2: A2-A3, A4-A5, A6-? (no hay tercer par completo)
            // Solo hay espacio para 2 letras completas en este patrón, así que no puede ganar
        }
        return new ArrayList<>();
    }
    
    private static List<Coordenada> verificarPatronHorizontal(Tablero tablero, int fila, int colInicio) {
        List<Coordenada> celdas = new ArrayList<>();
        
        // Verificar 3 letras X consecutivas
        for (int i = 0; i < 3; i++) {
            int col1 = colInicio + (i * 2);
            int col2 = col1 + 1;
            
            // Verificar que las columnas estén dentro del tablero
            if (col2 >= tablero.getColumnas()) {
                return new ArrayList<>();
            }
            
            if (!tablero.esPosicionValida(fila, col2) || !LetraX.formanLetraX(tablero, fila, col1, fila, col2)) {
                return new ArrayList<>();
            }
            celdas.add(new Coordenada(fila, col1));
            celdas.add(new Coordenada(fila, col2));
        }
        return celdas;
    }
}


/*

Clase: HorizontalX
Propósito: Detectar 3 letras "X" consecutivas en línea horizontal.

Métodos:

buscarLineaHorizontalX(Tablero tablero): Busca línea ganadora horizontal de "X".

verificarPatronHorizontal(...): Verifica un patrón específico en una fila.
*/