package DAO;

import model.Genre;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class GenreDAO {
    private SessionFactory sessionFactory;

    public GenreDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Genre getById(int id) {
        Session session = sessionFactory.openSession();
        Genre g = session.find(Genre.class, id);
        session.close();
        return g;
    }

    public List<Genre> getGenresByAnio(int year) {
        Session session = sessionFactory.openSession();
        // Cambiamos year() por EXTRACT(YEAR FROM ...)
        String hql = "SELECT DISTINCT gen FROM Game g " +
                "JOIN g.genres gen " +
                "WHERE EXTRACT(YEAR FROM g.releasedDate) = :yearParam";

        Query<Genre> query = session.createQuery(hql, Genre.class);
        query.setParameter("yearParam", year);

        List<Genre> results = query.list();
        session.close();
        return results;
    }
    public List<Object[]> GamesPorGeneroAnio(int year) {
        Session session = sessionFactory.openSession();

        String hql = "SELECT gen.name, COUNT(g) " +
                "FROM Game g " +
                "JOIN g.genres gen " +
                "WHERE year(g.releasedDate) = :yearParam " +
                "GROUP BY gen.name";

        Query<Object[]> query = session.createQuery(hql, Object[].class);
        query.setParameter("yearParam", year);

        List<Object[]> results = query.list();
        session.close();
        return results;
    }
}