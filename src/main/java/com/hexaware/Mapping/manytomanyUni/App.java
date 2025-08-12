package com.hexaware.Mapping.manytomanyUni;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hexaware.Mapping.HibernateUtil;
import java.util.HashSet;
import java.util.Set;

public class App {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Author a1 = new Author(1, "Colleen Hoover");

        Novel n1 = new Novel(101, "Reminders of Him");
        Novel n2 = new Novel(102, "It Ends With Us");

        Set<Novel> novelSet = new HashSet<>();
        novelSet.add(n1);
        novelSet.add(n2);

        a1.setNovels(novelSet);

        session.save(a1);  // saves both Author and Novels due to CascadeType.ALL

        tx.commit();       // 💡 commits the transaction
        session.close();   // 💡 closes the session

        System.out.println("Data saved successfully.");
    }
}
