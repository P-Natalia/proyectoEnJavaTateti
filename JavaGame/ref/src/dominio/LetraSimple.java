//autor del proyecto: Natalia Peña, numero 242466
package dominio;

public class LetraSimple {
    private int fila1, col1, fila2, col2;
    
    public LetraSimple(int fila1, int col1, int fila2, int col2) {
        // Ordenar para evitar duplicados
        if (fila1 < fila2 || (fila1 == fila2 && col1 < col2)) {
            this.fila1 = fila1;
            this.col1 = col1;
            this.fila2 = fila2;
            this.col2 = col2;
        } else {
            this.fila1 = fila2;
            this.col1 = col2;
            this.fila2 = fila1;
            this.col2 = col1;
        }
    }
    
    // Getters...
    public int getFila1() { return fila1; }
    public int getCol1() { return col1; }
    public int getFila2() { return fila2; }
    public int getCol2() { return col2; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LetraSimple other = (LetraSimple) obj;
        return fila1 == other.fila1 && col1 == other.col1 && 
               fila2 == other.fila2 && col2 == other.col2;
    }
    
    @Override
    public int hashCode() {
        return (fila1 * 31 + col1) * 31 + (fila2 * 31 + col2);
    }
}


/*
Clase: LetraSimple
Propósito: Representar una letra formada por dos celdas adyacentes.

Métodos:

LetraSimple(int fila1, int col1, int fila2, int col2): Constructor.

Getters para acceder a las coordenadas.

equals(), hashCode(): Para uso en colecciones.


*/