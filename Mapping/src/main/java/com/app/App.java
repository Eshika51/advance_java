package com.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.app.entity.Instructor;
import com.app.entity.InstructorDetails;
 
/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml")
    									.addAnnotatedClass(Instructor.class)
    									.addAnnotatedClass(InstructorDetails.class)
    									.buildSessionFactory();
    	
    	Session session = sessionFactory.openSession();
    	session.beginTransaction();
    	
//    	Instructor instructor = new Instructor();
//    	instructor.setFirstName("Eshika");
//    	instructor.setLastName("Sharama");
//    	instructor.setEmail("eshika@gmail.com");
//    	
//    	InstructorDetails instructorDetails = new InstructorDetails();
//    	instructorDetails.setHobby("Cooking");
//    	instructorDetails.setYoutubeChannel("javatutorial.com");

//        Instructor instructor = new Instructor("Ayush", "Sharma", "ayush@gamil.com");
//        InstructorDetails instructorDetails = new InstructorDetails("BasketBall", "sagtutorial.com");
        
    	//associate objects
//    	instructor.setInstructorDetails(instructorDetails);
//    	
//    	session.persist(instructor);
    	
    	//read on basis of the id
//    	int id = 4;
//    	Instructor instructor = session.get(Instructor.class, id);
//    	System.out.println("Instructor: "+instructor);
//    	System.out.println(instructor.getInstructorDetails().getHobby());
    	
    	int id = 6;
    	Instructor instructor = session.get(Instructor.class, id);
//    	instructor.setEmail("ayush123@gamil.com");
//    	instructor.getInstructorDetails().setYoutubeChannel("helloguys.com");
//    	System.out.println(instructor);
    	Instructor update = session.merge(instructor);
    	update.setEmail("helloguys@gmail.com");
    	update.getInstructorDetails().setHobby("Cricket");
    	System.out.println(update);
    	
    	session.getTransaction().commit();
    	sessionFactory.close();
    	session.close();
    	
    	
     }
}
