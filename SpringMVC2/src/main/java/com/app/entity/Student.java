package com.app.entity;

import java.util.HashMap;
import java.util.Map;

import lombok.Data;

@Data
public class Student {
	private String firstName;
	private String lastName;
	private String country;
	private Map<String, String> countryOptions;
	private String favoriteLanguage;
	private String[] operatingSystems;
	
	public Student() {
		countryOptions = new HashMap<String, String>();
		countryOptions.put("IN", "India");
		countryOptions.put("CA", "Canada");
		countryOptions.put("AU", "Australia");
		countryOptions.put("CN", "China");
		countryOptions.put("FR", "France");
		countryOptions.put("DE", "Germany");
	}
}
