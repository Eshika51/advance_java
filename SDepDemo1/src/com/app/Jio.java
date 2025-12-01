package com.app;

public class Jio implements Sim {

	public Jio() {
		System.out.println("Jio Constructor");
	}
	
	@Override
	public void calling() {
		System.out.println("Jio calling");
	}

	@Override
	public void data() {
		System.out.println("Jio Data");
	}

}
