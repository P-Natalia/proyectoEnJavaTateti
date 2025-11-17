//autor del proyecto: Natalia Peña, numero 242466
package interfaz;

import dominio.*;
import java.util.List;
import java.util.Scanner;

public class MenuPrincipal {
    private GestionJugadores gestion;
    private Scanner scanner;

    public MenuPrincipal() {
        gestion = new GestionJugadores();
        scanner = new Scanner(System.in);
    }

    public void mostrar() {
        System.out.println("Trabajo desarrollado por: Natalia Peña numero de estudiante: 242466");
        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("a) Registrar jugador");
            System.out.println("b) Comienzo de partida común");
            System.out.println("c) Continuación de partida");
            System.out.println("d) Mostrar ranking e invictos");
            System.out.println("e) Terminar programa");
            System.out.print("Seleccione opción: ");
            String opcion = scanner.nextLine().toLowerCase();

            switch (opcion) {
                case "a": registrarJugador(); break;
                case "b": iniciarPartida(false); break;
                case "c": iniciarPartida(true); break;
                case "d": mostrarRanking(); break;
                case "e": 
                    System.out.println("Programa finalizado.");
                    return;
                default: 
                    System.out.println("Opción inválida.");
                    break;
            }
        }
    }

    private void registrarJugador() {
        System.out.print("Nombre del jugador: ");
        String nombre = scanner.nextLine().trim();
        
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }
        
        System.out.print("Edad: ");
        try {
            int edad = Integer.parseInt(scanner.nextLine());
            gestion.registrarJugador(nombre, edad);
        } catch (NumberFormatException e) {
            System.out.println("Edad inválida. Debe ser un número.");
        }
    }

    private Jugador elegirJugador(String mensaje) {
        List<Jugador> lista = gestion.listarAlfabeticamente();
        
        if (lista.isEmpty()) {
            System.out.println("No hay jugadores registrados.");
            return null;
        }
        
        System.out.println("\n" + mensaje);
        System.out.println("Jugadores disponibles:");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + ") " + lista.get(i).getNombre());
        }
        
        int indice;
        while (true) {
            System.out.print("Seleccione número: ");
            try {
                indice = Integer.parseInt(scanner.nextLine()) - 1;
                if (indice >= 0 && indice < lista.size()) {
                    return lista.get(indice);
                } else {
                    System.out.println("Número inválido. Intente nuevamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número válido.");
            }
        }
    }

    private void iniciarPartida(boolean continuar) {
        if (gestion.cantidadJugadores() < 2) {
            System.out.println("Se necesitan al menos 2 jugadores registrados.");
            return;
        }
        
        Jugador blanco = elegirJugador("Seleccione jugador para BLANCO (forma letras O):");
        if (blanco == null) return;
        
        Jugador negro;
        do {
            negro = elegirJugador("Seleccione jugador para NEGRO (forma letras X):");
            if (negro == null) return;
            if (negro == blanco) {
                System.out.println("Debe seleccionar un jugador diferente al Blanco.");
            }
        } while (negro == blanco);

        System.out.println("\n=== COMIENZO DE PARTIDA ===");
        System.out.println("Blanco: " + blanco.getNombre() + " (forma letras O)");
        System.out.println("Negro: " + negro.getNombre() + " (forma letras X)");
        
        Consola consola = new Consola(blanco, negro, gestion);
        
        if (continuar) {
            System.out.print("Ingrese secuencia de movimientos (ej: A1C B3D C2I): ");
            String secuencia = scanner.nextLine();
            String[] movimientos = secuencia.split(" ");
            
            System.out.println("Aplicando secuencia de movimientos...");
            for (String movimiento : movimientos) {
                if (!movimiento.trim().isEmpty()) {
                    consola.procesarComando(movimiento.trim().toUpperCase());
                    consola.mostrarTablero(); // Esta llamada debería funcionar ahora
                }
            }
        }
        
        consola.iniciar();
    }

    private void mostrarRanking() {
        System.out.println("\n=== RANKING DE JUGADORES ===");
        List<Jugador> ranking = gestion.ranking();
        
        if (ranking.isEmpty()) {
            System.out.println("No hay jugadores registrados.");
            return;
        }
        
        System.out.println("\n--- Por partidas ganadas ---");
        for (int i = 0; i < ranking.size(); i++) {
            Jugador j = ranking.get(i);
            System.out.printf("%d. %s - Ganadas: %d, Perdidas: %d, Empatadas: %d, Total: %d%n",
                    i + 1, j.getNombre(), j.getPartidasGanadas(), 
                    j.getPartidasPerdidas(), j.getPartidasEmpatadas(), j.getTotalPartidas());
        }

        System.out.println("\n--- Jugadores Invictos ---");
        List<Jugador> invictos = gestion.invictos();
        if (invictos.isEmpty()) {
            System.out.println("No hay jugadores invictos.");
        } else {
            for (Jugador j : invictos) {
                System.out.printf("- %s (G: %d, P: %d, E: %d)%n",
                        j.getNombre(), j.getPartidasGanadas(), 
                        j.getPartidasPerdidas(), j.getPartidasEmpatadas());
            }
        }
        
        System.out.println("\n--- Jugadores sin partidas ---");
        boolean haySinPartidas = false;
        for (Jugador j : ranking) {
            if (j.getTotalPartidas() == 0) {
                System.out.println("- " + j.getNombre());
                haySinPartidas = true;
            }
        }
        if (!haySinPartidas) {
            System.out.println("Todos los jugadores han jugado al menos una partida.");
        }
    }
}


/*
Clase: MenuPrincipal
Propósito: Gestionar el menú principal y coordinar todas las funcionalidades del sistema.

Métodos:

MenuPrincipal(): Constructor que inicializa la gestión de jugadores y el scanner.

mostrar(): Muestra el menú principal en bucle hasta que el usuario elige salir.

registrarJugador(): Solicita nombre y edad para registrar un nuevo jugador.

elegirJugador(String mensaje): Muestra lista de jugadores y permite seleccionar uno.

iniciarPartida(boolean continuar): Gestiona el inicio de partidas (normales o con continuación).

mostrarRanking(): Muestra el ranking por victorias y lista de jugadores invictos.
*/