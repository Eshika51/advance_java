package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");
		
		Coach coach = applicationContext.getBean("coach", Coach.class);
		Coach coach1 = applicationContext.getBean("coach", Coach.class);

		System.out.println(coach.getDailyWorkout());
		System.out.println(coach.getDailyFortune());
		
		if(coach == coach1)
			System.out.println("Same");
		else
			System.out.println();
	}
}
