package com.app.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
public class InstructorDetails {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String hobby;
	
	@Column
	private String youtubeChannel;
	
	@OneToOne(cascade = CascadeType.ALL, mappedBy = "instructorDetails")
	private Instructor instructor;

	public InstructorDetails(String hobby, String youtubeChannel) {
		super();
		this.hobby = hobby;
		this.youtubeChannel = youtubeChannel;
	}

	public InstructorDetails(String hobby, String youtubeChannel, Instructor instructor) {
		super();
		this.hobby = hobby;
		this.youtubeChannel = youtubeChannel;
		this.instructor = instructor;
	}

	@Override
	public String toString() {
		return "InstructorDetails [id=" + id + ", hobby=" + hobby + ", youtubeChannel=" + youtubeChannel+ "]";
	}
	
	
}
