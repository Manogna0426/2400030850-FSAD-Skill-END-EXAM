package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        // Create SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // Begin Transaction
        session.beginTransaction();

        // I. Insert Record
        Project p = new Project(
                "AI Project",
                "Machine Learning Model",
                new Date(),
                "In Progress"
        );

        session.save(p);

        session.getTransaction().commit();
        System.out.println("Record Inserted Successfully!");

        // II. View Record by ID
        Session session2 = factory.openSession();
        Project fetched = session2.get(Project.class, 1);

        if (fetched != null) {
            System.out.println("ID: " + fetched.getId());
            System.out.println("Name: " + fetched.getName());
            System.out.println("Description: " + fetched.getDescription());
            System.out.println("Date: " + fetched.getDate());
            System.out.println("Status: " + fetched.getStatus());
        } else {
            System.out.println("Record not found!");
        }

        session2.close();
        factory.close();
    }
}