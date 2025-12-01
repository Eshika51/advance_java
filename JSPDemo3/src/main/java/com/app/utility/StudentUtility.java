package com.app.utility;

import java.util.ArrayList;
import java.util.List;

import com.app.model.Student;

public class StudentUtility {
	public static List<Student> getStudentList(){
		List<Student> list = new ArrayList<Student>();
		
		list.add(new Student("Eshika", "Sharma", 23));
		list.add(new Student("Ayush", "Sharma", 17));
		list.add(new Student("Alex", "Deo", 34));
		list.add(new Student("Alice","Lusi", 15));
		list.add(new Student("Mohit", "Kumar", 28));
		
		return list;
		
	}
}
