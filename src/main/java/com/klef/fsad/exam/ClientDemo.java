package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = factory.openSession();

        // INSERT
        session.beginTransaction();

        Inventory inv = new Inventory(
                "Laptop",
                "Dell i5",
                new Date(),
                "Available"
        );

        session.save(inv);
        session.getTransaction().commit();

        System.out.println("Inserted ID: " + inv.getId());

        // DELETE
        session.beginTransaction();

        Inventory obj = session.get(Inventory.class, inv.getId());

        if (obj != null) {
            session.delete(obj);
            System.out.println("Deleted Successfully");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}