package com.app;

import org.springframework.beans.factory.annotation.Autowired;

public class Human {
	//@Autowired               //field injection
	private Heart heart;
	
	public Human() {
		System.out.println("In default human");
	}
	
	//@Autowired           //constructor injection
	public Human(Heart heart) {
		System.out.println("In para human");
		this.heart = heart;
	}

	public Heart getHeart() {
		return heart;
	}

	//@Autowired                //setter injection
	public void setHeart(Heart heart) {
		System.out.println("In setter hUman");
		this.heart = heart;
	}
	
	@Autowired              //user defined injection
	public void injectValues(Heart heart) {
		System.out.println("User Defined");
		this.heart = heart;
	}
	
	public void pump() {
		if(heart!=null)
			heart.pumping();
		else
			System.out.println("You are dead");
	}
	
}
