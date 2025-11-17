//autor del proyecto: Natalia Peña, numero 242466
package dominio;

public class Jugador {
    private String nombre;
    private int edad;
    private int partidasGanadas;
    private int partidasPerdidas;
    private int partidasEmpatadas;

    public Jugador(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.partidasGanadas = 0;
        this.partidasPerdidas = 0;
        this.partidasEmpatadas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    public int getPartidasPerdidas() {
        return partidasPerdidas;
    }

    public int getPartidasEmpatadas() {
        return partidasEmpatadas;
    }

    public void incrementarGanadas() {
        partidasGanadas++;
    }

    public void incrementarPerdidas() {
        partidasPerdidas++;
    }

    public void incrementarEmpatadas() {
        partidasEmpatadas++;
    }

    public int getTotalPartidas() {
        return partidasGanadas + partidasPerdidas + partidasEmpatadas;
    }

    public boolean esInvicto() {
        return partidasPerdidas == 0 && getTotalPartidas() > 0;
    }

    @Override
    public String toString() {
        return nombre + " (Edad: " + edad + ") - G: " + partidasGanadas + 
               ", P: " + partidasPerdidas + ", E: " + partidasEmpatadas;
    }
}


/*
Clase: Jugador
Propósito: Representar a un jugador con sus datos y estadísticas.

Métodos:

Jugador(String nombre, int edad): Constructor que inicializa un jugador.

incrementarGanadas(), incrementarPerdidas(), incrementarEmpatadas(): Actualizan estadísticas.

getTotalPartidas(): Calcula el total de partidas jugadas.

esInvicto(): Determina si el jugador nunca ha perdido.

Getters para acceder a las propiedades del jugador.


*/