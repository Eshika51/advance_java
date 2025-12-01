package com.app;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class ConsumerInstructor {
	public static void main(String[] args) {
		List<Instructor> list = Instructors.getAll();
		
		Consumer<Instructor> c = x -> System.out.println(x);
		list.forEach(c);
		
		System.out.println("-----------");
		
		list.forEach(i -> System.out.println(i));
		
		System.out.println("-----------");
		Consumer<Instructor> c1 = i -> System.out.println(i.getName());
		list.forEach(c1);
		
		System.out.println("-----------");
		Consumer<Instructor> c2 = i -> System.out.println(i.getGender());
		list.forEach(c2);

		System.out.println("-----------");
		list.forEach(c1.andThen(c2));
		
		System.out.println("-----------");
		list.forEach((x) -> {
			if(x.getYearsOfExperience()>5)
				c1.accept(x);
		});
		
		System.out.println("-----------");
		list.forEach((x) -> {
			if((x.getYearsOfExperience()>5) && (x.isOnlineCourse()))
				c1.accept(x);
		});
		
		System.out.println("-----------");
		Predicate<Instructor> p = (x) ->  ((x.getYearsOfExperience()>5) && (x.isOnlineCourse()));
		list.forEach(i -> {
			if(p.test(i))
				c1.accept(i);
		});
	}
}
