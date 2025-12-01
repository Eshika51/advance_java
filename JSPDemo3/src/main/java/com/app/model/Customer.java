package com.app.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Customer {
	private String fname;
	private String lname;
	private boolean status;
}
