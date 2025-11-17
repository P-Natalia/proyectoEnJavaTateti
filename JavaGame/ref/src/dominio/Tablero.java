//autor del proyecto: Natalia Peña, numero 242466
package dominio;

public class Tablero {
    private static final int FILAS = 3;
    private static final int COLUMNAS = 6;
    private String[][] celdas;

    public Tablero() {
        celdas = new String[FILAS][COLUMNAS];
        inicializar();
    }

    private void inicializar() {
        for (int i = 0; i < FILAS; i++) {
            for (int j = 0; j < COLUMNAS; j++) {
                celdas[i][j] = null;
            }
        }
    }
    
    public boolean colocarPieza(int fila, int columna, String pieza) {
        if (!esPosicionValida(fila, columna)) return false;
        if (celdas[fila][columna] != null) return false;
        celdas[fila][columna] = pieza;
        return true;
    }

    public boolean invertirPieza(int fila, int columna) {
        if (!esPosicionValida(fila, columna)) return false;
        if (celdas[fila][columna] == null) return false;
        String pieza = celdas[fila][columna];
        char color = pieza.charAt(0);
        char orientacion = pieza.charAt(1);
        char nuevaOrientacion = (orientacion == 'C') ? 'D' : 'C';
        celdas[fila][columna] = color + "" + nuevaOrientacion;
        return true;
    }

    public String obtenerPieza(int fila, int columna) {
        if (!esPosicionValida(fila, columna)) return null;
        return celdas[fila][columna];
    }

    public boolean esPosicionValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }
    
    // Método para verificar si una celda está vacía
    public boolean estaVacia(int fila, int columna) {
        return celdas[fila][columna] == null;
    }
    
    // Método para obtener el color de una pieza
    public Character obtenerColor(int fila, int columna) {
        if (estaVacia(fila, columna)) return null;
        return celdas[fila][columna].charAt(0);
    }
    
    // Método para obtener la orientación de una pieza
    public Character obtenerOrientacion(int fila, int columna) {
        if (estaVacia(fila, columna)) return null;
        return celdas[fila][columna].charAt(1);
    }
    
    // Método para limpiar el tablero (iniciar nueva partida)
    public void limpiar() {
        inicializar();
    }
    
    public void debugEstado() {
        System.out.println("Posiciones con piezas:");
        boolean hayPiezas = false;
        
        for (int fila = 0; fila < FILAS; fila++) {
            for (int col = 0; col < COLUMNAS; col++) {
                String pieza = celdas[fila][col];
                if (pieza != null) {
                    char filaChar = (char)('A' + fila);
                    int columnaNum = col + 1;
                    System.out.printf("  [%c%d] = %s (Color: %c, Orientación: %c)%n", 
                        filaChar, columnaNum, pieza, pieza.charAt(0), pieza.charAt(1));
                    hayPiezas = true;
                }
            }
        }
        
        if (!hayPiezas) {
            System.out.println("  No hay piezas en el tablero");
        }
        
        // Mostrar también el estado de las orientaciones
        System.out.println("Resumen de orientaciones por celda:");
        for (int fila = 0; fila < FILAS; fila++) {
            StringBuilder linea = new StringBuilder("  ");
            for (int col = 0; col < COLUMNAS; col++) {
                String pieza = celdas[fila][col];
                if (pieza != null) {
                    linea.append(pieza.charAt(1)).append(" ");
                } else {
                    linea.append(". ");
                }
            }
            System.out.println(linea.toString().trim());
        }
    }
}



/*
Clase: Tablero
Propósito: Representar el estado del tablero de juego y gestionar las piezas.

Métodos:

Tablero(): Constructor que inicializa un tablero vacío de 3x6.

inicializar(): Limpia todas las celdas del tablero.

colocarPieza(int fila, int columna, String pieza): Coloca una pieza en la posición especificada.

invertirPieza(int fila, int columna): Cambia la orientación de una pieza (C↔D).

obtenerPieza(int fila, int columna): Obtiene la representación de la pieza en una celda.

esPosicionValida(int fila, int columna): Verifica si las coordenadas están dentro del tablero.

estaVacia(int fila, int columna): Verifica si una celda está vacía.

obtenerColor(int fila, int columna): Obtiene el color (B/N) de una pieza.

obtenerOrientacion(int fila, int columna): Obtiene la orientación (C/D) de una pieza.

debugEstado(): Muestra información detallada del estado del tablero para debugging.


*/