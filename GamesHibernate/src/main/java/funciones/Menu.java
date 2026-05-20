package funciones;

import java.util.Scanner;

public class Menu {
    private String[] opciones;

    public Menu(String[] textos) {
        opciones = textos;
    }

    public Menu() {
        opciones = new String[0];
    }

    public int mostrarMenu() {
        int opc = -1;
        Scanner leer = new Scanner(System.in);
        do {
            for (int i = 0; i < opciones.length; i++) {
                System.out.println(opciones[i]);
            }
            System.out.println("Seleccione 0 para salir");
            System.out.println("Seleccione una opción:");
            try {
                // Leemos toda la línea y la convertimos a número para no dejar saltos de línea sueltos
                opc = Integer.parseInt(leer.nextLine());
            } catch (Exception e) {
                opc = -1;
            }
        } while ((opc < 0 || opc > opciones.length));

        System.out.println("Elegiste la opción " + opc);
        return opc;
    }
}