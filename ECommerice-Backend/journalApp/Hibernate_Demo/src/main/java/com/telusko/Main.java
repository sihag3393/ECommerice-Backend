package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

//import javax.security.auth.login.AppConfigurationEntry;
//import javax.security.auth.login.Configuration;

import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");
        Alien obj=new Alien();
        obj.setAid(2);
        obj.setName("Sushil");
        obj.setTech("Spark");

        // hi hibernate store these into the database.

        Configuration config= new Configuration();
        config.addAnnotatedClass(com.telusko.Alien.class);

        config.configure("hibernate.cfg.xml");

        SessionFactory factory = config.buildSessionFactory();
         Session session= factory.openSession();
        Transaction transaction=session.beginTransaction();

        session.persist(obj);
        transaction.commit();


        }
    }
