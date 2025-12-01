package com.app;

import org.springframework.stereotype.Component;

@Component
public class TennisCoach implements Coach{
	private FortuneService fortuneService;

	public TennisCoach() {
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
