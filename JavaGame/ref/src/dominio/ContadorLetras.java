//autor del proyecto: Natalia Peña, numero 242466
package dominio;

import java.util.HashSet;
import java.util.Set;

public class ContadorLetras {
    
    public static Set<LetraSimple> contarLetrasO(Tablero tablero) {
        Set<LetraSimple> letras = new HashSet<>();
        
        System.out.println("  === CONTEO DETALLADO DE LETRAS O ===");
        
        // Buscar letras O horizontales
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int col = 0; col < tablero.getColumnas() - 1; col++) {
                if (LetraO.formanLetraO(tablero, fila, col, fila, col + 1)) {
                    letras.add(new LetraSimple(fila, col, fila, col + 1));
                    System.out.println("    ✅ O: " + (char)('A' + fila) + (col+1) + 
                                     "-" + (char)('A' + fila) + (col+2));
                }
            }
        }
        
        // Buscar letras O verticales  
        for (int col = 0; col < tablero.getColumnas(); col++) {
            for (int fila = 0; fila < tablero.getFilas() - 1; fila++) {
                if (LetraO.formanLetraO(tablero, fila, col, fila + 1, col)) {
                    letras.add(new LetraSimple(fila, col, fila + 1, col));
                    System.out.println("    ✅ O: " + (char)('A' + fila) + (col+1) + 
                                     "-" + (char)('A' + (fila+1)) + (col+1));
                }
            }
        }
        
        System.out.println("  Total letras O encontradas: " + letras.size());
        return letras;
    }
    
    public static Set<LetraSimple> contarLetrasX(Tablero tablero) {
        Set<LetraSimple> letras = new HashSet<>();
        
        System.out.println("  === CONTEO DETALLADO DE LETRAS X ===");
        
        // Buscar letras X horizontales
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int col = 0; col < tablero.getColumnas() - 1; col++) {
                if (LetraX.formanLetraX(tablero, fila, col, fila, col + 1)) {
                    letras.add(new LetraSimple(fila, col, fila, col + 1));
                    System.out.println("    ✅ X: " + (char)('A' + fila) + (col+1) + 
                                     "-" + (char)('A' + fila) + (col+2));
                }
            }
        }
        
        // Buscar letras X verticales
        for (int col = 0; col < tablero.getColumnas(); col++) {
            for (int fila = 0; fila < tablero.getFilas() - 1; fila++) {
                if (LetraX.formanLetraX(tablero, fila, col, fila + 1, col)) {
                    letras.add(new LetraSimple(fila, col, fila + 1, col));
                    System.out.println("    ✅ X: " + (char)('A' + fila) + (col+1) + 
                                     "-" + (char)('A' + (fila+1)) + (col+1));
                }
            }
        }
        
        System.out.println("  Total letras X encontradas: " + letras.size());
        return letras;
    }
    
    // 🆕 Método para contar letras únicas (sin celdas compartidas)
    public static Set<LetraSimple> contarLetrasOUnicas(Tablero tablero) {
        Set<LetraSimple> todasLetras = contarLetrasO(tablero);
        return filtrarLetrasUnicas(todasLetras, "O");
    }
    
    public static Set<LetraSimple> contarLetrasXUnicas(Tablero tablero) {
        Set<LetraSimple> todasLetras = contarLetrasX(tablero);
        return filtrarLetrasUnicas(todasLetras, "X");
    }
    
    private static Set<LetraSimple> filtrarLetrasUnicas(Set<LetraSimple> todasLetras, String tipo) {
        Set<LetraSimple> letrasUnicas = new HashSet<>();
        Set<String> celdasUsadas = new HashSet<>();
        
        System.out.println("  Filtrando letras " + tipo + " únicas...");
        
        for (LetraSimple letra : todasLetras) {
            String celda1 = letra.getFila1() + "," + letra.getCol1();
            String celda2 = letra.getFila2() + "," + letra.getCol2();
            
            if (!celdasUsadas.contains(celda1) && !celdasUsadas.contains(celda2)) {
                letrasUnicas.add(letra);
                celdasUsadas.add(celda1);
                celdasUsadas.add(celda2);
                System.out.println("    Letra " + tipo + " única: " + 
                    (char)('A' + letra.getFila1()) + (letra.getCol1()+1) + "-" +
                    (char)('A' + letra.getFila2()) + (letra.getCol2()+1));
            }
        }
        
        System.out.println("  Total letras " + tipo + " únicas: " + letrasUnicas.size());
        return letrasUnicas;
    }
}



/*
Clase: ContadorLetras
Propósito: Contar y mostrar letras para debugging.

Métodos:

contarLetrasO(Tablero tablero): Cuenta todas las letras "O" en el tablero.

contarLetrasX(Tablero tablero): Cuenta todas las letras "X" en el tablero.

contarLetrasOUnicas(...), contarLetrasXUnicas(...): Cuentan letras sin celdas compartidas.
*/