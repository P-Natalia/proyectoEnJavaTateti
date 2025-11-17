//autor del proyecto: Natalia Peña, numero 242466
//detector de las letras "X" individuales
package dominio;

public class LetraX {
    
    public static boolean esLetraX(String pieza1, String pieza2) {
        if (pieza1 == null || pieza2 == null) return false;

        char orient1 = pieza1.charAt(1);
        char orient2 = pieza2.charAt(1);

        // Debe cumplir orientación D->C, sin importar colores
        return orient1 == 'D' && orient2 == 'C';
    }

    public static boolean formanLetraX(Tablero tablero, int fila1, int col1, int fila2, int col2) {
        String pieza1 = tablero.obtenerPieza(fila1, col1);
        String pieza2 = tablero.obtenerPieza(fila2, col2);
        return esLetraX(pieza1, pieza2);
    }
}

/*
Clase: LetraX
Propósito: Detectar si dos piezas forman una letra "X".

Métodos:

esLetraX(String pieza1, String pieza2): Verifica si dos piezas forman "X" (D+C).

formanLetraX(Tablero tablero, ...): Verifica si dos celdas adyacentes forman "X".


*/