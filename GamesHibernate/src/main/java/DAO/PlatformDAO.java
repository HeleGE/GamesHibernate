package DAO;

import model.Platform;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class PlatformDAO {
    private SessionFactory sessionFactory;

    public PlatformDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Platform getById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Platform.class, id);
        }
    }

    public void Borrar(Platform platform) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.remove(platform);
        session.getTransaction().commit();
        session.close();
    }
}