package com.app;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
 		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
		Coach coach = applicationContext.getBean("coach", Coach.class);
		Coach coach1 = applicationContext.getBean("coach", Coach.class);
		Coach coach2 = applicationContext.getBean(Coach.class);

		System.out.println(coach.getDailyWorkout());
		System.out.println(coach.getDailyFortune());
		
		if(coach == coach1)
			System.out.println("Same");
		else
			System.out.println("Different");
	}
}
