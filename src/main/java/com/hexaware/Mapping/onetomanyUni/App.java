package com.hexaware.Mapping.onetomanyUni;


import java.util.Arrays;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hexaware.Mapping.HibernateUtil;
import com.hexaware.Mapping.onetomanyUni.Student;
import com.hexaware.Mapping.onetomanyUni.Teacher;

public class App {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s1 = new Student();
        s1.setsId(1);
        s1.setsName("Jaan");
        s1.setDept("Fiction");

        Student s2 = new Student();
        s2.setsId(2);
        s2.setsName("Lily");
        s2.setDept("Crime");

        Teacher t1 = new Teacher();
        t1.settId(101);
        t1.setName("Dr. Scotty");
        t1.setMajor("Thriller");
        t1.setStudents(Arrays.asList(s1, s2));

        session.save(t1);
        tx.commit();
        session.close();

        System.out.println("Saved Teacher with Students!");
    }
}
