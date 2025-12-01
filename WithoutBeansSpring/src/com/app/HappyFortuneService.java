package com.app;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class HappyFortuneService implements FortuneService{

	public HappyFortuneService() {
		System.out.println("Happy");
	}
	
	@Override
	public String getFortune() {
 		return "Today is your lucky day";
	}

}
