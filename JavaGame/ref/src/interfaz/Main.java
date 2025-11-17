//autor del proyecto: Natalia Peña, numero 242466
package interfaz;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
// Configurar UTF-8 para caracteres especiales
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        
        MenuPrincipal menu = new MenuPrincipal();
        menu.mostrar();
    }
}

//autor: Natalia Peña




/*
Clase: Main
Propósito: Punto de entrada principal del programa.

java
public class Main {
    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.mostrar();
    }
}
Métodos:

main(String[] args): Inicia la aplicación creando una instancia del menú principal.
*/