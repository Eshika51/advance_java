package com.app;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.IntPredicate;

public class PredicateDemo {
	public static void main(String[] args) {
		List<Instructor> list = Instructors.getAll();
		
		System.out.println("-----------");
		Predicate<Instructor> pp = (x) ->  (x.getYearsOfExperience()>5);   //write the return word is not compulsory
		list.forEach(i -> {
			if(pp.test(i))
				System.out.println(i.getName());
 		});
		
		System.out.println("-----------");

		//another way
		Predicate<Integer> p6 = i -> i>5;
		Consumer<Instructor> c = i -> {
			if(p6.test(i.getYearsOfExperience()))
				System.out.println(i.getName());
		};
		System.out.println("-----------");
		Consumer<Instructor> c1 = i -> System.out.println(i.getName());
		list.forEach(i ->{
			if(p6.test(i.getYearsOfExperience()))
				System.out.println(i.getName());
		});
		
		System.out.println("-----------");
		list.forEach(c);
		
		System.out.println("-----------");
		list.forEach(i ->{
			if(p6.test(i.getYearsOfExperience()))
				c.accept(i);
		});
		
		System.out.println("-----------");
		BiConsumer<Instructor, Instructor> biConsumer = (x, y) -> System.out.println("Name: "+x.getName()+" Gender: "+x.getGender());
		Predicate<Instructor> ppp = (x) ->  ((x.getYearsOfExperience()>10) && (x.getGender().equals("Male")));
		list.forEach(i ->{
			if(ppp.test(i))
				biConsumer.accept(i, i);
		});
		
		System.out.println("-----------");
		//another way
		BiConsumer<String, String> bi = (x,y) -> System.out.println("Name: "+x+" Gender: "+y);
		IntPredicate pb1 = x -> x>10;
		Predicate<String> pb2 = x -> x.equals("Male");
		list.forEach(i ->{
			if(pb1.test(i.getYearsOfExperience()) && (pb2).test(i.getGender()))
				bi.accept(i.getName(), i.getGender());
		});
		
		System.out.println("-----------");
		BiConsumer<String, String> biCon = (x,y) -> System.out.println("Name: "+x+" Gender: "+y);
		BiPredicate<Integer, String> biPre = (x,y) -> (x>10 && y.equals("Male"));
		list.forEach(i -> {
			if(biPre.test(i.getYearsOfExperience(), i.getGender()))
				biCon.accept(i.getName(), i.getGender());
		});

		System.out.println("-----------");
		Predicate<Integer> p = i -> i>10;
		System.out.println(p.test(100));
		
		Predicate<Integer> p1 = i -> (i%2 == 0);
		System.out.println(p1.test(44));
		
		System.out.println(p.and(p1).test(8));
		
		System.out.println(p.or(p1).test(8));
		
		System.out.println(p.and(p1.negate()).test(55));
	}
}
