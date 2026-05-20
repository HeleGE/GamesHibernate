package funciones;

import DAO.*;
import model.*;
import org.hibernate.SessionFactory;
import java.util.List;
import java.util.Scanner;

public class GestorConsultas {
    private SessionFactory sessionFactory;
    private Scanner scanner;

    private GameDAO gameDAO;
    private AchievementDAO achievementDAO;
    private GenreDAO genreDAO;
    private PlatformDAO platformDAO;

    public GestorConsultas(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
        this.scanner = new Scanner(System.in);
        this.gameDAO = new GameDAO(sessionFactory);
        this.achievementDAO = new AchievementDAO(sessionFactory);
        this.genreDAO = new GenreDAO(sessionFactory);
        this.platformDAO = new PlatformDAO(sessionFactory);
    }

    public void agregarLogro() {
        System.out.println("\n--- AÑADIR LOGRO ---");
        System.out.print("Introduce el ID del Juego: ");
        int gameId = Integer.parseInt(scanner.nextLine());
        Game game = gameDAO.getById(gameId);

        if (game != null) {
            System.out.print("Nombre del Logro: ");
            String nombre = scanner.nextLine();
            System.out.print("Descripción: ");
            String desc = scanner.nextLine();

            Achievement achievement = new Achievement();
            achievement.setName(nombre);
            achievement.setDescription(desc);
            achievement.setGame(game);

            achievementDAO.Guardar(achievement);
            System.out.println("Logro guardado correctamente");
        } else {
            System.out.println("Error: No existe un juego con ID " + gameId);
        }
    }

    public void eliminarLogro() {
        System.out.println("\n--- ELIMINAR LOGRO ---");
        System.out.print("Introduce el ID del Logro a borrar: ");
        int achId = Integer.parseInt(scanner.nextLine());

        achievementDAO.Borrar(achId);
        System.out.println("El logro ha sido eliminado");
    }

    public void agregarGenero() {
        System.out.println("\n--- AÑADIR GÉNERO A JUEGO ---");
        System.out.print("ID del Juego: ");
        int gameId = Integer.parseInt(scanner.nextLine());
        System.out.print("ID del Género: ");
        int genreId = Integer.parseInt(scanner.nextLine());

        Game game = gameDAO.getById(gameId);
        Genre genre = genreDAO.getById(genreId);

        if (game != null && genre != null) {
            game.getGenres().add(genre);
            gameDAO.Guardar(game);
            System.out.println("Género '" + genre.getName() + "' vinculado a '" + game.getName() + "'.");
        } else {
            System.out.println("Error: Juego o Género no encontrados.");
        }
    }

    public void borrarPlataformaYJuegos() {
        System.out.println("\n--- BORRAR PLATAFORMA ---");
        System.out.print("ID de la Plataforma a borrar: ");
        int platId = Integer.parseInt(scanner.nextLine());

        org.hibernate.Session session = sessionFactory.openSession();
        session.beginTransaction();

        Platform platform = session.find(Platform.class, platId);

        if (platform != null) {
            System.out.println("Plataforma encontrada: " + platform.getName());

            java.util.Set<GamePlatform> enlaces = platform.getGamePlatforms();

            if (enlaces != null && !enlaces.isEmpty()) {
                System.out.println("Borrando " + enlaces.size() + " juegos asociados...");
                for (GamePlatform enlace : enlaces) {
                    Game juego = enlace.getGame();
                    if (juego != null) {
                        System.out.println("Eliminando juego: " + juego.getName());
                        session.remove(juego);
                    }
                }
            }

            session.remove(platform);
            session.getTransaction().commit();
            System.out.println("Plataforma y juegos eliminados");
        } else {
            System.out.println("No existe plataforma con ese ID.");
            session.getTransaction().rollback();
        }
        session.close();
    }

    public void consultaLogrosPorInicio() {
        System.out.print("Introduce el inicio del nombre del juego: ");
        String x = scanner.nextLine();

        List<Achievement> list = achievementDAO.getAchievementsByX(x);

        System.out.println("\n--- RESULTADOS ---");
        if (list.isEmpty()) System.out.println("No se han encontrado resultados.");
        for (Achievement a : list) {
            System.out.println("Juego: " + a.getGame().getName() + " | Logro: " + a.getName());
        }
    }

    public void consultaJuegosAntesDeAnio() {
        System.out.print("Introduce un año (ej. 2010): ");
        try {
            int year = Integer.parseInt(scanner.nextLine());
            List<Game> list = gameDAO.getGamesLanzadosAntesDe(year);

            System.out.println("\n--- JUEGOS LANZADOS ANTES DE " + year + " ---");
            if (list.isEmpty()) System.out.println("No se han encontrado resultados.");
            for (Game g : list) {
                System.out.println(g.getName() + " (" + g.getReleasedDate() + ")");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debes introducir un número válido.");
        }
    }

    public void consultaJuegosPorPlataforma() {
        System.out.print("Introduce nombre de plataforma (ej. pc, playstation): ");
        String platName = scanner.nextLine();

        List<Game> list = gameDAO.getGamesByPlataforma(platName);

        System.out.println("\n--- JUEGOS EN " + platName.toUpperCase() + " ---");
        if (list.isEmpty()) System.out.println("No se encontraron juegos o la plataforma no existe.");

        for (Game g : list) {
            System.out.println("- " + g.getName());
        }
    }

    public void consultaGeneros1996() {
        System.out.println("\n--- GÉNEROS DE JUEGOS DEL AÑO 1996 ---");
        List<Genre> list = genreDAO.getGenresByAnio(1996);

        if (list.isEmpty()) {
            System.out.println("No hay juegos registrados en la base de datos para el año 1996.");
        } else {
            for (Genre g : list) {
                System.out.println("- " + g.getName());
            }
        }
    }

    public void consultaCountGeneros1996() {
        System.out.println("\n--- ESTADÍSTICAS POR GÉNERO (1996) ---");
        List<Object[]> list = genreDAO.GamesPorGeneroAnio(1996);

        if (list.isEmpty()) {
            System.out.println("No hay juegos registrados en la base de datos para el año 1996.");
        } else {
            for (Object[] row : list) {
                String genero = (String) row[0];
                Long cantidad = (Long) row[1];
                System.out.println(genero + ": " + cantidad + " juegos");
            }
        }
    }
}