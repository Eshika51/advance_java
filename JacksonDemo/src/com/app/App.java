package com.app;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;

public class App {
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		Scanner sc = new Scanner(System.in);
		
		ObjectMapper obejMapper = new ObjectMapper();
		
//		Student theStudent = obejMapper.readValue(new File("data/sample.json"), Student.class);   //fetch only one data
 	
//		System.out.println(theStudent);
		
		while(true) {
			System.out.println("\nEnter your Choice\n1.Write data to json file\n2.Read data from json file\n3.Update Json"
					+ "4.Exit");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				
				System.out.println("Enter Student Id:");
				int id = sc.nextInt();
				System.out.println("Enter Student First Name: ");
				String firstName = sc.next();
				System.out.println("Enter Student LastName: ");
				String lastName = sc.next();
				System.out.println("Enter Student is Active: ");
				boolean active = sc.nextBoolean();
				
				Student student = new Student(id, firstName, lastName, active);
//				obejMapper.writeValue(new File("data/sample.json"), student);
				obejMapper.writeValue(new FileOutputStream("data/sample.json", true), student);
				
				break;
				
			case 2:
				
				MappingIterator<Student> map = obejMapper.readerFor(Student.class).readValues(new File("data/sample.json"));
				
				while(map.hasNextValue()) {
					System.out.println(map.nextValue());
				}
				
			case 3:
				
				
				break;
				
			case 4:
				System.exit(1);
				sc.close();
				
			default: 
				System.out.println("Wrong choice...");
				
			}
		}
	}
}
