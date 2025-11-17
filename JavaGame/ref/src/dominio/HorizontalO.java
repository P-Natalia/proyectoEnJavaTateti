//autor del proyecto: Natalia Peña, numero 242466
// HorizontalO.java - Detector de 3 letras "O" horizontales
package dominio;

import java.util.ArrayList;
import java.util.List;

public class HorizontalO {
    
    // La firma del método cambia a List<Coordenada>
    public static List<Coordenada> buscarLineaHorizontalO(Tablero tablero) {
        System.out.println("🔍 Buscando 3 letras O horizontales...");
        
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            // Se asume que el tablero original es de 3x6
            List<Coordenada> linea = verificarPatronHorizontal(tablero, fila, 0);
            if (!linea.isEmpty()) {
                System.out.println("✅ Línea O horizontal encontrada en fila " + (char)('A' + fila));
                return linea;
            }
        }
        return new ArrayList<>();
    }
    
    // La firma del método cambia a List<Coordenada>
    private static List<Coordenada> verificarPatronHorizontal(Tablero tablero, int fila, int colInicio) {
        // La lista ahora guarda objetos Coordenada
        List<Coordenada> celdas = new ArrayList<>();
        
        // Verificar 3 letras O consecutivas
        for (int i = 0; i < 3; i++) {
            int col1 = colInicio + (i * 2);
            int col2 = col1 + 1;
            
            if (!tablero.esPosicionValida(fila, col2) || !LetraO.formanLetraO(tablero, fila, col1, fila, col2)) {
                return new ArrayList<>();
            }
            
            // REEMPLAZO CLAVE: Se añaden objetos Coordenada
            celdas.add(new Coordenada(fila, col1));
            celdas.add(new Coordenada(fila, col2));
        }
        return celdas;
    }
}

/*
Clase: HorizontalO
Propósito: Detectar 3 letras "O" consecutivas en línea horizontal.

Métodos:

buscarLineaHorizontalO(Tablero tablero): Busca línea ganadora horizontal de "O".

verificarPatronHorizontal(...): Verifica un patrón específico en una fila.
*/