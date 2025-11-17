//autor del proyecto: Natalia Peña, numero 242466
package dominio;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;

public class GestionJugadores {
    private List<Jugador> jugadores;

    public GestionJugadores() {
        jugadores = new ArrayList<>();
    }

    public void registrarJugador(String nombre, int edad) {
        // Verificar que no exista ya un jugador con ese nombre
        for (Jugador j : jugadores) {
            if (j.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Ya existe un jugador con ese nombre.");
                return;
            }
        }
        jugadores.add(new Jugador(nombre, edad));
        System.out.println("Jugador " + nombre + " registrado exitosamente.");
    }

    public List<Jugador> listarAlfabeticamente() {
        List<Jugador> copia = new ArrayList<>(jugadores);
        copia.sort(Comparator.comparing(Jugador::getNombre));
        return copia;
    }
    
    /**
     * Ordena la lista de jugadores:
     * 1. Partidas Ganadas (Descendente)
     * 2. Nombre (Ascendente)
     *  uso de la interfaz Comparator y lógica de condicionales.
     */

    public List<Jugador> ranking() {
// Se utiliza la clase Collections.sort para ordenar la lista.
        // Se pasa un nuevo Comparator que define las reglas de ordenación.
        Collections.sort(jugadores, new Comparator<Jugador>() {
            
            @Override
            public int compare(Jugador j1, Jugador j2) {
                
                // --- 1. PRIMER CRITERIO: Partidas Ganadas (Descendente) ---
                int ganadas1 = j1.getPartidasGanadas();
                int ganadas2 = j2.getPartidasGanadas();
                
                if (ganadas1 != ganadas2) {
                    // Queremos que el MAYOR número vaya PRIMERO.
                    // Si j1 > j2, queremos un valor negativo.
                    // Por eso invertimos la resta: j2 - j1
                    return ganadas2 - ganadas1; 
                }
                
                // --- 2. SEGUNDO CRITERIO: Nombre (Ascendente) ---
                // Si las partidas ganadas son iguales, ordenamos por nombre.
                // Uso el método compareTo estándar de String, que ordena A->Z (Ascendente).
                return j1.getNombre().compareTo(j2.getNombre());
            }
        });
        
        return jugadores;
    }
   

    public List<Jugador> invictos() {
        List<Jugador> invictos = new ArrayList<>();
        for (Jugador j : jugadores) {
            if (j.esInvicto()) {
                invictos.add(j);
            }
        }
        invictos.sort(Comparator.comparing(Jugador::getNombre));
        return invictos;
    }

    public int cantidadJugadores() {
        return jugadores.size();
    }

    public Jugador getJugador(int indice) {
        if (indice >= 0 && indice < jugadores.size()) {
            return jugadores.get(indice);
        }
        return null;
    }

    public void registrarResultado(Jugador jugador1, Jugador jugador2, char resultado) {
        // resultado: 'B' = gana jugador1, 'N' = gana jugador2, 'E' = empate
        switch (resultado) {
            case 'B':
                jugador1.incrementarGanadas();
                jugador2.incrementarPerdidas();
                break;
            case 'N':
                jugador2.incrementarGanadas();
                jugador1.incrementarPerdidas();
                break;
            case 'E':
                jugador1.incrementarEmpatadas();
                jugador2.incrementarEmpatadas();
                break;
        }
    }
}


/*
Clase: GestionJugadores
Propósito: Gestionar el registro y estadísticas de todos los jugadores.

Métodos:

GestionJugadores(): Constructor que inicializa la lista de jugadores.

registrarJugador(String nombre, int edad): Agrega un nuevo jugador.

listarAlfabeticamente(): Retorna jugadores ordenados por nombre.

ranking(): Retorna jugadores ordenados por partidas ganadas.

invictos(): Retorna jugadores que nunca han perdido.

registrarResultado(...): Actualiza estadísticas después de una partida.

*/