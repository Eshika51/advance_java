package com.app;

import org.springframework.beans.factory.annotation.Value;

public class Student {
	@Value("Sayalee")
	//@Value("${student.name}")
	private String name;
	
	@Value("Spring")
	//@Value("${student.interestedCourse}")
	private String interestedCourse;
	private String hobby;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getInterestedCourse() {
		return interestedCourse;
	}
	public void setInterestedCourse(String interestedCourse) {
		this.interestedCourse = interestedCourse;
	}
	public String getHobby() {
		return hobby;
	}
	
	@Value("Cooking")
	//@Value("${student.hobby}")
	public void setHobby(String hobby) {
		this.hobby = hobby;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", interestedCourse=" + interestedCourse + ", hobby=" + hobby + "]";
	}
	
	
}
