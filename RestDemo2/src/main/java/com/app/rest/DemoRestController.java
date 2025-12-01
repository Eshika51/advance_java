package com.app.rest;

import java.util.HashMap;
import java.util.Map;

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
	
	@GetMapping("/test")
	public String test() {
		return "Test Api";
	}
	
	Map<String, Student> map = null;
	
	public DemoRestController() {
		map = new HashMap<String, Student>();
		
//		map.put("111", new Student(111, "Eshika", "Sharma", true));
//		map.put("222", new Student(222, "Ayush", "Sharma", false));
//		map.put("333", new Student(333, "Shivu", "Parashar", true));
//		map.put("444", new Student(444, "Indu" , "Gadgi", false));
	}
	
	@GetMapping("/students")
	public Map<String, Student> getStudents(){
		return map;
	}
	
	@GetMapping("/students/{studentId}")
	public Student getStudent(@PathVariable("studentId") String studentId) {
		
		Student student = map.get(studentId);
		
		return student;
	}
	
	@PostMapping("/students")
	public Student saveStudent(@RequestBody Student theStudent) {
		map.put(String.valueOf(theStudent.getId()), theStudent);
		
		return theStudent;
	}
	
	@PutMapping("/students/{studentId}")
	public ResponseEntity<Student> updateStudent(@RequestBody Student theStudent, @PathVariable("studentId") String studentId){
		map.replace(studentId, theStudent);
		
		return new ResponseEntity<Student>(HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/students/{studentId}")
	public ResponseEntity<String> deleteStudent(@PathVariable("studentId") String studentId){
		map.remove(studentId);
		
		return new ResponseEntity<String>("Data deleted successfully", HttpStatus.OK);
	}
}
