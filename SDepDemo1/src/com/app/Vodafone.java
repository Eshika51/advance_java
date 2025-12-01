package com.app;

public class Vodafone implements Sim {

	public Vodafone() {
		System.out.println("Vodafone constructor");
	}
	
	@Override
	public void calling() {
		System.out.println("Vodafone calling");
	}

	@Override
	public void data() {
		System.out.println("Vodafone data");
	}
	
}
