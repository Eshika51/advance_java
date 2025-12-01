package com.app;

import java.util.Arrays;
import java.util.List;

public class Instructors {
	public static List<Instructor> getAll(){
		
		Instructor instructor1 = new Instructor(
		    "Alice Johnson",
		    5,
		    "Senior Instructor",
		    "Female",
		    true,
		    List.of("Java Basics", "OOP Concepts")
		);

		// Example 2
		Instructor instructor2 = new Instructor(
		    "Michael Smith",
		    11,
		    "Lead Trainer",
		    "Male",
		    false,
		    List.of("Data Structures", "Algorithms", "System Design")
		);

		// Example 3
		Instructor instructor3 = new Instructor(
		    "Riya Patel",
		    3,
		    "Assistant Professor",
		    "Female",
		    true,
		    List.of("Python Programming", "Machine Learning")
		);

		// Example 4
		Instructor instructor4 = new Instructor(
		    "David Kim",
		    7,
		    "Technical Coach",
		    "Male",
		    true,
		    List.of("Web Development", "ReactJS", "NodeJS")
		);

		// Example 5
		Instructor instructor5 = new Instructor(
		    "Sofia Martinez",
		    12,
		    "Chief Instructor",
		    "Female",
		    false,
		    List.of("Cloud Computing", "AWS Solutions", "DevOps Fundamentals")
		);

		List<Instructor> list = Arrays.asList(instructor1, instructor2, instructor3, instructor4, instructor5);
		return list;
	}
}
