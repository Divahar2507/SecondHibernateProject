package com.practice.SecondHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        
        
        Scanner sc = new Scanner(System.in);
        
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        
        Session session = factory.openSession();
        
        Transaction tran = session.beginTransaction();
        System.out.println("Enter id");
        
        Students obj = session.get(Students.class, sc.nextInt());
        
        if(obj != null) {
        	session.remove(obj);
        	
        	System.out.println("Deleted successfully");
        	
        }
        else {
        	System.out.println("Student doesnot exist");
        
        }
        
        tran.commit();
        session.close();
        factory.close();
        
    
       

    }
}
