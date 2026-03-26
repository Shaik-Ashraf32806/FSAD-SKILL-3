package com.klef.fsad;

import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // 🔹 Sorting ASC
        System.out.println("Ascending Price:");
        session.createQuery("FROM Product ORDER BY price ASC", Product.class)
                .list().forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

        // 🔹 Sorting DESC
        System.out.println("\nDescending Price:");
        session.createQuery("FROM Product ORDER BY price DESC", Product.class)
                .list().forEach(p -> System.out.println(p.getName()+" "+p.getPrice()));

        // 🔹 Quantity highest first
        System.out.println("\nQuantity Desc:");
        session.createQuery("FROM Product ORDER BY quantity DESC", Product.class)
                .list().forEach(p -> System.out.println(p.getName()+" "+p.getQuantity()));

        // 🔹 Pagination
        System.out.println("\nFirst 3 Products:");
        Query<Product> q1 = session.createQuery("FROM Product", Product.class);
        q1.setFirstResult(0);
        q1.setMaxResults(3);
        q1.list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nNext 3 Products:");
        Query<Product> q2 = session.createQuery("FROM Product", Product.class);
        q2.setFirstResult(3);
        q2.setMaxResults(3);
        q2.list().forEach(p -> System.out.println(p.getName()));

        // 🔹 Aggregates
        Long total = (Long) session.createQuery("SELECT COUNT(*) FROM Product").uniqueResult();
        System.out.println("\nTotal Products: " + total);

        Long available = (Long) session.createQuery("SELECT COUNT(*) FROM Product WHERE quantity > 0").uniqueResult();
        System.out.println("Available Products: " + available);

        List<Object[]> group = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description").list();
        group.forEach(g -> System.out.println(g[0]+" -> "+g[1]));

        Object[] minMax = (Object[]) session.createQuery(
                "SELECT MIN(price), MAX(price) FROM Product").uniqueResult();
        System.out.println("Min Price: "+minMax[0]+" Max Price: "+minMax[1]);

        // 🔹 WHERE
        System.out.println("\nProducts between 1000 and 30000:");
        session.createQuery("FROM Product WHERE price BETWEEN 1000 AND 30000", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        // 🔹 LIKE
        System.out.println("\nStarts with P:");
        session.createQuery("FROM Product WHERE name LIKE 'P%'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nEnds with e:");
        session.createQuery("FROM Product WHERE name LIKE '%e'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\nContains o:");
        session.createQuery("FROM Product WHERE name LIKE '%o%'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        System.out.println("\n5 letter names:");
        session.createQuery("FROM Product WHERE name LIKE '_____'", Product.class)
                .list().forEach(p -> System.out.println(p.getName()));

        session.close();
    }
}