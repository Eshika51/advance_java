package com.app;

import java.io.Serializable;

import lombok.Data;

@SuppressWarnings("serial")
@Data
public class Employee implements Serializable{
	private String firstName;
	private String lastName;
	private int age;
}
