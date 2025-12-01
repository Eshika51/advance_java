package com.app;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Primary
public class TennisCoach implements Coach{
	private FortuneService fortuneService;

	public TennisCoach() {
		System.out.println("Tennis");
	}
	
	public TennisCoach(FortuneService fortuneService) {
		super();
		this.fortuneService = fortuneService;
	}

	@Override
	public String getDailyWorkout() {
 		return "Warm up :Tennis";
	}

	@Override
	public String getDailyFortune() {
 		return fortuneService.getFortune();
	}
	
}
