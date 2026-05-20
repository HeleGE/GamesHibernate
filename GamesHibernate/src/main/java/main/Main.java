package main;

import funciones.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory;
        try {
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            System.err.println("Error al iniciar Hibernate: " + e.getMessage());
            return;
        }

        GestorConsultas gestor = new GestorConsultas(sessionFactory);

        String[] textosMenu = {
                "--- MENU ---",
                "1. Añadir Logro",
                "2. Eliminar Logro",
                "3. Añadir Genero",
                "4. Borrar Plataforma y Juego ",
                "5. Logros de juegos que empiecen por...",
                "6. Juegos anteriores al año...",
                "7. Juegos de la plataforma...",
                "8. Géneros distintos del año 1996",
                "9. Cantidad de juegos por género en 1996"
        };

        Menu menu = new Menu(textosMenu);
        int opcion;

        do {
            opcion = menu.mostrarMenu();
            switch (opcion) {
                case 1: gestor.agregarLogro(); break;
                case 2: gestor.eliminarLogro(); break;
                case 3: gestor.agregarGenero(); break;
                case 4: gestor.borrarPlataformaYJuegos(); break;
                case 5: gestor.consultaLogrosPorInicio(); break;
                case 6: gestor.consultaJuegosAntesDeAnio(); break;
                case 7: gestor.consultaJuegosPorPlataforma(); break;
                case 8: gestor.consultaGeneros1996(); break;
                case 9: gestor.consultaCountGeneros1996(); break;

                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción no válida");
            }
        } while (opcion != 0);

        sessionFactory.close();
    }
}