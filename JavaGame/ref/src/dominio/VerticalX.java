//autor del proyecto: Natalia Peña, numero 242466
//VerticalX.java - Detector de 3 letras "X" verticales
package dominio;

import java.util.ArrayList;
import java.util.List;

public class VerticalX {
    
    public static List<Coordenada> buscarLineaVerticalX(Tablero tablero) {
        System.out.println("🔍 Buscando 3 letras X verticales...");
        
        // Solo verificar los grupos de columnas válidos: 0-1, 2-3, 4-5
        int[] grupos = {0, 2, 4};
        for (int col : grupos) {
            List<Coordenada> linea = verificarPatronVertical(tablero, col);
            if (!linea.isEmpty()) {
                System.out.println("✅ Línea X vertical encontrada en columnas " + (col+1) + "-" + (col+2));
                return linea;
            }
        }
        return new ArrayList<>();
    }
    
    private static List<Coordenada> verificarPatronVertical(Tablero tablero, int col) {
        List<Coordenada> celdas = new ArrayList<>();
        
        // Verificar 3 letras X consecutivas verticales en el grupo de columnas col y col+1
        for (int fila = 0; fila < 3; fila++) {
            if (!LetraX.formanLetraX(tablero, fila, col, fila, col + 1)) {
                return new ArrayList<>();
            }
            celdas.add(new Coordenada(fila, col));
            celdas.add(new Coordenada(fila, col+1));
        }
        return celdas;
    }
}


/*
Clase: VerticalX
Propósito: Detectar 3 letras "X" consecutivas en línea vertical.

Métodos:

buscarLineaVerticalX(Tablero tablero): Busca línea ganadora vertical de "X" en grupos de columnas válidos.

verificarPatronVertical(...): Verifica un patrón específico en un grupo de columnas.
*/