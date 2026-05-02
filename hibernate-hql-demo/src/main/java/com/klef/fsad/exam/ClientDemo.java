package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("com/klef/fsad/exam/hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // 🔹 Insert
        Transaction tx = session.beginTransaction();

        Movie m = new Movie();
        m.setId(1);
        m.setName("Inception");
        m.setReleaseDate("2010");
        m.setStatus("Hit");
        m.setRating(9.0);

        session.save(m);

        System.out.println("Movie Inserted!");

        tx.commit();

        // 🔹 HQL Update
        session.beginTransaction();

        String hql = "update Movie set name=?1, status=?2 where id=?3";
        Query query = session.createQuery(hql);

        query.setParameter(1, "Interstellar");
        query.setParameter(2, "Blockbuster");
        query.setParameter(3, 1);

        int rows = query.executeUpdate();

        System.out.println(rows + " record updated!");

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}