package DAO;

import model.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class GameDAO {
    private SessionFactory sessionFactory;

    public GameDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Game getById(int id) {
        Session session = sessionFactory.openSession();
        Game game = session.find(Game.class, id);
        session.close();
        return game;
    }

    public void Guardar(Game game) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.persist(game);
        session.getTransaction().commit();
        session.close();
    }

    public void Borrar(Game game) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.remove(game);
        session.getTransaction().commit();
        session.close();
    }
    // Ejemplo para traer el juego con sus plataformas y géneros cargados
    public List<Game> getGamesLanzadosAntesDe(int year) {
        Session session = sessionFactory.openSession();
        // Añadimos JOIN FETCH si vas a necesitar iterar sobre las colecciones después
        String hql = "SELECT g FROM Game g " +
                "LEFT JOIN FETCH g.genres " +
                "WHERE EXTRACT(YEAR FROM g.releasedDate) < :yearInput";

        Query<Game> query = session.createQuery(hql, Game.class);
        query.setParameter("yearInput", year);

        List<Game> results = query.list();
        session.close();
        return results;
    }

    public List<Game> getGamesByPlataforma(String platformName) {
        Session session = sessionFactory.openSession();
        String hql = "SELECT g FROM Game g " +
                "JOIN g.gamePlatforms gp " +
                "WHERE LOWER(gp.platform.name) = LOWER(:platName)";

        Query<Game> query = session.createQuery(hql, Game.class);
        query.setParameter("platName", platformName);

        List<Game> results = query.list();
        session.close();
        return results;
    }
}