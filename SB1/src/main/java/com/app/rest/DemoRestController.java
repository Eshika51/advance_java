package com.app.rest;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {
	
	@GetMapping("/")
	public String getCheck() {
		return "Get called";
	}
	
	@PostMapping("/")
	public String postCheck() {
		return "Post called";
	}
	
	@PutMapping("/")
	public String putCheck() {
		return "Put called";
	}
	
	@DeleteMapping("/")
	public String deleteCheck() {
		return "Delete called";
	}
}
