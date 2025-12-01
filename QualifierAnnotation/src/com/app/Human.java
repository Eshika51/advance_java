package com.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Human {
	//@Autowired               //field injection
	//@Qualifier("humanHeart")
	private Heart heart;
	
	public Human() {
		System.out.println("In default human");
	}
	
	//@Autowired           //constructor injection
	public Human(/* @Qualifier("humanHeart") */ Heart heart) {
		System.out.println("In para human");
		this.heart = heart;
	}

	public Heart getHeart() {
		return heart;
	}

	//@Autowired                //setter injection
	public void setHeart(/* @Qualifier("octupusHeart") */ Heart heart) {
		System.out.println("In setter hUman");
		this.heart = heart;
	}
	
	@Autowired              //user defined method injection
	public void injectValues(@Qualifier("octupusHeart") Heart heart) {
		System.out.println("User Defined");
		this.heart = heart;
	}
	
	public void pump() {
		if(heart!=null) {
			heart.pumping();
			System.out.println("Name: "+heart.getNameOfAnimal());
			System.out.println("Heart: "+heart.getNoOfHearts());
		}
		else
			System.out.println("You are dead");
	}
	
}
