package com.kodnest.UpdateDbUsingHib;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App 
{
    public static void main( String[] args )
    {
        
    	Scanner sc = new Scanner(System.in);
    	
    	SessionFactory sf = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
    	Session ss = sf.openSession();
    	
    	Transaction tr = ss.beginTransaction();
    	
    	System.out.println("Enter id to update");
    	
    	int id = sc.nextInt();
    	
    	Student ref = ss.get(Student.class, id);
    	
    	if (ref != null) {
    		while(true) {
    		System.out.println("press 1 to update name");
    		System.out.println("press 2 to update marks");
    		System.out.println("press 3 to update & exit");
    		
    		int choice = sc.nextInt();
    		
    		if (choice == 3) {
    			break;
    		}
    	switch(choice) {
    	case 1 : 
    		System.out.println("Enter new name");
    		String name = sc.next();
    		ref.setName(name);
    		break;
    	case 2 : 
    		System.out.println("Enter new marks");
    		int marks = sc.nextInt();
    		ref.setMarks(marks);
    	
    		default :
    			System.out.println("Invalid Input");
    	}
    		}
    	ss.persist(ref);
    	tr.commit();
    	ss.close();
    	sf.close();
    	} else {
    		System.out.println("Student not found");
    	}
    	
    	
}
    	}
    	
