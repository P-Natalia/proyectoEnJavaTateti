//autor del proyecto: Natalia Peña, numero 242466
package interfaz;

import dominio.Juego;
import dominio.Coordenada;
import dominio.Tablero;
import dominio.Jugador;
import dominio.GestionJugadores;
import java.util.List;
import java.util.Scanner;
import java.nio.charset.StandardCharsets;
import java.io.PrintStream;

public class Consola {
    private Juego juego;
    private Scanner scanner;
    private char tipoGanadorActual;
    private Jugador jugadorBlanco;
    private Jugador jugadorNegro;
    private GestionJugadores gestionJugadores;

    public Consola(Jugador blanco, Jugador negro, GestionJugadores gestion) {
        try {
            System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8.name()));
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8.name()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        juego = new Juego();
        scanner = new Scanner(System.in);
        tipoGanadorActual = ' ';
        this.jugadorBlanco = blanco;
        this.jugadorNegro = negro;
        this.gestionJugadores = gestion;
    }

    public void mostrarTablero() {
        mostrarTablero(tipoGanadorActual);
    }

    public void mostrarTablero(char tipoGanador) {
        Tablero tablero = juego.getTablero();
        boolean mostrarTitulos = juego.getMostrarTitulos();
        List<Coordenada> lineaGanadora = juego.getLineaGanadora();

        // Mostrar números de columnas si los títulos están activados
        if (mostrarTitulos) {
            System.out.print("  ");
            for (int j = 0; j < tablero.getColumnas(); j++) {
                System.out.print(" " + (j + 1) + " ");
            }
            System.out.println();
        }

        // Línea superior del tablero
        System.out.print("  +");
        for (int j = 0; j < tablero.getColumnas(); j++) {
            System.out.print("--+");
        }
        System.out.println();

        // Contenido del tablero (3 filas A, B, C)
        for (int i = 0; i < tablero.getFilas(); i++) {
            // Para cada fila, mostramos 3 líneas de altura
            for (int lineaInterna = 0; lineaInterna < 3; lineaInterna++) {
                // Mostrar letra de fila solo en la línea del medio si los títulos están activados
                if (lineaInterna == 1 && mostrarTitulos) {
                    System.out.print((char) ('A' + i) + " ");
                } else {
                    System.out.print("  ");
                }

                System.out.print("|");
                for (int j = 0; j < tablero.getColumnas(); j++) {
                    String contenido = obtenerContenidoCelda(tablero, i, j, lineaGanadora, tipoGanador, lineaInterna);
                    System.out.print(contenido + "|");
                }
                System.out.println();
            }

            // Línea separadora entre filas
            System.out.print("  +");
            for (int j = 0; j < tablero.getColumnas(); j++) {
                System.out.print("--+");
            }
            System.out.println();
        }
    }

    private String obtenerContenidoCelda(Tablero tablero, int fila, int columna, 
                                       List<Coordenada> lineaGanadora, char tipoGanador, int lineaInterna) {
        // Verificar si es celda ganadora
        if (esCeldaGanadora(fila, columna, lineaGanadora)) {
            return (tipoGanador == 'O') ? "OO" : "XX";
        }

        // Si la celda está vacía
        if (tablero.estaVacia(fila, columna)) {
            return "  ";
        }

        // Obtener información de la pieza
        Character color = tablero.obtenerColor(fila, columna);
        Character orientacion = tablero.obtenerOrientacion(fila, columna);
        
        if (color == null || orientacion == null) {
            return "  ";
        }

        String simbolo = (color == 'B') ? "○" : "●";
        
        // Para orientación C (columna)
        if (orientacion == 'C') {
            switch (lineaInterna) {
                case 0: return " " + simbolo;
                case 1: return simbolo + " ";
                case 2: return " " + simbolo;
            }
        } 
        // Para orientación D (diagonal)  
        else if (orientacion == 'D') {
            switch (lineaInterna) {
                case 0: return simbolo + " ";
                case 1: return " " + simbolo;
                case 2: return simbolo + " ";
            }
        }
        
        return "  ";
    }

