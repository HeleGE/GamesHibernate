package DAO;

import model.Achievement;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import java.util.List;

public class AchievementDAO {
    private SessionFactory sessionFactory;

    public AchievementDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void Guardar(Achievement achievement) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.merge(achievement);
        session.getTransaction().commit();
        session.close();
    }

    public void Borrar(int id) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        Achievement a = session.find(Achievement.class, id);
        if (a != null) session.remove(a);
        session.getTransaction().commit();
        session.close();
    }

    public List<Achievement> getAchievementsByX(String x) {
        Session session = sessionFactory.openSession();
        String hql = "FROM Achievement a JOIN FETCH a.game WHERE a.game.name LIKE :x";

        Query<Achievement> query = session.createQuery(hql, Achievement.class);
        query.setParameter("x", x + "%");

        List<Achievement> results = query.list();
        session.close();
        return results;
    }
}