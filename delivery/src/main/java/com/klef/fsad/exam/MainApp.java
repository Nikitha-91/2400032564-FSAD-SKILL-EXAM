package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        // Open session
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert records
        Delivery d1 = new Delivery("Order1", "Delivered");
        Delivery d2 = new Delivery("Order2", "Pending");

        session.save(d1);
        session.save(d2);

        System.out.println("Records Inserted Successfully");

        // Delete record with id = 1
        Delivery d = session.get(Delivery.class, 1);

        if(d != null)
        {
            session.delete(d);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx.commit();
        session.close();
    }
}