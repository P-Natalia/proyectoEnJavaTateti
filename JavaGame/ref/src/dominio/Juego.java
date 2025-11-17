//autor del proyecto: Natalia Peña, numero 242466
package dominio;

import java.util.ArrayList;
import java.util.List;

public class Juego {

    private Tablero tablero;
    private char turnoActual;
    private boolean mostrarTitulos;
    private List<Coordenada> lineaGanadora;
    private char ganador;

    public Juego() {
        tablero = new Tablero();
        turnoActual = 'B';
        mostrarTitulos = true;
        lineaGanadora = new ArrayList<>();
        ganador = ' ';
    }

    public boolean colocarPieza(String jugada) {
        if (jugada.length() != 3) {
            return false;
        }
        char filaChar = jugada.charAt(0);
        char columnaChar = jugada.charAt(1);
        char orientacion = jugada.charAt(2);
        int fila = convertirFila(filaChar);
        int columna = Character.getNumericValue(columnaChar) - 1;

        if (!tablero.esPosicionValida(fila, columna)) {
            return false;
        }
        if (tablero.obtenerPieza(fila, columna) != null) {
            return false;
        }

        String pieza = turnoActual + "" + orientacion;
        return tablero.colocarPieza(fila, columna, pieza);
    }

    public boolean invertirPieza(String jugada) {
        if (jugada.length() != 3) {
            return false;
        }
        char filaChar = jugada.charAt(0);
        char columnaChar = jugada.charAt(1);
        int fila = convertirFila(filaChar);
        int columna = Character.getNumericValue(columnaChar) - 1;

        if (!tablero.esPosicionValida(fila, columna)) {
            return false;
        }
        String pieza = tablero.obtenerPieza(fila, columna);
        if (pieza == null || pieza.charAt(0) != turnoActual) {
            return false;
        }

        return tablero.invertirPieza(fila, columna);
    }

    private int convertirFila(char fila) {
        return Character.toUpperCase(fila) - 'A';
    }

    public void cambiarTurno() {
        turnoActual = (turnoActual == 'B') ? 'N' : 'B';
    }

    public char getTurnoActual() {
        return turnoActual;
    }

    public Tablero getTablero() {
        return tablero;
    }

    public boolean getMostrarTitulos() {
        return mostrarTitulos;
    }

    public List<Coordenada> getLineaGanadora() {
        return lineaGanadora;
    }

    public void setMostrarTitulos(boolean mostrar) {
        this.mostrarTitulos = mostrar;
    }

    public char getGanador() {
        return ganador;
    }
    //debug
    // Variable de control para detección
   // private boolean deteccionActiva = false;
    private boolean deteccionActiva = true;
    

    //solo para debug
//  Métodos para controlar la detección
 //   public void activarDeteccion() {
  //      this.deteccionActiva = true;
   //     System.out.println("🔓 DETECCIÓN DE GANADOR ACTIVADA");
   // }

    //para debug
  //  public void desactivarDeteccion() {
  //      this.deteccionActiva = false;
   //     System.out.println("🔒 DETECCIÓN DE GANADOR DESACTIVADA");
  //  }
    
//para debug
 //   public boolean isDeteccionActiva() {
  //      return deteccionActiva;
//    }

    // ==============================================
    // 🔍 DETECCIÓN DE GANADOR SIMPLIFICADA
    // ==============================================
    public char checkGanador() {
        // para debug Solo detectar si está activa la detección
      //  if (!deteccionActiva) {
       //     return ' ';
      //  }
        lineaGanadora.clear();
        ganador = ' ';

        // DEBUG: Mostrar estado completo del tablero
        System.out.println("\n=== DEBUG ESTADO DEL TABLERO ===");
        tablero.debugEstado();
        System.out.println("================================\n");

        // 🆕 USAR EL NUEVO DETECTOR
        DetectorGanador detector = new DetectorGanador(tablero);
        ganador = detector.detectarGanador(lineaGanadora, turnoActual);

        // DEBUG: Mostrar información de la línea ganadora si existe
        if (ganador != ' ') {
            System.out.println("=== INFORMACIÓN LÍNEA GANADORA ===");
            System.out.println("Celdas ganadoras: " + lineaGanadora.size());
            for (int i = 0; i < lineaGanadora.size(); i++) {
                // CORRECCIÓN 1: Obtener objeto Coordenada
                Coordenada celda = lineaGanadora.get(i);

                // CORRECCIÓN 2: Usar getters
                int fila = celda.getFila();
                int columna = celda.getColumna();

                char filaChar = (char) ('A' + fila);
                int columnaNum = columna + 1;
                String pieza = tablero.obtenerPieza(fila, columna);
                System.out.printf("  %d: [%c%d] = %s%n", i + 1, filaChar, columnaNum, pieza);
            }
            System.out.println("================================\n");
        }

        if (ganador == 'B') {
            System.out.println("✅ ¡Ganó el jugador Blanco (O)!");
        } else if (ganador == 'N') {
            System.out.println("✅ ¡Ganó el jugador Negro (X)!");
        }

        return ganador;
    }
}


/*
Clase: Juego
Propósito: Gestionar la lógica principal del juego, turnos y estado de la partida.

Métodos:

Juego(): Constructor que inicializa el tablero y variables del juego.

colocarPieza(String jugada): Procesa jugadas de colocación (ej: "A1C").

invertirPieza(String jugada): Procesa jugadas de inversión (ej: "A1I").

cambiarTurno(): Alterna entre jugador Blanco y Negro.

checkGanador(): Verifica si hay un ganador usando el DetectorGanador.

Getters/Setters para acceder al estado del juego.


*/