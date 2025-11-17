//autor del proyecto: Natalia Peña, numero 242466
//DetectorGanadorO.java - Coordinador para "O"
// Archivo: DetectorGanadorO.java (REFRACTORIZADO)
package dominio;

import java.util.ArrayList;
import java.util.List;

public class DetectorGanadorO {
    
    /**
     * Busca la línea ganadora 'O' en todas las direcciones.
     * La firma cambia para retornar List<Coordenada>.
     */
    public static List<Coordenada> buscarLineaGanadoraO(Tablero tablero) {
        System.out.println("🎯 BUSCANDO GANADOR O...");
        
        // La variable local ahora es de tipo List<Coordenada>
        List<Coordenada> linea;
        
        // Buscar en todas las direcciones
        
        // 1. Horizontal
        System.out.println("🔍 Buscando 3 letras O horizontales...");
        // El método de HorizontalO fue adaptado para retornar List<Coordenada>
        linea = HorizontalO.buscarLineaHorizontalO(tablero);
        if (!linea.isEmpty()) return linea;
        
        // 2. Vertical
        System.out.println("🔍 Buscando 3 letras O verticales...");
        // El método de VerticalO fue adaptado para retornar List<Coordenada>
        linea = VerticalO.buscarLineaVerticalO(tablero);
        if (!linea.isEmpty()) return linea;
        
        // 3. Diagonal
        System.out.println("🔍 Buscando 3 letras O diagonales...");
        // El método de DiagonalO fue adaptado para retornar List<Coordenada>
        linea = DiagonalO.buscarLineaDiagonalO(tablero);
        
        return linea;
    }
}

/*
Clase: DetectorGanadorO
Propósito: Coordinar la búsqueda de líneas ganadoras de "O".

Métodos:

buscarLineaGanadoraO(Tablero tablero): Busca líneas ganadoras de "O" en todas las direcciones.


No contiene lógica de bucles ni de creación de coordenadas; 
simplemente delega la tarea a las clases específicas (HorizontalO, VerticalO, etc.). 
Una vez que estas clases fueron refactorizadas para devolver List<Coordenada>,
el coordinador solo necesita actualizar su contrato (List<Coordenada>) para mantener la consistencia del sistema.
*/