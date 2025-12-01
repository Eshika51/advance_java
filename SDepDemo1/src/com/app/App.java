package com.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");

//		Vodafone voda = (Vodafone)applicationContext.getBean("voda");
//		voda.calling();
//		voda.data();
		
		Sim sim = applicationContext.getBean(Sim.class, "sim");
		sim.calling();
		sim.data();
	}
}
