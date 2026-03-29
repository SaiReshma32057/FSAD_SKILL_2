
package com.klu.skill2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.klu.skill2.model.Product;

public class insertproduct {

public static void insert() {

SessionFactory factory = new Configuration()
.configure()
.addAnnotatedClass(Product.class)
.buildSessionFactory();

Session session = factory.openSession();

try {

Product p1 = new Product("Laptop","Gaming Laptop",75000,10);
Product p2 = new Product("Phone","Android Phone",25000,20);

session.beginTransaction();

session.persist(p1);
session.persist(p2);

session.getTransaction().commit();

System.out.println("Products Inserted Successfully");

}

finally {
session.close();
factory.close();
}

}

}

