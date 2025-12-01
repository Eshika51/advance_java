package com.app;

public class Heart {
	private String nameOfAnimal;
	private String noOfHearts;
	
	public Heart() {
		System.out.println("In default heart");
	}
	
	public String getNameOfAnimal() {
		return nameOfAnimal;
	}

	public void setNameOfAnimal(String nameOfAnimal) {
		this.nameOfAnimal = nameOfAnimal;
	}

	public String getNoOfHearts() {
		return noOfHearts;
	}

	public void setNoOfHearts(String noOfHearts) {
		this.noOfHearts = noOfHearts;
	}



	public void pumping() {
		System.out.println("You are alive");
	}
}
