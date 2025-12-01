package com.app;

import java.util.List;
import java.util.function.BiConsumer;

public class BiconsumerDemo {
	public static void main(String[] args) {
		List<Instructor> list = Instructors.getAll();

		BiConsumer<String, Integer> biConsumer = (x, y) -> System.out.println("Name: "+x+" YearsOfExp: "+y);
		list.forEach(i -> biConsumer.accept(i.getName(), i.getYearsOfExperience()));
		
		System.out.println("-----------");
		list.forEach(i -> {
			if(i.isOnlineCourse())
				biConsumer.accept(i.getName(), i.getYearsOfExperience());
		});
		
		System.out.println("-----------");
		list.forEach(i -> {
			if((i.getYearsOfExperience()>5) && (i.isOnlineCourse()))
				biConsumer.accept(i.getName(), i.getYearsOfExperience());
		});
		
		System.out.println("-----------");
		BiConsumer<Integer, Integer> in = (x,y) -> System.out.println(x+y);
		in.accept(2, 5);
		
		System.out.println("-----------");
		BiConsumer<String, String> str = (x,y) ->System.out.println(x+y);
		str.accept("Eshika", " Sharma");
		
		System.out.println("-----------");
		BiConsumer<String, List<String>> ins = (x,y) -> System.out.println("\n"+x+" "+y);
		list.forEach(i -> {
			ins.accept(i.getName(), i.getCourses());
		});
	}
}
