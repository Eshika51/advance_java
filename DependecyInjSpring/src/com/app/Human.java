package com.app;

public class Human {
	private Heart heart;

	public Human() {
		System.out.println("in Default human");
	}
	
	public Human(Heart heart) {
		System.out.println("In para Human");
		this.heart = heart;
	}
	
	public void setHeart(Heart heart) {
		this.heart = heart;
	}
	
	public Heart getHeart() {
		return heart;
	}
	
	public void pump() {
		if(heart != null) {
			heart.pumping();
		}
		else {
			System.out.println("you are dead");
		}
	}
}
