package com.roshini;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Alien a1 = new Alien();
//        a1.setAid(103);
//        a1.setAname("Karunya");
//        a1.setApoints(0);

        Transaction tx = null;

        try (SessionFactory sf = new Configuration()
                                    .configure()
                                    .addAnnotatedClass(Alien.class)
                                    .buildSessionFactory()) {
            Session session = sf.openSession();
//            tx = session.beginTransaction();

//            //Insert
//            session.persist(a1);

//            //Update
//            session.merge(a1);

//            //Delete
//            Alien a = session.find(Alien.class, 103);
//            session.remove(a);         //Pass the entire object by fetching it first

//            tx.commit();

//            // No need of a Transaction to fetch the Data
//            Alien a = session.find(Alien.class, 102); //Eager Fetching
//            Alien a = session.byId(Alien.class).getReference(102); //Lazy Fetching
//            System.out.println(a.toString());

        }catch(HibernateException e) {
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}