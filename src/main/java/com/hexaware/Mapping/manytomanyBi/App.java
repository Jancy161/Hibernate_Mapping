package com.hexaware.Mapping.manytomanyBi;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hexaware.Mapping.HibernateUtil;
import com.hexaware.Mapping.manytomanyBi.*;



public class App {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        User u1 = new User(1, "Kenna");
        User u2 = new User(2, "Ledger");

        Course c1 = new Course(1001, "Hibernate");
        Course c2 = new Course(1002, "Spring Boot");

        u1.enrollCourse(c1);
        u1.enrollCourse(c2);

        u2.enrollCourse(c1); // both users take Hibernate

        session.save(u1);
        session.save(u2);

        tx.commit();
        session.close();

        System.out.println("Users and courses saved successfully!");
    }
}

