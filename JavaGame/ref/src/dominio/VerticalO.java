//autor del proyecto: Natalia Peña, numero 242466
package dominio;

import java.util.ArrayList;
import java.util.List;

public class VerticalO {
    
    // La firma :List<Coordenada>
    public static List<Coordenada> buscarLineaVerticalO(Tablero tablero) {
        System.out.println("🔍 Buscando 3 letras O verticales...");
        
        // Solo verificar los grupos de columnas válidos: 0-1, 2-3, 4-5
        int[] grupos = {0, 2, 4};
        for (int col : grupos) {
            List<Coordenada> linea = verificarPatronVertical(tablero, col);
            if (!linea.isEmpty()) {
                System.out.println("✅ Línea O vertical encontrada en columnas " + (col+1) + "-" + (col+2));
                return linea;
            }
        }
        return new ArrayList<>();
    }
    
    // La firma del método: List<Coordenada>
    private static List<Coordenada> verificarPatronVertical(Tablero tablero, int col) {
        // La lista ahora guarda objetos Coordenada
        List<Coordenada> celdas = new ArrayList<>();
        
        // Verificar 3 letras O consecutivas verticales
        for (int fila = 0; fila < 3; fila++) {
            // Se necesita la verificación de posición válida, aunque la lógica de VerticalO la garantiza, se añade por seguridad
            if (!tablero.esPosicionValida(fila, col + 1) || !LetraO.formanLetraO(tablero, fila, col, fila, col + 1)) {
                return new ArrayList<>();
            }
            
            // Se añaden objetos Coordenada
            celdas.add(new Coordenada(fila, col));
            celdas.add(new Coordenada(fila, col + 1));
        }
        return celdas;
    }
}

/*
Clase: VerticalO
Propósito: Detectar 3 letras "O" consecutivas en línea vertical.

Métodos:

buscarLineaVerticalO(Tablero tablero): Busca línea ganadora vertical de "O" en grupos de columnas válidos (1-2, 3-4, 5-6).

verificarPatronVertical(...): Verifica un patrón específico en un grupo de columnas.


*/