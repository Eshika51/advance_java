package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.app.entity.Student;

@Controller
@RequestMapping("/student")
public class StudentController {
	
	@RequestMapping("/showForm")
	public String studentForm(Model theModel) {
		Student student = new Student();
		theModel.addAttribute("theStudent", student);
		return "studentForm";
	}
	
	@RequestMapping("/processForm")
	public String processForm(@ModelAttribute("theStudent") Student theStudent) {
		System.out.println(theStudent);
		return "studentConfirmation";
	}
}
