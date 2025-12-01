package com.app.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Student;

@RestController
@RequestMapping("/api")
public class DemoRestController {
	
	@GetMapping("/sayhello")   //endpoint
	public String sayHello() {
		return "Hello guys..";
	}
	
	List<Student> list = null;
	
	public DemoRestController() {
		list = new ArrayList<Student>();
		list.add(new Student(111, "Eshika", "Sharma", true));
		list.add(new Student(222, "Ayush", "Sharma", false));
		list.add(new Student(333, "Shivu", "Parashar", true));
		list.add(new Student(444, "Indu", "Gadgi", false));
	}
	
	@GetMapping("/students")
	public List<Student> getStudents(){
		return list;
	}
	
	@GetMapping("/students/{studentId}")
	public Student getStudent(@PathVariable("studentId") int StudentId) {
		System.out.println("Studentid:"+ StudentId);
		return list.get(StudentId);
	}
	
	@PostMapping("/students")
	public Student saveStudent(@RequestBody Student theStudent) {
		list.add(theStudent);
		System.out.println("student: "+theStudent);
		
		return theStudent;
	}
	
	@PutMapping("/students/{studentId}")
	public ResponseEntity<Student> saveStudent(@RequestBody Student theStudent, @PathVariable("studentId") int studentId){
		list.set(studentId, theStudent);
		
		return new ResponseEntity<Student>(HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/students/{studentId}")
	public ResponseEntity<String> deleteStudent(@PathVariable("studentId") int studentId){
		list.remove(studentId);
		
		return new ResponseEntity<String>("Deleted Successfully", HttpStatus.GONE);
	}
}