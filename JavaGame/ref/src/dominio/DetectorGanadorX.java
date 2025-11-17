//autor del proyecto: Natalia Peña, numero 242466
// DetectorGanadorX.java - Coordinador para "X"
package dominio;

import java.util.ArrayList;
import java.util.List;

public class DetectorGanadorX {
    
    /**
     * Busca líneas ganadoras de "X" en todas las direcciones.
     * CAMBIO 1: La firma del método ahora devuelve List<Coordenada>.
     */
    public static List<Coordenada> buscarLineaGanadoraX(Tablero tablero) {
        System.out.println("🎯 BUSCANDO GANADOR X...");
        
        // CAMBIO 2: La variable local ahora es de tipo List<Coordenada>
        List<Coordenada> linea;
        
        // Asumiendo que HorizontalX también fue refactorizado.
        System.out.println("🔍 Buscando 3 letras X horizontales...");
        linea = HorizontalX.buscarLineaHorizontalX(tablero);
        if (!linea.isEmpty()) return linea;
        
        System.out.println("🔍 Buscando 3 letras X verticales...");
        linea = VerticalX.buscarLineaVerticalX(tablero); // Recibe List<Coordenada>
        if (!linea.isEmpty()) return linea;
        
        System.out.println("🔍 Buscando 3 letras X diagonales...");
        linea = DiagonalX.buscarLineaDiagonalX(tablero); // Recibe List<Coordenada>
        
        return linea;
    }
}

/*
Clase: DetectorGanadorX
Propósito: Coordinar la búsqueda de líneas ganadoras de "X".

Métodos:

buscarLineaGanadoraX(Tablero tablero): Busca líneas ganadoras de "X" en todas las direcciones
*/