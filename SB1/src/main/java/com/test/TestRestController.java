package com.test;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestRestController {
	
	@GetMapping("/date")
	public String getCurrentDateTime() {
		return "Date : "+LocalDateTime.now();
	}
	
	@GetMapping("/hello/{name}")
	public String getName(@PathVariable String name) {
		return "Hello "+name;
	}
	
	@PostMapping("/test")
	public String postCheck() {
		return "post check";
	}
	
	@PutMapping("/test")
	public String putCheck() {
		return "put checking";
	}
	
	@DeleteMapping("/test")
	public String deleteMappping() {
		return "delete mapping";
	}
}