private boolean esCeldaGanadora(int fila, int columna, List<Coordenada> lineaGanadora) {
    if (lineaGanadora == null || lineaGanadora.isEmpty()) return false;
    
    //  Iterar sobre objetos Coordenada
    for (Coordenada celda : lineaGanadora) { 
        // Usar los métodos getter del objeto Coordenada
        if (celda.getFila() == fila && celda.getColumna() == columna) { 
            return true;
        }
    }
    return false;
}

    public void procesarComando(String comando) {
        switch (comando.toUpperCase()) {
            case "B": 
                juego.setMostrarTitulos(true); 
                System.out.println("Títulos de bordes activados.");
                break;
            case "N": 
                juego.setMostrarTitulos(false); 
                System.out.println("Títulos de bordes desactivados.");
                break;
            case "T":
                System.out.print("¿Confirmar empate? (S/N): ");
                String confirm = scanner.nextLine().toUpperCase();
                if (confirm.equals("S")) {
                    System.out.println("Empate acordado.");
                    gestionJugadores.registrarResultado(jugadorBlanco, jugadorNegro, 'E');
                    mostrarEstadisticasFinales('E');
                    System.exit(0);
                }
                break;
            case "H": 
                mostrarAyuda(); 
                break;
            case "X":
                char perdedor = juego.getTurnoActual();
                char ganador = (perdedor == 'B') ? 'N' : 'B';
                System.out.println("Jugador se rinde. ¡Gana el oponente!");
                gestionJugadores.registrarResultado(jugadorBlanco, jugadorNegro, ganador);
                mostrarEstadisticasFinales(ganador);
                System.exit(0);
                break;
            default:
                if (comando.length() == 3) {
                    char accion = comando.charAt(2);
                    boolean valido = false;
                    if (accion == 'I') {
                        valido = juego.invertirPieza(comando);
                    } else if (accion == 'C' || accion == 'D') {
                        valido = juego.colocarPieza(comando);
                    }
                    if (valido) {
                        juego.cambiarTurno();
                    } else {
                        System.out.println("Jugada inválida. Reingrese.");
                    }
                } else {
                    System.out.println("Comando inválido. Use HELP para ver comandos.");
                }
                break;
        }
    }

    private void mostrarAyuda() {
        System.out.println("\n=== AYUDA ===");
        System.out.println("Jugadas: FilaColumnaSentido (ej: A1C, B2D, C3I)");
        System.out.println("  Fila: A, B o C");
        System.out.println("  Columna: 1 a 6");
        System.out.println("  Sentido: C=Columna, D=Diagonal, I=Invertir");
        System.out.println("\nComandos especiales:");
        System.out.println("  X = Rendirse");
        System.out.println("  H = Mostrar ayuda");
        System.out.println("  B = Mostrar títulos de bordes");
        System.out.println("  N = Ocultar títulos de bordes");
        System.out.println("  T = Proponer empate");
        System.out.println("====================\n");
    }

    private void mostrarEstadisticasFinales(char resultado) {
        System.out.println("\n=== ESTADÍSTICAS FINALES ===");
        switch (resultado) {
            case 'B':
                System.out.println("Ganador: " + jugadorBlanco.getNombre() + " (Blanco - letras O)");
                break;
            case 'N':
                System.out.println("Ganador: " + jugadorNegro.getNombre() + " (Negro - letras X)");
                break;
            case 'E':
                System.out.println("Resultado: Empate");
                break;
        }
        
        System.out.println("\nEstadísticas actualizadas:");
        System.out.println(jugadorBlanco.getNombre() + ": " + 
            jugadorBlanco.getPartidasGanadas() + " ganadas, " +
            jugadorBlanco.getPartidasPerdidas() + " perdidas, " +
            jugadorBlanco.getPartidasEmpatadas() + " empatadas");
        
        System.out.println(jugadorNegro.getNombre() + ": " + 
            jugadorNegro.getPartidasGanadas() + " ganadas, " +
            jugadorNegro.getPartidasPerdidas() + " perdidas, " +
            jugadorNegro.getPartidasEmpatadas() + " empatadas");
    }

    public void iniciar() {
        System.out.println("=== MEDIO TATETI ===\n");

        while (true) {
            String jugadorTurno = (juego.getTurnoActual() == 'B') 
                    ? jugadorBlanco.getNombre() 
                    : jugadorNegro.getNombre();
            System.out.println("\nTurno del jugador " + jugadorTurno + 
                             " (" + (juego.getTurnoActual() == 'B' ? "Blanco - O" : "Negro - X") + ")");
            mostrarTablero();

            char ganador = juego.checkGanador();
            if (ganador != ' ') {
                tipoGanadorActual = (ganador == 'B') ? 'O' : 'X';
                String jugadorGanador = (ganador == 'B') ? jugadorBlanco.getNombre() : jugadorNegro.getNombre();
                String tipoLetra = (ganador == 'B') ? "O" : "X";
                
                // Registrar el resultado en las estadísticas
                gestionJugadores.registrarResultado(jugadorBlanco, jugadorNegro, ganador);
                
                System.out.println("¡Ganador: " + jugadorGanador + " (letras " + tipoLetra + ")!");
                mostrarTablero(tipoGanadorActual);
                mostrarEstadisticasFinales(ganador);
                break;
            } else {
                tipoGanadorActual = ' ';
            }

            System.out.println("Ingrese jugada o comando:");
            String entrada = scanner.nextLine().toUpperCase();
            if (entrada.isEmpty()) continue;
            procesarComando(entrada);
        }
        
        System.out.println("\nPresione Enter para volver al menú principal...");
        scanner.nextLine();
    }
}

/*
Clase: Consola
Propósito: Manejar la interfaz de usuario durante el juego, mostrando el tablero y procesando comandos.

Métodos:

Consola(Jugador blanco, Jugador negro, GestionJugadores gestion): Constructor que configura la partida.

mostrarTablero(): Muestra el tablero actual.

mostrarTablero(char tipoGanador): Muestra el tablero resaltando la línea ganadora.

obtenerContenidoCelda(...): Genera la representación visual de una celda.

esCeldaGanadora(...): Verifica si una celda pertenece a la línea ganadora.

procesarComando(String comando): Procesa jugadas y comandos especiales.

mostrarAyuda(): Muestra ayuda de comandos disponibles.

mostrarEstadisticasFinales(char resultado): Muestra estadísticas al finalizar la partida.

iniciar(): Bucle principal del juego que maneja turnos y detección de ganadores.

*/
