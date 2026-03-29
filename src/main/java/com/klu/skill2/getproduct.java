
package com.klu.skill2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.klu.skill2.model.Product;

public class getproduct {

public static void get(int id) {

SessionFactory factory = new Configuration()
.configure()
.addAnnotatedClass(Product.class)
.buildSessionFactory();

Session session = factory.openSession();

try {

session.beginTransaction();

Product p = session.get(Product.class,id);

System.out.println("Product ID: "+p.getId());
System.out.println("Name: "+p.getName());
System.out.println("Price: "+p.getPrice());
System.out.println("Quantity: "+p.getQuantity());

session.getTransaction().commit();

}

finally {
session.close();
factory.close();
}

}

}

