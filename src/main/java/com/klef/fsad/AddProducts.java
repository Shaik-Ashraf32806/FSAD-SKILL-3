package com.klef.fsad;

import org.hibernate.Session;

public class AddProducts {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        session.save(new Product("Laptop","Electronics",50000,10));
        session.save(new Product("Phone","Electronics",20000,5));
        session.save(new Product("Shirt","Clothing",1500,20));
        session.save(new Product("Shoes","Footwear",3000,8));
        session.save(new Product("Watch","Accessories",2500,12));

        session.getTransaction().commit();
        session.close();

        System.out.println("Data Inserted Successfully");
    }
}