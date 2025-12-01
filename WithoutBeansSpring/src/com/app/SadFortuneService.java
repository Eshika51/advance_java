package com.app;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class SadFortuneService implements FortuneService{

	public SadFortuneService() {
		System.out.println("Sad");
	}
	
	@Override
	public String getFortune() {
 		return  "Better luck next time";
	}

}
