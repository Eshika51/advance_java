package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("coach")
@Scope("prototype")
@Lazy
public class CricketCoach implements Coach{
	private FortuneService fortuneService;

	public CricketCoach() {
		System.out.println("Cricket");
	}
	
	@Autowired
	public CricketCoach(@Qualifier("sadFortuneService") FortuneService fortuneService) {
		super();
		System.out.println("Cricket");
		this.fortuneService = fortuneService;
	}

	@Override
	public String getDailyWorkout() {
 		return  "Practising Bowling";
	}

	@Override
	public String getDailyFortune() {
 		return  fortuneService.getFortune();
	}
	
	
}
