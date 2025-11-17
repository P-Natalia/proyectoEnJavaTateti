//autor del proyecto: Natalia Peña, numero 242466
// LetraO.java - Detector de letras "O" individuales

package dominio;

public class LetraO {

    public static boolean esLetraO(String pieza1, String pieza2) {
        if (pieza1 == null || pieza2 == null) return false;

        char orient1 = pieza1.charAt(1);
        char orient2 = pieza2.charAt(1);

        // Para O: primera celda C, segunda D, sin importar colores
        return orient1 == 'C' && orient2 == 'D';
    }

    public static boolean formanLetraO(Tablero tablero, int fila1, int col1, int fila2, int col2) {
        String pieza1 = tablero.obtenerPieza(fila1, col1);
        String pieza2 = tablero.obtenerPieza(fila2, col2);
        return esLetraO(pieza1, pieza2);
    }
}

/*
Clase: LetraO
Propósito: Detectar si dos piezas forman una letra "O".

Métodos:

esLetraO(String pieza1, String pieza2): Verifica si dos piezas forman "O" (C+D).

formanLetraO(Tablero tablero, ...): Verifica si dos celdas adyacentes forman "O".
*/