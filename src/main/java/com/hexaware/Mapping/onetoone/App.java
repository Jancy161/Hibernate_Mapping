package com.hexaware.Mapping.onetoone;
import java.io.Serializable;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.SessionFactory;

import com.hexaware.Mapping.HibernateUtil;


public class App 
{
    public static void main( String[] args ) {
    	
    	SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		Session session= sessionFactory.openSession();
    	
    	Transaction tr= session.beginTransaction();
    	
    	Address address= new Address(101,"Neyveli");
    	Employee employee= new Employee(105,"Ryle", 75000, address);
    	
    	Serializable ser= session.save(employee);
    	
    	System.out.println("Insertion done"+ser.toString());
    	
    	Employee emp=session.get(Employee.class, 101);
    	System.out.println("emp");
    	System.out.println(emp.getAddress());
    	
    	tr.commit();
    }
} 