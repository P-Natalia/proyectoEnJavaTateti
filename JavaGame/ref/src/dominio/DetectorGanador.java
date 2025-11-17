//autor del proyecto: Natalia Peña, numero 242466
package dominio;

import java.util.ArrayList;
import java.util.List;

public class DetectorGanador {
    private Tablero tablero;

    public DetectorGanador(Tablero tablero) {
        this.tablero = tablero;
    }

    /**
     * Detecta ganador.
     * - lineaGanadora: lista que se llena con las celdas ganadoras (formato {fila,col})
     * - turnoActual: el turno que figura actualmente en el juego (B o N).
     *
     * Retorna:
     *  'B' si gana Blanco (O)
     *  'N' si gana Negro  (X)
     *  ' ' si no hay ganador
     */
    public char detectarGanador(List<Coordenada> lineaGanadora, char turnoActual) {
        lineaGanadora.clear();

        System.out.println("\n" + "=".repeat(50));
        System.out.println("🎮 DETECCIÓN DE GANADOR - INICIANDO");
        System.out.println("=".repeat(50));

        // Buscar línea ganadora para O (Blanco)
        List<Coordenada> lineaO = DetectorGanadorO.buscarLineaGanadoraO(tablero);

        // Buscar línea ganadora para X (Negro)
        List<Coordenada> lineaX = DetectorGanadorX.buscarLineaGanadoraX(tablero);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("📊 RESULTADOS FINALES:");
        System.out.println("Línea O encontrada: " + (!lineaO.isEmpty()));
        System.out.println("Línea X encontrada: " + (!lineaX.isEmpty()));
        System.out.println("Turno actual: " + (turnoActual == 'B' ? "Blanco (O)" : "Negro (X)"));
        System.out.println("=".repeat(50));

        // ============================================================
        // ⚖️ RESOLVER CONFLICTOS - Regla del jugador que jugó
        // Si ambas letras (O y X) se forman al mismo tiempo,
        // gana el jugador que realizó la jugada (el ANTERIOR al turnoActual).
        // ============================================================
        if (!lineaO.isEmpty() && !lineaX.isEmpty()) {
            System.out.println("⚡ CONFLICTO DETECTADO: Ambas letras ganan simultáneamente");

            // El jugador que jugó es el anterior al turnoActual
            char jugadorQueJugo = (turnoActual == 'B') ? 'N' : 'B';
            System.out.println("  Jugador que realizó la jugada: " + (jugadorQueJugo == 'B' ? "Blanco (O)" : "Negro (X)"));

            if (jugadorQueJugo == 'N') {
                System.out.println("✅ DECISIÓN: GANA NEGRO - Jugador que hizo la jugada (objetivo: X)");
                lineaGanadora.addAll(lineaX);
                return 'N';
            } else {
                System.out.println("✅ DECISIÓN: GANA BLANCO - Jugador que hizo la jugada (objetivo: O)");
                lineaGanadora.addAll(lineaO);
                return 'B';
            }
        }

        // Si sólo O
        if (!lineaO.isEmpty()) {
            System.out.println("✅ GANA BLANCO - 3 letras O alineadas");
            lineaGanadora.addAll(lineaO);
            return 'B';
        }

        // Si sólo X
        if (!lineaX.isEmpty()) {
            System.out.println("✅ GANA NEGRO - 3 letras X alineadas");
            lineaGanadora.addAll(lineaX);
            return 'N';
        }

        System.out.println("❌ NO hay ganador - no se encontraron 3 letras alineadas");
        return ' ';
    }
}

/*
Clase: DetectorGanador
Propósito: Coordinar la detección de ganadores y resolver conflictos.

Métodos:

DetectorGanador(Tablero tablero): Constructor.

detectarGanador(List<int[]> lineaGanadora, char turnoActual): Detecta ganador y maneja conflictos cuando ambas letras se forman simultáneamente.
*/