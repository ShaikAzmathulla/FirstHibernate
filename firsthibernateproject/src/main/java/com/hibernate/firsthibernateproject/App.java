package com.hibernate.firsthibernateproject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       
    	
    	Scanner scanner = new Scanner(System.in);
    	Student s2 = new Student("Adil",83);
    	Student s3 = new Student("Ismail",77);
    	
    	Configuration config = new Configuration();
    	config.configure("hibernate.cfg.xml");
    	
    	SessionFactory sf = config.buildSessionFactory();
    	Session session = sf.openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	 session.persist(s2);
    	 session.persist(s3);
    	 int id = scanner.nextInt();
    	 
    	 Student stu = session.get(Student.class,id);
    	 
    	 if(stu != null ) {
    		 session.delete(stu);
    		 System.out.println("student deleted successfully");
    	 }
    	 transaction.commit();
    	 scanner.close();
    	 session.close();
    	 sf.close();
    	
    }
}
