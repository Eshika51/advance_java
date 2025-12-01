package com.app;

import java.util.function.Function;

public class FunctionDemo {
	public static void main(String[] args) {
		Function<Integer, Double> f1 = n -> Math.sqrt(n);
		System.out.println("Sq. rt. "+f1.apply(64));
		
		Function<String, String> f2 = s -> s.toLowerCase();
		System.out.println("In Lower Case: "+f2.apply("HELLO"));
		
		Function<String, String> f3 = s -> s.concat(" Welcome to Infoway");
		System.out.println(f2.compose(f3).apply("Kothrud"));    //first concat, then apply lower case
		
		System.out.println(f2.andThen(f3).apply("Kothrud"));    //first lower case, then concat
		
		System.out.println(f3.compose(f2).apply("Kothrud"));    //
		
		System.out.println(f3.andThen(f2).apply("Kothrud"));
	}
	
//	kothrud welcome to infoway
//	kothrud Welcome to Infoway
//	kothrud Welcome to Infoway
//	kothrud welcome to infoway
}
