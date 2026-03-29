
package com.klu.skill2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.klu.skill2.model.Product;

public class updateproduct {

public static void update(int id,double price) {

SessionFactory factory = new Configuration()
.configure()
.addAnnotatedClass(Product.class)
.buildSessionFactory();

Session session = factory.openSession();

try {

session.beginTransaction();

Product p = session.get(Product.class,id);

p.setPrice(price);

session.getTransaction().commit();

System.out.println("Product Updated");

}

finally {
session.close();
factory.close();
}

}

}

