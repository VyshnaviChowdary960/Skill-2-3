package com.inventory.entity;


import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        // ---------------- INSERT ----------------
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Electronics", 50000, 10);
        Product p2 = new Product("Phone", "Electronics", 25000, 20);
        Product p3 = new Product("Tablet", "Electronics", 30000, 15);
        Product p4 = new Product("Headphones", "Accessories", 2000, 50);
        Product p5 = new Product("Smartwatch", "Electronics", 15000, 25);
        Product p6 = new Product("Keyboard", "Accessories", 1200, 40);
        Product p7 = new Product("Monitor", "Electronics", 18000, 12);

        session.persist(p1);
        session.persist(p2);
        session.persist(p3);
        session.persist(p4);
        session.persist(p5);
        session.persist(p6);
        session.persist(p7);

        tx.commit();
        session.close();

        System.out.println("Records Inserted Successfully");


        // ---------------- RETRIEVE ----------------
        session = HibernateUtil.getSessionFactory().openSession();

        Product product = session.get(Product.class, 1L);
        if (product != null) {
            System.out.println("Retrieved Product: " + product.getName());
        }

        session.close();


        // ---------------- UPDATE ----------------
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        product = session.get(Product.class, 1L);
        if (product != null) {
            product.setPrice(55000);
            product.setQuantity(8);
        }

        tx.commit();
        session.close();

        System.out.println("Product Updated Successfully");


        // ---------------- DELETE ----------------
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();

        product = session.get(Product.class, 2L);
        if (product != null) {
            session.remove(product);
        }

        tx.commit();
        session.close();

        System.out.println("Product Deleted Successfully");


        // Close SessionFactory
        HibernateUtil.getSessionFactory().close();
    }
}
