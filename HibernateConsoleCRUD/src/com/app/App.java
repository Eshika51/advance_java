package com.app;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.entity.Student;

public class App {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int choice;
		
		//1.sessionFactory
		SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml")
														   .addAnnotatedClass(Student.class)
														   .buildSessionFactory();
		//2.session
		Session session = sessionFactory.openSession();
		
		while(true) {
			System.out.println("1.Insert\t2.View\t3.Update\t4.Delete\t5.exit");
			choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				//3.Begin Transaction
				session.beginTransaction();
				
				System.out.println("Enter how many student data you:");
				int num = sc.nextInt();
				
				for(int i=1; i<=num; i++) {
					Student stu = new Student();
					System.out.println("Enter FirstName:-");
					String fname = sc.next();
					stu.setFirstName(fname);
					
					System.out.println("Enter LastName:-");
					String lname = sc.next();
					stu.setLastName(lname);
					
					System.out.println("Enter Email:-");
					String email = sc.next();
					stu.setEmail(email);
					
					session.persist(stu);
				}
				
			case 5:
				sc.close();
				
				//4.close session
				session.close();
				
				//5.close sessionFactory
				sessionFactory.close();
				
				System.exit(1);
			}
		}
		 
 
		
		
	}
}
