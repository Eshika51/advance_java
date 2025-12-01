package com.app;

public class Human {
	private Heart heart;
	
	public Human() {
		System.out.println("Default Human");
	}
	
	public Human(Heart heart) {
		System.out.println("Para Human");
		this.heart = heart;
	}
	
	public void setHeart(Heart heart) {
		System.out.println("In setter Human");
		this.heart = heart;
	}
	
	public Heart getHeart() {
		return heart;
	}
	
	public void pumping() {
		if(heart!=null) {
			heart.pump();
		}
		else {
			System.out.println("You are dead");
		}
	}

}
