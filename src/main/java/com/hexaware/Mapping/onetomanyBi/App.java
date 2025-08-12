package com.hexaware.Mapping.onetomanyBi;


import org.hibernate.Session;
import org.hibernate.Transaction;

import com.hexaware.Mapping.HibernateUtil;
import com.hexaware.Mapping.onetomanyBi.*;


public class App {
    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Library lib = new Library();
        lib.setLibraryId(1);
        lib.setLibraryName("City Central Library");

        Book b1 = new Book();
        b1.setBookId(101);
        b1.setTitle("Java in Depth");
        b1.setAuthor("Kathy Sierra");

        Book b2 = new Book();
        b2.setBookId(102);
        b2.setTitle("Hibernate Basics");
        b2.setAuthor("Gavin King");

        lib.addBook(b1);
        lib.addBook(b2);

        session.save(lib);

        tx.commit();
        session.close();

        System.out.println("Library and books saved successfully!");
    }
}
