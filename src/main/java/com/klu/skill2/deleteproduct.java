package com.klu.skill2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.klu.skill2.model.Product;

public class deleteproduct {

    public static void delete(int id) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {
            session.beginTransaction();

            Product p = session.get(Product.class, id);

            if (p != null) {
                session.remove(p);
                System.out.println("Product Deleted");
            } else {
                System.out.println("Product not found!");
            }

            session.getTransaction().commit();

        } finally {
            session.close();
            factory.close();
        }
    }
}