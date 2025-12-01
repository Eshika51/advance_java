package com.app.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data
public class StudentDetails {
	private String prno;
	private String name;
	private Integer mathematics;
	private Integer chemistry;
	private Integer physics;
	private Integer english;
	private Integer computerScience;
}
